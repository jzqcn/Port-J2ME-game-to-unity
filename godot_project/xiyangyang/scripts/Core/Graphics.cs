using Godot;

namespace Xiyangyang.Core
{
    /// <summary>
    /// javax.microedition.lcdui.Graphics 的替身。只实现工程里真正用到的子集，
    /// 方法和常量名与 J2ME 保持一致，这样从 Java 搬绘制代码时几乎不用改。
    /// 所有调用都写进 DrawList，由 Game._Draw() 统一提交。
    /// </summary>
    public sealed class Graphics
    {
        // MIDP 锚点常量
        public const int HCENTER = 1;
        public const int VCENTER = 2;
        public const int LEFT = 4;
        public const int RIGHT = 8;
        public const int TOP = 16;
        public const int BOTTOM = 32;
        public const int BASELINE = 64;

        // J2ME Sprite 变换常量（和 javax.microedition.lcdui.game.Sprite 一致）
        public const int TRANS_NONE = 0;
        public const int TRANS_MIRROR_ROT180 = 1;
        public const int TRANS_MIRROR = 2;
        public const int TRANS_ROT180 = 3;
        public const int TRANS_MIRROR_ROT270 = 4;
        public const int TRANS_ROT90 = 5;
        public const int TRANS_ROT270 = 6;
        public const int TRANS_MIRROR_ROT90 = 7;

        public readonly DrawList List;
        public readonly int ScreenWidth;
        public readonly int ScreenHeight;

        private Rect2 _clip;
        private Color _color = Colors.White;
        private Font _font;

        public Graphics(DrawList list, int screenWidth, int screenHeight)
        {
            List = list;
            ScreenWidth = screenWidth;
            ScreenHeight = screenHeight;
            _clip = new Rect2(0, 0, screenWidth, screenHeight);
        }

        public void SetFont(Font font) => _font = font;
        public Font GetFont() => _font;

        public void SetClip(int x, int y, int w, int h) => _clip = new Rect2(x, y, w, h);

        /// <summary>对应 J2ME 的 clipRect：与当前裁剪区求交（不是替换）。</summary>
        public void ClipRect(int x, int y, int w, int h)
        {
            _clip = Intersect(_clip, new Rect2(x, y, w, h));
        }

        public void ResetClip() => _clip = new Rect2(0, 0, ScreenWidth, ScreenHeight);

        public void SetColor(int rgb) => _color = FromRgb(rgb);

        public void SetColor(Color color) => _color = color;

        public Color GetColor() => _color;

        public static Color FromRgb(int rgb)
        {
            byte r = (byte)((rgb >> 16) & 0xFF);
            byte g = (byte)((rgb >> 8) & 0xFF);
            byte b = (byte)(rgb & 0xFF);
            return Color.Color8(r, g, b);
        }

        public void FillRect(int x, int y, int w, int h)
        {
            var r = ClipRect(new Rect2(x, y, w, h));
            if (r.Size.X > 0 && r.Size.Y > 0) List.Rect(r, _color);
        }

        public void FillTriangle(int x1, int y1, int x2, int y2, int x3, int y3)
        {
            List.Polygon(new[]
            {
                new Vector2(x1, y1),
                new Vector2(x2, y2),
                new Vector2(x3, y3),
            }, _color);
        }

        public void DrawLine(int x1, int y1, int x2, int y2)
        {
            List.Line(new Vector2(x1, y1), new Vector2(x2, y2), _color);
        }

        public void DrawString(string text, int x, int y, int anchor)
        {
            if (string.IsNullOrEmpty(text)) return;
            int fontSize = _font != null ? (int)_font.GetHeight(16) : 16;
            var pos = AnchorToTopLeft(new Vector2(x, y), MeasureText(text, fontSize), anchor);
            List.Text(text, pos, fontSize, _color);
        }

        private Vector2 MeasureText(string text, int fontSize)
        {
            if (_font == null) return new Vector2(text.Length * fontSize / 2f, fontSize);
            return _font.GetStringSize(text, HorizontalAlignment.Left, -1, fontSize);
        }

        /// <summary>把 (x,y)+anchor 换算成左上角坐标。对应 MIDP 的 drawImage/drawString 锚点规则。</summary>
        private static Vector2 AnchorToTopLeft(Vector2 p, Vector2 size, int anchor)
        {
            float x = p.X;
            float y = p.Y;

            if ((anchor & HCENTER) != 0) x -= size.X * 0.5f;
            else if ((anchor & RIGHT) != 0) x -= size.X;

            if ((anchor & VCENTER) != 0) y -= size.Y * 0.5f;
            else if ((anchor & BOTTOM) != 0) y -= size.Y;

            return new Vector2(x, y);
        }

        public void DrawImage(Texture2D image, int x, int y, int anchor)
        {
            if (image == null) return;
            var size = new Vector2(image.GetWidth(), image.GetHeight());
            DrawImageInternal(image, new Rect2(Vector2.Zero, size), x, y, anchor, 0, false);
        }

        /// <summary>缩放绘制整张图到 dw×dh（J2ME 原版没有此能力，仅供虚拟键换肤用）。</summary>
        public void DrawImageScaled(Texture2D image, int x, int y, int dw, int dh, int anchor)
        {
            if (image == null) return;
            var src = new Rect2(0, 0, image.GetWidth(), image.GetHeight());
            DrawImageInternal(image, src, x, y, anchor, 0, false, new Vector2(dw, dh));
        }

        /// <summary>对应 Graphics.drawRegion(img, sx, sy, sw, sh, transform, dx, dy, anchor)。</summary>
        public void DrawRegion(Texture2D image, int sx, int sy, int sw, int sh, int transform, int dx, int dy, int anchor)
        {
            if (image == null) return;

            int rot;
            bool mirror;
            bool swap = false;
            switch (transform)
            {
                case TRANS_MIRROR_ROT180: rot = 180; mirror = true; break;
                case TRANS_MIRROR: rot = 0; mirror = true; break;
                case TRANS_ROT180: rot = 180; mirror = false; break;
                case TRANS_MIRROR_ROT270: rot = 270; mirror = true; swap = true; break;
                case TRANS_ROT90: rot = 90; mirror = false; swap = true; break;
                case TRANS_ROT270: rot = 270; mirror = false; swap = true; break;
                case TRANS_MIRROR_ROT90: rot = 90; mirror = true; swap = true; break;
                default: rot = 0; mirror = false; break;
            }

            var src = new Rect2(sx, sy, sw, sh);
            var size = swap ? new Vector2(sh, sw) : new Vector2(sw, sh);
            DrawImageInternal(image, src, dx, dy, anchor, rot, mirror, size);
        }

        private void DrawImageInternal(Texture2D image, Rect2 src, int x, int y, int anchor, int rot, bool mirror,
            Vector2? destSizeOverride = null)
        {
            var size = destSizeOverride ?? src.Size;
            var topLeft = AnchorToTopLeft(new Vector2(x, y), size, anchor);
            var dst = ClipRect(new Rect2(topLeft, size));
            if (dst.Size.X <= 0 || dst.Size.Y <= 0) return;

            // 裁剪后源矩形要同步平移（原始矩形和裁剪矩形同为 1:1 尺寸）
            var adjustedSrc = src;
            if (dst.Size.X != size.X || dst.Size.Y != size.Y || dst.Position != topLeft)
            {
                float dxs = dst.Position.X - topLeft.X;
                float dys = dst.Position.Y - topLeft.Y;
                adjustedSrc = new Rect2(src.Position.X + dxs, src.Position.Y + dys,
                    dst.Size.X, dst.Size.Y);
            }

            // 注意: J2ME 的 drawImage/drawRegion 不受 setColor 影响，这里固定用白色调制，
            // 否则上一次 setColor(0)(黑色) 会把后面画的贴图全部染黑。
            List.Texture(image, dst, adjustedSrc, Colors.White, rot, mirror);
        }

        private Rect2 ClipRect(Rect2 r)
        {
            return Intersect(_clip, r);
        }

        private static Rect2 Intersect(Rect2 a, Rect2 b)
        {
            float x0 = Mathf.Max(a.Position.X, b.Position.X);
            float y0 = Mathf.Max(a.Position.Y, b.Position.Y);
            float x1 = Mathf.Min(a.Position.X + a.Size.X, b.Position.X + b.Size.X);
            float y1 = Mathf.Min(a.Position.Y + a.Size.Y, b.Position.Y + b.Size.Y);
            return new Rect2(x0, y0, Mathf.Max(0, x1 - x0), Mathf.Max(0, y1 - y0));
        }
    }
}
