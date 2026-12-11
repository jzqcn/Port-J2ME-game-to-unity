using Godot;

namespace Xiyangyang.Core
{
    /// <summary>
    /// 屏幕虚拟按键：1:1 移植 java_layer/src/com/xy/GameCanvas.java
    ///   drawTouchControls(5649) + pointerPressed case 14/15/18(496-556) + resetInputFlags(2996)。
    ///
    /// 原版 8 张贴图（imgButtons[0..7]）：
    ///   0/1 leftkey_0/1   左右方向键 常态/按下（右方向键用 TRANS_MIRROR 复用同一张图）
    ///   2/3 ok_key_0/1    底部中央跳跃键
    ///   4/5 pause_0/1     顶部中央暂停键
    ///   6/7 leftkey_2/3   左右两侧辅助键（跳跃/加速）
    ///
    /// HitFlags 位（对应 Java touchHitFlags）：
    ///   1=左 2=右 4=跳 8=暂停 0x10=左辅助 0x20=右辅助
    /// 按下时置位，绘制时把对应按钮换成"_1"高亮图；抬起时清位。
    /// </summary>
    public static class TouchControls
    {
        public const int FlagLeft = 1;
        public const int FlagRight = 2;
        public const int FlagJump = 4;
        public const int FlagPause = 8;
        public const int FlagAuxLeft = 0x10;
        public const int FlagAuxRight = 0x20;

        /// <summary>原版 menuDirection==1 才画整套虚拟键；设 false 可隐藏。</summary>
        public static bool Enabled = true;

        public static int HitFlags;

        private static readonly Texture2D[] Btn = new Texture2D[8];
        private static bool _loaded;

        /// <summary>
        /// 非游戏进行中显示的虚拟键：ok_key_0.png(灰=松开) / ok_key_1.png(橙=按下)。
        /// 两张图 64x64（Btn[2]/Btn[3] 已在 EnsureLoaded 加载），按 InputManager 的
        /// keyStates 实时切换，按下时橙色高亮、松开时灰色。
        /// 原图 64x64 原尺寸显示，不缩放；键中心间距 80（64 键宽 + 16 间隙），
        /// 保证十字各键互不重叠、且不越出 360x640 屏幕。
        /// </summary>
        private const int KeySize = 64;
        private const int KeyStep = 80;                 // 64 键宽 + 16 间隙
        private const int CenterX = 90;                 // 十字中心 OK 键左上角 x
        private const int CenterY = 480;                // 十字中心 OK 键左上角 y
        // 顺序对应 InputManager：0=上(W) 1=下(S) 2=左(A) 3=右(D) 4=确认(OK)
        private static readonly int[] P5KeyX =
        {
            CenterX,             // 0 W   上
            CenterX,             // 1 S   下
            CenterX - KeyStep,   // 2 A   左
            CenterX + KeyStep,   // 3 D   右
            CenterX,             // 4 OK  中心
        };
        private static readonly int[] P5KeyY =
        {
            CenterY - KeyStep,   // 0 W   上
            CenterY + KeyStep,   // 1 S   下
            CenterY,             // 2 A   左
            CenterY,             // 3 D   右
            CenterY,             // 4 OK  中心
        };
        private static readonly int[] P5KeyIndices = { 0, 1, 2, 3, 4 };

        // 右侧「返回」键：映射 key=5（右软键/返回），与 MapMenu 的右软键一致。
        private const int BackKeyX = 285;
        private const int BackKeyY = 480;

        private static void EnsureLoaded()
        {
            if (_loaded) return;
            _loaded = true;
            string[] names =
            {
                "leftkey_0", "leftkey_1", "ok_key_0", "ok_key_1",
                "pause_0", "pause_1", "leftkey_2", "leftkey_3",
            };
            for (int i = 0; i < names.Length; ++i)
            {
                Btn[i] = GameRenderer.LoadPng(names[i]);
            }
        }

        /// <summary>非游戏进行中的十字键/返回键命中测试。返回 true 表示触摸已被消费。</summary>
        public static bool HitP5MenuKey(int x, int y, out int key)
        {
            key = -1;
            if (Btn[2] == null) return false;
            for (int i = 0; i < P5KeyX.Length; ++i)
            {
                if (x >= P5KeyX[i] && x < P5KeyX[i] + KeySize &&
                    y >= P5KeyY[i] && y < P5KeyY[i] + KeySize)
                {
                    key = P5KeyIndices[i];
                    return true;
                }
            }
            // 右侧返回键
            if (x >= BackKeyX && x < BackKeyX + KeySize &&
                y >= BackKeyY && y < BackKeyY + KeySize)
            {
                key = 5;
                return true;
            }
            return false;
        }

        /// <summary>画十字方向键 + 中心 OK + 右侧返回键，按下时切橙色高亮图。</summary>
        public static void DrawP5MenuKeys(Graphics g)
        {
            EnsureLoaded();
            if (Btn[2] == null || Btn[3] == null) return;   // 2=ok_key_0 松开, 3=ok_key_1 按下

            var states = InputManager.Instance.keyStates;
            g.ResetClip();
            for (int i = 0; i < P5KeyX.Length; ++i)
            {
                int idx = P5KeyIndices[i];
                // keyStates: 1=刚按下 2=按住 3/4=长按重复；-1=刚松开 0=无
                Texture2D img = states[idx] >= 1 ? Btn[3] : Btn[2];
                g.DrawImageScaled(img, P5KeyX[i], P5KeyY[i], KeySize, KeySize,
                    Graphics.LEFT | Graphics.TOP);
            }
            // 右侧返回键（key=5）
            g.DrawImageScaled(states[5] >= 1 ? Btn[3] : Btn[2],
                BackKeyX, BackKeyY, KeySize, KeySize, Graphics.LEFT | Graphics.TOP);
        }

        /// <summary>
        /// 关卡进行中（Java state 14/15/18）的触摸分区。
        /// 注意：底部两角在关卡里是「左/右方向键」，不是菜单里的左右软键 ——
        /// 之前 Godot 的 MapTouch 把它固定映射成 6/5，导致触摸完全无法控制方向。
        /// </summary>
        public static bool MapLevel(int x, int y, out int key, out int flag)
        {
            key = -1;
            flag = 0;
            if (y > 580 && x > 0 && x < 110) { key = 2; flag = FlagLeft; return true; }
            if (y > 555 && x > 140 && x < 240) { key = 4; flag = FlagJump; return true; }
            if (y > 580 && x > 220) { key = 3; flag = FlagRight; return true; }
            if (y > 0 && y < 60 && x > 120 && x < 240) { key = 5; flag = FlagPause; return true; }
            if (y > 410 && y < 580 && x > 0 && x < 110) { key = 8; flag = FlagAuxLeft; return true; }
            if (y > 410 && y < 580 && x > 220) { key = 9; flag = FlagAuxRight; return true; }
            return false;
        }

        /// <summary>非关卡界面（菜单/剧情/暂停）的触摸分区：底部两角是左右软键。</summary>
        public static bool MapMenu(int x, int y, out int key, out int flag)
        {
            key = -1;
            flag = 0;
            if (y > 580 && x < 110) key = 6;                       // -6 左软键
            else if (y > 580 && x > 220) key = 5;                  // -7 右软键/返回
            else if (y > 555 && x > 140 && x < 240) key = 4;       // -5 确认
            else if (y < 60 && x > 120 && x < 240) key = 5;
            else if (y > 410 && y < 580 && x < 110) key = 8;
            else if (y > 410 && y < 580 && x > 220) key = 9;
            return key >= 0;
        }

        /// <summary>
        /// 关卡中抬起/切换状态时释放方向/跳跃键（原版 resetInputFlags）。
        /// 刻意不释放 5（暂停键）：它是「按一下就切场景」的边沿键，
        /// 快速点按可能在同一个逻辑帧内按下+抬起，放掉会把这次暂停吞掉。
        /// </summary>
        public static void ReleaseAllLevelKeys()
        {
            int[] keys = { 2, 4, 3, 8, 9 };
            for (int i = 0; i < keys.Length; ++i)
            {
                InputManager.Instance.OnKeyRelease(keys[i]);
            }
        }

        /// <summary>
        /// 画 6 个按钮。J2ME 锚点：
        ///   40 = RIGHT|BOTTOM、36 = LEFT|BOTTOM、33 = HCENTER|BOTTOM、17 = HCENTER|TOP。
        /// </summary>
        public static void Draw(Graphics g)
        {
            if (!Enabled) return;
            EnsureLoaded();

            int cx = GameConfig.ScreenWidth >> 1;
            int h = GameConfig.ScreenHeight;
            int f = HitFlags;
            g.ResetClip();

            Texture2D left = Btn[(f & FlagLeft) != 0 ? 1 : 0];
            Texture2D right = Btn[(f & FlagRight) != 0 ? 1 : 0];
            Texture2D jump = Btn[(f & FlagJump) != 0 ? 3 : 2];
            Texture2D pause = Btn[(f & FlagPause) != 0 ? 5 : 4];
            Texture2D auxL = Btn[(f & FlagAuxLeft) != 0 ? 7 : 6];
            Texture2D auxR = Btn[(f & FlagAuxRight) != 0 ? 7 : 6];

            // 左下：左方向键（右边缘贴 cx-82，底边贴屏幕底）
            g.DrawImage(left, cx - 82, h, Graphics.RIGHT | Graphics.BOTTOM);
            // 右下：同一张图水平镜像当右方向键
            if (right != null)
            {
                g.DrawRegion(right, 0, 0, right.GetWidth(), right.GetHeight(),
                    Graphics.TRANS_MIRROR, cx + 82, h, Graphics.LEFT | Graphics.BOTTOM);
            }

            // 底部正中：跳跃/确认
            g.DrawImage(jump, cx, h, Graphics.HCENTER | Graphics.BOTTOM);
            // 顶部正中：暂停
            g.DrawImage(pause, cx, 0, Graphics.HCENTER | Graphics.TOP);

            // 左右两侧辅助键（底边 y = h-90，正好落在 410..580 的触摸分区里）
            g.DrawImage(auxL, cx - 82, h - 90, Graphics.RIGHT | Graphics.BOTTOM);
            if (auxR != null)
            {
                g.DrawRegion(auxR, 0, 0, auxR.GetWidth(), auxR.GetHeight(),
                    Graphics.TRANS_MIRROR, cx + 82, h - 90, Graphics.LEFT | Graphics.BOTTOM);
            }
        }
    }
}
