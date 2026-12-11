using Godot;

namespace Xiyangyang.Core
{
    /// <summary>
    /// 第 8 大关（stage 15）BOSS：灰太狼（Java Boss7wolf.java 的 1:1 移植）。
    ///
    /// 原版里它是 Boss1DrakEgg 的子类，所以整套攻击流程都继承自龙蛋：
    /// 在 4 个落点之间左右/上下跳跃（每跳一次换一个落点）→ 落地后仰头按 3~6 个的节奏
    /// 连续喷出闪电球（LightningBolt，用 lightningball.png 画）→ 被玩家踩到掉血、
    /// 受击后闪烁 32 帧 → 血尽后向天空飞走。
    /// 它自己在此基础上增加了一套弹幕：每 160 帧从场地两侧各丢出一颗 e1 特效弹（type 11），
    /// 死亡（action 3）时把这些弹清空。
    ///
    /// C# 的 Boss 基类没有 GameEntity 这一层（定点坐标 + 动作机），所以这里把 Boss1DrakEgg
    /// 的状态机一并搬进来，并用组合方式复用现成的 GameEntity 负责定点移动和屏幕坐标换算。
    /// （Boss1DrakEgg 在移植版里是 sealed、状态机方法是 private，无法直接继承复用。）
    /// </summary>
    public sealed class Boss7Wolf : Boss
    {
        // ---------------------------------------------------------------- Java Boss7wolf.java 自己的字段

        private int phaseCounter = 0;
        private SpriteAnimator attackPattern;

        /// <summary>
        /// 原版 attackPatternData：每 3 个一组 {出生 x, 出生 y, 目标 targetX}，
        /// 两颗弹分别是 {-30, 40, 194} 和 {168, 80, 68}（screenWidth=360 时）。
        /// </summary>
        private static readonly int[] AttackPatternData =
        {
            -30, 40, GameConfig.ScreenWidth * 54 / 100,
            168, 80, GameConfig.ScreenWidth * 19 / 100,
        };

        private readonly Projectile[] projectiles = new Projectile[2];
        private Texture2D[] animFrames;
        private Texture2D imgLightningBall;

        // ---------------------------------------------------------------- 以下来自 Java Boss1DrakEgg

        /// <summary>原版 jumpTargets：4 个落点（x,y 成对），跳跃顺序 0→1→2→3 循环。</summary>
        private static readonly short[] JumpTargets = { 32, 32, 32, 96, 96, 96, 96, 32 };

        private sbyte attackPhase;
        private int lightningSpawnCounter;
        private int lightningBoltsRemaining;
        private readonly LightningBall[] lightningBolts = new LightningBall[16];

        /// <summary>闪电球贴图（lightningball.png），LightningBall 绘制时要用。</summary>
        public Texture2D spriteSheet;

        // ---------------------------------------------------------------- 以下来自 Java Boss/GameEntity 的继承字段

        /// <summary>定点移动 + 动作机（原版是 Boss 继承 GameEntity 得到的）。</summary>
        private readonly WolfBody body;

        // 待执行动作 ID / 是否只播一次（原版 Boss.pendingAction / pendingFlag）
        private int pendingAction;
        private bool pendingFlag;

        public Boss7Wolf(int unused) : base(100)
        {
            body = new WolfBody(this);
            // 原版 Boss1DrakEgg 构造里先 setAction((byte)0)
            body.SetAction(0);

            for (int i = 0; i < projectiles.Length; ++i)
            {
                projectiles[i] = null;
            }

            attackPhase = 0;
            OnUpdate();
        }

        /// <summary>对应 Java 的 onUpdate()：加载 boss7 精灵表和闪电球贴图。</summary>
        private void OnUpdate()
        {
            // 原版 128 分辨率只加载 boss7，360 还要多一张 lightning（boss7.dat 的第二个图像位）
            animFrames = GameConfig.ScreenWidth == 128
                ? new[] { GameRenderer.LoadPng("boss7") }
                : new[] { GameRenderer.LoadPng("boss7"), GameRenderer.LoadPng("lightning") };

            tileMap = new SpriteData();
            if (tileMap.Load("boss7.dat", new[] { 0 }, new int[0]))
            {
                for (int i = 0; i < animFrames.Length; ++i)
                {
                    tileMap.SetImage(i, animFrames[i]);
                }

                attackPattern = new SpriteAnimator(tileMap);
                renderer = attackPattern;
                renderer.SetImages(animFrames);
                SetAction(0, false);   // false = 循环播放
            }

            imgLightningBall = GameRenderer.LoadPng("lightningball");
            // 灰太狼继承龙蛋的攻击流程会生成闪电球，绘制时要用这里的 spriteSheet
            spriteSheet = imgLightningBall;
        }

        // ---------------------------------------------------------------- 更新

        public override void Update()
        {
            // === 原版 Boss.update()：受击闪烁计时，闪完把待执行动作写回动画器 ===
            if (isFlashing)
            {
                flashTimer = (short)(flashTimer + 1);
                if (flashTimer >= 32)
                {
                    isFlashing = false;
                    flashTimer = 0;
                    SetAction(pendingAction, pendingFlag);
                }
            }

            // === 原版 Boss.update() 里的 super.update()：GameEntity 的动作机 + 屏幕坐标 ===
            body.Update();

            // 把定点坐标同步给基类的 world/屏幕字段（原版的 screenX/drawX 就是这两个值）
            worldX = (short)(body.posX >> 10);
            worldY = (short)(body.posY >> 10);
            SyncScreens();
        }

        /// <summary>对应原版 Boss.setAction(int, boolean)：设置待执行动作并同步给动画器。</summary>
        private void SetAction(int action, bool noLoop)
        {
            pendingAction = action;
            pendingFlag = noLoop;
            if (renderer == null) return;
            renderer.SetDirection(pendingAction);
            renderer.SetNoLoop(pendingFlag);
        }

        /// <summary>对应原版 Boss1DrakEgg.reset(byte)：动作切换时初始化该动作。</summary>
        private void ResetAction(sbyte action)
        {
            switch (action)
            {
                case 0:
                    body.SetPosition(150, 32);
                    body.SetSpeed(4096);
                    body.SetTarget(JumpTargets[2 * attackPhase], JumpTargets[2 * attackPhase + 1]);
                    return;

                case 1:
                    lightningSpawnCounter = 0;
                    lightningBoltsRemaining = GameRenderer.RandomInt(3, 6);
                    // 原版这里还判断了 isFlashing，但两个分支都是 setAction(1, false)
                    SetAction(1, false);
                    return;

                case 2:
                    SetAction(0, false);
                    attackPhase = (sbyte)((attackPhase + 1) % 4);
                    body.SetTarget(JumpTargets[2 * attackPhase], JumpTargets[2 * attackPhase + 1]);
                    return;

                case 3:
                    body.SetTarget(body.posX >> 10, -10);
                    return;
            }
        }

        /// <summary>对应原版 GameEntity 每帧回调的 onHit(action)。</summary>
        private void HandleHit(sbyte action)
        {
            HandleBaseHit(action);   // 原版 super.onHit(action)：Boss1DrakEgg 的攻击流程

            // === 以下为 Java Boss7wolf.onHit 自己的弹幕逻辑 ===
            if (action == 3)
            {
                for (int i = 0; i < projectiles.Length; ++i)
                {
                    projectiles[i] = null;
                }
            }
            else if (phaseCounter == 0)
            {
                for (int i = 0; i < projectiles.Length; ++i)
                {
                    if (projectiles[i] != null) continue;
                    if (Level.imgEffects[11] == null)
                    {
                        // 128 分辨率用 e0，360 用 e1
                        Level.imgEffects[11] = GameConfig.ScreenWidth == 128
                            ? GameRenderer.LoadPng("e0")
                            : GameRenderer.LoadPng("e1");
                    }
                    projectiles[i] = new Projectile(
                        AttackPatternData[i * 3],
                        AttackPatternData[i * 3 + 1],
                        11,
                        AttackPatternData[i * 3 + 2],
                        Level.imgEffects[11]);
                }
            }

            phaseCounter = (phaseCounter + 1) % 160;

            for (int i = 0; i < projectiles.Length; ++i)
            {
                if (projectiles[i] == null) continue;
                projectiles[i].Update();
            }

            for (int i = 0; i < projectiles.Length; ++i)
            {
                if (projectiles[i] == null || !GameEntity.IsProjectileOffScreen(projectiles[i])) continue;
                projectiles[i] = null;
            }
        }

        /// <summary>对应原版 Boss1DrakEgg.onHit(byte)：跳跃/喷闪电球/碰撞判定。</summary>
        private void HandleBaseHit(sbyte action)
        {
            switch (action)
            {
                case 0:
                    if (!body.HasReachedTarget()) break;
                    body.SetSpeed(1024);
                    body.SetAction(1);
                    break;

                case 1:
                    if (body.actionTick >= 32)
                    {
                        if (isFlashing) break;
                        body.SetAction(2);
                        break;
                    }
                    if (isFlashing || lightningBoltsRemaining <= 0) break;
                    if (lightningSpawnCounter == 0)
                    {
                        int slot;
                        for (slot = 0; slot < lightningBolts.Length && lightningBolts[slot] != null; ++slot)
                        {
                        }
                        if (slot < lightningBolts.Length)
                        {
                            lightningBolts[slot] = new LightningBall(body.posX >> 10, (body.posY >> 10) - 10,
                                attackPhase, this);
                        }
                        --lightningBoltsRemaining;
                    }
                    lightningSpawnCounter = (lightningSpawnCounter + 1) % 6;
                    break;

                case 2:
                    if (!body.HasReachedTarget()) break;
                    body.SetAction(1);
                    break;

                case 3:
                    if (!body.HasReachedTarget()) break;
                    IsFinished = true;   // 原版 GameCanvas.isScrolling = true
                    break;
            }

            for (int i = 0; i < lightningBolts.Length; ++i)
            {
                if (lightningBolts[i] == null) continue;
                lightningBolts[i].Update();
            }

            if (action == 1 || action == 2)
            {
                int collisionResult = CheckCollisionRects();
                if (collisionResult == 0)
                {
                    if (GameEntity.IsPlayerAttacking())
                    {
                        GameEntity.HurtPlayer();
                        SetJumpTarget(Player.maxHp);
                        return;
                    }
                    body.CheckPlayerStomp();
                    return;
                }

                for (int i = 0; i < lightningBolts.Length; ++i)
                {
                    if (lightningBolts[i] == null || lightningBolts[i].CheckCollision() != 0) continue;
                    GameEntity.KnockbackPlayer();
                    return;
                }
            }
        }

        // ---------------------------------------------------------------- 绘制

        public override void Draw(Graphics g)
        {
            SyncScreens();

            // 原版 Boss.drawWithHpBar：先裁全屏，再画 BOSS 本体
            g.SetClip(0, 0, GameConfig.ScreenWidth, GameConfig.ScreenHeight);

            // 原版 Boss1DrakEgg.drawBoss()：本体 + 闪电球
            if (renderer != null)
            {
                // 原版这里还叠加了 GameCanvas.touchX/touchY 的屏幕抖动（移植版恒为 0，直接省略）
                renderer.Draw(g, drawScreenX, drawScreenY);
                renderer.Tick();
            }

            for (int i = 0; i < lightningBolts.Length; ++i)
            {
                lightningBolts[i]?.Draw(g);
            }

            // 原版 Boss7wolf.drawBoss()：再画两颗 e1 特效弹（先本体再影子）
            for (int i = 0; i < projectiles.Length; ++i)
            {
                if (projectiles[i] == null) continue;
                projectiles[i].Draw(g);
                projectiles[i].DrawShadow(g);
            }

            // 原版只在 BOSS 战状态下画血条（GameCanvas.gameState == 18），
            // 且 isFlashing 时按 flashTimer 奇偶闪烁
            if (Level.gameState == Level.StateBoss)
            {
                DrawHpBar(g, isFlashing && flashTimer % 2 == 1);
            }
        }

        // ---------------------------------------------------------------- 受击 / 死亡

        /// <summary>对应原版 Boss1DrakEgg.setJumpTarget(int)：掉血、闪烁、血尽则死亡。</summary>
        private void SetJumpTarget(int damage)
        {
            if (isFlashing) return;

            isFlashing = true;
            currentHp -= damage;
            if (currentHp <= 0)
            {
                currentHp = 0;
                Defeat();
                return;
            }
            OnDefeat();
        }

        /// <summary>对应原版 Boss.defeat()。</summary>
        private void Defeat()
        {
            isFlashing = false;
            flashTimer = 0;
            Player.isInvincible = true;
            Player.comboCount += 10000;
            // 原版这里还有 GameCanvas.isGameRunning = true（恢复游戏运行），本工程没有对应的全局开关
            OnDefeatEnd();
        }

        /// <summary>对应原版 Boss1DrakEgg.onDefeat()：切到受伤/上飘的动作。</summary>
        private void OnDefeat()
        {
            renderer?.SetDirection(2);
            renderer?.SetNoLoop(false);   // 原版 a(true) = 循环；本工程 SetNoLoop(false) 才是循环
        }

        /// <summary>对应原版 Boss1DrakEgg.onDefeatEnd()：切到 action 3（向上飞走）。</summary>
        private void OnDefeatEnd()
        {
            body.SetAction(3);
            renderer?.SetDirection(2);
            renderer?.SetNoLoop(false);
        }

        /// <summary>对应原版 Boss1DrakEgg.onLightningHit(LightningBolt)。</summary>
        private void OnLightningHit(LightningBall bolt)
        {
            for (int i = 0; i < lightningBolts.Length; ++i)
            {
                if (lightningBolts[i] != bolt) continue;
                lightningBolts[i] = null;
                return;
            }
        }

        // ---------------------------------------------------------------- 碰撞

        /// <summary>对应原版 Boss.checkCollision()：返回命中的碰撞组下标，没命中返回 -1。</summary>
        private int CheckCollisionRects()
        {
            if (Player.currentState != 5 && Player.currentState != 6
                && Player.currentState != 10 && Player.currentState != 8)
            {
                return -1;
            }

            for (int rectGroup = 0; rectGroup < 5; ++rectGroup)
            {
                // TODO: C# 的 SpriteData 没有 getCollisionRects8（一次取一组的全部矩形），
                // 这里退化成 GetCollisionRect，每组只能取到第一个矩形；boss7.dat 的碰撞组
                // 只有 group0 有数据，且它的第一条(58x46)覆盖了玩家能碰到的范围，结果一致。
                short[] rect = tileMap?.GetCollisionRect(0, CurrentTileIndex(), rectGroup, 0, 0, 0, 0, 0, 0);
                if (rect == null) continue;
                if (Player.screenX <= drawScreenX + rect[0]
                    || Player.screenX >= drawScreenX + rect[0] + rect[2]
                    || Player.screenY <= drawScreenY + rect[1]
                    || Player.screenY - Player.height >= drawScreenY + rect[1] + rect[3])
                {
                    continue;
                }
                return rectGroup;
            }
            return -1;
        }

        /// <summary>
        /// 对应 Java SpriteAnimator.getFrameCount()：返回当前帧引用的 tile 组下标。
        /// 原版把它当成"方向"参数去取碰撞矩形，这里保持同样的取值方式。
        /// TODO: C# 的 SpriteAnimator 没有 getFrameCount()，这里用 SpriteData.GetFrames 还原。
        /// </summary>
        private int CurrentTileIndex()
        {
            if (renderer == null || tileMap == null) return 0;

            FrameDef[] frames = tileMap.GetFrames(renderer.GetAction(), renderer.GetDirection());
            if (frames == null) return 0;

            int frame = renderer.GetFrame();
            if (frame < 0 || frame >= frames.Length) return 0;
            return frames[frame].TileIndex & 0xFF;
        }

        // ---------------------------------------------------------------- 剧情推进

        public override void AdvanceStory()
        {
            base.AdvanceStory();   // 原版 Boss.advanceStory：tileMap/renderer 置空

            if (animFrames == null) return;
            for (int i = 0; i < animFrames.Length; ++i)
            {
                animFrames[i] = null;
            }
        }

        // ---------------------------------------------------------------- 内部辅助类型

        /// <summary>
        /// 原版 Boss7wolf 通过 Boss1DrakEgg→Boss→GameEntity 的继承链拿到定点移动和动作机。
        /// C# 的 Boss 基类没有这一层，这里用一个 GameEntity 子类把 reset/onHit 回调回本类，
        /// 保证 Update 的顺序（切换动作 → onHit → 帧计数 → 屏幕坐标）和原版完全一致。
        /// </summary>
        private sealed class WolfBody : GameEntity
        {
            private readonly Boss7Wolf boss;

            public WolfBody(Boss7Wolf boss)
            {
                this.boss = boss;
            }

            public override void Reset(sbyte action) => boss.ResetAction(action);

            public override void OnHit(sbyte action) => boss.HandleHit(action);
        }

        /// <summary>
        /// 原版 LightningBolt.java 的闪电球，按同一套逻辑内联在这里。
        /// 原版 owner 类型是 Boss1DrakEgg，而本类按约定直接继承 Boss；Boss1DrakEgg 在移植版里
        /// 是 sealed 且状态机方法是 private，LightningBolt 的构造参数也写死了 Boss1DrakEgg，
        /// 都无法复用，所以用本类当 owner 复制一份同样的闪电球。
        /// </summary>
        private sealed class LightningBall : GameEntity
        {
            private readonly Boss7Wolf owner;
            private int animFrame;

            public LightningBall(int x, int y, int phase, Boss7Wolf owner)
            {
                SetPosition(x, y);
                SetSpeed(4096);

                int targetX = 0;
                int targetY = 0;
                switch (phase)
                {
                    case 0:
                        targetX = 148;
                        targetY = y + (148 - x);
                        break;
                    case 1:
                        targetX = 148;
                        targetY = y - (148 - x);
                        break;
                    case 2:
                        targetX = -20;
                        targetY = y - (x + 20);
                        break;
                    case 3:
                        targetX = -20;
                        targetY = y + (x + 20);
                        break;
                }
                SetTarget(targetX, targetY);

                this.owner = owner;
                animFrame = 0;
                SetAction(0);
            }

            public override void Reset(sbyte action)
            {
                if (action == 0) animFrame = 0;
            }

            public override void OnHit(sbyte action)
            {
                if (action == 0 && HasReachedTarget()) owner.OnLightningHit(this);
            }

            public override void Draw(Graphics g)
            {
                g.SetClip(0, 0, GameConfig.ScreenWidth, GameConfig.ScreenHeight);
                // 贴图没准备好就跳过，不要打断整帧绘制
                if (owner == null || owner.spriteSheet == null) return;

                int spriteWidth = owner.spriteSheet.GetWidth();
                int spriteHeight = owner.spriteSheet.GetHeight() / 3;
                GameRenderer.DrawImageRegion(g, owner.spriteSheet,
                    drawX - spriteWidth / 2, drawY - spriteHeight / 2,
                    0, animFrame * spriteHeight, spriteWidth, spriteHeight);
                animFrame = (animFrame + 1) % 3;
            }

            public override int CheckCollision()
            {
                if (Player.screenX > drawX - 20 && Player.screenX < drawX + 20
                    && Player.screenY > drawY - 20 && Player.screenY < drawY + 20)
                {
                    return 0;
                }
                return -1;
            }
        }
    }
}
