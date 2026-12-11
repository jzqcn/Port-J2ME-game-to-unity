using Godot;

namespace Xiyangyang.Core
{
    /// <summary>
    /// 关卡运行时（对应 java_layer GameCanvas 的 state 13 / 14 / 15 部分）。
    ///
    /// M4a 范围：关卡加载（地图 + enemy_N.bin 生成物件 + 角色 + 相机）、主循环、跳跃/落地、
    /// 吃勋章计分、到终点判定。BOSS(18)、结算画面(17)、死亡(20) 等后续里程碑再补。
    /// </summary>
    public static class Level
    {
        public const int StatePlay = 14;
        public const int StateGoal = 15;
        /// <summary>原版 state 17：通关演出（大关名/上下篇/通关/新纪录 + 角色大笑）。</summary>
        public const int StateComplete = 17;
        public const int StateDeath = 20;
        public const int StateBoss = 18;      // 原版 BOSS 战状态
        public const int StateGameOver = 21; // 没命了，回主菜单
        /// <summary>原版 state 21「分数统计」窗口。21 已被 StateGameOver 占用，这里另取一个内部编号。</summary>
        public const int StateScore = 22;

        /// <summary>只有这几种状态属于正在操作角色的关卡进行中（触摸走虚拟方向键、画 TouchControls）。</summary>
        public static bool InGameplay => gameState == StatePlay || gameState == StateBoss || gameState == StateGoal;
        /// <summary>分数统计窗口滑入完成后才允许按确认键离开，避免同一帧连跳两步。</summary>
        public static bool ScoreScreenReady => _scoreSlide <= 0;

        public static bool RequestExitToMenu;

        // ---- 结算：通关演出(state 17) → 分数统计(state 21) ----
        private static Texture2D _bmfMain;       // bmf1 主位图字（分数统计窗口用）
        private static int _scoreSlide;          // 分数统计窗口滑入偏移
        private static bool _isNewRecord;        // 本次通关是否刷新了本关最高分
        private static bool _laughPlayed;        // 角色大笑每次通关只播一次

        public static Boss boss;
        private static bool bossSpawned;

        // ---- 吃道具时的"特技横幅"动画（big.dat + big<角色>_0..3.png，11 帧轮播）----
        private static SpriteAnimator _bigAnim;
        private static int _bigBannerTimer;

        // ---- 死亡画面：failed.dat + failed.png 图片动画（Java animator3 / state 20）----
        private static SpriteAnimator _failedAnim;
        private static bool _deathSoundPlayed;   // 每次掉出屏幕只播一次 die.ogg
        private static bool _missionStartActive; // 进关前奏 missionstart.ogg 尚未被关卡 BGM 顶掉

        /// <summary>BOSS 出场全屏红黑闪烁的剩余逻辑帧（对应 Java isGameRunning 的 24 帧窗口）。</summary>
        private static int _bossFlashFrames;

        public static int gameState = StatePlay;
        public static int currentStage;
        public static int frameCounter;
        public static int scrollOffset;

        /// <summary>
        /// 进关开场标题（对应 Java state 13）：用 bmf2 位图字画「大关名 + 上篇/下篇」，
        /// 期间冻结关卡逻辑。按确认键立即开始，或 60 逻辑帧（约 3.6 秒）后自动开始。
        /// </summary>
        public const int IntroFrameCount = 60;
        public static int IntroFrames;

        public const int MaxProjectiles = 300;
        public static readonly Projectile[] projectiles = new Projectile[MaxProjectiles];
        public static Projectile currentProjectile;
        public static Projectile nearestProjectile;

        // 效果贴图（对应 GameCanvas.imgEffects）
        public static readonly Texture2D[] imgEffects = new Texture2D[19];

        public static Texture2D imgBg2;
        public static Texture2D imgBg3;
        public static Texture2D imgBg4;
        public static Texture2D imgBg5;
        public static Texture2D imgBg6;
        public static Texture2D imgPlatform;
        public static Texture2D imgBitmapFont;
        public static Texture2D imgFontDigits;
        public static Texture2D imgBossSprite;
        public static Texture2D imgEffect1;      // e4_1：奖励箱/花丛被踩时的特效
        public static Texture2D imgPlayerSprite; // 7_1：吃饼干时炸开的星星特效(102x174=3帧)
        public static Texture2D imgFontDigitsX;  // bar0：右侧高度进度条的轨道贴图(17x300)
        public static Texture2D imgBar2;         // bar2：进度条滑块(10x17)
        public static Texture2D imgBar1;         // bar1：顶部变身道具时长条(180x39)
        public static Texture2D imgBar3;         // bar3：BOSS 血条左侧的图标
        public static Texture2D imgMenuBg;       // p6：变身进度条上的游标(23x23)
        public static Texture2D imgGround;
        public static Texture2D imgCloud;
        public static Texture2D imgViewBg;

        // 位图字体 bmf2（大关名/上篇下篇）与潇洒哥头像 p4，LoadStage 时缓存，避免每帧 LoadPng
        private static Texture2D _bmfExtra;
        private static Texture2D _charTitleBg;

        public static bool isLoaded;
        public static string statusText = "";

        // ---- 收集特效（吃饼干时炸开的饼干屑，复用 LeafParticle + imgBossSprite=7bb）----
        private sealed class Crumb
        {
            public LeafParticle Particle;
            public int Age;
        }

        private static readonly System.Collections.Generic.List<Crumb> Crumbs =
            new System.Collections.Generic.List<Crumb>();

        public static void SpawnCrumbs(int screenX, int screenY, int count)
        {
            for (int i = 0; i < count; ++i)
            {
                Crumbs.Add(new Crumb { Particle = new LeafParticle(screenX, screenY), Age = 0 });
            }
        }

        private static void UpdateCrumbs()
        {
            for (int i = Crumbs.Count - 1; i >= 0; --i)
            {
                Crumbs[i].Particle.Update();
                ++Crumbs[i].Age;
                int[] pos = Crumbs[i].Particle.GetPosition();
                if (Crumbs[i].Age > 40 || pos[1] > GameConfig.ScreenHeight + 30)
                {
                    Crumbs.RemoveAt(i);
                }
            }
        }

        private static void DrawCrumbs(Graphics g)
        {
            for (int i = 0; i < Crumbs.Count; ++i)
            {
                Crumbs[i].Particle.Draw(g);
            }
        }

        // 定点世界坐标 -> 屏幕坐标（和原版完全一致）
        public static int WorldToScreenX(int worldPos) => worldPos * GameConfig.ScreenWidth >> 7;

        public static int WorldToScreenYScale(int worldPos) => worldPos * GameConfig.ScreenHeight >> 7;

        public static int WorldToScreenY(int y) => y - scrollOffset;

        public static void ChangeState(int state)
        {
            gameState = state;
            stateFrame = 0;
            if (state == StateDeath || state == StateGameOver)
            {
                // Java updateDeathScreen():4192 第一帧：animator3.setDirection(0) +
                // setNoLoop(true)，之后每逻辑帧 tick()，paint case 20 用
                // animator3.draw(g,0,0) 画"失败"图片动画（不是文字）。
                if (_failedAnim != null)
                {
                    _failedAnim.SetDirection(0);
                    _failedAnim.SetNoLoop(true);
                    _failedAnim.SetVisible(true);
                }
            }
            // 死亡音效不在这里播：Java playStageBgm():3722 是角色进入 state 12
            // （掉出屏幕底部）时播 die.mid，见 UpdateStageBgm()。
        }

        public static int stateFrame;

        public static Projectile FindProjectileByTargetX(int targetX)
        {
            for (int i = 0; i < projectiles.Length; ++i)
            {
                if (projectiles[i] == null || projectiles[i].targetX != targetX) continue;
                return projectiles[i];
            }
            return null;
        }

        /// <summary>
        /// 对应原版 GameCanvas case 13 的关卡初始化。
        /// resetCheckpoint=true（从菜单/剧情/暂停重开）→ 回关卡起点(currentLevel=-1)；
        /// resetCheckpoint=false（死亡后还有命重开）→ 保留踩过的 checkpoint(-2/-3)，
        /// 在原版里 state20→13 不会重置 Player.currentLevel，所以复活在旗杆/平台处。
        /// </summary>
        public static bool LoadStage(int stage, bool resetCheckpoint = true)
        {
            currentStage = stage;
            gameState = StatePlay;
            stateFrame = 0;
            isLoaded = false;
            _scoreSlide = 0;
            _isNewRecord = false;
            _laughPlayed = false;

            // 1) 地图 —— 严格按 Java GameCanvas.java:1210-1314 的 switch(currentStage) 逐关映射。
            // 原实现用 idx = stage/2 索引 5 项数组，stage>=10 越界钳制到 0 加载 stage_0.bin，
            // 导致 6-1(stage 10) 起点(worldY=2800→屏幕Y=14000) 被算到屏幕外、摔死。
            string mapFile;
            string tilesetFile;
            int javaTotalBase;
            switch (stage)
            {
                case 0: case 1: case 2: case 3:
                    mapFile = "stage_0.bin"; tilesetFile = "stage_0"; javaTotalBase = 2880; break;
                case 4:
                    mapFile = "stage_2_0.bin"; tilesetFile = "stage_2"; javaTotalBase = 2976; break;
                case 5:
                    mapFile = "stage_2_1.bin"; tilesetFile = "stage_2"; javaTotalBase = 2976; break;
                case 6:
                    mapFile = "stage_3_0.bin"; tilesetFile = "stage_3"; javaTotalBase = 2976; break;
                case 7:
                    mapFile = "stage_3_1.bin"; tilesetFile = "stage_3"; javaTotalBase = 2976; break;
                case 8:
                    mapFile = "stage_4_0.bin"; tilesetFile = "stage_4"; javaTotalBase = 3200; break;
                case 9: case 10: case 11:
                    // 原版 case10/11 只 reset 不 load，沿用 stage9 的 stage_4_1.bin 数据
                    mapFile = "stage_4_1.bin"; tilesetFile = "stage_4";
                    javaTotalBase = stage >= 10 ? 3520 : 3200; break;
                case 12: case 13: case 14: case 15:
                    // 原版 case14/15 只 reset 不 load，沿用 stage13 的 stage_6.bin 数据
                    mapFile = "stage_6.bin"; tilesetFile = "stage_6";
                    javaTotalBase = stage >= 14 ? 3840 : 3680; break;
                default:
                    mapFile = "stage_0.bin"; tilesetFile = "stage_0"; javaTotalBase = 2880; break;
            }

            StageMap.Reset();
            StageMap.SetTilesetImage(GameRenderer.LoadPng(tilesetFile));
            if (!StageMap.Load(mapFile))
            {
                statusText = "地图加载失败: " + mapFile;
                return false;
            }
            // 原版 totalTilesPerRow 是按大关独立设定的常量(×screenHeight/320)，
            // 不是从 bin 的行数算出来的。stage10(6-1) 必须是 3520*2=7040，
            // 起点 screenY = 2800*5 - (2*7040-640) = 560，正好落在屏幕内。
            StageMap.TotalTilesPerRow = javaTotalBase * GameConfig.ScreenHeight / 320;
            StageMap.SetViewport(GameConfig.ScreenWidth, GameConfig.ScreenHeight);
            StageMap.ScrollX = 0;

            // 2) 效果贴图
            LoadStageEffects(stage);

            // 3) 角色
            Player.spriteImage = GameRenderer.LoadPng("c" + Player.characterIndex);
            Player.isAlive = true;

            // 吃道具时的特技横幅：big<角色>_0..3.png + big.dat
            LoadBigBanner();
            // 死亡画面：failed.png + failed.dat（每次重开都重新加载，动画从第 0 帧开始）
            LoadFailedAnim();
            _deathSoundPlayed = false;

            // 4) 从 enemy_N.bin 生成物件
            if (!LoadEnemies(stage))
            {
                statusText = "enemy_" + stage + ".bin 加载失败";
                return false;
            }

            // 5) 找到"复活点"物件，把角色放上去（原版: findProjectileByTargetX(Player.currentLevel)）
            // 死亡重开(resetCheckpoint=false)时保留玩家踩过的 checkpoint(currentLevel=-2/-3)，
            // 于是复活在旗杆/平台处而不是关卡起点。只有真正新开一关才回起点(-1)。
            if (resetCheckpoint) Player.currentLevel = -1;
            var start = FindProjectileByTargetX(Player.currentLevel);
            if (start != null)
            {
                // 现在的位置正好
                Player.Init(0, 1, start.worldX+2, start.worldY);
            }
            else
            {
     
                Player.currentLevel = -1;
                var fallback = FindProjectileByTargetX(-1);
                if (fallback != null) Player.Init(0, 1, fallback.worldX+2, fallback.worldY);
      
                else Player.Init(0, 1, 64, 0);
            }

            currentProjectile = FindProjectileByTargetX(-5);
            nearestProjectile = FindProjectileByTargetX(-4);

            // 6) 相机初始位置：原版按 Player.currentLevel 决定（-1 = 关卡起点，镜头贴到地图底部）
            if (Player.currentLevel == -1)
            {
                scrollOffset = 2 * StageMap.TotalTilesPerRow - GameConfig.ScreenHeight;
            }
            else if (Player.currentLevel == -2 || Player.currentLevel == -3)
            {
                scrollOffset = WorldToScreenYScale(Player.worldY) - GameConfig.ScreenHeight * 9 / 10;
            }
            else
            {
                scrollOffset = WorldToScreenYScale(Player.worldY) - GameConfig.ScreenHeight * 41 / 100;
            }
            if (scrollOffset < 0) scrollOffset = 0;

            // 关键：先同步角色的屏幕坐标，否则 UpdateCameraScroll 会拿上一关的旧坐标
            // 把镜头一路拉到地图顶部（表现为"一开局就显示在顶部"）
            Player.screenYRaw = WorldToScreenYScale(Player.worldY);
            Player.screenX = WorldToScreenX(Player.worldX);
            Player.screenY = Player.screenYRaw - scrollOffset;
            UpdateCameraScroll();

            // 进关时保证有命可玩（否则一进关卡就是"失败"）
            if (Player.lives <= 0) Player.ResetLives();

            isLoaded = true;
            IntroFrames = IntroFrameCount;
            statusText = $"stage {stage} 物件 {CountProjectiles()} 起点({Player.worldX},{Player.worldY})";
            GD.Print("[Level] " + statusText);

            // 进关音乐链（Java GameCanvas.java:1385 的 state 13 加载完成 + state 14 的 playStageBgm）：
            //   state 13（开场标题期间）播 soundIds[12] = missionstart.mid 一次；
            //   按确认进 state 14 后，playStageBgm() 每帧 playSound(关卡BGM, -1)，
            //   Java 的 playSound() 会先 stopCurrentSound() 打断还没放完的前奏。
            // 之前这里直接把关卡 BGM 循环起来，既没有前奏，UpdateStageBgm() 又会每帧
            // 把 BGM 拉回来；现在标题期间只放前奏，标题结束由 UpdateStageBgm() 接上关卡 BGM。
            SoundManager.StopCurrentSound();      // 停菜单 BGM / 上一关残留
            SoundManager.StopSfx(12);             // 重开时清掉上一次没放完的前奏
            SoundManager.PlaySound(12, 1);        // missionstart.ogg（单次）
            _missionStartActive = true;

            // BOSS 关：奇数关有 BOSS，但要等玩家爬到顶部 BOSS 区（worldY<=260）才出现。
            // 数据核对：BOSS 关的起点标记 worldY≈2294/2367/2798，终点标记 worldY=112，
            // BOSS 本体在 worldY≈-10~32，所以不能在关卡一开始就生成。
            boss = null;
            bossSpawned = false;
            return true;
        }

        private static int CountProjectiles()
        {
            int n = 0;
            for (int i = 0; i < projectiles.Length; ++i)
            {
                if (projectiles[i] != null) ++n;
            }
            return n;
        }

        private static void LoadStageEffects(int stage)
        {
            // 对应原版 loadStageEffects 的 stage 分支（M4b 只处理第一组关，其它回退同一套）
            string prefix = stage <= 1 ? "0" : stage <= 3 ? "1" : stage <= 5 ? "2" : stage <= 7 ? "3" : stage <= 9 ? "4" : stage <= 11 ? "5" : "6";
            imgEffects[0] = GameRenderer.LoadPng(prefix + "_0");
            imgEffects[1] = GameRenderer.LoadPng(prefix + "_1");
            imgEffects[2] = GameRenderer.LoadPng(prefix + "_2");
            imgEffects[3] = GameRenderer.LoadPng("3");
            imgEffects[4] = GameRenderer.LoadPng("4");
            imgEffects[5] = GameRenderer.LoadPng("5");
            imgEffects[6] = GameRenderer.LoadPng("6");

            // 勋章/饼干的贴图（原版 imgEffects[7]）：0-3关=7b, 10-11=7c, 12-13=7d, 14-15=7e, 其它=7a
            string medalName;
            string leafName;
            if (stage <= 3) { medalName = "7b"; leafName = "7bb"; }
            else if (stage == 10 || stage == 11) { medalName = "7c"; leafName = "7cc"; }
            else if (stage == 12 || stage == 13) { medalName = "7d"; leafName = "7dd"; }
            else if (stage == 14 || stage == 15) { medalName = "7e"; leafName = "7ee"; }
            else { medalName = "7a"; leafName = "7aa"; }
            imgEffects[7] = GameRenderer.LoadPng(medalName);

            imgEffects[8] = GameRenderer.LoadPng("8");
            imgEffects[9] = GameRenderer.LoadPng("9");
            imgEffects[10] = GameRenderer.LoadPng("e0");
            imgEffects[11] = GameRenderer.LoadPng("e1");
            imgEffects[12] = GameRenderer.LoadPng("e2");
            imgEffects[13] = GameRenderer.LoadPng("e3");
            imgEffects[14] = GameRenderer.LoadPng("e4");
            imgEffects[15] = GameRenderer.LoadPng("e5");
            imgEffects[16] = GameRenderer.LoadPng("e6");
            imgEffects[17] = GameRenderer.LoadPng("flower");
            imgEffects[18] = GameRenderer.LoadPng("warn");

            imgBg2 ??= GameRenderer.LoadPng("p26");
            imgBg3 ??= GameRenderer.LoadPng("p27");
            imgBg4 ??= GameRenderer.LoadPng("p28");
            imgBg5 ??= GameRenderer.LoadPng("p29");
            imgBg6 ??= GameRenderer.LoadPng("p30");
            imgPlatform ??= GameRenderer.LoadPng("p5");
            imgBitmapFont ??= GameRenderer.LoadPng("bmf4");
            imgFontDigits ??= GameRenderer.LoadPng("bmf3");
            imgEffect1 ??= GameRenderer.LoadPng("e4_1");
            imgPlayerSprite ??= GameRenderer.LoadPng("7_1");
            imgFontDigitsX ??= GameRenderer.LoadPng("bar0");
            imgBar2 ??= GameRenderer.LoadPng("bar2");
            imgBar1 ??= GameRenderer.LoadPng("bar1");
            imgBar3 ??= GameRenderer.LoadPng("bar3");
            imgMenuBg ??= GameRenderer.LoadPng("p6");
            _bmfExtra ??= GameRenderer.LoadPng("bmf2");
            _bmfMain ??= GameRenderer.LoadPng("bmf1");   // 分数统计窗口的主位图字(9 列 x 20px)
            _charTitleBg ??= GameRenderer.LoadPng("p4");

            // 受击落叶用的贴图：0-3关=7bb, 10-11=7cc, 12-13=7dd, 14-15=7ee, 其它=7aa
            imgBossSprite = GameRenderer.LoadPng(leafName);
            // 关卡背景（视差天空/远山/花丛），原版 imgViewBg = "view_" + currentStage/2
            imgViewBg = GameRenderer.LoadPng("view_" + (stage / 2));
        }

        private static bool LoadEnemies(int stage)
        {
            for (int i = 0; i < projectiles.Length; ++i) projectiles[i] = null;

            string name = "enemy_" + stage + ".bin";
            string full = GameConfig.ResourcePath + name;
            if (!ResourceLoader.Exists(full) && !FileAccess.FileExists(full))
            {
                GD.PrintErr("[Level] 找不到 " + name);
                return false;
            }

            using var f = FileAccess.Open(full, FileAccess.ModeFlags.Read);
            if (f == null) return false;
            var bytes = f.GetBuffer((long)f.GetLength());
            var r = new DatReader(bytes);

            int count = r.ReadInt();
            if (count > projectiles.Length) count = projectiles.Length;
            for (int i = 0; i < count; ++i)
            {
                short x = r.ReadShort();
                short y = r.ReadShort();
                sbyte type = r.ReadByteSigned();
                short speed = r.ReadShort();
                projectiles[i] = new Projectile(x, y, type, speed, EffectForType(type));
            }
            return true;
        }

        private static Texture2D EffectForType(int type)
        {
            if (type >= 0 && type < imgEffects.Length) return imgEffects[type];
            return null;
        }

        /// <summary>
        /// 加载吃道具时的特技横幅动画（原版 loadBigAnim）：big.dat + big<角色>_0..3.png。
        /// big.dat 里只有 1 条动画、11 帧，逐帧显示"二段跳/三段跳/…"这类特技名称。
        /// </summary>
        private static void LoadBigBanner()
        {
            _bigAnim = null;
            _bigBannerTimer = 0;

            var data = new SpriteData();
            if (!data.Load("big.dat", new[] { 0 }, new int[0])) return;

            var images = new Texture2D[4];
            for (int i = 0; i < images.Length; ++i)
            {
                images[i] = GameRenderer.LoadPng("big" + Player.characterIndex + "_" + i);
                data.SetImage(i, images[i]);
            }

            _bigAnim = new SpriteAnimator(data);
            _bigAnim.SetImages(images);
            _bigAnim.SetDirection(0);
            _bigAnim.SetNoLoop(true);
            _bigAnim.SetVisible(false);
        }

        /// <summary>
        /// 加载"失败"图片动画（Java GameCanvas.java:646-652）：
        /// failed.dat + failed.png，1 张图、若干帧，animator3 在 state 20 里
        /// draw(g, 0, 0) 并每逻辑帧 tick()。之前用 DrawTextWithShadow 画"失败…"
        /// 是移植时偷懒的占位，与原版不符。
        /// </summary>
        private static void LoadFailedAnim()
        {
            _failedAnim = null;
            var data = new SpriteData();
            if (!data.Load("failed.dat", null, new int[0]))
            {
                GD.PrintErr("[Level] failed.dat 加载失败");
                return;
            }

            // failed.dat 里只有 1 张图（Java: new Image[1]），仍按 ImageCount 兜底。
            var images = new Texture2D[data.ImageCount];
            for (int i = 0; i < images.Length; ++i)
            {
                images[i] = GameRenderer.LoadPng("failed");
                data.SetImage(i, images[i]);
            }

            _failedAnim = new SpriteAnimator(data);
            _failedAnim.SetImages(images);
            _failedAnim.SetDirection(0);
            _failedAnim.SetNoLoop(false);
            _failedAnim.SetVisible(false);
            GD.Print($"[Level] failed 动画已加载: images={data.ImageCount}, " +
                     $"actions={data.ActionCount}, frames={data.GetFrames(0, 0)?.Length ?? -1}");
        }

        /// <summary>
        /// 特技横幅显示时长：Java state 43 是 60 个逻辑帧(每帧 60ms，约 3.6 秒)，
        /// 期间 paint 每逻辑帧调一次 renderer6.tick()，动画播完就定格在最后一帧。
        /// </summary>
        private const int BigBannerFrames = 60;

        /// <summary>吃到变身道具时调用：播放特技横幅 + light 音效。</summary>
        public static void ShowBigBanner()
        {
            if (_bigAnim == null) return;
            _bigAnim.ResetFrame(0);
            _bigAnim.SetNoLoop(true);      // ResetFrame 内部会把 noLoop 关掉，所以要放在后面
            _bigAnim.SetVisible(true);
            _bigBannerTimer = 1;
            // GameConfig.SoundFiles[20] = "light.mid"，Godot 下自动加载同名的 light.ogg。
            // 之前写成 15 是 g/sound.mid（开场「是否开启音效」的提示音），所以听起来不对。
            // Java playStageBgm()：powerUpTimer>0 时 playSound(soundIds[20], -1) 循环 light.mid，
            // 是「替换」关卡 BGM，不是叠一次一次性音效（light.ogg 长达 20 秒）。
            // 这里立即切歌；之后每逻辑帧由 UpdateStageBgm() 维持，变身结束自动切回。
            SoundManager.PlaySound(20, -1);
        }

        /// <summary>
        /// 逻辑帧推进横幅动画。Java 的 renderer6.tick() 在 run() 里每 60ms 调一次；
        /// 之前把 Tick() 和计时都放在 _Draw() 里，跟着渲染帧(60fps)跑，11 帧动画
        /// 约 0.2 秒就播完，而且计时器在动画期间一直在加，导致「播完再停留」的判断
        /// 早就为真、根本没有定格 —— 这就是 big0_1.png 动画一下就结束的原因。
        /// 现在绘制只负责画，推进全部按逻辑帧走。
        /// </summary>
        private static void UpdateBigBanner()
        {
            if (_bigAnim == null || _bigBannerTimer <= 0) return;
            _bigAnim.Tick();               // noLoop：播完停在最后一帧并置 finished
            if (++_bigBannerTimer > BigBannerFrames)
            {
                _bigAnim.SetVisible(false);
                _bigBannerTimer = 0;
            }
        }

        /// <summary>
        /// BOSS 出场全屏闪红：对应 Java paint case 18 (GameCanvas.java:2741/2763) 的
        /// frameCounter % 4 前 2 帧黑、后 2 帧红交替；Java 由 isGameRunning 维持
        /// 24 个逻辑帧（updateBossStage():4116-4128，stateTimer > 24 后关闭）。
        /// </summary>
        private static void StartBossFlash()
        {
            _bossFlashFrames = 24;
        }

        private static void DrawBossFlash(Graphics g)
        {
            if (_bossFlashFrames <= 0) return;
            GameRenderer.FillScreen(g, frameCounter % 4 < 2 ? 0x000000 : 0xFF0000);
        }

        /// <summary>
        /// 1:1 对应 Java playStageBgm()(GameCanvas.java:3721)：每个逻辑帧重算「当前该播哪首 BGM」
        /// 并交给 SoundManager（同曲目自动去重，不同曲目先停旧歌再播新歌）。
        /// 优先级（1:1 对应 Java playStageBgm() 的 switch）：
        ///   掉出屏幕      → die.mid(21) 单次
        ///   变身中        → light.mid(20)
        ///   BOSS 出现后   → boss1.mid(9) 循环，直到换关
        ///   其余全部关卡  → 各大关 BGM(currentStage/2 = 0.ogg..7.ogg)
        ///
        /// 注意：boss0.mid(8) 不在这里。Java 的 playStageBgm()(GameCanvas.java:3721-3770)
        /// 只按 currentStage 选 soundIds[0..7]，从不选 8；boss0 是 BOSS 登场时
        /// 在 GameCanvas.java:1523 playSound(8,1) 播一次的音效，不是关卡 BGM。
        /// 之前这里写了「奇数关 → id=8」，导致一进奇数关就循环 boss0.ogg。
        /// 每帧决策后暂停恢复、变身结束、关卡重开都会自动纠正 BGM。
        /// </summary>
        private static void UpdateStageBgm()
        {
            // 开场标题结束（IntroFrames 归零）后第一次进入这里 = Java 的 state 13 → 14：
            // 前奏 missionstart 到此为止，接着由下面的 playStageBgm 等价逻辑起关卡 BGM。
            // 放在所有 early-return 之前，保证换关/重开时不会残留上一关的前奏。
            if (_missionStartActive)
            {
                _missionStartActive = false;
                SoundManager.StopSfx(12);
            }

            // Java playStageBgm():3722-3724：角色进入 state 12（掉出屏幕底部）
            // 时播 die.mid 一次并 return，死亡画面期间不再维持关卡 BGM。
            // 通关演出/结算窗口期间：Java 的 playSound(laugh) 已经把 BGM 停掉，
            // 这里不能再按 BOSS/关卡把 BGM 拉回来盖住大笑。
            if (gameState == StateGoal || gameState == StateComplete || gameState == StateScore) return;

            // 之前把音效挂在 ChangeState(StateDeath)，最后一命走 StateGameOver
            // 就完全没声音；而且时机也晚于"掉下去"那一刻。
            // 一次性标志是必要的：Godot 的 die.ogg 走 _sfx 通道，没有 BGM 的
            // currentSoundId 去重，每帧调用会不断从头重播、听起来像没响。
            if (Player.currentState == 12)
            {
                if (!_deathSoundPlayed)
                {
                    _deathSoundPlayed = true;
                    SoundManager.StopCurrentSound();   // 停掉关卡 / BOSS BGM
                    SoundManager.PlaySound(21, 1);     // die.ogg（单次）
                }
                return;
            }

            int id;
            if (Player.powerUpTimer > 0) id = 20;                      // light.mid 替换关卡 BGM
            else if (boss != null || bossSpawned) id = 9;                // BOSS 战 → boss1.mid 循环
            else id = Mathf.Clamp(currentStage / 2, 0, 7);               // 关卡 BGM 0.ogg..7.ogg
            SoundManager.PlaySound(id, -1);
        }

        /// <summary>横幅绘制：在 HUD 之上（原版 360 宽度下画在 (0,104)），不做任何推进。</summary>
        private static void DrawBigBanner(Graphics g)
        {
            if (_bigAnim == null || _bigBannerTimer <= 0) return;

            g.SetClip(0, 0, GameConfig.ScreenWidth, GameConfig.ScreenHeight);
            _bigAnim.Draw(g, 0, 104);
        }
        /// <summary>按关卡创建 BOSS（对应原版 state 14 里 stateFrame==23 的 switch）。</summary>
        private static Boss CreateBoss(int stage)
        {
            switch (stage)
            {
                case 1: return new Boss0BeeKing(80);    // 蜜蜂王
                case 3: return new Boss1DrakEgg(80);    // 龙蛋
                case 5: return new Boss2Frog(80);       // 巨蛙（原版在另一处创建，这里同样挂在第 3 大关）
                case 7: return new Boss3Crab(20);       // 招潮蟹
                case 9: return new Boss4Cloud(20);      // 乌云
                case 11: return new Boss5DeepSea(20);   // 深海
                case 13: return new Boss6Rabbit(20);    // 兔子王
                case 15: return new Boss7Wolf(20);      // 鸡爪山灰太狼
                default: return null;
            }
        }
        /// <summary>
        /// 对应原版 updateStageComplete() 第一帧的记账（GameCanvas.java:4043-4076）：
        /// 时间奖励分、本关总分、历史最高、累计总分、解锁标志。
        /// </summary>
        private static void CompleteStage()
        {
            // 时间奖励：剩余时间越多奖励越高（原版 scoreMultiplier=12000, extraLifeThreshold=300）
            Player.totalScore = Player.scoreMultiplier
                                - (Player.extraLifeThreshold - Player.currentStageScore) * 100;
            if (Player.totalScore < 0) Player.totalScore = 0;

            Player.displayScore = Player.comboCount + Player.totalMedals * 100 + Player.totalScore;
            _isNewRecord = Player.displayScore > GameConfig.LevelScores[currentStage];
            if (_isNewRecord) GameConfig.LevelScores[currentStage] = Player.displayScore;

            Player.comboScore = 0;
            foreach (int s in GameConfig.LevelScores) Player.comboScore += s;

            // 勋章≥50 记 2，否则记 1（原版: totalMedals >= 50 → 2）
            GameConfig.LevelUnlockFlags[currentStage] = (sbyte)(Player.totalMedals >= 50 ? 2 : 1);
            GameConfig.ClearedFlags[currentStage] = 1;   // 标记"本小关已通关"

            // 角色已改为进游戏即全部解锁，这里不再有解锁门槛；保留赋值仅为兼容旧逻辑（恒为 1）。
            if (currentStage == 1) GameConfig.TutorialFlags[1] = 1;
            else if (currentStage == 7) GameConfig.TutorialFlags[2] = 1;
            else if (currentStage == 13) GameConfig.TutorialFlags[3] = 1;

            // 解锁下一关
            int next = currentStage + 1;
            if (next < GameConfig.LevelUnlockFlags.Length && GameConfig.LevelUnlockFlags[next] == 0)
            {
                GameConfig.LevelUnlockFlags[next] = 1;
            }
            SaveData.Save();
        }

        /// <summary>
        /// 通关瞬间播放当前角色的大笑：Java updateStageComplete():4084-4099 按
        /// Player.characterIndex 播 soundIds[16..19] = laugh0..3.wav。
        /// Java 的 playSound() 会先 stopCurrentSound() 停掉 BGM，且同 id 已在播时直接 return，
        /// 所以整段演出只响一次；Godot 的 sfx 是独立通道，这里用标志等价实现。
        /// </summary>
        private static void PlayClearLaugh()
        {
            if (_laughPlayed) return;
            _laughPlayed = true;
            SoundManager.StopCurrentSound();
            SoundManager.PlaySound(16 + Mathf.Clamp(Player.characterIndex, 0, 3), 1);
        }

        /// <summary>
        /// 通关演出按确认 → 原版 state 21「分数统计」。
        /// Java updateScoreScreen() 会把 comboMultiplier 每帧 -100、stageMedals 每帧 +1，
        /// 计数动画结束后才显示「总分/累计」并允许确认；这里直接取动画终值。
        /// </summary>
        private static void OpenScoreScreen()
        {
            Player.comboMultiplier = Player.totalScore;
            Player.stageMedals = Player.totalMedals;
            // 切状态当帧就把窗口摆到屏幕右侧外，下一逻辑帧开始滑入，避免先闪一帧居中窗口
            _scoreSlide = GameConfig.ScreenWidth;
            ChangeState(StateScore);
        }

        public static void Update()
        {
            if (!isLoaded) return;

            // 开场标题（对应原版 state 13）：期间冻结关卡。
            // 注意必须放在 frameCounter/stateFrame 累加之前，否则进游戏时 stateFrame != 1，
            // StatePlay 第一帧的「角色切到弹跳态」初始化会被跳过，表现为角色站着不动。
            if (IntroFrames > 0)
            {
                --IntroFrames;
                if (InputManager.Instance.Pressed(4) || InputManager.Instance.Pressed(6)) IntroFrames = 0;
                return;
            }

            ++frameCounter;
            ++stateFrame;
            if (_bossFlashFrames > 0) --_bossFlashFrames;

            // 特技横幅按 60ms 逻辑帧推进（不能再放在 _Draw() 里跟着渲染帧跑）
            UpdateBigBanner();
            // 分数统计窗口滑入：和 Java animateSlideIn() 同一节奏，按 60ms 逻辑帧推进。
            // OpenScoreScreen() 在切状态当帧就把窗口摆到屏幕右侧外，不会先闪一帧居中。
            if (gameState == StateScore && _scoreSlide > 0)
            {
                _scoreSlide -= _scoreSlide / 3;
                if (_scoreSlide <= 5) _scoreSlide -= 3;
                if (_scoreSlide < 0) _scoreSlide = 0;
            }
            UpdateStageBgm();   // 每逻辑帧维持正确 BGM：变身/BOSS/关卡，暂停恢复后自动纠正

            // "失败"图片动画按 60ms 逻辑帧推进（Java updateDeathScreen():4207 每帧 tick），
            // 不能放进 Draw() 跟着渲染帧跑，否则一瞬间就播完。
            if (gameState == StateDeath || gameState == StateGameOver) _failedAnim?.Tick();

            switch (gameState)
            {
                case StateBoss:
                    // BOSS 战：滚动锁定，BOSS 死后恢复（原版 state 18）
                    Player.Update();
                    UpdateAllProjectiles();
                    boss?.Update();
                    if (boss != null && boss.IsFinished)
                    {
                        boss = null;
                        bossSpawned = true;
                        // Java 打败 BOSS 进 state 17 时按角色播 laugh0..3.wav，这里在击杀瞬间响
                        PlayClearLaugh();
                        // BOSS 打完就等同到达终点，直接进结算流程
                        ChangeState(StateGoal);
                    }
                    break;

                case StatePlay:
                    if (stateFrame == 1)
                    {
                        // 原版 state 14 第一帧做的事：角色从"站立(0)"切到"弹跳(1)"，
                        // 否则角色会一直停在 state 0(只有站立动画、也没有重力/移动)，看起来就是"站着不动"
                        Player.nextState = 1;
                        Player.currentStageScore = Player.extraLifeThreshold;
                        nearestProjectile = FindProjectileByTargetX(-4);
                        currentProjectile = FindProjectileByTargetX(-5);
                    }
                    Player.Update();
                    UpdateAllProjectiles();

                    // 奇数关爬到 BOSS 所在高度才生成 BOSS（BOSS 本体 worldY≈-10~32，终点线在 112，
                    // 所以取 150 才会"人到 BOSS 面前"而不是提前老远就出现）
                    if (!bossSpawned && currentStage % 2 == 1 && Player.worldY <= 150)
                    {
                        bossSpawned = true;
                        boss = CreateBoss(currentStage);
                        if (boss != null)
                        {
                            // boss0.mid(8) 是 BOSS 登场的一次性提示音，不是关卡 BGM：
                            // Java GameCanvas.java:1523 在 state 14 末尾 playSound(8,1)，
                            // 进 state 18 后 updateBossStage():4181 每帧 playSound(9,-1) 切 boss1。
                            // 绝不能放到 UpdateStageBgm() 里循环，否则一进关就响。
                            SoundManager.PlaySound(8, 1);
                            SoundManager.PlaySound(9, -1);
                            StartBossFlash();
                            ChangeState(StateBoss);
                            break;
                        }
                    }

                    // BOSS 关的"终点"就是打死 BOSS（StateBoss 里处理），这里不判普通终点，
                    // 否则会在 BOSS 还没打时直接进结算
                    if (currentStage % 2 == 0 && currentProjectile != null &&
                        Player.worldY < currentProjectile.worldY)
                    {
                        PlayClearLaugh();   // 普通关到终点同样播角色大笑（Java state 17）
                        ChangeState(StateGoal);
                    }

                    // 原版 state 14 的"自动上飞"段：越过 -4 标记、但还没到 -5 终点线时，
                    // 角色隐藏并切到 state 13 自动往上飞（画面上表现为"这里会自己飞上去吃饼干"）。
                    // 之前漏了这一段，所以角色会卡在跳不上去的地方。
                    if (nearestProjectile != null && currentProjectile != null
                        && Player.worldY < nearestProjectile.worldY
                        && Player.worldY > currentProjectile.worldY
                        && Player.isVisible)
                    {
                        Player.isVisible = false;
                        Player.nextState = 13;
                    }
                    break;

                case StateGoal:
                    // 到终点后角色继续往上跑（原版 state 15）。原版要等 90 帧（约 5.4 秒）才进结算，
                    // 手感上太慢，这里缩到 30 帧；期间按确认键可以立刻跳到结算。
                    Player.Update();
                    UpdateAllProjectiles();
                    if (stateFrame > 30 || (stateFrame > 6 && (InputManager.Instance.Pressed(4) || InputManager.Instance.Pressed(6))))
                    {
                        CompleteStage();
                        ChangeState(StateComplete);
                    }
                    break;

                case StateComplete:
                    // Java updateStageComplete():4079 按确认键 → state 21「分数统计」窗口。
                    // stateFrame>2 防止「StateGoal 里按确认跳过上飞」的同一帧按键连跳两步。
                    if (stateFrame > 2 && (InputManager.Instance.Pressed(4) || InputManager.Instance.Pressed(6)))
                    {
                        OpenScoreScreen();
                    }
                    break;

                case StateScore:
                    // 离开结算窗口由 Game.cs 处理（回选关界面）；滑入完成前 ScoreScreenReady=false。
                    break;

                case StateDeath:
                    // Java updateDeathScreen():4197：failed 动画播完(animator3.isFinished())
                    // 就重开本关；保留按确认键立即重开，加帧数兜底防资源异常卡死。
                    // 关键：resetCheckpoint=false —— 原版 state20→13 不清 Player.currentLevel，
                    // 踩过旗杆/平台(checkpoint)后就地复活，而不是每次都回关卡起点。
                    if ((_failedAnim != null && _failedAnim.IsFinished())
                        || stateFrame > 180
                        || InputManager.Instance.Pressed(4) || InputManager.Instance.Pressed(6))
                    {
                        LoadStage(currentStage, resetCheckpoint: false);
                    }
                    break;

                case StateGameOver:
                    // 没命了：显示"失败"，确认后回选关界面
                    if (stateFrame > 30 && (InputManager.Instance.Pressed(4) || InputManager.Instance.Pressed(6)))
                    {
                        Player.ResetLives();
                        RequestExitToMenu = true;
                    }
                    break;            }

            UpdateCameraScroll();
            UpdateCrumbs();
        }

        public static void UpdateAllProjectiles()
        {
            for (int i = 0; i < projectiles.Length; ++i)
            {
                if (projectiles[i] == null) continue;
                projectiles[i].Update();
            }
        }

        /// <summary>相机滚动（原版 updateCameraScroll 逐行移植）。</summary>
        public static void UpdateCameraScroll()
        {
            if (Player.screenY < GameConfig.ScreenHeight * 41 / 100 &&
                scrollOffset > Player.screenYRaw - GameConfig.ScreenHeight * 41 / 100)
            {
                scrollOffset = Player.screenYRaw - GameConfig.ScreenHeight * 41 / 100;
                if (scrollOffset < 0) scrollOffset = 0;
            }

            int total = StageMap.TotalTilesPerRow;
            int scrollY = scrollOffset - total + ((total << 1) - GameConfig.ScreenHeight - scrollOffset) / 2;
            if (scrollY < 0) scrollY = 0;
            StageMap.ScrollY = scrollY;
        }

        public static void Draw(Graphics g)
        {
            if (!isLoaded) return;

            // 原版 drawGameHud: fillScreen(0xFFFFFF) -> drawStageBackground -> 地图 -> 物件 -> 角色
            GameRenderer.FillScreen(g, 0xFFFFFF);
            DrawStageBackground(g);

            g.ResetClip();
            StageMap.DrawBackground(g, 0, StageMap.ScrollY);

            // BOSS 出场全屏红黑闪烁：盖住背景，但物件/BOSS/角色照常画在上面（和 Java paint case18 一致）
            DrawBossFlash(g);

            for (int i = 0; i < projectiles.Length; ++i)
            {
                if (projectiles[i] == null) continue;
                projectiles[i].Draw(g);
            }

            // 原版 GameCanvas.paint case18 的顺序：BOSS 的 drawWithHpBar/drawTeleportEffect
            // (case 2745/2773/2777...) 都在 Player.draw(line 2800) 之前调用，角色画在最前面。
            // 之前这里先画 Player 再画 boss，导致角色与 Boss2Frog 重合时被 Boss 盖住。
            boss?.Draw(g);

            Player.Draw(g);

            DrawCrumbs(g);

            for (int i = 0; i < projectiles.Length; ++i)
            {
                if (projectiles[i] == null) continue;
                projectiles[i].DrawShadow(g);
            }

            // HUD（简化版：关卡/生命/勋章/连击）
            DrawHud(g);

            // 右侧高度进度条
            DrawScrollBar(g);

            // 顶部变身道具时长条
            DrawPowerUpBar(g);

            // 吃道具时的特技横幅（最上层）
            DrawBigBanner(g);

            // 终点提示
            if (gameState == StateGoal)
            {
                /*GameRenderer.DrawTextWithShadow(g, "GOAL! 到达终点", GameConfig.ScreenWidth / 2, 120,
                    0xFFFF00, 0x000000, Graphics.TOP | Graphics.HCENTER); */
            }

            // 通关演出（原版 paint case 17）→ 分数统计窗口（原版 paint case 21）
            if (gameState == StateComplete) DrawStageClear(g);
            if (gameState == StateScore) DrawScoreScreen(g);

            if (gameState == StateDeath || gameState == StateGameOver)
            {
                // Java paint case 20(`:2827`)：animator3.draw(g, 0, 0) ——
                // failed.dat + failed.png 的"失败"图片动画，取代移植时临时写的文字。
                g.SetClip(0, 0, GameConfig.ScreenWidth, GameConfig.ScreenHeight);
                _failedAnim?.Draw(g, 0, 0);
            }

            // 进关开场标题（原版 state 13）叠在最上层：大关名 + 上篇/下篇 + 软键
            if (IntroFrames > 0) DrawStageIntro(g);
        }

        /// <summary>对应原版 drawStageBackground：视差背景图（天空/远山/花丛）。</summary>
        private static void DrawStageBackground(Graphics g)
        {
            if (imgViewBg == null) return;

            int total = StageMap.TotalTilesPerRow;
            int bgOffsetY = (420 - GameConfig.ScreenHeight) * (total - GameConfig.ScreenHeight - StageMap.ScrollY)
                            / Mathf.Max(1, total - GameConfig.ScreenHeight);
            if (bgOffsetY > 420 - GameConfig.ScreenHeight) bgOffsetY = 420 - GameConfig.ScreenHeight;

            int y = GameConfig.ScreenHeight - 420 + bgOffsetY;
            switch (currentStage)
            {
                case 0:
                case 1:
                    GameRenderer.DrawImageTopLeft(g, imgViewBg,
                        GameConfig.ScreenWidth - imgViewBg.GetWidth(), y);
                    break;

                case 7:
                    GameRenderer.DrawImageTopLeft(g, imgViewBg, 0, y);
                    GameRenderer.DrawImageTopLeft(g, imgViewBg, imgViewBg.GetWidth(), y);
                    GameRenderer.DrawImageTopLeft(g, imgViewBg, 2 * imgViewBg.GetWidth(), y);
                    break;

                case 2:
                case 3:
                case 4:
                case 5:
                case 6:
                case 8:
                case 9:
                case 10:
                case 11:
                case 12:
                case 13:
                case 14:
                case 15:
                    GameRenderer.DrawImageTopLeft(g, imgViewBg, 0, y);
                    break;

                default:
                    GameRenderer.DrawImageTopLeft(g, imgViewBg,
                        GameConfig.ScreenWidth - imgViewBg.GetWidth(), y);
                    break;
            }
        }

        /// <summary>对应原版 drawGameHud 里的顶部变身道具时长条（imgBar1 + imgMenuBg 游标）。</summary>
        private static void DrawPowerUpBar(Graphics g)
        {
            if (Player.powerUpTimer <= 0) return;

            if (imgBar1 != null)
            {
                int barWidth = imgBar1.GetWidth();                 // 180
                int x = (GameConfig.ScreenWidth - barWidth) / 2;   // 90
                GameRenderer.DrawImageRegion(g, imgBar1, x, 10, 0, 0, barWidth, 14);

                // 剩余时间不足时闪烁（原版: <32 帧 且 %4<2 时再叠一层 25 起始的帧）
                if (Player.powerUpTimer < 32 && Player.powerUpTimer % 4 < 2)
                {
                    GameRenderer.DrawImageRegion(g, imgBar1, x, 10, 0, 25, barWidth, 14);
                }

                // 进度填充(15 起始那条高 5)
                GameRenderer.DrawImageRegion(g, imgBar1, x, 15, 0, 15,
                    barWidth * Player.powerUpTimer / 160, 5);

                // 游标
                if (imgMenuBg != null)
                {
                    int cursorX = (GameConfig.ScreenWidth >> 2) + 1
                                  + ((GameConfig.ScreenWidth >> 1) - 2) * Player.powerUpTimer / 160;
                    GameRenderer.DrawImageTopLeft(g, imgMenuBg, cursorX, 11);
                }
            }
            else
            {
                // 没有条贴图时的兜底：一条橙色进度条
                int w = GameConfig.ScreenWidth >> 1;
                int x = (GameConfig.ScreenWidth - w) / 2;
                g.SetClip(0, 0, GameConfig.ScreenWidth, GameConfig.ScreenHeight);
                g.SetColor(0x000000);
                g.FillRect(x - 1, 9, w + 2, 12);
                g.SetColor(0xFF8800);
                g.FillRect(x, 10, w * Player.powerUpTimer / 160, 10);
            }
        }

        /// <summary>对应原版 drawScrollBar：右侧"爬升高度"进度条。</summary>
        private static void DrawScrollBar(Graphics g)
        {
            int total = StageMap.TotalTilesPerRow;
            int denom = Mathf.Max(1, total - GameConfig.ScreenHeight);
            int progress = total - GameConfig.ScreenHeight - StageMap.ScrollY;

            if (imgFontDigitsX != null && imgBar2 != null)
            {
                int trackH = imgFontDigitsX.GetHeight();              // bar0 = 17x300
                int scrollX = GameConfig.ScreenWidth - 13;
                int scrollY = (GameConfig.ScreenHeight - trackH) / 2;
                int indicatorH = trackH * progress / denom;

                // 轨道（底图 + 右半段）+ 已爬升部分的遮罩
                GameRenderer.DrawImageRegion(g, imgFontDigitsX, scrollX, scrollY, 0, 0, 12, trackH);
                GameRenderer.DrawImageRegion(g, imgFontDigitsX, scrollX + 4, scrollY, 13, 0, 4, trackH);
                GameRenderer.DrawImageRegion(g, imgFontDigitsX, scrollX, scrollY, 0, 0, 12,
                    Mathf.Max(0, trackH - indicatorH));

                // 滑块
                GameRenderer.DrawImageTopLeft(g, imgBar2, scrollX - imgBar2.GetWidth(),
                    scrollY + trackH - indicatorH - imgBar2.GetHeight() / 2 - 3);
                return;
            }

            // 没有贴图时的兜底：红底 + 黄条
            int trackX = GameConfig.ScreenWidth - 8;
            int trackTop = GameConfig.ScreenHeight >> 2;
            int th = GameConfig.ScreenHeight >> 1;
            int ih = th * progress / denom;

            g.SetClip(trackX, trackTop, 4, th + 1);
            g.SetColor(0xFF0000);
            g.FillRect(trackX + 1, trackTop, 2, th);
            g.SetColor(0xFFFF00);
            g.FillRect(trackX + 1, trackTop + th - ih, 2, ih);
            g.SetColor(0);
            g.DrawLine(trackX, trackTop, trackX + 3, trackTop);
            g.DrawLine(trackX, trackTop + th, trackX + 3, trackTop + th);
            g.ResetClip();
            GameRenderer.DrawArrow(g, GameConfig.ScreenWidth - 14, trackTop + th - ih, 0, 3, 6);
            GameRenderer.DrawArrow(g, GameConfig.ScreenWidth - 15, trackTop + th - ih, 0xFF6633, 3, 4);
        }

        /// <summary>
        /// 关卡 HUD：1:1 对齐 Java drawGameHud 的四段（GameCanvas.java:5191-5195），
        /// 全部用位图字体/图标贴图，不再用调试文字。
        ///   drawMedalCount  → 左上勋章图标 + 数字
        ///   drawCharacterHud→ 左侧角色头像 + 剩余命数
        ///   drawStageTimer  → 右上计时
        ///   drawComboCount  → 右上连击
        /// </summary>
        private static void DrawHud(Graphics g)
        {
            var digits = GameStrings.CharSetDigits;
            int w = GameConfig.ScreenWidth;

            // 1) 勋章（饼干）图标 + 数字：360 分支 x=48, y=10
            if (imgEffects[7] != null)
            {
                GameRenderer.DrawImageRegion(g, imgEffects[7], 4, 2, 0, 0,
                    imgEffects[7].GetWidth(), imgEffects[7].GetHeight() / 4);
            }
            if (imgFontDigits != null)
            {
                GameRenderer.DrawBitmapText(imgFontDigits, digits, g, Player.totalMedals.ToString(),
                    48, 10, 11, imgFontDigits.GetHeight(), 11, 0, 20, 0);
            }

            // 2) 角色头像 + 命数
            DrawCharacterHud(g);

            // 3) 右上计时 / 连击（bmf3 位图数字）
            if (imgFontDigits != null)
            {
                int charW = 11;
                int charH = imgFontDigits.GetHeight();
                string time = Player.currentStageScore / 60 + ":"
                              + (Player.currentStageScore % 60).ToString("00");
                GameRenderer.DrawBitmapText(imgFontDigits, digits, g, time,
                    w - time.Length * charW, 2, charW, charH, 11, 0, 20, 0);

                string combo = Player.comboCount.ToString();
                GameRenderer.DrawBitmapText(imgFontDigits, digits, g, combo,
                    w - combo.Length * charW, 22, charW, charH, 11, 0, 20, 0);
            }
        }

        /// <summary>原版 drawCharacterHud（GameCanvas.java:5243）：头像取自角色图集顶行固定区域。</summary>
        private static void DrawCharacterHud(Graphics g)
        {
            int iconH = imgEffects[7] != null ? imgEffects[7].GetHeight() / 4 : 30;

            if (Player.characterIndex == 3)
            {
                // 潇洒哥用 p4 整张头像
                if (_charTitleBg != null)
                    GameRenderer.DrawImageTopLeft(g, _charTitleBg, 2, iconH + 2);
            }
            else if (Player.spriteImage != null)
            {
                // 360 宽度分支的三个角色头像矩形 {sx, sy, sw, sh}
                int[][] rects =
                {
                    new[] { 246, 0, 42, 34 },   // 喜羊羊
                    new[] { 221, 0, 42, 33 },   // 美羊羊
                    new[] { 235, 0, 42, 35 },   // 懒羊羊
                    new[] { 0, 0, 0, 0 },
                };
                int[] r = rects[Mathf.Clamp(Player.characterIndex, 0, 3)];
                GameRenderer.DrawImageRegion(g, Player.spriteImage, 2, iconH + 6,
                    r[0], r[1], r[2], r[3]);
            }

            // 原版显示 lives-1（当前这条命不计入图标数字）
            int lives = Mathf.Max(0, Player.lives - 1);
            if (imgFontDigits != null)
            {
                GameRenderer.DrawBitmapText(imgFontDigits, GameStrings.CharSetDigits, g, lives.ToString(),
                    48, 47, 11, imgFontDigits.GetHeight(), 11, 0, 20, 0);
            }
        }

        /// <summary>
        /// 进关开场标题（原版 paint case 13，GameCanvas.java:2353-2362）：
        /// bmf2 位图字画大关名 + 上篇/下篇，底部是 softkey 的「确定 / 跳过」。
        /// </summary>
        private static void DrawStageIntro(Graphics g)
        {
            if (_bmfExtra == null) return;

            int cx = GameConfig.ScreenWidth / 2;
            int cy = GameConfig.ScreenHeight / 2;
            int idx = Mathf.Clamp(currentStage / 2, 0, GameStrings.LevelNames.Length - 1);

            GameRenderer.DrawBitmapText(_bmfExtra, GameStrings.CharSetExtra, g,
                GameStrings.LevelNames[idx], cx, cy - 44, 25, 25, 11, 0, 17, 0);
            GameRenderer.DrawBitmapText(_bmfExtra, GameStrings.CharSetExtra, g,
                currentStage % 2 == 0 ? "上篇" : "下篇", cx, cy, 25, 25, 11, 0, 17, 0);

            GameRenderer.SetControlIndices(0, 3);
            GameRenderer.DrawControls(g, 0);
        }

        /// <summary>
        /// 通关演出（原版 paint case 17，GameCanvas.java:2659-2707 的 360 宽度分支）：
        /// bmf2 位图字依次画大关名 / 上篇·下篇 / 通关 / 新纪录（闪烁）。
        /// 之前移植时用系统字体写了个「关卡完成」简化窗口，和原版完全不符。
        /// </summary>
        private static void DrawStageClear(Graphics g)
        {
            if (_bmfExtra == null) return;
            g.SetClip(0, 0, GameConfig.ScreenWidth, GameConfig.ScreenHeight);

            int cx = GameConfig.ScreenWidth / 2;
            int idx = Mathf.Clamp(currentStage / 2, 0, GameStrings.LevelNames.Length - 1);
            var set = GameStrings.CharSetExtra;

            GameRenderer.DrawBitmapText(_bmfExtra, set, g,
                GameStrings.LevelNames[idx], cx, 180, 25, 25, 11, 0, 17, 0);
            GameRenderer.DrawBitmapText(_bmfExtra, set, g,
                currentStage % 2 == 0 ? "上篇" : "下篇", cx, 225, 25, 25, 11, 0, 17, 0);
            GameRenderer.DrawBitmapText(_bmfExtra, set, g,
                "通关", cx, 270, 25, 25, 11, 0, 17, 0);
            if (_isNewRecord && stateFrame > 10 && stateFrame % 6 < 3)
            {
                GameRenderer.DrawBitmapText(_bmfExtra, set, g,
                    "新纪录", cx, 315, 25, 25, 11, 0, 17, 0);
            }

            // J2ME 有物理软键，Godot 没有；补一张左下「确定」提示，否则玩家不知道按确认继续
            GameRenderer.SetControlIndices(0, -1);
            GameRenderer.DrawControls(g, 0);
        }

        /// <summary>
        /// 分数统计窗口（原版 drawScoreScreen()，GameCanvas.java:5096-5178 的 360 宽度分支）：
        /// 木框 320x430 + bmf1 标题/标签 + bmf3 数字 + 勋章图标 + 软键。
        /// 所有 X 都加 _scoreSlide，窗口、标题、数值整窗一起从右侧滑入。
        /// </summary>
        private static void DrawScoreScreen(Graphics g)
        {
            const int frameW = 320, frameH = 430;
            const int labelX = 89, rightX = 280, firstY = 289, rowH = 32;
            int slide = _scoreSlide;
            int cx = GameConfig.ScreenWidth / 2;

            GameRenderer.DrawDialogFrame(g, frameW, frameH, slide);
            // DrawDialogFrame 结尾把 clip 留在框内装饰区域，画文字前必须恢复全屏
            g.SetClip(0, 0, GameConfig.ScreenWidth, GameConfig.ScreenHeight);

            int idx = Mathf.Clamp(currentStage / 2, 0, GameStrings.LevelNames.Length - 1);
            var mainSet = GameStrings.CharSetMain;
            if (_bmfMain != null)
            {
                // 标题 / 关名 / 上下篇：anchor 17 水平居中
                GameRenderer.DrawBitmapText(_bmfMain, mainSet, g,
                    "分数统计", cx + slide, 122, 20, 20, 9, 0, 17, 0);
                GameRenderer.DrawBitmapText(_bmfMain, mainSet, g,
                    GameStrings.LevelNames[idx], cx + slide, 191, 20, 20, 9, 0, 17, 0);
                GameRenderer.DrawBitmapText(_bmfMain, mainSet, g,
                    currentStage % 2 == 0 ? "上篇" : "下篇", cx + slide, 233, 20, 20, 9, 0, 17, 0);

                // 左栏标签：anchor 20 左对齐
                GameRenderer.DrawBitmapText(_bmfMain, mainSet, g, "分数",
                    labelX + slide, firstY, 20, 20, 9, 0, 20, 0);
                GameRenderer.DrawBitmapText(_bmfMain, mainSet, g, "时间",
                    labelX + slide, firstY + rowH * 2, 20, 20, 9, 0, 20, 0);
                GameRenderer.DrawBitmapText(_bmfMain, mainSet, g, "总分",
                    labelX + slide, firstY + rowH * 3, 20, 20, 9, 0, 20, 0);
                GameRenderer.DrawBitmapText(_bmfMain, mainSet, g, "累计",
                    labelX + slide, firstY + rowH * 4, 20, 20, 9, 0, 20, 0);
            }

            // 右栏数字：bmf3，每个字符 11px，右对齐到 rightX
            DrawScoreNumber(g, Player.comboCount.ToString(), rightX, firstY, slide);
            DrawScoreNumber(g, Player.stageMedals + "00", rightX, firstY + rowH + 3, slide);
            DrawScoreNumber(g, Player.comboMultiplier.ToString(), rightX, firstY + rowH * 2, slide);
            DrawScoreNumber(g, Player.displayScore.ToString(), rightX, firstY + rowH * 3, slide);
            DrawScoreNumber(g, Player.comboScore.ToString(), rightX, firstY + rowH * 4, slide);

            // 勋章图标（imgEffects[7] 第一帧）+ 本关勋章数
            int medalW = 0;
            if (imgEffects[7] != null)
            {
                medalW = imgEffects[7].GetWidth();
                GameRenderer.DrawImageRegion(g, imgEffects[7], labelX + slide, firstY + rowH,
                    0, 0, medalW, imgEffects[7].GetHeight() / 4);
            }
            if (imgFontDigits != null)
            {
                GameRenderer.DrawBitmapText(imgFontDigits, GameStrings.CharSetDigits, g,
                    Player.stageMedals.ToString(), labelX + medalW + 4 + slide, firstY + rowH + 3,
                    11, imgFontDigits.GetHeight(), 11, 0, 20, 0);
            }

            // 原版 state 21 的软键：左下「确定」
            GameRenderer.SetControlIndices(0, -1);
            GameRenderer.DrawControls(g, 0);
        }

        private static void DrawScoreNumber(Graphics g, string text, int rightX, int y, int slide)
        {
            if (imgFontDigits == null) return;
            GameRenderer.DrawBitmapText(imgFontDigits, GameStrings.CharSetDigits, g, text,
                rightX - text.Length * 11 + slide, y,
                11, imgFontDigits.GetHeight(), 11, 0, 20, 0);
        }
    }
}
