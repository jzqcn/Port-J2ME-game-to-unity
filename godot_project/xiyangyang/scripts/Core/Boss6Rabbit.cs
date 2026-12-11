namespace Xiyangyang.Core
{
    /// <summary>
    /// 第 7 大关 BOSS：兔子王（Java Boss6Rabbit.java 的 1:1 移植）。
    ///
    /// 行为流程（动作 0~3 由 GameEntity 的 setAction/reset/onHit 驱动）：
    ///   0 = 从屏幕上方 (32,-10) 降下到 (32,32)，落到位后自动切动作 1；
    ///   1 = 落地蓄力 16 帧（只播动画、不移动），随后切动作 2；
    ///   2 = 在左右两个平台 (32,32) 与 (96,32) 之间来回冲刺，attackPhase 记录当前方向；
    ///       整个 0~2 阶段每 80 帧朝两个平台各吐一颗蛋（Projectile type 16），
    ///       蛋每帧都被强行贴到"最近的平台坐标"上（getNearestPlatformPositions）；
    ///   3 = 血量被打空后的升空逃走：向 (posX,-10) 飞上去，到达后 IsFinished 结束 BOSS 战。
    ///
    /// 受伤判定：只有动作 1/2 时与玩家碰撞（checkCollision 返回 0）才会结算；
    /// 玩家处于攻击状态则 BOSS 掉 Player.maxHp 点血并闪白 32 帧，否则把玩家击退。
    /// </summary>
    public sealed class Boss6Rabbit : Boss
    {
        // ---- 原版字段 ----
        private byte attackPhase;
        private int chargeTimer;
        private SpriteAnimator attackPattern;
        private static readonly int[] attackPatternData = { 24, 40, 96, 64, 64, 80 };
        private readonly Projectile[] projectiles = new Projectile[2];
        public SpriteAnimator animFrames;   // 和 Java 字段对齐（原版也是只赋值不使用）

        // Java 的 Boss extends GameEntity，动作状态机（setAction -> reset -> onHit -> actionTick++）
        // 与定点坐标全在基类里；C# 的 Boss 基类没有这些，所以这里自己复刻一份同样的状态机。
        private sbyte currentAction = 100;
        private sbyte nextAction = 100;
        private short actionTick;

        // 定点坐标/速度/到达判定也内嵌一个 GameEntity 来复用，
        // 这样 sin/atan 查表这套整数移动算法和原版完全一致（不改写、不换浮点）。
        private readonly GameEntity motion = new GameEntity();

        // 对应 Java Boss 基类的 setAction(int, boolean)：只切动画方向与循环，不参与动作状态机。
        private int pendingAction;
        private bool pendingFlag;

        /// <summary>
        /// 构造函数。原版签名是 Boss6Rabbit(int unused)，血量固定 super(20)，
        /// 所以这个参数只是为了和原版/关卡创建代码保持一致的调用形式，血量不吃传入值。
        /// </summary>
        public Boss6Rabbit(int unused) : base(60)
        {
            SetAction(0);
            attackPhase = 0;
            chargeTimer = 0;
            for (int i = 0; i < projectiles.Length; ++i)
            {
                projectiles[i] = null;
            }
            OnUpdate();
        }

        /// <summary>
        /// 对应 Java Boss6Rabbit.onUpdate()：加载 boss6.dat + boss6 图片，建立 tileMap/attackPattern/renderer。
        /// </summary>
        private void OnUpdate()
        {
            animFrames = null;

            var image = GameRenderer.LoadPng("boss6");
            var animData = new SpriteData();
            tileMap = animData;
            if (animData.Load("boss6.dat", new[] { 0 }, new int[0]))
            {
                animData.SetImage(0, image);
                attackPattern = new SpriteAnimator(animData);
                renderer = attackPattern;
                renderer.SetImages(new[] { image });
                renderer.SetDirection(0);
                renderer.SetNoLoop(false);
            }

            // 原版这里调的是 Boss.setAction(0, false)
            SetBossAction(0, false);
        }

        /// <summary>对应 Java Boss 基类的 setAction(int action, boolean noLoop)：记下待恢复的动画参数。</summary>
        private void SetBossAction(int action, bool noLoop)
        {
            pendingAction = action;
            pendingFlag = noLoop;
            if (renderer != null)
            {
                renderer.SetDirection(pendingAction);
                renderer.SetNoLoop(pendingFlag);
            }
        }

        /// <summary>对应 Java GameEntity.setAction(byte)：只登记下一个动作，真正的切换发生在下一次 update。</summary>
        private void SetAction(sbyte action) => nextAction = action;

        /// <summary>对应 Java Boss6Rabbit.reset(byte)：动作被真正切换时执行一次。</summary>
        private void Reset(sbyte action)
        {
            switch (action)
            {
                case 0:
                    motion.SetPosition(32, -10);
                    motion.SetSpeed(1024);
                    motion.SetTarget(32, 32);
                    attackPhase = 0;
                    return;

                case 1:
                    return;

                case 2:
                    attackPhase = 0;
                    motion.SetTarget(96, 32);
                    return;

                case 3:
                    // 原版 a(this.c >> 10, -10)：c 是定点坐标 posX
                    motion.SetTarget(motion.posX >> 10, -10);
                    return;
            }
        }

        /// <summary>对应 Java Boss6Rabbit.onHit(byte)：每帧按当前动作跑一遍（移动、吐蛋、碰撞结算）。</summary>
        private void OnHit(sbyte action)
        {
            switch (action)
            {
                case 0:
                    if (!motion.HasReachedTarget()) break;
                    SetAction(1);
                    break;

                case 1:
                    // 原版比较的是基类 actionTick(short)，不是本类别的字段
                    if (actionTick < 16) break;
                    SetAction(2);
                    break;

                case 2:
                    if (!motion.HasReachedTarget()) break;
                    if (attackPhase == 0)
                    {
                        motion.SetTarget(32, 32);
                        attackPhase = 1;
                        break;
                    }
                    motion.SetTarget(96, 32);
                    attackPhase = 0;
                    break;

                case 3:
                    if (motion.HasReachedTarget()) IsFinished = true;   // 原版 GameCanvas.isScrolling = true
                    for (int i = 0; i < projectiles.Length; ++i)
                    {
                        projectiles[i] = null;
                    }
                    break;
            }

            // 每 80 帧给两个空格子各吐一颗蛋（type 16），x 与 targetX 都取表里的平台横坐标
            if (action != 3 && chargeTimer == 0)
            {
                for (int slot = 0; slot < projectiles.Length; ++slot)
                {
                    if (projectiles[slot] != null) continue;
                    projectiles[slot] = new Projectile(
                        attackPatternData[slot * 2],
                        attackPatternData[slot * 2 + 1],
                        16,
                        attackPatternData[slot * 2],
                        Level.imgEffects[16]);
                }
            }
            chargeTimer = (chargeTimer + 1) % 80;

            // 只有动作 1/2 才做碰撞结算，且必须命中的是第 0 组（checkCollision() == 0）
            int collisionResult = -1;
            if (action == 1 || action == 2) collisionResult = CheckCollision();
            if ((action == 1 || action == 2) && collisionResult == 0)
            {
                if (GameEntity.IsPlayerAttacking())
                {
                    GameEntity.HurtPlayer();
                    int damage = Player.maxHp;
                    if (!isFlashing)
                    {
                        isFlashing = true;
                        currentHp -= damage;
                        if (currentHp <= 0)
                        {
                            currentHp = 0;
                            Defeat();
                        }
                        else
                        {
                            OnDefeat();
                        }
                    }
                }
                else
                {
                    CheckPlayerStomp();
                }
            }

            // 蛋每帧都会被强行贴到"最近的平台坐标"上（原版 GameCanvas.getNearestPlatformPositions）
            int[][] platformPositions = GetNearestPlatformPositions();
            for (int i = 0; i < projectiles.Length; ++i)
            {
                if (projectiles[i] == null) continue;
                projectiles[i].Update();
                if (projectiles[i].collectState != 0) continue;
                // 原版在这里会直接 NPE（currentProjectile 为空时返回 null），C# 侧跳过赋值
                if (platformPositions == null) continue;
                projectiles[i].worldX = (short)platformPositions[i][0];
                projectiles[i].worldY = (short)platformPositions[i][1];
            }

            // 飞出屏幕的蛋清掉
            for (int i = 0; i < projectiles.Length; ++i)
            {
                if (projectiles[i] == null || !GameEntity.IsProjectileOffScreen(projectiles[i])) continue;
                projectiles[i] = null;
            }
        }

        /// <summary>对应 Java Boss6Rabbit.onDefeat()：掉血但没死，朝右侧翻个身继续打。</summary>
        private void OnDefeat()
        {
            attackPattern?.SetDirection(1);
            attackPattern?.SetNoLoop(false);
        }

        /// <summary>对应 Java Boss6Rabbit.onDefeatEnd()：切到动作 3（升空逃走）。</summary>
        private void OnDefeatEnd()
        {
            SetAction(3);
            attackPattern?.SetDirection(1);
            attackPattern?.SetNoLoop(false);
        }

        /// <summary>对应 Java Boss.defeat()：清掉闪烁、给玩家无敌 + 奖励分，然后进入死亡表演。</summary>
        private void Defeat()
        {
            isFlashing = false;
            flashTimer = 0;
            Player.isInvincible = true;
            Player.comboCount += 10000;
            // 原版这里还有 GameCanvas.isGameRunning = true；C# 侧没有该标志，结束流程改由 IsFinished 触发
            OnDefeatEnd();
        }

        /// <summary>
        /// 对应 Java GameEntity.checkPlayerStomp()：玩家踩到 BOSS 头顶时把玩家击退。
        /// （静态方法不能从非 GameEntity 类上调用，所以原样抄一份，逻辑一字不改。）
        /// </summary>
        private static void CheckPlayerStomp()
        {
            if (Player.currentState != 10) return;
            GameEntity.KnockbackPlayer();
        }

        /// <summary>
        /// 对应 Java Boss.checkCollision()：返回第一个与玩家重叠的碰撞组下标，没有则 -1。
        /// 原版用 tileMap.getCollisionRects8(0, renderer.getFrameCount(), rectGroup, ...)，
        /// C# 的 SpriteData 没有 getCollisionRects8，这里用其等价的 GetCollisionRect 逐组取矩形。
        /// TODO: C# 的 SpriteData 目前从未给 GroupFrames 赋值，GetCollisionRect 恒返回 null，
        ///       因此本方法暂时恒返回 -1（和第 1 关蜜蜂王移植版的表现一致），等 SpriteData 修好后自动生效。
        /// </summary>
        private int CheckCollision()
        {
            if (Player.currentState != 5 && Player.currentState != 6
                && Player.currentState != 10 && Player.currentState != 8)
            {
                return -1;
            }

            for (int rectGroup = 0; rectGroup < 5; ++rectGroup)
            {
                short[] rect = tileMap?.GetCollisionRect(0, GetFrameCount(), rectGroup, 0, 0, 0, 0, 0, 0);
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
        /// 对应 Java SpriteAnimator.getFrameCount()：取当前帧的 byte[0]（tile 组下标）。
        /// C# 的 SpriteAnimator 没有这个方法，但 SpriteData.GetFrames 暴露了帧表，可以还原。
        /// </summary>
        private int GetFrameCount()
        {
            if (tileMap == null || renderer == null) return 0;
            FrameDef[] frames = tileMap.GetFrames(renderer.GetAction(), renderer.GetDirection());
            int frame = renderer.GetFrame();
            if (frames == null || frame < 0 || frame >= frames.Length) return 0;
            return frames[frame].TileIndex & 0xFF;
        }

        /// <summary>
        /// 复刻 Java GameCanvas.getNearestPlatformPositions()：
        /// 找出所有比"关卡当前平台物件(currentProjectile)"更高的物件，取前两个的坐标
        /// （x 右移 4，y 减去一颗蛋的高度换算成的世界单位），找不到的槽位保持 (-1,-1)。
        /// currentProjectile 为空时原版返回 null（原版随后会 NPE，这里由调用方判空）。
        /// </summary>
        private static int[][] GetNearestPlatformPositions()
        {
            var result = new int[2][];
            result[0] = new[] { -1, -1 };
            result[1] = new[] { -1, -1 };

            if (Level.currentProjectile != null)
            {
                int eggHeightWorld = (GameConfig.ProjectileSizes[16][1] << 7) / GameConfig.ScreenHeight;
                for (int i = 0; i < Level.projectiles.Length; ++i)
                {
                    Projectile proj = Level.projectiles[i];
                    if (proj == null || proj.worldY >= Level.currentProjectile.worldY) continue;

                    if (result[0][0] == -1 && result[0][1] == -1)
                    {
                        result[0][0] = proj.worldX + 4;
                        result[0][1] = proj.worldY - eggHeightWorld;
                        continue;
                    }
                    if (result[1][0] != -1 || result[1][1] != -1) continue;

                    result[1][0] = proj.worldX + 4;
                    result[1][1] = proj.worldY - eggHeightWorld;
                }
                return result;
            }
            return null;
        }

        /// <summary>
        /// 把定点坐标换算成 worldX/worldY 并同步 screenX/screenY/drawScreenX/drawScreenY，
        /// 对应 Java GameEntity.update() 末尾那三行坐标换算。
        /// </summary>
        private void SyncFromPos()
        {
            worldX = (short)(motion.posX >> 10);
            worldY = (short)(motion.posY >> 10);
            SyncScreens();
        }

        public override void Update()
        {
            // —— Java Boss.update()：受击闪烁计时，满 32 帧后恢复动画方向 ——
            if (isFlashing)
            {
                flashTimer = (short)(flashTimer + 1);
                if (flashTimer >= 32)
                {
                    isFlashing = false;
                    flashTimer = 0;
                    SetBossAction(pendingAction, pendingFlag);
                }
            }

            // —— Java GameEntity.update()：动作切换 → reset → onHit → actionTick++ → 同步屏幕坐标 ——
            if (currentAction != nextAction)
            {
                actionTick = 0;
                currentAction = nextAction;
                Reset(currentAction);
            }
            OnHit(currentAction);
            actionTick = (short)(actionTick + 1);
            SyncFromPos();
        }

        public override void Draw(Graphics g)
        {
            SyncFromPos();

            // 对应 Java Boss.drawWithHpBar()：先整屏裁剪，再画 BOSS，最后在 BOSS 战状态下画血条
            g.SetClip(0, 0, GameConfig.ScreenWidth, GameConfig.ScreenHeight);
            DrawBoss(g);

            if (Level.gameState == Level.StateBoss)
            {
                // 原版 drawHpBar / drawHpBarFlashing 的闪烁条件：isFlashing && flashTimer % 2 == 1
                DrawHpBar(g, isFlashing && flashTimer % 2 == 1);
            }
        }

        /// <summary>对应 Java Boss6Rabbit.drawBoss()：先画两只蛋（含影子），再画 BOSS 本体并推进一帧动画。</summary>
        private void DrawBoss(Graphics g)
        {
            for (int i = 0; i < projectiles.Length; ++i)
            {
                if (projectiles[i] == null) continue;
                projectiles[i].Draw(g);
                projectiles[i].DrawShadow(g);
            }

            if (attackPattern != null)
            {
                g.SetClip(0, 0, GameConfig.ScreenWidth, GameConfig.ScreenHeight);
                // 原版画在 drawX/drawY（屏幕坐标）上；touchX/touchY 在 C# 侧恒为 0，直接省略
                attackPattern.Draw(g, drawScreenX, drawScreenY);
                attackPattern.Tick();
            }
        }

        public override void AdvanceStory()
        {
            // 原版这里只是打印 "release boss  6 "，真正的清理交给基类（清 tileMap/renderer）
            base.AdvanceStory();
        }
    }
}
