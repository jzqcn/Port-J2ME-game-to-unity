using System;
using System.Collections.Generic;
using Godot;

namespace Xiyangyang.Core
{
    /// <summary>
    /// 1:1 移植 java_layer/src/com/xy/GameRenderer.java 的绘制工具集。
    /// 与 Java 版的差异只有三处：
    ///   1) 参数类型 Graphics 是我们的替身（写绘制指令），不是 J2ME 的 Graphics；
    ///   2) Image 换成 Godot 的 Texture2D；
    ///   3) 位图字体/字体对象由 Game.cs 在启动时注入（SetDefaultFont）。
    /// 方法名、参数顺序、裁剪语义保持与 Java 完全一致，方便逐行对照。
    /// </summary>
    public static class GameRenderer
    {
        private const int ScreenWidth = GameConfig.ScreenWidth;
        private const int ScreenHeight = GameConfig.ScreenHeight;

        public static Font DefaultFont;

        // ---- 粒子（菜单背景用，端口自 Java 版 drawParticles） ----
        private sealed class Particle
        {
            public int X, Y, Type, Vx, Vy, Alpha;
            public bool Active;
        }

        private static Particle[] _particles;
        private static int _activeParticleIndex;
        private static int _visibleParticleCount;
        private const int MaxParticles = 40;
        private static readonly Random Rand = new Random(12345);

        // ---- 滚动文本状态 ----
        private static int _scrollOffset;
        private static int _visibleLineCount;
        private static int _totalLineCount;
        private static bool _needsReflow;
        private static string[] _reflowedLines;
        private static int _leftControlIndex = -1;
        private static int _rightControlIndex = -1;

        public static void SetDefaultFont(Font font) => DefaultFont = font;

        /// <summary>
        /// 绘制文字时真正使用的字号。Graphics.DrawString 用 _font.GetHeight(16)
        /// （行高，约 19~20px，比 16 大）作为字号，而早期 ReflowText 的换行测量却按 16px 算，
        /// 导致实际行宽比 maxWidth 长出约 25%：剧情文字右端顶进 p12 覆盖层被绿色树丛挡住。
        /// 这里统一成唯一来源，保证「换行宽度」==「实际绘制宽度」。
        /// </summary>
        public static int TextFontSize => DefaultFont != null ? (int)DefaultFont.GetHeight(16) : 16;

        public static int GetFontHeight() => TextFontSize;

        public static int RandomInt(int min, int max)
        {
            if (max <= min) return min;
            return Rand.Next(max - min + 1) + min;
        }

        public static int[] CalcVelocity(int fromX, int fromY, int toX, int toY, int speed)
        {
            int vx, vy;
            if (Math.Abs(fromX - toX) > Math.Abs(fromY - toY))
            {
                vx = toX < fromX ? -9 : 9;
                vy = toY < fromY
                    ? -(Math.Abs(fromY - toY) * 9 / Math.Abs(fromX - toX))
                    : Math.Abs(fromY - toY) * 9 / Math.Abs(fromX - toX);
            }
            else if (Math.Abs(fromX - toX) < Math.Abs(fromY - toY))
            {
                vy = toY < fromY ? -9 : 9;
                vx = toX < fromX
                    ? -(Math.Abs(fromX - toX) * 9 / Math.Abs(fromY - toY))
                    : Math.Abs(fromX - toX) * 9 / Math.Abs(fromY - toY);
            }
            else
            {
                vy = toY < fromY ? -9 : 9;
                vx = toX < fromX ? -9 : 9;
            }
            return new[] { vx * speed / 2, vy * speed / 2 };
        }

        // ---------------- 图片绘制 ----------------

        public static void DrawImageTopLeft(Graphics g, Texture2D image, int x, int y)
        {
            if (image == null) return;
            g.SetClip(x, y, image.GetWidth(), image.GetHeight());
            g.DrawImage(image, x, y, Graphics.TOP | Graphics.LEFT);
        }

        public static void DrawImageCenterX(Graphics g, Texture2D image, int x, int y)
        {
            if (image == null) return;
            g.SetClip(x - image.GetWidth() / 2, y, image.GetWidth(), image.GetHeight());
            g.DrawImage(image, x, y, Graphics.TOP | Graphics.HCENTER);
        }

        public static void DrawImageCenterBottom(Graphics g, Texture2D image, int x, int y)
        {
            if (image == null) return;
            // 原版写的是 drawImage(image, x, y, 17)(TOP|HCENTER) 再裁到 y-h..y 的范围，
            // 按 MIDP 语义这张图会整个被裁掉（什么也画不出来）。
            // 这里按方法名本意实现：水平居中、底边对齐到 y。
            g.SetClip(x - image.GetWidth() / 2, y - image.GetHeight(), image.GetWidth(), image.GetHeight());
            g.DrawImage(image, x, y, Graphics.BOTTOM | Graphics.HCENTER);
        }

        /// <summary>左上锚点绘制图片区域（原版的裁剪语义: 只显示目标矩形内的部分）。</summary>
        public static void DrawImageRegion(Graphics g, Texture2D image, int x, int y, int ox, int oy, int width, int height)
        {
            if (image == null) return;
            g.SetClip(x, y, width, height);
            g.DrawImage(image, x - ox, y - oy, Graphics.TOP | Graphics.LEFT);
        }

        public static void DrawImageRegionCenterX(Graphics g, Texture2D image, int x, int y, int ox, int oy, int width, int height)
        {
            if (image == null) return;
            g.SetClip(x - width / 2, y - height, width, height);
            g.DrawImage(image, x - width / 2 - ox, y - height - oy, Graphics.TOP | Graphics.LEFT);
        }

        public static void FillScreen(Graphics g, int color)
        {
            g.SetClip(0, 0, ScreenWidth, ScreenHeight);
            g.SetColor(color);
            g.FillRect(0, 0, ScreenWidth, ScreenHeight);
        }

        // ---------------- 木质对话框（对应原版 GameCanvas.drawDialogFrame，p14 九宫格） ----------------

        /// <summary>对话框用到的装饰图（由 Menu.Init 注入）。</summary>
        public static Texture2D VictoryBg;   // p14 九宫格
        public static Texture2D StoryBg;     // p16 左上角装饰
        public static Texture2D RankBg;      // p17 右上角装饰
        public static Texture2D PlayerImg;   // p18 右下角装饰
        public static Texture2D Cloud;       // p22 框内云朵
        public static Texture2D Ground;      // p23 框内滚动地面

        private static int _cloudScrollX;

        /// <summary>
        /// 木质对话框九宫格（Java GameCanvas.drawDialogFrame 的 1:1 移植）。
        /// slideOffset 对应原版的滑入偏移：整个窗口和内部装饰一起从右往左缓入。
        /// </summary>
        public static void DrawDialogFrame(Graphics g, int frameW, int frameH, int slideOffset = 0)
        {
            var f = GameConfig.SpriteFrames;
            int frameX = (ScreenWidth - frameW) / 2 + slideOffset;
            int frameY = (ScreenHeight - frameH) / 2;
            int innerW = frameW - 2 * f[0][2];
            int innerH = frameH - f[0][3] - f[2][3];

            if (VictoryBg == null)
            {
                g.SetClip(0, 0, ScreenWidth, ScreenHeight);
                g.SetColor(15783565);
                g.FillRect(frameX, frameY, frameW, frameH);
                g.SetColor(10323004);
                g.FillRect(frameX, frameY, frameW, 1);
                g.FillRect(frameX, frameY + frameH - 1, frameW, 1);
                g.FillRect(frameX, frameY, 1, frameH);
                g.FillRect(frameX + frameW - 1, frameY, 1, frameH);
            }
            else
            {
                // 原版 360 版本里 p14 没有打包进去，走的是"填色"兜底：
                // 米黄底 15783565 + 木框。这里先铺底再画九宫格，视觉和原版一致。
                g.SetClip(0, 0, ScreenWidth, ScreenHeight);
                g.SetColor(15783565);
                g.FillRect(frameX + f[0][2], frameY + f[0][3], Mathf.Max(0, innerW), Mathf.Max(0, innerH));

                // 四角
                DrawImageRegion(g, VictoryBg, frameX, frameY, f[0][0], f[0][1], f[0][2], f[0][3]);
                DrawImageRegion(g, VictoryBg, frameX + frameW - f[1][2], frameY, f[1][0], f[1][1], f[1][2], f[1][3]);
                DrawImageRegion(g, VictoryBg, frameX, frameY + frameH - f[2][3], f[2][0], f[2][1], f[2][2], f[2][3]);
                DrawImageRegion(g, VictoryBg, frameX + frameW - f[3][2], frameY + frameH - f[3][3],
                    f[3][0], f[3][1], f[3][2], f[3][3]);

                // 上下边
                int tileCount = innerW / f[4][2];
                for (int i = 0; i < tileCount; ++i)
                {
                    DrawImageRegion(g, VictoryBg, frameX + f[0][2] + i * f[4][2], frameY,
                        f[4][0], f[4][1], f[4][2], f[4][3]);
                    DrawImageRegion(g, VictoryBg, frameX + f[2][2] + i * f[5][2],
                        frameY + frameH - f[5][3], f[5][0], f[5][1], f[5][2], f[5][3]);
                }
                int remainder = innerW % f[4][2];
                if (remainder > 0)
                {
                    DrawImageRegion(g, VictoryBg, frameX + f[0][2] + tileCount * f[4][2], frameY,
                        f[4][0], f[4][1], remainder, f[4][3]);
                    DrawImageRegion(g, VictoryBg, frameX + f[2][2] + tileCount * f[5][2],
                        frameY + frameH - f[5][3], f[5][0], f[5][1], remainder, f[5][3]);
                }

                // 左右边
                for (int i = 0; i < innerH / f[6][3]; ++i)
                {
                    DrawImageRegion(g, VictoryBg, frameX, frameY + f[0][3] + i * f[6][3],
                        f[6][0], f[6][1], f[6][2], f[6][3]);
                    DrawImageRegion(g, VictoryBg, frameX + frameW - f[7][2],
                        frameY + f[0][3] + i * f[7][3], f[7][0], f[7][1], f[7][2], f[7][3]);
                }
                remainder = innerH % f[6][3];
                if (remainder > 0)
                {
                    DrawImageRegion(g, VictoryBg, frameX,
                        frameY + f[0][3] + innerH / f[6][3] * f[6][3], f[6][0], f[6][1], f[6][2], remainder);
                    DrawImageRegion(g, VictoryBg, frameX + frameW - f[7][2],
                        frameY + f[0][3] + innerH / f[7][3] * f[7][3], f[7][0], f[7][1], f[7][2], remainder);
                }
            }

            // 框内装饰：地面(横向滚动) + 椰树（原版在 drawDialogFrame 里画，看起来像"云在飘"）
            // 注意素材和 Java 变量名是反的：p23 才是云，p22 是椰树/草丛。
            // baseLeft 是「不带滑入偏移」的内框左边界，用于滚动基准；innerLeft 才是本帧实际位置。
            // 之前 clip 和图像都写成 innerLeft + slideOffset，等于加了两遍偏移，窗口滑入过程中
            // 装饰会跑到窗口右侧外面并被裁掉（归零后看不出来，所以只在动画里出错）。
            int baseLeft = (ScreenWidth - frameW) / 2 + f[6][2];
            int innerLeft = baseLeft + slideOffset;
            int innerTop = frameY + f[0][3];
            if (Ground != null)
            {
                --_cloudScrollX;
                if (_cloudScrollX < baseLeft - Ground.GetWidth()) _cloudScrollX = baseLeft + innerW;
                int groundY = frameY + frameH - f[5][3]
                              - (Cloud != null ? Cloud.GetHeight() : 0) - Ground.GetHeight();
                g.SetClip(innerLeft, groundY, innerW, Ground.GetHeight());
                g.DrawImage(Ground, _cloudScrollX + slideOffset, groundY, Graphics.TOP | Graphics.LEFT);
            }
            if (Cloud != null)
            {
                int cloudY = frameY + frameH - f[5][3] - Cloud.GetHeight();
                // 椰树静止居中，裁到内框，避免压到木框上
                g.SetClip(innerLeft, cloudY, innerW, Cloud.GetHeight());
                g.DrawImage(Cloud, ScreenWidth / 2 + slideOffset, cloudY, Graphics.TOP | Graphics.LEFT);
            }

            DrawImageTopLeft(g, StoryBg, frameX, frameY);
            if (RankBg != null)
            {
                DrawImageTopLeft(g, RankBg, frameX + frameW - RankBg.GetWidth(), frameY);
            }
            if (PlayerImg != null)
            {
                DrawImageTopLeft(g, PlayerImg, frameX + frameW - PlayerImg.GetWidth(),
                    frameY + frameH - PlayerImg.GetHeight());
            }
        }

        // ---------------- 文字 ----------------

        public static void DrawTextWithShadow(Graphics g, string text, int x, int y, int strColor, int bgColor, int anchor)
        {
            g.SetClip(0, 0, ScreenWidth, ScreenHeight);
            g.SetFont(DefaultFont);
            if (bgColor != -1)
            {
                g.SetColor(bgColor);
                g.DrawString(text, x + 1, y, anchor);
                g.DrawString(text, x - 1, y, anchor);
                g.DrawString(text, x, y + 1, anchor);
                g.DrawString(text, x, y - 1, anchor);
                g.DrawString(text, x, y + 2, anchor);
            }
            g.SetColor(strColor);
            g.DrawString(text, x, y, anchor);
        }

        /// <summary>
        /// 位图字体文字（中文全靠它）。image 是字模图，charSet 是字符顺序表，
        /// cols 是每行字符数，spacing 是字间距；anchor 20=左上 17=水平居中。
        /// </summary>
        public static void DrawBitmapText(Texture2D image, string charSet, Graphics g, string text, int x, int y,
            int charWidth, int charHeight, int cols, int spacing, int anchor, int breakOnMatch)
        {
            if (cols == 0 || image == null || string.IsNullOrEmpty(text)) return;
            int textLen = text.Length;
            for (int i = 0; i < textLen; ++i)
            {
                int charIndex = -1;
                string ch = text.Substring(i, 1);
                for (int j = 0; j < charSet.Length; ++j)
                {
                    if (ch != charSet.Substring(j, 1)) continue;
                    charIndex = j;
                    if (breakOnMatch == 0) break;
                }

                int drawX = x - (charWidth + spacing) * textLen / 2 + i * (charWidth + spacing);
                int drawXLeft = x + i * (charWidth + spacing);
                if (charIndex == -1)
                {
                    DrawTextWithShadow(g, ch, drawX, y, 0xFFFFFF, 0, anchor);
                    continue;
                }
                if (anchor == 17)
                {
                    DrawImageRegion(g, image, drawX, y, charWidth * (charIndex % cols),
                        charHeight * (charIndex / cols), charWidth, charHeight);
                }
                if (anchor != 20) continue;
                DrawImageRegion(g, image, drawXLeft, y, charWidth * (charIndex % cols),
                    charHeight * (charIndex / cols), charWidth, charHeight);
            }
        }

        // ---------------- 粒子 ----------------

        public static void InitParticles()
        {
            _particles = new Particle[MaxParticles];
            for (int i = 0; i < MaxParticles; i++) _particles[i] = new Particle();
            _visibleParticleCount = MaxParticles / 5;
        }

        public static void DrawParticles(Graphics g, int unused, Texture2D[] imageArray)
        {
            if (_particles == null) InitParticles();
            if (_activeParticleIndex < MaxParticles - 1) ++_activeParticleIndex;
            _visibleParticleCount = (_activeParticleIndex / 10 + 1) * MaxParticles / 5;

            for (int i = 0; i < _visibleParticleCount; ++i)
            {
                var p = _particles[i];
                if (!p.Active)
                {
                    p.X = RandomInt(0, ScreenWidth);
                    p.Y = 0;
                    p.Type = RandomInt(1, 5);
                    p.Vx = RandomInt(-5, -3);
                    p.Vy = RandomInt(3, 7);
                    p.Alpha = RandomInt(190, 240);
                    p.Active = true;
                    continue;
                }
                p.X += p.Vx;
                if (p.X < 0) p.X = ScreenWidth;
                p.Y += p.Vy;
                if (p.Y > ScreenHeight) p.Active = false;
            }

            g.SetClip(0, 0, ScreenWidth, ScreenHeight);
            if (imageArray == null || imageArray.Length == 0) return;
            for (int i = 0; i < _visibleParticleCount; ++i)
            {
                int imgIdx = RandomInt(0, imageArray.Length - 1);
                if (imageArray[imgIdx] != null)
                {
                    g.DrawImage(imageArray[imgIdx], _particles[i].X, _particles[i].Y, Graphics.LEFT | Graphics.TOP);
                }
            }
        }

        // ---------------- 滚动文本 ----------------

        public static int ResetScroll()
        {
            _scrollOffset = 0;
            _needsReflow = true;
            return 0;
        }

        public static bool IsScrollAtEnd() => _scrollOffset >= _totalLineCount - _visibleLineCount;

        public static int ScrollUp()
        {
            if (_scrollOffset > 0) --_scrollOffset;
            return _scrollOffset;
        }

        public static int ScrollDown()
        {
            if (_scrollOffset < _totalLineCount - _visibleLineCount || _totalLineCount == 0) ++_scrollOffset;
            return _scrollOffset;
        }

        public static void DrawScrollableText(Graphics g, string text, int x, int y, int ox, int oy, int color)
        {
            g.SetClip(0, 0, ScreenWidth, ScreenHeight);
            if (_needsReflow)
            {
                _needsReflow = false;
                _reflowedLines = ReflowText(text, ox);
                _totalLineCount = _reflowedLines.Length;
            }
            if (_reflowedLines == null) return;

            int offset = _scrollOffset;
            int fontHeight = GetFontHeight();
            _visibleLineCount = oy / fontHeight;
            if (offset + _visibleLineCount > _reflowedLines.Length) offset = _reflowedLines.Length - _visibleLineCount;
            if (offset < 0) offset = 0;

            for (int i = 0; i < _visibleLineCount && offset + i < _reflowedLines.Length; ++i)
            {
                g.SetColor(color);
                g.SetFont(DefaultFont);
                g.DrawString(_reflowedLines[offset + i], x + ox / 2, y + i * fontHeight + (fontHeight >> 1),
                    Graphics.TOP | Graphics.HCENTER);
            }

            if (GameCanvasFrameCounter() % 8 < 4)
            {
                if (_scrollOffset > 0) DrawArrow(g, x + ox / 2, y + 5, 0, 0, 4);
                if (_scrollOffset < _totalLineCount - _visibleLineCount)
                {
                    DrawArrow(g, x + ox / 2, y + oy + 5, 0, 1, 4);
                }
            }
        }

        /// <summary>全局帧计数（原版 GameCanvas.frameCounter），由 Game.cs 每帧更新。</summary>
        public static int FrameCounter;

        private static int GameCanvasFrameCounter() => FrameCounter;

        public static void DrawArrow(Graphics g, int x, int y, int color, int state, int length)
        {
            g.SetColor(color);
            switch (state)
            {
                case 0:
                    for (int i = 0; i <= length; ++i)
                        g.DrawLine(x - i, y - (length - i), x + i, y - (length - i));
                    return;
                case 1:
                    for (int i = 0; i <= length; ++i)
                        g.DrawLine(x + (length - i), y + i, x - (length - i), y + i);
                    return;
                case 2:
                    for (int i = 0; i <= length; ++i)
                        g.DrawLine(x - (length - i), y - i, x - (length - i), y + i);
                    return;
                case 3:
                    for (int i = 0; i <= length; ++i)
                        g.DrawLine(x - i, y - i, x - i, y + i);
                    break;
            }
        }

        public static string[] ReflowText(string text, int maxWidth)
        {
            var lines = new List<string>();
            int pos = 0;
            while (pos < text.Length)
            {
                if (text[pos] == '\n')
                {
                    lines.Add("");
                    pos++;
                    continue;
                }

                int lineLen = 1;
                while (pos + lineLen < text.Length)
                {
                    if (text[pos + lineLen] == '\n')
                    {
                        lines.Add(text.Substring(pos, lineLen));
                        pos += lineLen + 1;
                        lineLen = -1;
                        break;
                    }
                    if (MeasureWidth(text, pos, lineLen + 1) > maxWidth)
                    {
                        lines.Add(text.Substring(pos, lineLen));
                        pos += lineLen;
                        lineLen = -1;
                        break;
                    }
                    lineLen++;
                }

                if (lineLen != -1)
                {
                    lines.Add(text.Substring(pos));
                    break;
                }
            }
            return lines.ToArray();
        }

        private static int MeasureWidth(string text, int start, int len)
        {
            int fontSize = TextFontSize;
            if (DefaultFont == null) return len * fontSize / 2;
            return (int)DefaultFont.GetStringSize(text.Substring(start, len),
                HorizontalAlignment.Left, -1, fontSize).X;
        }

        public static void SetControlIndices(int left, int right)
        {
            _leftControlIndex = left;
            _rightControlIndex = right;
        }

        /// <summary>左下/右下的软键提示。imgSoftKey 由 GameCanvas 注入（M5 用）。</summary>
        public static Texture2D SoftKeyImage;

        public static void DrawControls(Graphics g, int color)
        {
            g.SetColor(color);
            if (SoftKeyImage == null) return;
            int imgWidth = SoftKeyImage.GetWidth();
            int imgHeight = SoftKeyImage.GetHeight() / 4;
            if (_leftControlIndex != -1)
            {
                DrawImageRegion(g, SoftKeyImage, 0, ScreenHeight - imgHeight, 0,
                    _leftControlIndex * imgHeight, imgWidth, imgHeight);
            }
            if (_rightControlIndex != -1)
            {
                DrawImageRegion(g, SoftKeyImage, ScreenWidth - imgWidth, ScreenHeight - imgHeight, 0,
                    _rightControlIndex * imgHeight, imgWidth, imgHeight);
            }
        }

        // ---------------- 资源 ----------------

        /// <summary>对应原版 loadPng(path)：统一追加 .png，并把 Java 资源路径映射到 res://。</summary>
        public static Texture2D LoadPng(string path)
        {
            string name = path ?? "";
            if (name.StartsWith(GameConfig.JavaResourcePath)) name = name.Substring(GameConfig.JavaResourcePath.Length);
            else if (name.StartsWith("/")) name = name.Substring(1);
            if (!name.EndsWith(".png")) name += ".png";

            var full = GameConfig.ResourcePath + name;
            if (!ResourceLoader.Exists(full))
            {
                GD.PrintErr($"[GameRenderer] loadPng 失败: {full}");
                return null;
            }
            return GD.Load<Texture2D>(full);
        }

        public static int BytesToInt(byte[] bytes)
        {
            int result = 0;
            for (int i = 0; i < 4; i++) result = (result << 8) | (bytes[i] & 0xFF);
            return result;
        }

        public static byte[] IntToBytes(int value)
        {
            var bytes = new byte[4];
            for (int i = bytes.Length - 1; i >= 0; i--)
            {
                bytes[i] = (byte)(value & 0xFF);
                value >>= 8;
            }
            return bytes;
        }
    }
}
