using System.Collections.Generic;
using Godot;
using Xiyangyang.Core;

namespace Xiyangyang
{
    /// <summary>
    /// 移植工程主循环（对应 Java 的 GameCanvas.run + paint）。
    ///
    /// 当前流程（M5b，已接上 Java 版开场链与剧情过场）：
    ///   厂商 logo(g/gj.dat) → 开场动画(open.dat) → 等确认 → 主菜单
    ///     → 角色/大关选择 → 剧情过场(story.dat + 打字机) → 关卡 → 结算 → 回选关
    ///   返回键：关卡内回主菜单、选关界面回主菜单；剧情过场按 Esc 可跳过
    /// 存档：user://save.json（关卡解锁、分数、设置）
    /// 声音：按需求暂不播放（SoundManager 只有状态，没有音频输出）
    ///
    /// 逻辑帧固定 60ms：原版 GameCanvas.run() 就是 Thread.sleep(60)，所有速度都按"每帧"算。
    /// 想跳过开场/剧情：Intro.Enabled = false / StoryCutscene.Enabled = false。
    /// </summary>
    public partial class Game : Node2D
    {
        private const double StepSeconds = 0.060;

        private readonly DrawList _drawList = new DrawList();
        private Graphics _gfx;
        private double _accumulator;
        private long _frame;
        private Font _font;
        private int _scaleGuardFrames = 30;   // Android 首帧视口尺寸还没对时的绘制保护（见 _Draw）

        /// <summary>
        /// 强制把 360x640 逻辑画布的缩放/居中提取到当前窗口尺寸。
        /// Godot 在 Android 上刚启动时，第一帧的窗口尺寸可能还是项目里的 360x640，
        /// canvas_items stretch 因此算出 scale=1、offset=(0,0)，画面贴在左上角；
        /// 等系统把真实分辨率报上来才缩放居中，于是看到「先缩在左上、过一下才拉到中间」。
        /// 这里显式重设一次窗口尺寸，让引擎立刻按真实视口重算 stretch transform。
        /// </summary>
        private void RefreshViewportScale()
        {
            var win = GetWindow();
            Vector2I size = win.Size;
            if (size.X <= 0 || size.Y <= 0) return;

            // 真实窗口已经比逻辑画布大（平板/手机），但引擎首帧还按 360x640 算缩放时，
            // 把内容缩放尺寸再赋一次，强制 Window 重算 content scale transform。
            if (size.X > GameConfig.ScreenWidth || size.Y > GameConfig.ScreenHeight)
            {
                win.ContentScaleSize = new Vector2I(GameConfig.ScreenWidth, GameConfig.ScreenHeight);
            }
        }

        /// <summary>
        /// 引擎是否已报告真实窗口尺寸（而不是仍停留在 360x640 逻辑尺寸）。
        /// 只有这个阶段会出现「画面缩在左上角、过一下才拉到中间」的错位。
        /// </summary>
        private bool IsViewportScaleReady()
        {
            Vector2I size = GetWindow().Size;
            return size.X > GameConfig.ScreenWidth || size.Y > GameConfig.ScreenHeight;
        }

        private enum SceneTag
        {
            Menu = 0,
            Level = 1,
            Intro = 2,   // 开场链：TitleScreen + open.dat
            Story = 3,   // 剧情过场：TextTyper + story.dat
        }

        private SceneTag _scene = SceneTag.Menu;
        private bool _paused;

        // 14 个虚拟键位 -> 物理按键
        private static readonly Key[][] KeyMap =
        {
            new[] { Key.Up, Key.W },
            new[] { Key.Down, Key.S },
            new[] { Key.Left, Key.A },
            new[] { Key.Right, Key.D },
            new[] { Key.Enter, Key.Space },
            new[] { Key.Escape, Key.K },
            new[] { Key.J },
            new[] { Key.Key0 },
            new[] { Key.Key1 },
            new[] { Key.Key2 },
            new[] { Key.Key3 },
            new[] { Key.Key4 },
            new[] { Key.Key5 },
            new Key[0],
        };

        private readonly bool[] _keyDown = new bool[16];
        private readonly bool[] _keyEdge = new bool[16];

        public override void _Ready()
        {
            TextureFilter = TextureFilterEnum.Nearest;
            SetProcessInput(true);
            SetProcess(true);

            _gfx = new Graphics(_drawList, GameConfig.ScreenWidth, GameConfig.ScreenHeight);
            _font = ThemeDB.FallbackFont;
            GameRenderer.SetDefaultFont(_font);

            SaveData.Load();
            SoundManager.Init(this);
            Menu.Init();
            Intro.Init();
            Menu.Current = Menu.Scene.Main;
            Menu.Selected = 0;
            Menu.ResetSlideIn();
            // 不要在 _Ready 里播 BGM：开场先弹「是否开启音效」，点「是」之前必须保持静音。
            // 进主菜单后由 Menu.Update() / Intro.UpdateOpen() 按当前音量播放 op.mid。

            _scene = Intro.IsDone ? SceneTag.Menu : SceneTag.Intro;
            RefreshViewportScale();
        }

        // 触摸多点跟踪：Godot 的 touch index -> 按下时映射出的 keyStates 下标。
        // 原版 J2ME 只支持单点，但游戏里经常「按住左 + 点跳」，这里按手指分别记录，
        // 避免抬起一根手指时把另一根的方向键也释放掉。
        private const int MouseTouchIndex = -1;
        private readonly Dictionary<int, int> _touchKeys = new Dictionary<int, int>();
        private readonly Dictionary<int, int> _touchFlags = new Dictionary<int, int>();
        private readonly Dictionary<int, bool> _touchIsLevel = new Dictionary<int, bool>();
        private int _touchLogCount;

        public override void _Input(InputEvent @event)
        {
            switch (@event)
            {
                case InputEventScreenTouch touch:
                    if (touch.Pressed) PressTouch(touch.Index, touch.Position);
                    else ReleaseTouch(touch.Index);
                    break;
                case InputEventScreenDrag drag:
                    MoveTouch(drag.Index, drag.Position);
                    break;
                case InputEventMouseButton mb when mb.ButtonIndex == MouseButton.Left:
                    // Android 上一次触摸会同时产生 ScreenTouch 和模拟 MouseButton 事件。
                    // 若两个都处理，同一次点击会被 OnKeyPress 两次，边沿键(1)被压成重复态(3)，
                    // 菜单只认 ==1，于是「点图标无效」。真机上忽略模拟鼠标，只认触摸。
                    if (OS.GetName() == "Android") break;
                    if (mb.Pressed) PressTouch(MouseTouchIndex, mb.Position);
                    else ReleaseTouch(MouseTouchIndex);
                    break;
            }
        }

        private void PressTouch(int index, Vector2 p)
        {
            if (_touchKeys.ContainsKey(index)) return;

            int x = Mathf.RoundToInt(p.X);
            int y = Mathf.RoundToInt(p.Y);
            // 关卡进行中才用「方向键」分区；菜单/剧情/暂停/通关演出/分数统计窗口
            // 底部两角是软键（左下=确定），和 Java state 17/21 的 keyStates[4]/[6] 对应。
            bool inLevel = _scene == SceneTag.Level && !_paused && Level.InGameplay;
            int key = -1;
            int flag = 0;

            if (inLevel)
            {
                TouchControls.MapLevel(x, y, out key, out flag);
            }
            else if (TouchControls.HitP5MenuKey(x, y, out key))
            {
                // 非游戏进行中：p5.png 拼的 W/S/A/D/OK 五个键，直接映射 0/1/2/3/4。
            }
            else if (_paused && Menu.PauseItemAt(y) >= 0)
            {
                // 原版 pointerPressed case 16：第一次点菜单项=选中，再点一次=确认
                int sel = Menu.PauseItemAt(y);
                if (Menu.PauseSelected == sel) key = 4;
                else Menu.PauseSelected = sel;
            }
            else if (_scene == SceneTag.Menu && !_paused && Menu.HasSubMenuItems && Menu.SubMenuItemAt(y) >= 0)
            {
                // 排行榜/设置/帮助等子窗口：第一次点=选中，再点一次=确认
                int sel = Menu.SubMenuItemAt(y);
                if (Menu.SubSelected == sel) key = 4;
                else Menu.SubSelected = sel;
            }
            else if (_scene == SceneTag.Menu && !_paused && Menu.TryTouchSelect(x, y, out key))
            {
                // 主菜单/选角色/选关：第一次点=选中（key 仍为 -1，直接消费掉），
                // 再点同一项=确认(key=4)。对应 Java pointerPressed case 9/10/11。
            }
            else
            {
                TouchControls.MapMenu(x, y, out key, out flag);
            }

            if (_touchLogCount++ < 12)
            {
                GD.Print($"[Touch] pos=({x},{y}) scene={_scene} menu={Menu.Current} " +
                         $"inLevel={inLevel} key={key}");
            }
            if (key < 0) return;

            // 同一个 key 已经被别的触摸/鼠标按着时，不要重复 OnKeyPress ——
            // InputManager 会把第二次按下当成「长按重复态(3)」，边沿键就失效了。
            foreach (int held in _touchKeys.Values)
            {
                if (held == key) return;
            }

            InputManager.Instance.OnKeyPress(key);
            _touchKeys[index] = key;
            _touchFlags[index] = flag;
            _touchIsLevel[index] = inLevel;
            if (flag != 0) TouchControls.HitFlags |= flag;
        }

        private void MoveTouch(int index, Vector2 p)
        {
            if (!_touchKeys.TryGetValue(index, out int oldKey)) return;
            int x = Mathf.RoundToInt(p.X);
            int y = Mathf.RoundToInt(p.Y);
            bool inLevel = _touchIsLevel[index];

            // 非关卡的 p5 十字键：按下后手指的微小抖动会不断触发 ScreenDrag，
            // 如果这里走 MapMenu 会算出 -1/别的键，随即 Release+Press 把边沿键压成(3)，
            // 表现为「点在图标上没反应」。p5 键都是点按语义，拖动一律忽略，
            // 保持按下状态直到真正抬起（ReleaseTouch）。
            if (!inLevel) return;

            int key, flag;
            TouchControls.MapLevel(x, y, out key, out flag);
            if (key == oldKey) return;   // 还在同一个分区，不做任何事（避免每帧重复 OnKeyPress）
            ReleaseTouch(index);
            PressTouch(index, p);        // 滑到另一颗虚拟键：先松旧键再按新键
        }

        private void ReleaseTouch(int index)
        {
            if (!_touchKeys.TryGetValue(index, out int key)) return;
            bool inLevel = _touchIsLevel[index];

            if (inLevel && _touchKeys.Count == 1)
            {
                // 最后一根手指抬起：按原版 resetInputFlags() 一次全释放，防止残留卡键。
                // 还有别的手指按着时只释放这一根，才不会「松开跳跃键把左方向键也断掉」。
                TouchControls.ReleaseAllLevelKeys();
            }
            else
            {
                InputManager.Instance.OnKeyRelease(key);
            }

            _touchKeys.Remove(index);
            _touchFlags.Remove(index);
            _touchIsLevel.Remove(index);

            // 按剩余仍按着的手指重算高亮位
            int f = 0;
            foreach (int v in _touchFlags.Values) f |= v;
            TouchControls.HitFlags = f;
        }

        public override void _Process(double delta)
        {
            // 启动头 30 帧反复触发 content scale 重算：真机上系统报告真实分辨率有延迟，
            // 尺寸一旦变化就再算一次，保证画面尽快从左上跳到正确居中位置。
            if (_scaleGuardFrames > 0)
            {
                --_scaleGuardFrames;
                if (_scaleGuardFrames % 2 == 0) RefreshViewportScale();
            }

            _accumulator += delta;
            if (_accumulator > 0.30) _accumulator = 0.30;
            while (_accumulator >= StepSeconds)
            {
                _accumulator -= StepSeconds;
                Step();
            }
            QueueRedraw();
        }

        private void Step()
        {
            ++_frame;
            GameRenderer.FrameCounter = (int)(_frame & 0x7FFFFFFF);

            // 先轮询（产生 keyStates=1），再跑逻辑，最后 InputManager.Update() 把 1 变 2
            PollKeyboard();

            if (_scene == SceneTag.Intro)
            {
                Intro.Update();
                if (Intro.IsDone)
                {
                    _scene = SceneTag.Menu;
                    Menu.ResetSlideIn();   // 进主菜单时窗口从右往左滑入
                }
            }
            else if (_scene == SceneTag.Story)
            {
                StoryCutscene.Update();
                if (StoryCutscene.IsDone)
                {
                    if (StoryCutscene.IsEnding)
                    {
                        // 8-2 结局剧情播完 → 回选关界面（对应 Java state37 → checkDifficultyAndAdvance → state11）
                        SaveData.Save();
                        Menu.Current = Menu.Scene.ZoneSelect;
                        Menu.SelectNextPlayable(Level.currentStage);
                        _scene = SceneTag.Menu;
                    }
                    else
                    {
                        Level.LoadStage(StoryCutscene.Stage);
                        _scene = SceneTag.Level;
                    }
                }
            }
            else if (_scene == SceneTag.Menu)
            {
                SoundManager.PlaySound(13, -1);   // 菜单 BGM（同曲目不会重复播放）
                Menu.Update();
                if (Menu.RequestQuit)
                {
                    Menu.RequestQuit = false;
                    GetTree().Quit();
                }
                if (Menu.RequestStartLevel)
                {
                    Menu.RequestStartLevel = false;
                    int stage = Menu.RequestedStage;

                    // Java GameCanvas.java:3704-3712（选关确认）：
                    //   currentStage = hoveredMenuIdx
                    //   if (最终关且勋章未齐) → state 46
                    //   else if (currentStage % 2 == 0) → state 12 剧情过场
                    //   else → isIntroComplete=false; state 13 直接进关卡
                    // 即剧情只在各大关「上篇」(0,2,4...=1-1/2-1/3-1...) 播一次，
                    // 「下篇」(1,3,5...=1-2/2-2/3-2...) 不播，直接进关。
                    // 之前这里只判 StoryCutscene.Enabled，导致进 1-2 也弹出剧情。
                    if (StoryCutscene.Enabled && (stage & 1) == 0)
                    {
                        StoryCutscene.Start(stage);
                        _scene = SceneTag.Story;
                    }
                    else
                    {
                        // LoadStage 会重置 IntroFrames（等价 Java 的 isIntroComplete=false），
                        // 奇数关仍会显示关卡标题，但不会插入剧情过场。
                        Level.LoadStage(stage);
                        _scene = SceneTag.Level;
                    }
                }
            }
            else
            {
                if (_paused)
                {
                    // Java updatePauseMenu()(GameCanvas.java:4014) 末尾每逻辑帧都调
                    // stopCurrentSound()：暂停期间背景音乐必须停。返回游戏后由
                    // Level.UpdateStageBgm()（或 LoadStage / 菜单场景）重新播回来。
                    SoundManager.StopCurrentSound();
                    Menu.UpdatePause();
                    if (Menu.RequestResume) { Menu.RequestResume = false; _paused = false; }
                    else if (Menu.RequestRestart)
                    {
                        Menu.RequestRestart = false;
                        _paused = false;
                        Level.LoadStage(Level.currentStage);
                    }
                    else if (Menu.RequestExitToMainMenu)
                    {
                        Menu.RequestExitToMainMenu = false;
                        _paused = false;
                        SaveData.Save();
                        Menu.Current = Menu.Scene.Main;
                        _scene = SceneTag.Menu;
                    }
                }
                else if (InputManager.Instance.Pressed(5))
                {
                    // Esc 打开暂停菜单（原版 state 16）：窗口和菜单项一起滑入
                    _paused = true;
                    Menu.BeginPause();
                    SoundManager.StopCurrentSound();   // 按下当帧就停 BGM，不等下一逻辑帧
                    SoundManager.StopSfx(12);          // 进关标题期间暂停：也停掉 missionstart 前奏
                }
                else
                {
                    Level.Update();

                    if (Level.RequestExitToMenu)
                    {
                        // 命数用完：回选关界面（生命已在 Level 里重置）
                        Level.RequestExitToMenu = false;
                        SaveData.Save();
                        Menu.Current = Menu.Scene.ZoneSelect;
                        Menu.SetSelection(Level.currentStage);   // 失败：光标停在本关
                        _scene = SceneTag.Menu;
                    }
                    else if (Level.gameState == Level.StateScore && Level.ScoreScreenReady &&
                        (InputManager.Instance.Pressed(4) || InputManager.Instance.Pressed(6)))
                    {
                        // 通关演出(state 17) → 分数统计(state 21) → 确认后回选关。
                        // ScoreScreenReady 保证滑入完成前不吃按键，避免刚进窗口就被同帧确认带走。
                        SaveData.Save();
                        if (Level.currentStage == 15 && StoryCutscene.Enabled)
                        {
                            // 8-2(最终关)通关 → 播放结局剧情（Java advanceToNextStage: currentStage==15 → state37）。
                            StoryCutscene.StartEnding();
                            _scene = SceneTag.Story;
                        }
                        else
                        {
                            Menu.Current = Menu.Scene.ZoneSelect;   // 回到本大关的小关选择
                            Menu.SelectNextPlayable(Level.currentStage);   // 通关：光标移到下一个可玩关卡
                            _scene = SceneTag.Menu;
                        }
                    }
                }
            }

            InputManager.Instance.Update();
        }

        private void PollKeyboard()
        {
            for (int i = 0; i < KeyMap.Length; ++i)
            {
                bool down = false;
                var keys = KeyMap[i];
                for (int k = 0; k < keys.Length; ++k)
                {
                    if (Input.IsPhysicalKeyPressed(keys[k])) { down = true; break; }
                }
                bool edge = down && !_keyDown[i];
                if (edge) InputManager.Instance.OnKeyPress(i);
                else if (!down && _keyDown[i]) InputManager.Instance.OnKeyRelease(i);
                _keyDown[i] = down;
                _keyEdge[i] = edge;
            }
        }

        public override void _Draw()
        {
            // 真机首帧视口尺寸还没报上来时，引擎 stretch 仍是单位矩阵，整个 360x640
            // 画布会贴在左上角（随后才被拉到中间）。这段窗口内先不绘制，避免错位闪烁。
            // 最多只影响 30 帧（约 0.5s），之后无条件绘制，不会因判断失误导致永久黑屏。
            if (_scaleGuardFrames > 0 && !IsViewportScaleReady())
            {
                return;
            }

            _drawList.Clear();
            _gfx.ResetClip();

            switch (_scene)
            {
                case SceneTag.Intro:
                    Intro.Draw(_gfx);
                    break;
                case SceneTag.Story:
                    StoryCutscene.Draw(_gfx);
                    break;
                case SceneTag.Menu:
                    Menu.Draw(_gfx);
                    break;
                default:
                    Level.Draw(_gfx);
                    if (_paused)
                    {
                        Menu.DrawPause(_gfx);
                    }
                    else if (Level.IntroFrames <= 0 && Level.InGameplay)
                    {
                        // 原版关卡进行中(state 14/15/18)不画底部软键，而是画 6 个屏幕虚拟按键：
                        // 左/右方向、跳跃、顶部暂停、左右辅助键（GameCanvas.java:2368/2373/2810）。
                        // 进关开场标题、通关演出、分数统计窗口由 Level 自己画软键提示。
                        TouchControls.Draw(_gfx);
                    }
                    break;
            }

            // p5.png 五键只在非「关卡进行中」显示：菜单/开场/剧情/暂停/结算可见，
            // 真正玩关卡时隐藏（那时用的是关卡内的 6 个虚拟键）。
            if (!(_scene == SceneTag.Level && !_paused && Level.InGameplay))
            {
                TouchControls.DrawP5MenuKeys(_gfx);
            }

            _drawList.Flush(this, _font);
        }
    }
}
