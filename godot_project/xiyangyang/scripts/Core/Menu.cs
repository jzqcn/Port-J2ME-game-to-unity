using Godot;

namespace Xiyangyang.Core
{
    /// <summary>
    /// 菜单窗口：主菜单 + 大关选择（对应 Java GameCanvas 的 state 9 / state 11）。
    /// 已按 Java 版补齐：drawDialogFrame 九宫格、animateSlideIn 整窗滑入、位图字菜单项、
    /// p15 四帧光标、softkey 软键提示、open.dat 循环背景动画。
    /// </summary>
    public static class Menu
    {
        public enum Scene
        {
            Main = 0,
            CharSelect = 1,
            ZoneSelect = 2,
            SubLevel = 3,
            Rank = 4,          // 排行榜入口（Java state 22）
            RankView = 5,      // 排行榜内容（Java state 24）
            Settings = 6,      // 设置（Java state 25）
            ResetConfirm = 7,  // 重置游戏确认（Java state 26）
            Help = 8,          // 帮助入口（Java state 27）
            HelpControl = 9,   // 操作说明（Java state 28）
            HelpSkill = 10,    // 角色特技（Java state 29）
            About = 11,        // 关于（Java state 30）
        }

        public static Scene Current = Scene.Main;
        public static int Selected;          // 主菜单选项下标
        public static int HoveredZone;       // 大关下标(0..7) = 选关界面的「行」
        public static int HoveredChar;       // 角色下标(0..3)
        public static int HoveredSub;        // 小关下标(0=第一小关,1=第二小关BOSS) = 「列」
        public static int FrameCounter;

        /// <summary>
        /// 测试开关：true = 16 关都能选/进（不改写存档的解锁标志）。
        /// 正式还原原版解锁流程时改成 false —— 原版只在 levelUnlockFlags[stage] &gt; 0 时允许进入。
        /// </summary>
        public static bool AllowLockedStages = true;

        /// <summary>
        /// 当前选中的全局小关索引 0..15，等价 Java GameCanvas.hoveredMenuIdx
        /// （原版确认时就是 currentStage = hoveredMenuIdx，选中哪个进哪个）。
        /// </summary>
        public static int HoveredStage => HoveredZone * 2 + HoveredSub;

        // ---- 菜单窗口滑入（Java GameCanvas.animateSlideIn / slideOffset / isTransitioning） ----
        public static int SlideOffset;
        public static bool IsTransitioning;
        private static int _stateFrame;
        private static Scene _lastScene = Scene.Main;

        private static readonly string[] MainItems = { "进入游戏", "更多游戏", "排行榜", "设置", "帮助", "关于", "退出" };

        /// <summary>子窗口（排行榜/设置/帮助）的菜单选中项；各窗口进入时归零。</summary>
        public static int SubSelected;
        /// <summary>排行榜入口选的是「QQ排行榜」还是「本地排行榜」，决定 RankView 的标题。</summary>
        private static bool _rankIsQQ;

        private static Texture2D _bmfMain;
        private static Texture2D _bmfDigits;
        private static Texture2D _bgSettings;
        private static Texture2D _bgHelp;
        private static Texture2D _p8;
        private static Texture2D _zone0;
        private static Texture2D _zone1;
        private static Texture2D _zone2;
        private static Texture2D _zone3;
        private static Texture2D _zone4;
        private static Texture2D _cursor;    // p15 光标动画
        private static Texture2D _chars;     // p3 角色卡片(221x616 = 8 帧 221x77)
        private static SpriteAnimator _zoneAnim;
        private static int _scrollX;
        private static int _touchZoneCount;

        // 暂停菜单（原版 pauseMenuItems: 回到游戏/重新挑战/音乐/振动/帮助/主菜单）
        private static readonly string[] PauseItems = { "回到游戏", "重新挑战", "音乐", "振动", "帮助", "主菜单" };
        // 原版 drawPauseMenu 按 volumeLevel 0..3 显示「关/小/中/大」，不是阿拉伯数字
        private static readonly string[] VolumeLabels = { "关", "小", "中", "大" };
        public static int PauseSelected;

        public static bool RequestStartLevel;   // Game 每帧检查，为 true 时开始关卡
        public static int RequestedStage;
        public static bool RequestResume;
        public static bool RequestRestart;
        public static bool RequestExitToMainMenu;
        public static bool RequestQuit;

        public static void Init()
        {
            _bmfMain = GameRenderer.LoadPng("bmf1");
            // 软键提示图（Java GameCanvas.imgSoftKey，4 帧竖切），GameRenderer.DrawControls 用
            GameRenderer.SoftKeyImage = GameRenderer.LoadPng("softkey");
            _bmfDigits = GameRenderer.LoadPng("bmf3");
            _bgSettings = GameRenderer.LoadPng("p9");
            _bgHelp = GameRenderer.LoadPng("p10");
            _p8 = GameRenderer.LoadPng("p8");
            _zone0 = GameRenderer.LoadPng("zone0");
            _zone1 = GameRenderer.LoadPng("zone1");
            _zone2 = GameRenderer.LoadPng("zone2");
            _zone3 = GameRenderer.LoadPng("zone3");
            _zone4 = GameRenderer.LoadPng("zone4");

            // 对话框九宫格与角标装饰
            GameRenderer.VictoryBg = GameRenderer.LoadPng("p14");
            GameRenderer.StoryBg = GameRenderer.LoadPng("p16");
            GameRenderer.RankBg = GameRenderer.LoadPng("p17");
            GameRenderer.PlayerImg = GameRenderer.LoadPng("p18");
            GameRenderer.Cloud = GameRenderer.LoadPng("p22");
            GameRenderer.Ground = GameRenderer.LoadPng("p23");
            _cursor = GameRenderer.LoadPng("p15");   // 选中光标(24x100 = 4 帧动画)
            _chars = GameRenderer.LoadPng("p3");     // 角色卡片(221x616 = 8 帧)

            // 选关界面的动态背景：zone.dat + zone.png（原版 loadZoneAnim → renderer8）
            var data = new SpriteData();
            if (data.Load("zone.dat", null, new int[0]))
            {
                data.SetImage(0, GameRenderer.LoadPng("zone"));
                _zoneAnim = new SpriteAnimator(data);
                _zoneAnim.SetImages(new[] { GameRenderer.LoadPng("zone") });
                _zoneAnim.SetAction(0);
                _zoneAnim.SetNoLoop(false);
            }
        }

        // ---------------------------------------------------------------- 窗口滑入

        /// <summary>
        /// 场景切换 / 打开暂停窗口时重置滑入。
        ///
        /// Java 里 changeState(..., true) 把 stateFrame 归零后，同一逻辑帧的 update 会先跑
        /// animateSlideIn() 把窗口摆到屏幕右侧，之后才 paint，所以第一眼看到的窗口在屏幕外。
        /// Godot 的 _Draw() 比逻辑帧(60ms)频繁得多，而且「打开暂停」和 Menu.UpdatePause()、
        /// 「开场结束」和 Menu.Update() 都在同一个 Step() 的互斥分支里 —— 若重置时把
        /// SlideOffset 留在 0，会先画好几帧居中的窗口，下一逻辑帧才跳到右侧再滑入，
        /// 就是看到的「先居中 → 突然跑到右边 → 再滑入中间」。
        /// 因此重置时直接把窗口摆到屏幕右侧外，并把状态机推进到「第 1 帧已完成」。
        /// </summary>
        public static void ResetSlideIn()
        {
            _lastScene = Current;
            _stateFrame = 1;                        // 第 1 帧（摆位）已消耗
            IsTransitioning = false;
            SlideOffset = GameConfig.ScreenWidth;  // 窗口初始在屏幕右侧外
        }

        /// <summary>
        /// 移植 Java GameCanvas.animateSlideIn() 的缓入部分：slideOffset -= slideOffset/3，
        /// 归零后 isTransitioning=true 才画高亮光标、才允许菜单响应输入。
        /// 窗口、标题、菜单项的 X 都加 SlideOffset，是整窗同步位移，不能只移边框。
        /// </summary>
        private static void AnimateSlideIn()
        {
            if (_lastScene != Current)
            {
                _lastScene = Current;
                ResetSlideIn();
                return;                             // 本帧只摆位，下一帧开始缓入
            }
            ++_stateFrame;
            SlideOffset -= SlideOffset / 3;
            if (SlideOffset <= 5) SlideOffset -= 3;
            if (SlideOffset <= 0)
            {
                IsTransitioning = true;
                SlideOffset = 0;
            }
        }

        // ---------------------------------------------------------------- 输入

        public static void Update()
        {
            ++FrameCounter;
            AnimateSlideIn();
            Intro.TickMenuBackground();   // open.dat 循环背景按逻辑帧推进
            var keys = InputManager.Instance.keyStates;

            switch (Current)
            {
                case Scene.Main:
                    if (keys[0] == 1) Selected = (Selected + MainItems.Length - 1) % MainItems.Length;
                    if (keys[1] == 1) Selected = (Selected + 1) % MainItems.Length;
                    if (keys[4] == 1 || keys[6] == 1)
                    {
                        switch (Selected)
                        {
                            case 0:   // 进入游戏 → 选角色
                                Current = Scene.CharSelect;
                                HoveredChar = Player.characterIndex;
                                break;
                            case 1:   // 更多游戏：Java 是 WAP 联网页，离线版没有对应界面，保持原地
                                break;
                            case 2:   // 排行榜 → QQ排行榜 / 排行榜（Java state 22）
                                Current = Scene.Rank;
                                SubSelected = 0;
                                break;
                            case 3:   // 设置 → 音乐/振动/重置游戏（Java state 25）
                                Current = Scene.Settings;
                                SubSelected = 0;
                                break;
                            case 4:   // 帮助 → 操作说明/角色特技（Java state 27）
                                Current = Scene.Help;
                                SubSelected = 0;
                                break;
                            case 5:   // 关于（Java state 30）
                                Current = Scene.About;
                                GameRenderer.ResetScroll();
                                break;
                            case 6:   // 退出
                                RequestQuit = true;
                                break;
                        }
                    }
                    break;

                case Scene.CharSelect:
                    if (keys[0] == 1) HoveredChar = (HoveredChar + 3) % 4;
                    if (keys[1] == 1) HoveredChar = (HoveredChar + 1) % 4;
                    if (keys[4] == 1 || keys[6] == 1)
                    {
                        Player.characterIndex = HoveredChar;
                        Player.spriteImage = GameRenderer.LoadPng("c" + HoveredChar);
                        Current = Scene.ZoneSelect;
                        SetSelection(FirstPlayableStage());
                    }
                    if (keys[5] == 1) Current = Scene.Main;
                    break;

                case Scene.ZoneSelect:
                    // 原版 hoveredMenuIdx 是「全局小关索引 0..15」，8 行 × 2 列：
                    //   上/下 = ±2（换大关、保持小关列），左/右 = ±1（换小关、到头自动换行）。
                    // Java GameCanvas.java:3667-3702 就是这四个步长，之前移植成
                    //   「上下改大关、左右只改一个不参与绘制的 HoveredSub」，所以光标不动。
                    if (keys[0] == 1) MoveSelection(-2);
                    if (keys[1] == 1) MoveSelection(2);
                    if (keys[2] == 1) MoveSelection(-1);
                    if (keys[3] == 1) MoveSelection(1);
                    if (keys[4] == 1 || keys[6] == 1)
                    {
                        // Java GameCanvas.java:3704：currentStage = hoveredMenuIdx，选中即进入，
                        // 没有「自动推断已通关就跳下一小关」这回事（那会让选 1-1 进 1-2）。
                        int stage = ChosenStage();
                        if (stage >= 0)
                        {
                            RequestedStage = stage;
                            RequestStartLevel = true;
                        }
                    }
                    if (keys[5] == 1) Current = Scene.CharSelect;
                    break;

                // ------------------------------------------------ 排行榜入口（Java state 22）
                case Scene.Rank:
                    if (keys[0] == 1) SubSelected = (SubSelected + 1) % 2;
                    if (keys[1] == 1) SubSelected = (SubSelected + 1) % 2;
                    if (keys[5] == 1) Current = Scene.Main;
                    if (keys[4] == 1 || keys[6] == 1)
                    {
                        _rankIsQQ = SubSelected == 0;
                        Current = Scene.RankView;
                    }
                    break;

                case Scene.RankView:
                    // Java state 24 只 ++stateFrame，无输入；返回键沿用 Java 软键 3 回到入口
                    if (keys[5] == 1) Current = Scene.Rank;
                    break;

                // ------------------------------------------------ 设置（Java state 25）
                case Scene.Settings:
                    if (IsTransitioning && keys[0] == 1) SubSelected = (SubSelected + GameStrings.SettingsItems.Length - 1) % GameStrings.SettingsItems.Length;
                    if (IsTransitioning && keys[1] == 1) SubSelected = (SubSelected + 1) % GameStrings.SettingsItems.Length;
                    if (keys[5] == 1) { Current = Scene.Main; break; }
                    if (IsTransitioning && (keys[4] == 1 || keys[6] == 1))
                    {
                        switch (SubSelected)
                        {
                            case 0:   // 音乐：0..3 循环
                                SoundManager.VolumeLevel = (SoundManager.VolumeLevel + 1) % 4;
                                SaveData.Save();
                                break;
                            case 1:   // 振动（Java 用 bossDefeatFlags[0] 复用存档位）
                                SoundManager.VibrateEnabled = !SoundManager.VibrateEnabled;
                                SaveData.Save();
                                break;
                            case 2:   // 重置游戏 → 二次确认（Java state 26）
                                Current = Scene.ResetConfirm;
                                SubSelected = 1;   // 原版默认光标在「否」
                                break;
                        }
                    }
                    break;

                case Scene.ResetConfirm:
                    if (IsTransitioning && (keys[0] == 1 || keys[1] == 1)) SubSelected = 1 - SubSelected;
                    if (keys[5] == 1) { Current = Scene.Settings; SubSelected = 2; break; }
                    if (IsTransitioning && (keys[4] == 1 || keys[6] == 1))
                    {
                        if (SubSelected == 0) ResetAllProgress();   // 是：清档
                        Current = Scene.Settings;
                        SubSelected = 2;
                    }
                    break;

                // ------------------------------------------------ 帮助（Java state 27/28/29）
                case Scene.Help:
                    if (IsTransitioning && (keys[0] == 1 || keys[1] == 1)) SubSelected = 1 - SubSelected;
                    if (keys[5] == 1) Current = Scene.Main;
                    if (IsTransitioning && (keys[4] == 1 || keys[6] == 1))
                    {
                        Current = SubSelected == 0 ? Scene.HelpControl : Scene.HelpSkill;
                        GameRenderer.ResetScroll();
                    }
                    break;

                case Scene.HelpControl:
                case Scene.HelpSkill:
                case Scene.About:
                    // 上下滚动正文，返回键回上一级
                    if (keys[0] == 1) GameRenderer.ScrollUp();
                    if (keys[1] == 1) GameRenderer.ScrollDown();
                    if (keys[5] == 1)
                    {
                        if (Current == Scene.HelpControl) SubSelected = 0;
                        else if (Current == Scene.HelpSkill) SubSelected = 1;
                        Current = Current == Scene.About ? Scene.Main : Scene.Help;
                        GameRenderer.ResetScroll();
                    }
                    break;
            }
        }

        /// <summary>子窗口菜单项触摸命中：返回下标，没点到返回 -1。
        /// 与暂停菜单一致：第一次点=选中，再点一次=确认（由 Game.cs 处理）。</summary>
        public static int SubMenuItemAt(int y)
        {
            int startY, count;
            switch (Current)
            {
                case Scene.Rank:         startY = 265; count = 2; break;
                case Scene.Settings:     startY = SubItemStartY; count = GameStrings.SettingsItems.Length; break;
                case Scene.ResetConfirm: startY = 338; count = 2; break;
                case Scene.Help:         startY = 290; count = 2; break;
                default: return -1;      // 排行榜内容/滚动正文页没有菜单项
            }
            int idx = (y - startY) / SubItemHeight;
            return idx >= 0 && idx < count ? idx : -1;
        }

        /// <summary>当前场景是否是有菜单项的子窗口（Game.cs 触摸分发用）。</summary>
        public static bool HasSubMenuItems =>
            Current == Scene.Rank || Current == Scene.Settings ||
            Current == Scene.ResetConfirm || Current == Scene.Help;

        /// <summary>
        /// 主流程界面的直接点选项（对应 Java pointerPressed case 9/10/11/2）：
        /// 第一次点=选中，再点同一项=确认。返回 true 表示这次触摸已经被菜单消费，
        /// 即使 key=-1（只是选中）也不应该再走底部软键映射。
        /// </summary>
        public static bool TryTouchSelect(int x, int y, out int key)
        {
            key = -1;
            if (!IsTransitioning) return false;   // 窗口滑入期间不吃点击，和 Java isTransitioning 一致

            switch (Current)
            {
                case Scene.Main:
                {
                    int idx = (y - 190) / 41;
                    if (idx < 0 || idx >= MainItems.Length) return false;
                    if (Selected == idx) key = 4;
                    else Selected = idx;
                    return true;
                }
                case Scene.CharSelect:
                {
                    // DrawCharSelect: cardY=165, cardH=77, 行距 85
                    int idx = (y - 165) / 85;
                    if (idx < 0 || idx >= 4) return false;
                    if (HoveredChar == idx) key = 4;
                    else HoveredChar = idx;
                    return true;
                }
                case Scene.SubLevel:
                {
                    // DrawSubLevel: frameY=(640-430)/2=105，菜单从 frameY+190=295 起，行距 60
                    int idx = (y - 295) / 60;
                    if (idx < 0 || idx > 1) return false;
                    if (HoveredSub == idx) key = 4;
                    else HoveredSub = idx;
                    return true;
                }
                case Scene.ZoneSelect:
                {
                    // DrawZoneSelect: 行从 y=121 起、行高 48；左右两列在 x=180 处分界
                    int row = (y - 121) / 48;
                    if (row < 0 || row >= 8) return false;
                    int sub = x < 180 ? 0 : 1;
                    if (HoveredZone == row && HoveredSub == sub) key = 4;
                    else { HoveredZone = row; HoveredSub = sub; }
                    return true;
                }
                default:
                    return false;
            }
        }

        /// <summary>重置全部进度（对应 Java resetAllProgress():4547），清档后写回。</summary>
        private static void ResetAllProgress()
        {
            for (int i = 0; i < GameConfig.LevelScores.Length; ++i) GameConfig.LevelScores[i] = 0;
            // 取消解锁门槛：重置后 4 个角色依然全部可选。
            for (int i = 0; i < GameConfig.TutorialFlags.Length; ++i) GameConfig.TutorialFlags[i] = 1;
            GameConfig.LevelUnlockFlags[0] = 1;
            for (int i = 1; i < GameConfig.LevelUnlockFlags.Length; ++i)
            {
                if (GameConfig.LevelUnlockFlags[i] != -1) GameConfig.LevelUnlockFlags[i] = 0;
            }
            for (int i = 0; i < GameConfig.ClearedFlags.Length; ++i) GameConfig.ClearedFlags[i] = 0;
            GameConfig.DifficultyFlags[0] = 0;
            for (int i = 0; i < GameConfig.ItemFlags.Length; ++i) GameConfig.ItemFlags[i] = 0;
            SaveData.Save();
        }

        // ---------------------------------------------------------------- 暂停菜单
        // Java GameCanvas.drawPauseMenu(5041) / updatePauseMenu(3966) 的 360 分支：
        //   drawDialogFrame(320,430)、drawCenteredTitle("暂停", 125)、
        //   drawMenuItems(items, 220, ...) 行高 41、drawControls(0) 且 controlIndices=(0,3)。

        private const int PauseStartY = 220;
        private const int PauseItemHeight = 41;

        /// <summary>
        /// 打开暂停菜单。Game.cs 里这一帧不会走 Menu.UpdatePause()，所以必须在这里就
        /// 把窗口摆到屏幕右侧外（ResetSlideIn），否则本帧的 _Draw() 会先画出居中窗口。
        /// 之后的每个逻辑帧由 UpdatePause() -> AnimateSlideIn() 完成从右往左的缓入。
        /// </summary>
        public static void BeginPause()
        {
            PauseSelected = 0;
            ResetSlideIn();
        }

        /// <summary>
        /// 暂停菜单项触摸命中：返回下标，没点到返回 -1。
        /// 原版 pointerPressed case 16 用 menuStartY / menuItemHeight 做同样的换算。
        /// </summary>
        public static int PauseItemAt(int y)
        {
            int idx = (y - PauseStartY) / PauseItemHeight;
            return idx >= 0 && idx < PauseItems.Length ? idx : -1;
        }

        public static void UpdatePause()
        {
            ++FrameCounter;
            AnimateSlideIn();
            var keys = InputManager.Instance.keyStates;

            // 返回键随时可退出，不受滑入限制
            if (keys[5] == 1)
            {
                RequestResume = true;
                return;
            }
            // 原版：窗口滑入未结束(isTransitioning=false)时不响应选择
            if (!IsTransitioning) return;

            if (keys[0] == 1) PauseSelected = (PauseSelected + PauseItems.Length - 1) % PauseItems.Length;
            if (keys[1] == 1) PauseSelected = (PauseSelected + 1) % PauseItems.Length;

            if (keys[4] != 1 && keys[6] != 1) return;

            switch (PauseSelected)
            {
                case 0:
                    RequestResume = true;
                    break;
                case 1:
                    RequestRestart = true;
                    break;
                case 2:
                    SoundManager.VolumeLevel = (SoundManager.VolumeLevel + 1) % 4;
                    SaveData.Save();
                    break;
                case 3:
                    SoundManager.VibrateEnabled = !SoundManager.VibrateEnabled;
                    SaveData.Save();
                    break;
                case 4:
                    break;   // 帮助：M5b 暂不弹帮助页
                case 5:
                    RequestExitToMainMenu = true;
                    break;
            }
        }

        public static void DrawPause(Graphics g)
        {
            int w = GameConfig.ScreenWidth;
            int off = SlideOffset;   // 整窗（边框+标题+菜单项+光标）一起从右往左滑入

            GameRenderer.DrawDialogFrame(g, 320, 430, off);

            // 原版 drawCenteredTitle(graphics, "暂停", 125)：x 带 slideOffset，字间距 0
            GameRenderer.DrawBitmapText(_bmfMain, GameStrings.CharSetMain, g, "暂停",
                off + w / 2, 125, 20, 20, 9, 0, 17, 0);

            // 音量/振动两行在原版是「音乐 中」「振动 关」这样的中文，
            // 之前移植版写成 "音乐   " + 数字，右侧会显示一个系统字体的白色 0。
            string[] labels = new string[PauseItems.Length];
            for (int i = 0; i < PauseItems.Length; ++i) labels[i] = PauseItems[i];
            labels[2] = PauseItems[2] + " " + VolumeLabels[Mathf.Clamp(SoundManager.VolumeLevel, 0, 3)];
            labels[3] = PauseItems[3] + (SoundManager.VibrateEnabled ? " 开" : " 关");

            // 原版 drawMenuItems 的 360 分支：startY=220、menuItemHeight=41、spacing=2
            for (int i = 0; i < labels.Length; ++i)
            {
                GameRenderer.DrawBitmapText(_bmfMain, GameStrings.CharSetMain, g, labels[i],
                    off + w / 2, PauseStartY + i * PauseItemHeight, 20, 20, 9, 2, 17, 0);
            }

            // 高亮光标：原版滑入完成后才画，位置 = W/2 - 文字宽/2 - 光标宽 - 15（最小 18）
            if (IsTransitioning)
            {
                int textW = labels[PauseSelected].Length * 20;
                int cursorW = _cursor != null ? _cursor.GetWidth() : 24;
                int arrowX = w / 2 - textW / 2 - cursorW - 15;
                if (arrowX < 18) arrowX = 18;
                DrawCursor(g, arrowX + off, PauseStartY + PauseSelected * PauseItemHeight);
            }

            // 底部软键贴图：0=确定(左) 3=返回(右)，原版 setControlIndices(0,3)+drawControls。
            // 之前是自造的黄色文字「↑↓ 选择 确认 Esc 继续」，与位图 UI 不一致。
            GameRenderer.SetControlIndices(0, 3);
            GameRenderer.DrawControls(g, 0);
        }

        // ---------------------------------------------------- 选关：8 行 × 2 列的索引换算

        /// <summary>该关卡能否进入。测试期 AllowLockedStages=true 时 16 关全开。</summary>
        public static bool StagePlayable(int stage)
        {
            if (stage < 0 || stage >= GameConfig.LevelUnlockFlags.Length) return false;
            return AllowLockedStages || GameConfig.LevelUnlockFlags[stage] > 0;
        }

        /// <summary>直接把光标放到全局小关索引 stage(0..15)。</summary>
        public static void SetSelection(int stage)
        {
            stage = Mathf.Clamp(stage, 0, 15);
            HoveredZone = stage / 2;
            HoveredSub = stage % 2;
        }

        /// <summary>
        /// 按原版步长移动光标：±2 = 上下换大关（保持列），±1 = 左右换小关（到头换行）。
        /// 原版还要求目标关卡已解锁才跳；这里导航不拦，只在确认时校验，方便测试期查看任意一关。
        /// </summary>
        private static void MoveSelection(int delta)
        {
            int stage = HoveredStage + delta;
            if (stage < 0 || stage > 15) return;   // 原版到边界就停，不循环
            SetSelection(stage);
        }

        /// <summary>
        /// 确认进入的关卡：就是当前选中的那一个，-1 = 不可进入。
        /// Java GameCanvas.java:3704 `currentStage = hoveredMenuIdx`。
        /// 之前版本在这里用「下一关已解锁」反推「本关已通关」并自动跳到第二小关，
        /// 结果选 1-1 进 1-2、选 1-2 进 2-1，属于移植时自己加的逻辑，已删除。
        /// </summary>
        public static int ChosenStage()
        {
            int stage = HoveredStage;
            return StagePlayable(stage) ? stage : -1;
        }

        /// <summary>进入选关界面时默认停在第一个可玩的关卡。</summary>
        private static int FirstPlayableStage()
        {
            for (int i = 0; i < 16; ++i)
            {
                if (StagePlayable(i)) return i;
            }
            return 0;
        }

        /// <summary>通关回到选关界面：光标移到本关之后第一个可玩关卡（Java:3660）。</summary>
        public static void SelectNextPlayable(int fromStage)
        {
            for (int i = fromStage + 1; i < 16; ++i)
            {
                if (StagePlayable(i)) { SetSelection(i); return; }
            }
            SetSelection(fromStage);
        }

        // ---------------------------------------------------------------- 绘制

        public static void Draw(Graphics g)
        {
            switch (Current)
            {
                case Scene.Main:
                    DrawMain(g);
                    break;
                case Scene.ZoneSelect:
                    DrawZoneSelect(g);
                    break;
                case Scene.CharSelect:
                    DrawCharSelect(g);
                    break;
                case Scene.Rank:
                    DrawRank(g);
                    break;
                case Scene.RankView:
                    DrawRankView(g);
                    break;
                case Scene.Settings:
                    DrawSettings(g);
                    break;
                case Scene.ResetConfirm:
                    DrawResetConfirm(g);
                    break;
                case Scene.Help:
                    DrawHelp(g);
                    break;
                case Scene.HelpControl:
                    DrawScrollPage(g, "操作说明", GameStrings.HelpText);
                    break;
                case Scene.HelpSkill:
                    DrawScrollPage(g, "角色特技", GameStrings.SkillDescription);
                    break;
                case Scene.About:
                    DrawScrollPage(g, "关于", GameStrings.AboutText);
                    break;
            }
        }

        private static void DrawMenuBackground(Graphics g)
        {
            GameRenderer.FillScreen(g, 6149375);
            GameRenderer.DrawImageTopLeft(g, _bgSettings, -14, 14);
            if (_bgHelp != null)
            {
                int scrollWidth = GameConfig.ScreenWidth + _bgHelp.GetWidth();
                int x = -_bgHelp.GetWidth() + (int)((uint)(int.MaxValue - FrameCounter) % scrollWidth);
                GameRenderer.DrawImageTopLeft(g, _bgHelp, x, 191);
            }
            // Java drawMenuBackground 末尾：animator4.draw + tick。这里只画，
            // tick 交给 Menu.Update() -> Intro.TickMenuBackground()（保持 60ms 逻辑帧节奏）。
            g.SetClip(0, 0, GameConfig.ScreenWidth, GameConfig.ScreenHeight);
            Intro.DrawOpenAnim(g, false);
        }

        /// <summary>绘制选中光标（p15.png 24x100，4 帧循环，对应原版 imgLevelSelectBg 的用法）。</summary>
        private static void DrawCursor(Graphics g, int x, int y)
        {
            if (_cursor == null) return;
            int w = _cursor.GetWidth();
            int h = _cursor.GetHeight() / 4;
            int frame = FrameCounter % 4;   // 和原版 frameCounter % 4 同速（每个逻辑帧换一帧）
            GameRenderer.DrawImageRegion(g, _cursor, x, y, 0, frame * h, w, h);
        }

        private static void DrawMain(Graphics g)
        {
            int w = GameConfig.ScreenWidth;
            DrawMenuBackground(g);
            GameRenderer.ResetScroll();

            // Java paint case 9 的 360 分支：drawDialogFrame(320, 430)，标题 y=119，菜单项 y=190 起、行高 41
            GameRenderer.DrawDialogFrame(g, 320, 430, SlideOffset);

            GameRenderer.DrawBitmapText(_bmfMain, GameStrings.CharSetMain, g, "主菜单",
                SlideOffset + w / 2, 119, 20, 20, 9, 0, 17, 0);

            // mainMenuFlags：原版只有第 1 项「更多游戏」是 1，作为位图字的 breakOnMatch 配色参数
            for (int i = 0; i < MainItems.Length; ++i)
            {
                int y = 190 + i * 41;
                int highlight = i == 1 ? 1 : 0;
                GameRenderer.DrawBitmapText(_bmfMain, GameStrings.CharSetMain, g, MainItems[i],
                    SlideOffset + w / 2, y, 20, 20, 9, 2, 17, highlight);
            }

            // 原版只在滑入完成(isTransitioning)后才画高亮游标，避免窗口飞进来时箭头单独悬空
            if (IsTransitioning)
            {
                int textW = MainItems[Selected].Length * 20;
                int cursorW = _cursor != null ? _cursor.GetWidth() : 24;
                int arrowX = w / 2 - textW / 2 - cursorW - 15;
                if (arrowX < 18) arrowX = 18;
                DrawCursor(g, arrowX + SlideOffset, 190 + Selected * 41);
            }

            GameRenderer.SetControlIndices(0, -1);
            GameRenderer.DrawControls(g, 0);
        }

        /// <summary>选择角色（原版 state 10 / drawCharSelectScreen）：p3 的 8 帧卡片 + p15 光标。</summary>
        private static void DrawCharSelect(Graphics g)
        {
            DrawMenuBackground(g);

            const int FrameW = 330;
            const int FrameH = 550;
            GameRenderer.DrawDialogFrame(g, FrameW, FrameH, SlideOffset);
            int frameY = (GameConfig.ScreenHeight - FrameH) / 2;

            // 标题（原版 drawCenteredTitle 内部带 slideOffset，整窗一起滑入）
            GameRenderer.DrawBitmapText(_bmfMain, GameStrings.CharSetMain, g, "选择角色",
                GameConfig.ScreenWidth / 2 + SlideOffset, frameY + 20, 20, 20, 9, 0, 17, 0);

            if (_chars == null) return;

            int cardW = _chars.GetWidth();          // 221
            int cardH = _chars.GetHeight() / 8;     // 77
            // 原版 GameCanvas.java:4779 -> n6 + slideOffset；窗口内容必须和边框同步位移，
            // 否则滑入时木框飞进来、四张角色卡片却钉在原地不动。
            int cardX = 84 + SlideOffset;
            int cardY = 165;

            for (int i = 0; i < 4; ++i)
            {
                // 原版: 帧号 = i + 4*((tutorialFlags[i]+1)%2)，未解锁用另一套配色
                int locked = GameConfig.TutorialFlags.Length > i && GameConfig.TutorialFlags[i] == 1 ? 0 : 4;
                int frame = i + locked;
                GameRenderer.DrawImageRegion(g, _chars, cardX, cardY + i * (cardH + 8),
                    0, frame * cardH, cardW, cardH);
            }

            // 光标（p15，行距 = 卡片高 + 8）；原版 GameCanvas.java:4789 -> n4 + slideOffset
            DrawCursor(g, 54 + SlideOffset, 190 + HoveredChar * (cardH + 8));
        }

        /// <summary>小关选择（每个大关有 2 个小关：第 1 小关 / 第 2 小关＝BOSS 关）。</summary>
        private static void DrawSubLevel(Graphics g)
        {
            DrawMenuBackground(g);

            const int FrameH = 430;
            GameRenderer.DrawDialogFrame(g, 320, FrameH, SlideOffset);
            int frameY = (GameConfig.ScreenHeight - FrameH) / 2;

            GameRenderer.DrawBitmapText(_bmfMain, GameStrings.CharSetMain, g, "第 " + (HoveredZone + 1) + " 大关",
                GameConfig.ScreenWidth / 2 + SlideOffset, frameY + 16, 20, 20, 9, 0, 17, 0);

            // 大关缩略图（zone0 第 HoveredZone 帧）放在上方；窗口内容统一跟随 SlideOffset
            if (_zone0 != null)
            {
                int thumbW = _zone0.GetWidth();
                int thumbH = _zone0.GetHeight() / 8;
                GameRenderer.DrawImageRegion(g, _zone0, (GameConfig.ScreenWidth - thumbW) / 2 + SlideOffset, frameY + 60,
                    0, HoveredZone * thumbH, thumbW, thumbH);
            }

            bool secondUnlocked = StagePlayable(HoveredZone * 2 + 1);

            string[] items = { "第一小关", secondUnlocked ? "第二小关 BOSS" : "第二小关 (未解锁)" };
            for (int i = 0; i < items.Length; ++i)
            {
                int y = frameY + 190 + i * 60;
                GameRenderer.DrawBitmapText(_bmfMain, GameStrings.CharSetMain, g, items[i],
                    GameConfig.ScreenWidth / 2 + SlideOffset, y, 20, 20, 9, 0, 17, 0);

                if (i == HoveredSub)
                {
                    int textW = items[i].Length * 20;
                    DrawCursor(g, GameConfig.ScreenWidth / 2 - textW / 2 - 24 - 15 + SlideOffset, y + 1);
                }

                // 该小关的通关状态：zone2 的脚印图标（4 帧动画）
                if (_zone2 != null)
                {
                    int stage = HoveredZone * 2 + i;
                    if (stage < GameConfig.LevelUnlockFlags.Length && GameConfig.LevelUnlockFlags[stage] >= 1)
                    {
                        int w = _zone2.GetWidth();
                        int h = _zone2.GetHeight() / 4;
                        GameRenderer.DrawImageRegion(g, _zone2, GameConfig.ScreenWidth / 2 + 90 + SlideOffset, y - 6, 0,
                            FrameCounter % 4 * h, w, h);
                    }
                }
            }

        }

        private static void DrawZoneSelect(Graphics g)
        {
            // 原版: fillScreen(14736072) + 动态背景
            GameRenderer.FillScreen(g, 14736072);
            if (_zoneAnim != null)
            {
                _zoneAnim.Draw(g, 0, 0);
                _zoneAnim.Tick();
            }

            int rowH = 48;                     // 360 宽度下的行高
            int thumbX = 28;
            int thumbY = 123;
            int maxUnlocked = 0;
            for (int i = 0; i < GameConfig.LevelUnlockFlags.Length; ++i)
            {
                if (GameConfig.LevelUnlockFlags[i] != 0) maxUnlocked = i;
            }

            // 关卡缩略图（每两关一张，zone0 共 8 张 105x45）
            int thumbW = _zone0 != null ? _zone0.GetWidth() : 105;
            int thumbH = _zone0 != null ? _zone0.GetHeight() / 8 : 45;
            for (int i = 0; i <= maxUnlocked / 2; ++i)
            {
                GameRenderer.DrawImageRegion(g, _zone0, thumbX, thumbY + i * rowH, 0, i * thumbH, thumbW, thumbH);
            }

            // 锁定遮罩（zone3: 72x39 两帧）
            if (_zone3 != null)
            {
                int w = _zone3.GetWidth();
                int h = _zone3.GetHeight() / 2;
                int idx = 0;
                for (int i = 0; i < GameConfig.LevelUnlockFlags.Length; ++i)
                {
                    if (GameConfig.LevelUnlockFlags[i] == -1) continue;
                    if (GameConfig.LevelUnlockFlags[i] == 0)
                    {
                        int y = thumbY + idx / 2 * rowH;
                        int frame = idx / 2 % 2;
                        int x = idx % 2 == 0 ? 135 : 195;
                        GameRenderer.DrawImageRegion(g, _zone3, x, y, 0, frame * h, w, h);
                    }
                    ++idx;
                }
            }

            // 奖励图标（zone4: 30x32 × 5）
            if (_zone4 != null)
            {
                int iconH = _zone4.GetHeight() / 5;
                int iconRow = -1;
                int n9 = 0;
                for (int i = 0; i < GameConfig.LevelUnlockFlags.Length; ++i)
                {
                    if (GameConfig.LevelUnlockFlags[i] == -1) continue;
                    if (GameConfig.LevelUnlockFlags[i] >= 1)
                    {
                        int n8 = i <= 3 ? 1 : i <= 9 ? 0 : i <= 11 ? 2 : i <= 13 ? 3 : 4;
                        int row = n9 / 2;
                        if (row != iconRow)
                        {
                            GameRenderer.DrawImageRegion(g, _zone4, 297, 126 + row * rowH, 0, n8 * iconH,
                                _zone4.GetWidth(), iconH);
                            iconRow = row;
                        }
                    }
                    ++n9;
                }
            }

            // 选中框（zone1: 119x59 × 10 帧）。
            // 原版 y = 113 + (hoveredMenuIdx/2)*48，hoveredMenuIdx 是全局小关索引 0..15；
            // 这里 HoveredZone 已经是「大关 = 行」，所以直接 *rowH，不能再 /2。
            if (_zone1 != null)
            {
                int w = _zone1.GetWidth();
                int h = _zone1.GetHeight() / 10;
                GameRenderer.DrawImageRegion(g, _zone1, thumbX - 6, 113 + HoveredZone * rowH, 0,
                    FrameCounter / 2 % 10 * h, w, h);
            }

            // 脚印/勋章指示（zone2: 42x47 × 4 帧）。
            // 原版 x 由 hoveredMenuIdx%2 决定（同一行的第 1/第 2 小关列），
            // 这里对应 HoveredSub，而不是 HoveredZone 的奇偶。
            if (_zone2 != null)
            {
                int w = _zone2.GetWidth();
                int h = _zone2.GetHeight() / 4;
                int x = HoveredSub == 0 ? 149 : 201;
                GameRenderer.DrawImageRegion(g, _zone2, x, 125 + HoveredZone * rowH - 5, 0,
                    FrameCounter / 2 % 4 * h, w, h);
            }

           /* int chosen = ChosenStage();
           string hint = chosen < 0
                ? "第 " + (HoveredZone + 1) + " 大关 第 " + (HoveredSub + 1) + " 小关（尚未解锁）"
                : "←→ 选小关  ↑↓ 选大关  确认进入 第 " + (chosen / 2 + 1) + " 大关 第 " + (chosen % 2 + 1) + " 小关";
            GameRenderer.DrawTextWithShadow(g, hint,
                GameConfig.ScreenWidth / 2, 612, 0xFFFF00, 0x000000, Graphics.TOP | Graphics.HCENTER); */

            // 关卡描述：从右往左滚动（原版 drawZoneSelectScreen 尾部用 hoveredMenuIdx/2 取大关描述）
            string desc = GameStrings.LevelDescriptions[Mathf.Clamp(HoveredZone, 0, GameStrings.LevelDescriptions.Length - 1)];
            if (HoveredZone != _touchZoneCount)
            {
                _scrollX = GameConfig.ScreenWidth;
            }
            _touchZoneCount = HoveredZone;
            int textWidth = (int)GameRenderer.DefaultFont.GetStringSize(desc, HorizontalAlignment.Left, -1, 16).X;
            if (_scrollX < -textWidth - 40) _scrollX = GameConfig.ScreenWidth;
            _scrollX -= 3;

            g.SetClip(0, 566, GameConfig.ScreenWidth, 34);
            g.SetColor(0);
            g.SetFont(GameRenderer.DefaultFont);
            g.DrawString(desc, _scrollX, 568, Graphics.TOP | Graphics.LEFT);
        }

        // ---------------------------------------------------------------- 子窗口绘制
        // 360 宽统一用 drawDialogFrame(320,430)：窗口顶 y=(640-430)/2=105，
        // 标题 y=119，菜单项从 y=280 起、行高 41（Java paint case 25/27/30 的 360 分支）。

        private const int SubFrameW = 320;
        private const int SubFrameH = 430;
        private const int SubTitleY = 119;
        private const int SubItemStartY = 280;
        private const int SubItemHeight = 41;

        /// <summary>排行榜入口：QQ排行榜 / 排行榜（Java paint case 22，360 分支标题 y=124）。</summary>
        private static void DrawRank(Graphics g)
        {
            int w = GameConfig.ScreenWidth;
            DrawMenuBackground(g);
            GameRenderer.ResetScroll();

            // 和设置/帮助/关于一致：子窗口必须有木框背景，否则从主菜单点进来时
            // 背景菜单（木框+底色）会整个消失，只剩悬空的标题和选项。
            GameRenderer.DrawDialogFrame(g, SubFrameW, SubFrameH, SlideOffset);

            string[] items = { "QQ排行榜", "排行榜" };
            // 标题 y=124、菜单项 y=265 都落在木框内（框 y=105..535）。
            GameRenderer.DrawBitmapText(_bmfMain, GameStrings.CharSetMain, g, "排行榜",
                SlideOffset + w / 2, 124, 20, 20, 9, 0, 17, 0);
            for (int i = 0; i < items.Length; ++i)
            {
                GameRenderer.DrawBitmapText(_bmfMain, GameStrings.CharSetMain, g, items[i],
                    SlideOffset + w / 2, 265 + i * 41, 20, 20, 9, 2, 17, 0);
            }
            if (IsTransitioning)
            {
                int textW = items[SubSelected].Length * 20;
                int cursorW = _cursor != null ? _cursor.GetWidth() : 24;
                int arrowX = w / 2 - textW / 2 - cursorW - 15;
                if (arrowX < 18) arrowX = 18;
                DrawCursor(g, arrowX + SlideOffset, 265 + SubSelected * 41);
            }
            GameRenderer.SetControlIndices(0, 3);
            GameRenderer.DrawControls(g, 0);
        }

        /// <summary>排行榜内容：原版只画木框 + 底部「QQ社区」（Java drawRankScreen:5487）。
        /// QQ 排行榜本身是联网功能，离线版显示本地各关分数作为替代。</summary>
        private static void DrawRankView(Graphics g)
        {
            int w = GameConfig.ScreenWidth;
            DrawMenuBackground(g);
            GameRenderer.DrawDialogFrame(g, SubFrameW, SubFrameH, SlideOffset);

            GameRenderer.DrawBitmapText(_bmfMain, GameStrings.CharSetMain, g,
                _rankIsQQ ? "QQ排行榜" : "排行榜",
                SlideOffset + w / 2, SubTitleY, 20, 20, 9, 0, 17, 0);

            if (!_rankIsQQ)
            {
                // 本地排行榜：列出 16 小关分数（位图字含数字，charSet 顺序见 GameStrings.CharSetDigitsX）
                int total = 0;
                for (int i = 0; i < GameConfig.LevelScores.Length; ++i) total += GameConfig.LevelScores[i];
                GameRenderer.DrawTextWithShadow(g, "累计积分 " + total,
                    SlideOffset + w / 2, 170, 0xFFFFFF, 0x000000, Graphics.TOP | Graphics.HCENTER);
                for (int i = 0; i < GameConfig.LevelScores.Length; ++i)
                {
                    int col = i % 2;
                    int row = i / 2;
                    int x = SlideOffset + (col == 0 ? 100 : 268);
                    int y = 210 + row * 22;
                    string line = (i / 2 + 1) + "-" + (i % 2 + 1) + "  " + GameConfig.LevelScores[i];
                    GameRenderer.DrawTextWithShadow(g, line, x, y, 0xFFFFFF, 0x000000,
                        Graphics.TOP | Graphics.HCENTER);
                }
            }
            else
            {
                GameRenderer.DrawTextWithShadow(g, "QQ排行榜需联网，离线版不可用",
                    SlideOffset + w / 2, 300, 0xFFFFFF, 0x000000, Graphics.TOP | Graphics.HCENTER);
            }

            // 原版固定绘制的底栏文字
            GameRenderer.DrawBitmapText(_bmfMain, GameStrings.CharSetMain, g, "QQ社区",
                0, GameConfig.ScreenHeight - 20, 20, 20, 9, 0, 20, 1);
            GameRenderer.SetControlIndices(-1, 3);
            GameRenderer.DrawControls(g, 0);
        }

        /// <summary>设置：音乐 / 振动 / 重置游戏（Java paint case 25，360 分支）。</summary>
        private static void DrawSettings(Graphics g)
        {
            int w = GameConfig.ScreenWidth;
            DrawMenuBackground(g);
            GameRenderer.DrawDialogFrame(g, SubFrameW, SubFrameH, SlideOffset);

            GameRenderer.DrawBitmapText(_bmfMain, GameStrings.CharSetMain, g, "设置",
                SlideOffset + w / 2, SubTitleY, 20, 20, 9, 0, 17, 0);

            string[] labels = (string[])GameStrings.SettingsItems.Clone();
            labels[0] += " " + VolumeLabels[Mathf.Clamp(SoundManager.VolumeLevel, 0, 3)];
            labels[1] += SoundManager.VibrateEnabled ? " 开" : " 关";
            for (int i = 0; i < labels.Length; ++i)
            {
                GameRenderer.DrawBitmapText(_bmfMain, GameStrings.CharSetMain, g, labels[i],
                    SlideOffset + w / 2, SubItemStartY + i * SubItemHeight, 20, 20, 9, 2, 17, 0);
            }
            if (IsTransitioning) DrawSubCursor(g, labels, SubSelected, SubItemStartY);

            GameRenderer.SetControlIndices(0, 3);
            GameRenderer.DrawControls(g, 0);
        }

        /// <summary>重置游戏确认：标题三行 + 是/否（Java paint case 26，360 分支 y=119/175/226/338）。</summary>
        private static void DrawResetConfirm(Graphics g)
        {
            int w = GameConfig.ScreenWidth;
            DrawMenuBackground(g);
            GameRenderer.DrawDialogFrame(g, SubFrameW, SubFrameH, SlideOffset);

            GameRenderer.DrawBitmapText(_bmfMain, GameStrings.CharSetMain, g, "重置游戏",
                SlideOffset + w / 2, 119, 20, 20, 9, 0, 17, 0);
            GameRenderer.DrawBitmapText(_bmfMain, GameStrings.CharSetMain, g, "删除所有",
                SlideOffset + w / 2, 175, 20, 20, 9, 0, 17, 0);
            GameRenderer.DrawBitmapText(_bmfMain, GameStrings.CharSetMain, g, "游戏数据?",
                SlideOffset + w / 2, 226, 20, 20, 9, 0, 17, 0);

            string[] items = { "是", "否" };
            for (int i = 0; i < items.Length; ++i)
            {
                GameRenderer.DrawBitmapText(_bmfMain, GameStrings.CharSetMain, g, items[i],
                    SlideOffset + w / 2, 338 + i * SubItemHeight, 20, 20, 9, 2, 17, 0);
            }
            if (IsTransitioning) DrawSubCursor(g, items, SubSelected, 338);

            GameRenderer.SetControlIndices(0, 3);
            GameRenderer.DrawControls(g, 0);
        }

        /// <summary>帮助入口：操作说明 / 角色特技（Java paint case 27，360 分支标题 y=119、菜单 y=290）。</summary>
        private static void DrawHelp(Graphics g)
        {
            int w = GameConfig.ScreenWidth;
            DrawMenuBackground(g);
            GameRenderer.DrawDialogFrame(g, SubFrameW, SubFrameH, SlideOffset);

            GameRenderer.DrawBitmapText(_bmfMain, GameStrings.CharSetMain, g, "帮助",
                SlideOffset + w / 2, SubTitleY, 20, 20, 9, 0, 17, 0);

            string[] items = { "操作说明", "角色特技" };
            for (int i = 0; i < items.Length; ++i)
            {
                GameRenderer.DrawBitmapText(_bmfMain, GameStrings.CharSetMain, g, items[i],
                    SlideOffset + w / 2, 290 + i * SubItemHeight, 20, 20, 9, 2, 17, 0);
            }
            if (IsTransitioning) DrawSubCursor(g, items, SubSelected, 290);

            GameRenderer.SetControlIndices(0, 3);
            GameRenderer.DrawControls(g, 0);
        }

        /// <summary>可滚动正文页：操作说明 / 角色特技 / 关于（Java paint case 28/29/30，360 分支）。</summary>
        private static void DrawScrollPage(Graphics g, string title, string text)
        {
            int w = GameConfig.ScreenWidth;
            DrawMenuBackground(g);
            GameRenderer.DrawDialogFrame(g, SubFrameW, SubFrameH, SlideOffset);

            GameRenderer.DrawBitmapText(_bmfMain, GameStrings.CharSetMain, g, title,
                SlideOffset + w / 2, SubTitleY, 20, 20, 9, 0, 17, 0);

            // 原版 360: drawScrollableText(text, 76+slideOffset, 178, 212, 320, 0)
            // 这里 ox=212 是列宽、oy=320 是可见高度，x 加 SlideOffset 保持整窗同步滑入
            GameRenderer.DrawScrollableText(g, text, 76 + (int)SlideOffset, 178, 212, 320, 0);

            GameRenderer.SetControlIndices(-1, 3);
            GameRenderer.DrawControls(g, 0);
        }

        /// <summary>子窗口菜单的公共光标绘制（滑入完成后才画）。</summary>
        private static void DrawSubCursor(Graphics g, string[] labels, int selected, int startY)
        {
            int textW = labels[selected].Length * 20;
            int cursorW = _cursor != null ? _cursor.GetWidth() : 24;
            int arrowX = GameConfig.ScreenWidth / 2 - textW / 2 - cursorW - 15;
            if (arrowX < 18) arrowX = 18;
            DrawCursor(g, arrowX + SlideOffset, startY + selected * SubItemHeight);
        }
    }
}
