using Godot;

namespace Xiyangyang.Core
{
    /// <summary>
    /// 开场过场动画：1:1 移植 java_layer 的 TitleScreen.java + GameCanvas 的 state 0 / 6 / 8 / 9。
    ///
    /// 流程（与 Java 版完全一致）：
    ///   Title : g/gj.dat 厂商 logo。phase 10 循环 2 帧并等 35 tick → phase 11「开启声音？」/按确认键
    ///           → phase 12 播 direction 1 的 25 帧版权动画，播完进下一段。
    ///   Open  : open.dat 29 帧「灰太狼飞向天空」，播一次（state 6）。
    ///   Wait  : 标题画面定格 + 闪烁「按确定键继续」（state 8）。
    ///   Done  : 进主菜单；同一个 animator 切成 action0/direction1 的 8 帧循环背景（state 9）。
    ///
    /// java_layer 里这几个移植坑，这里全部按修好后的语义写：
    ///   - 每帧必须 Tick()，否则动画永远停在第 0 帧（TitleScreen.update 曾漏掉这一句）；
    ///   - gj.dat 只有 1 个 action，phase 10→11 是 ResetFrame(1)，写成 SetAction(1) 会越界；
    ///   - ResetFrame/SetDirection 内部会重新打开循环，所以「只播一次」必须最后再 SetNoLoop(true)；
    ///   - 画的是 animator.Draw()，不是 drawParticles()（后者会把 logo 图片当落叶从右上往左下撒）。
    ///   - open.dat 第 8 帧起全是 type 6 引用帧，依赖 SpriteData.DrawFrame 的递归绘制（Godot 版已修）。
    /// </summary>
    public static class Intro
    {
        public enum Phase { Title, Open, Wait, Done }

        public static Phase Current { get; private set; } = Phase.Done;

        /// <summary>置 false 可跳过整段开场，直接进主菜单（对应 Java 的 SKIP_TITLE_SCREEN）。</summary>
        public static bool Enabled = true;

        /// <summary>Wait 阶段无人按键时自动进主菜单的帧数兜底（0 = 一直等）。</summary>
        public static int WaitTimeoutFrames = 240;

        public static bool IsDone => Current == Phase.Done;

        private static SpriteAnimator _logoAnim;   // g/gj.dat
        private static SpriteAnimator _openAnim;   // open.dat（开场 + 主菜单循环背景共用）
        private static Texture2D _p8;             // 「按确定键继续」图
        private static Texture2D _bgSettings;     // p9
        private static Texture2D _bgHelp;         // p10（横向滚动装饰）

        private const int TitlePhaseDuration = 35;
        private static int _titlePhase = 10;
        private static int _titleTick;
        private static int _stateFrame;
        private static int _waitFrame;

        /// <summary>
        /// 开场询问前从存档恢复出来的音量。进游戏先强制静音，点「是」时恢复这个值，
        /// 点「否」则保持 0 —— 对应原版「每次启动问一次是否开启音效」。
        /// </summary>
        private static int _savedVolume = 2;

        public static void Init()
        {
            _p8 = GameRenderer.LoadPng("p8");
            _bgSettings = GameRenderer.LoadPng("p9");
            _bgHelp = GameRenderer.LoadPng("p10");
            if (GameRenderer.SoftKeyImage == null)
                GameRenderer.SoftKeyImage = GameRenderer.LoadPng("softkey");

            LoadLogoAnim();
            LoadOpenAnim();

            _titlePhase = 10;
            _titleTick = 0;
            _stateFrame = 0;
            _waitFrame = 0;

            if (!Enabled)
            {
                Current = Phase.Done;
                PrepareMenuLoop();
                GameRenderer.SetControlIndices(0, -1);
                return;
            }

            // 进游戏先静音：存档里保存的音量也要先压住，等用户点「是」才恢复。
            // 否则 SaveData.Load() 恢复出非零音量，开场 BGM 会在询问之前就响起来。
            _savedVolume = SoundManager.VolumeLevel;
            SoundManager.VolumeLevel = 0;
            SoundManager.StopCurrentSound();
            Current = Phase.Title;
        }

        // ---------------------------------------------------------------- 资源

        private static void LoadLogoAnim()
        {
            var data = new SpriteData();
            if (!data.Load("g/gj.dat", null, new int[0]))
            {
                GD.PrintErr("[Intro] g/gj.dat 加载失败，跳过厂商 logo");
                _logoAnim = null;
                return;
            }

            // gj.dat 里 imageInfo 写的是 /gj_0.png，磁盘上是 g/0.png，
            // 所以和 java 的 loadResources() 一样用 SetImage 逐张覆盖。
            var images = new Texture2D[data.ImageCount];
            for (int i = 0; i < images.Length; ++i)
            {
                images[i] = GameRenderer.LoadPng("g/" + i);
                data.SetImage(i, images[i]);
            }
            _logoAnim = new SpriteAnimator(data);
            _logoAnim.SetImages(images);
            _logoAnim.SetAction(0);
            _logoAnim.SetDirection(0);
            _logoAnim.SetNoLoop(false);   // direction 0 的 2 帧循环
        }

        private static void LoadOpenAnim()
        {
            var data = new SpriteData();
            if (!data.Load("open.dat", null, new int[0]))
            {
                GD.PrintErr("[Intro] open.dat 加载失败");
                _openAnim = null;
                return;
            }
            var images = new Texture2D[data.ImageCount];
            for (int i = 0; i < images.Length; ++i)
            {
                images[i] = GameRenderer.LoadPng("open" + i);
                data.SetImage(i, images[i]);
            }
            _openAnim = new SpriteAnimator(data);
            _openAnim.SetImages(images);
            _openAnim.SetAction(0);
            _openAnim.SetDirection(0);
            _openAnim.SetNoLoop(false);
        }

        /// <summary>state 9 第一帧做的事：把开场动画切成主菜单 8 帧循环背景。</summary>
        private static void PrepareMenuLoop()
        {
            if (_openAnim == null) return;
            _openAnim.SetAction(0);
            _openAnim.SetDirection(1);
            _openAnim.SetPaused(false);
            _openAnim.SetNoLoop(false);
        }

        // ---------------------------------------------------------------- 逻辑

        public static void Update()
        {
            switch (Current)
            {
                case Phase.Title: UpdateTitle(); break;
                case Phase.Open: UpdateOpen(); break;
                case Phase.Wait: UpdateWait(); break;
            }
        }

        private static void UpdateTitle()
        {
            if (_logoAnim == null)
            {
                Current = Phase.Open;
                _stateFrame = 0;
                return;
            }

            _logoAnim.Tick();
            var keys = InputManager.Instance.keyStates;

            switch (_titlePhase)
            {
                case 10:
                    // 对应 TitleScreen.update() 的 case 10：35 tick 的循环背景
                    if (++_titleTick >= TitlePhaseDuration)
                    {
                        _titleTick = 0;
                        _logoAnim.ResetFrame(1);   // 原版 a.c(1)，不是 setAction(1)
                        _titlePhase = 11;
                    }
                    break;

                case 11:
                    // 「是」= 确认键(4) / 左软键(6)；「否」= 右软键(5)。
                    // 8/9 是稍靠上的左右触摸区，一并兼容，避免按钮位置略偏就点不中。
                    bool wantSound = keys[4] == 1 || keys[6] == 1 || keys[8] == 1;
                    bool mute = keys[5] == 1 || keys[9] == 1;
                    if (wantSound)
                    {
                        SoundManager.VolumeLevel = _savedVolume > 0 ? _savedVolume : 2;
                        GoTitleEnding();
                        SoundManager.PlaySound(15, 1);   // g/sound.ogg：给一声「已开启」反馈
                    }
                    else if (mute)
                    {
                        SoundManager.VolumeLevel = 0;
                        SoundManager.StopCurrentSound();
                        GoTitleEnding();
                    }
                    else if (++_titleTick >= 150)
                    {
                        _titleTick = 0;
                        GoTitleEnding();   // 超时自动继续，但不开启音效（保持静音）
                    }
                    break;

                case 12:
                    // 等 direction 1 的 25 帧版权动画播完（原版 isFinished），240 帧兜底
                    if (!_logoAnim.IsFinished() && _titleTick < 240)
                    {
                        ++_titleTick;
                        break;
                    }
                    _titleTick = 0;
                    Current = Phase.Open;
                    _stateFrame = 0;
                    break;
            }
        }

        private static void GoTitleEnding()
        {
            _logoAnim.SetDirection(1);
            _logoAnim.SetNoLoop(true);   // 顺序不能反：SetDirection 内部会重开循环
            _titlePhase = 12;
            _titleTick = 0;
        }

        private static void UpdateOpen()
        {
            ++_stateFrame;
            if (_stateFrame == 1 && _openAnim != null)
            {
                _openAnim.SetPaused(false);
                _openAnim.ResetFrame(0);
                _openAnim.SetNoLoop(true);   // 最后再设为只播一次
            }
            GameRenderer.SetControlIndices(-1, 2);

            var keys = InputManager.Instance.keyStates;
            // 右下软键显示的是「跳过」，但触摸映射可能因设备/仿真差异落到 4/6/8/9，
            // 不再只认 keys[5]——开场动画本来也没有别的分支会被这些键误触发。
            bool skip = keys[4] == 1 || keys[5] == 1 || keys[6] == 1 ||
                        keys[8] == 1 || keys[9] == 1;
            if (skip) { EnterWait(); return; }   // 跳过开场

            if (_openAnim != null)
            {
                _openAnim.Tick();
                if (_openAnim.IsFinished() || _stateFrame > 600)
                {
                    EnterWait();
                    return;
                }
            }
            else if (_stateFrame > 600)
            {
                EnterWait();
                return;
            }
            SoundManager.PlaySound(13, -1);   // op.mid
        }

        private static void EnterWait()
        {
            if (_openAnim != null) _openAnim.SetPaused(true);   // 标题画面定格
            _stateFrame = 0;
            _waitFrame = 0;
            Current = Phase.Wait;
            GameRenderer.SetControlIndices(-1, 2);
        }

        private static void UpdateWait()
        {
            ++_waitFrame;
            GameRenderer.SetControlIndices(-1, 2);
            var keys = InputManager.Instance.keyStates;

            bool confirm = keys[4] == 1 || keys[5] == 1 || keys[6] == 1 ||
                           keys[8] == 1 || keys[9] == 1;
            bool timeout = WaitTimeoutFrames > 0 && _waitFrame > WaitTimeoutFrames;
            if (confirm || timeout)
            {
                Current = Phase.Done;
                PrepareMenuLoop();
                GameRenderer.SetControlIndices(0, -1);
            }
            SoundManager.PlaySound(13, -1);
        }

        // ---------------------------------------------------------------- 绘制

        public static void Draw(Graphics g)
        {
            int w = GameConfig.ScreenWidth;
            int h = GameConfig.ScreenHeight;

            switch (Current)
            {
                case Phase.Title:
                    GameRenderer.FillScreen(g, 0);
                    if (_logoAnim != null) _logoAnim.Draw(g, 0, 0);
                    if (_titlePhase == 11 && GameRenderer.FrameCounter % 20 <= 10)
                    {
                        GameRenderer.DrawTextWithShadow(g, "按确认键继续", w / 2, h - 40,
                            0xFFFFFF, 0, Graphics.TOP | Graphics.HCENTER);
                    }
                    break;

                case Phase.Open:
                    GameRenderer.FillScreen(g, 6149375);
                    if (_openAnim != null) _openAnim.Draw(g, 0, 0);
                    GameRenderer.SetControlIndices(-1, 2);
                    GameRenderer.DrawControls(g, 0);
                    break;

                case Phase.Wait:
                    DrawMenuBackground(g, false);
                    if (GameRenderer.FrameCounter % 15 <= 7)
                    {
                        if (_p8 != null)
                            GameRenderer.DrawImageCenterX(g, _p8, w / 2, h - 90);
                        else
                            GameRenderer.DrawTextWithShadow(g, "按确认键继续", w / 2, h - 60,
                                0xFFFFFF, 0, Graphics.TOP | Graphics.HCENTER);
                    }
                    GameRenderer.SetControlIndices(-1, 2);
                    GameRenderer.DrawControls(g, 0);
                    break;
            }
        }

        /// <summary>
        /// Java GameCanvas.drawMenuBackground()：铺底 + p9 固定装饰 + p10 横向滚动 + open 动画。
        /// 主菜单和 state 8 的定格画面共用；tick=false 用于暂停定格时不再推进帧。
        /// </summary>
        public static void DrawMenuBackground(Graphics g, bool tick = true)
        {
            int w = GameConfig.ScreenWidth;
            int h = GameConfig.ScreenHeight;

            GameRenderer.FillScreen(g, 6149375);
            GameRenderer.DrawImageTopLeft(g, _bgSettings, -14, 14);
            if (_bgHelp != null)
            {
                int scrollWidth = w + _bgHelp.GetWidth();
                int x = -_bgHelp.GetWidth()
                        + (int)((uint)(int.MaxValue - GameRenderer.FrameCounter) % scrollWidth);
                GameRenderer.DrawImageTopLeft(g, _bgHelp, x, 191);
            }

            g.SetClip(0, 0, w, h);
            DrawOpenAnim(g, tick);
        }

        /// <summary>
        /// 只画 open 动画（不铺背景装饰），供 Menu.DrawMenuBackground 复用，
        /// 这样主菜单的 p9/p10 装饰由 Menu 自己画，不会和这里重复。
        /// </summary>
        public static void DrawOpenAnim(Graphics g, bool tick = true)
        {
            if (_openAnim == null) return;
            _openAnim.Draw(g, 0, 0);
            if (tick) _openAnim.Tick();
        }

        /// <summary>
        /// 主菜单循环背景的帧推进。Godot 的 _Draw() 比 60ms 逻辑帧快得多，
        /// 所以由 Menu.Update()（每个逻辑帧一次）调用，而不是放在 Draw 里。
        /// </summary>
        public static void TickMenuBackground()
        {
            if (_openAnim != null) _openAnim.Tick();
        }
    }
}
