using Godot;

namespace Xiyangyang.Core
{
    /// <summary>
    /// 剧情过场：1:1 移植 java_layer 的 GameCanvas state 12（updateGameState case 12 + paint case 12）。
    ///
    /// 画面层次（顺序不能变）：
    ///   fillScreen(15058605) → p13 全屏底图 → p11 四组横向滚动装饰
    ///   → story.dat 动画 → 打字机逐字文本 → p12 覆盖层 → 软键提示
    ///
    /// Java 版 paint case 12 用的是 animator5（从未赋值，且没有 Tick），动画其实不动；
    /// 这里统一用 _anim 并在逻辑帧 Tick()，属于修掉反编译残留 bug。
    /// 按键：4/6 确认 = 补完本页/翻页，5(Esc) = 直接跳过，最后一页翻完结束。
    /// </summary>
    public static class StoryCutscene
    {
        /// <summary>
        /// 总开关：置 false 则所有关卡都从菜单直接进关。
        /// 为 true 时也只在偶数小关（各大关上篇）播放，奇数小关（1-2 等）由
        /// Game.cs 按 Java GameCanvas.java:3707 的 currentStage % 2 == 0 判断后跳过。
        /// </summary>
        public static bool Enabled = true;

        public static bool IsDone { get; private set; } = true;

        /// <summary>true = 正在播放 8-2 通关后的结局剧情（Java state 37 endstory）。</summary>
        public static bool IsEnding { get; private set; }

        /// <summary>无人按键时的自动结束兜底，避免卡住（60ms/帧，1800 帧 ≈ 108 秒）。</summary>
        private const int MaxFrames = 1800;

        /// <summary>
        /// 剧情文字的位置。p12 覆盖层中间是镂空的羊皮纸区（y=216 附近约 x=42..304），
        /// 文字画在 p12 之前，超出镂空区就会被左右两侧的绿色树丛盖住。
        /// Godot 的字体比 J2ME 大不少，原版 (66, 218) 会让右端被挡，
        /// 所以整体左移到 50，行宽按可用宽度收到 240（右端 ≈ 290，两侧都留余量）。
        /// 想再微调只改这两个常量即可。
        /// </summary>
        public const int TextLeft = 50;
        public const int TextWidth = 240;
        private const int TextTop = 216;
        private const int TextLineHeight = 22;

        private static TextTyper _typer;
        private static SpriteAnimator _anim;
        private static Texture2D _p11;
        private static Texture2D _p12;
        private static Texture2D _p13;

        private static int _scrollY;
        private static int _frame;
        private static bool _animSwitched;
        private static int _stage;

        // paint case 12 里 360 宽度分支的四组 p11 横向偏移
        private static readonly int[][] DecorationOffsets =
        {
            new[] { 94, 255 }, new[] { 333, 180 }, new[] { 460, 232 }, new[] { 630, 210 },
        };

        public static void Start(int stage)
        {
            IsEnding = false;
            _stage = stage;
            int idx = Mathf.Clamp(stage / 2, 0, GameStrings.StoryTexts.Length - 1);
            string[] pages = GameStrings.StoryTexts[idx];

            // 原版 360 分支是 new TextTyper(pages, 66, 216, 218)；这里按 p12 镂空区左移并收窄行宽。
            _typer = new TextTyper(pages, TextLeft, TextTop, TextWidth);
            _typer.SetLineHeight(TextLineHeight);
            _typer.SetTypeSpeed(2);

            LoadStoryAnim();
            _p11 = GameRenderer.LoadPng("p11");
            _p12 = GameRenderer.LoadPng("p12");
            _p13 = GameRenderer.LoadPng("p13");

            _scrollY = -360;
            _frame = 0;
            _animSwitched = false;
            IsDone = false;
            GameRenderer.ResetScroll();
            GameRenderer.SetControlIndices(0, 2);
        }

        /// <summary>
        /// 8-2(stage 15) 通关后的结局剧情：对应 Java updateGameState case 37 / updateEndingStory。
        /// 与关卡剧情的区别只有两处：动画换成 endstory.dat，文字换成最后一段（index 8，
        /// 关卡剧情用 stage/2 最大只到 7，永远取不到这一段）。画面层次/按键推进/绘制全部复用。
        /// </summary>
        public static void StartEnding()
        {
            IsEnding = true;
            _stage = 15;
            string[] pages = GameStrings.StoryTexts[GameStrings.StoryTexts.Length - 1];

            _typer = new TextTyper(pages, TextLeft, TextTop, TextWidth);
            _typer.SetLineHeight(TextLineHeight);
            _typer.SetTypeSpeed(2);

            LoadEndingAnim();
            _p11 = GameRenderer.LoadPng("p11");
            _p12 = GameRenderer.LoadPng("p12");
            _p13 = GameRenderer.LoadPng("p13");

            _scrollY = -360;
            _frame = 0;
            _animSwitched = false;
            IsDone = false;
            GameRenderer.ResetScroll();
            GameRenderer.SetControlIndices(0, 2);
        }

        /// <summary>结局动画 endstory.dat：10 张图按 Java updateEndingStory 的顺序逐张覆盖。</summary>
        private static void LoadEndingAnim()
        {
            var data = new SpriteData();
            if (!data.Load("endstory.dat", null, new int[0]))
            {
                GD.PrintErr("[StoryCutscene] endstory.dat 加载失败");
                _anim = null;
                return;
            }
            // Java 里 imageArray 只有 10 项（open8,e0..e6,open9,story_1），
            // dat 声明的第 11 项没有对应图，留空即可（SpriteAnimator 不会画到它）。
            string[] names =
            {
                "open8", "e0", "e1", "e2", "e3_1", "e4", "e5", "e6", "open9", "story_1",
            };
            var images = new Texture2D[data.ImageCount];
            for (int i = 0; i < names.Length && i < images.Length; ++i)
            {
                images[i] = GameRenderer.LoadPng(names[i]);
                data.SetImage(i, images[i]);
            }
            _anim = new SpriteAnimator(data);
            _anim.SetImages(images);
            _anim.SetAction(0);
            _anim.SetDirection(0);
            _anim.SetNoLoop(false);
        }

        private static void LoadStoryAnim()
        {
            var data = new SpriteData();
            if (!data.Load("story.dat", null, new int[0]))
            {
                GD.PrintErr("[StoryCutscene] story.dat 加载失败");
                _anim = null;
                return;
            }
            // story.dat 里写的是 /story_0.png，磁盘上就是 story_0.png；仍然逐张覆盖保险。
            var images = new Texture2D[data.ImageCount];
            for (int i = 0; i < images.Length; ++i)
            {
                images[i] = GameRenderer.LoadPng("story_" + i);
                data.SetImage(i, images[i]);
            }
            _anim = new SpriteAnimator(data);
            _anim.SetImages(images);
            _anim.SetAction(0);
            _anim.SetDirection(0);
            _anim.SetNoLoop(false);
        }

        public static void Update()
        {
            if (IsDone) return;

            ++_frame;
            GameRenderer.SetControlIndices(0, 2);
            ++_scrollY;
            if (_scrollY > 170) _scrollY = -550;

            var keys = InputManager.Instance.keyStates;
            if (keys[5] == 1)
            {
                Finish();
                return;
            }

            if (keys[4] == 1 || keys[6] == 1)
            {
                if (_typer.AdvancePage())
                {
                    Finish();
                    return;
                }
                // 关卡剧情：Java isStorySkippable && pageIndex == 2 → 动画切到 action 1
                // 结局剧情：Java updateEndingStory 里 pageIndex == 3 才切 action 1
                int switchPage = IsEnding ? 3 : 2;
                if (!_animSwitched && _typer.PageIndex == switchPage)
                {
                    _animSwitched = true;
                    if (_anim != null)
                    {
                        _anim.SetAction(1);   // 内部 SetDirection(0)→ResetFrame→SetNoLoop(false)，两模式都循环
                        _anim.SetDirection(0);
                    }
                }
            }

            _typer.Tick();
            if (_anim != null) _anim.Tick();

            if (_frame > MaxFrames) Finish();
            SoundManager.PlaySound(IsEnding ? 10 : 14, -1);   // 结局 end.mid(10) / 剧情 story.mid(14)
        }

        private static void Finish()
        {
            IsDone = true;
            GameRenderer.SetControlIndices(0, -1);
        }

        public static void Draw(Graphics g)
        {
            int w = GameConfig.ScreenWidth;
            int h = GameConfig.ScreenHeight;

            GameRenderer.FillScreen(g, 15058605);
            GameRenderer.DrawImageTopLeft(g, _p13, 0, 0);
            for (int i = 0; i < DecorationOffsets.Length; ++i)
            {
                GameRenderer.DrawImageTopLeft(g, _p11,
                    _scrollY + DecorationOffsets[i][0], DecorationOffsets[i][1]);
            }

            g.SetClip(0, 0, w, h);
            if (_anim != null) _anim.Draw(g, 0, 0);
            if (_typer != null) _typer.Draw(g);

            GameRenderer.DrawImageTopLeft(g, _p12, 0, 0);
            GameRenderer.SetControlIndices(0, 2);
            GameRenderer.DrawControls(g, 0);
        }

        public static int Stage => _stage;
    }
}
