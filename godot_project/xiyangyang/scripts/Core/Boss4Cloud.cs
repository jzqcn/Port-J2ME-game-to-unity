using Godot;

namespace Xiyangyang.Core
{
    /// <summary>
    /// 第 9 关 BOSS：乌云（Java Boss4Cloud.java 的 1:1 移植）。
    /// 行为：从空中落到半空 → 在 x=32 与 x=96 之间来回漂移；
    /// 每 160 帧从云里放出 3 颗诅咒弹（Projectile type 14，固定发射点 24/56/88）；
    /// 被踩时扣 player.maxHp 点血并闪烁 32 帧（血条同步闪），血尽后切动作 3 向上飘走，
    /// 到达 -10 后置 IsFinished 让关卡恢复滚动。
    /// 原版是 Boss → GameEntity，C# 的 Boss 基类不带 GameEntity 的定点移动/动作状态机，
    /// 所以这里用一个内部 GameEntity 复用它的 sin/atan 定点运算，动作状态机按原版顺序手写。
    /// </summary>
    public sealed class Boss4Cloud : Boss
    {
        private sbyte attackPhase;
        private int curseRadius;
        private int curseTimer;
        private int curseAngle;
        private SpriteAnimator attackPattern;
        private static readonly int[] attackPatternData = { 24, 74, 56, 74, 88, 74 };
        private Projectile[] projectiles;
        public SpriteAnimator animFrames;   // 和 Java 字段对齐（原版也是只赋值不使用）   // 原版保留字段：onUpdate 里只置 null，从未使用

        // ---- 以下对应 Java GameEntity/Boss 里被本 BOSS 用到的状态 ----
        // TODO: C# 的 Boss 基类没有 GameEntity 的定点坐标/动作状态机，这里用内部 GameEntity 复用移动运算。
        private readonly GameEntity entity = new GameEntity();
        private sbyte currentAction = 100;   // 原版 GameEntity 初始 currentAction = 100
        private sbyte nextAction = 100;
        private short actionTick;

        // 原版 Boss.setAction(int,boolean)：动作先挂起，受击闪烁结束时再恢复
        private int pendingAction;
        private bool pendingFlag;

        public Boss4Cloud(int unused) : base(40)
        {
            SetAction(0);
            attackPhase = 0;
            curseAngle = 0;
            projectiles = new Projectile[3];
            for (int i = 0; i < 3; ++i)
            {
                projectiles[i] = null;
            }
            LoadSprites();   // 原版 onUpdate()
        }

        /// <summary>对应原版 onUpdate()：加载 boss4 的动画数据。</summary>
        private void LoadSprites()
        {
            animFrames = null;
            Texture2D image = GameRenderer.LoadPng("boss4");
            var animData = new SpriteData();
            if (animData.Load("boss4.dat", new[] { 0 }, new int[0]))
            {
                animData.SetImage(0, image);
                tileMap = animData;
                attackPattern = new SpriteAnimator(animData);
                renderer = attackPattern;
                attackPattern.SetImages(new[] { image });
                SetVisualAction(0, false);   // 原版 this.setAction(0, false)
            }
        }

        public override void Update()
        {
            // ---- 原版 Boss.update()：受击闪烁计时，结束后恢复挂起的动作 ----
            if (isFlashing)
            {
                ++flashTimer;
                if (flashTimer >= 32)
                {
                    isFlashing = false;
                    flashTimer = 0;
                    SetVisualAction(pendingAction, pendingFlag);
                }
            }

            // ---- 原版 GameEntity.update()：动作切换 → Reset → OnHit → actionTick++ ----
            if (currentAction != nextAction)
            {
                actionTick = 0;
                currentAction = nextAction;
                Reset(currentAction);
            }
            OnHit(currentAction);
            ++actionTick;

            // 原版这里由 GameEntity.update() 用 posX/posY 算 drawX/drawY，
            // C# 版把等价的屏幕坐标同步放到基类 SyncScreens（worldX/Y 来自定点 posX/Y）。
            worldX = (short)(entity.posX >> 10);
            worldY = (short)(entity.posY >> 10);
            SyncScreens();
        }

        /// <summary>对应原版 reset(byte action)。</summary>
        private void Reset(sbyte action)
        {
            switch (action)
            {
                case 0:
                    entity.SetPosition(32, -10);
                    entity.SetSpeed(1024);
                    entity.SetTarget(32, 48);
                    attackPhase = 0;
                    return;

                case 1:
                    return;

                case 2:
                    curseRadius = GameRenderer.RandomInt(32, 80);
                    curseTimer = 16;
                    attackPhase = 0;
                    entity.SetTarget(96, 48);
                    return;

                case 3:
                    // 原版 a(this.c >> 10, -10): c 是 posX(定点), 不是 drawX
                    entity.SetTarget(entity.posX >> 10, -10);
                    return;
            }
        }

        /// <summary>对应原版 onHit(byte action)。</summary>
        private void OnHit(sbyte action)
        {
            int i;
            int slot;
            int collisionResult;
            switch (action)
            {
                case 0:
                    if (!entity.HasReachedTarget()) break;
                    SetAction(1);
                    break;

                case 1:
                    // 原版比较的是基类 actionTick(f:S)，不是 curseTimer；
                    // 之前写成 curseTimer 会导致永远进不了动作 2，BOSS 只会停在原地
                    if (actionTick < 16) break;
                    SetAction(2);
                    break;

                case 2:
                    if (entity.HasReachedTarget())
                    {
                        if (attackPhase == 0)
                        {
                            entity.SetTarget(32, 48);
                            attackPhase = 1;
                        }
                        else
                        {
                            entity.SetTarget(96, 48);
                            attackPhase = 0;
                        }
                    }
                    if (curseRadius > 0)
                    {
                        --curseRadius;
                        break;
                    }
                    if (curseTimer > 0)
                    {
                        // 原版条件：curseTimer == 16 且没在受击闪烁时，才切回攻击动作（循环）
                        if (curseTimer == 16 && !isFlashing)
                        {
                            SetVisualAction(1, false);
                        }
                        --curseTimer;
                        break;
                    }
                    if (!isFlashing)
                    {
                        SetVisualAction(0, false);
                    }
                    curseRadius = GameRenderer.RandomInt(32, 80);
                    curseTimer = 16;
                    break;

                case 3:
                    if (entity.HasReachedTarget())
                    {
                        IsFinished = true;   // 原版 GameCanvas.isScrolling = true
                    }
                    for (i = 0; i < 3; ++i)
                    {
                        projectiles[i] = null;
                    }
                    break;
            }

            if (action != 3 && curseAngle == 0)
            {
                for (slot = 0; slot < 3; ++slot)
                {
                    if (projectiles[slot] != null) continue;
                    projectiles[slot] = new Projectile(attackPatternData[slot * 2], attackPatternData[slot * 2 + 1],
                        14, attackPatternData[slot * 2], Level.imgEffects[14]);
                }
            }

            curseAngle = (curseAngle + 1) % 160;
            if ((action == 1 || action == 2) && (collisionResult = CheckCollision()) == 0)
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
                    entity.CheckPlayerStomp();
                }
            }

            for (i = 0; i < 3; ++i)
            {
                if (projectiles[i] == null) continue;
                projectiles[i].Update();
            }

            for (i = 0; i < 3; ++i)
            {
                if (projectiles[i] == null || !GameEntity.IsProjectileOffScreen(projectiles[i])) continue;
                projectiles[i] = null;
            }
        }

        /// <summary>对应原版 onDefeat()：受击未死时切成"受击"朝向。</summary>
        private void OnDefeat()
        {
            attackPattern?.SetDirection(2);
            attackPattern?.SetNoLoop(false);
        }

        /// <summary>对应原版 onDefeatEnd()：血尽后进入动作 3（向上飘走）。</summary>
        private void OnDefeatEnd()
        {
            SetAction(3);
            attackPattern?.SetDirection(2);
            attackPattern?.SetNoLoop(false);
        }

        /// <summary>对应原版 Boss.defeat()：死亡结算。</summary>
        private void Defeat()
        {
            isFlashing = false;
            flashTimer = 0;
            Player.isInvincible = true;
            Player.comboCount += 10000;
            // 原版还有 GameCanvas.isGameRunning = true，C# 版没有这个开关（同 Boss0BeeKing 的处理）
            OnDefeatEnd();
        }

        /// <summary>
        /// 对应原版 Boss.checkCollision()：返回命中的碰撞组号，没命中返回 -1。
        /// TODO: C# 的 SpriteData 只有单矩形版 GetCollisionRect（没有 Java 的 getCollisionRects8），
        /// 这里每个碰撞组只取第 0 个矩形；boss4.dat 每组正好 1 个矩形，结果与原版一致。
        /// TODO: 另外 C# SpriteData.LoadSpriteData 目前没有给 SpriteAction.GroupFrames 赋值，
        /// 所以 GetCollisionRect 现在恒返回 null（和 Boss0BeeKing/Boss3Crab/Boss6Rabbit 移植版一样），
        /// 等 SpriteData 补上后该方法会自动生效。
        /// </summary>
        private int CheckCollision()
        {
            if (Player.currentState != 5 && Player.currentState != 6 && Player.currentState != 10
                && Player.currentState != 8)
            {
                return -1;
            }
            if (tileMap == null || renderer == null) return -1;

            for (int rectGroup = 0; rectGroup < 5; ++rectGroup)
            {
                short[] rect = tileMap.GetCollisionRect(0, GetFrameCount(), rectGroup, 0, 0, 0, 0, 0, 0);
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
        /// 对应原版 SpriteAnimator.getFrameCount()：取当前帧的 byte[0]（tile 组下标）。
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

        /// <summary>原版 Boss.setAction(int action, boolean noLoop)：只切渲染朝向。</summary>
        private void SetVisualAction(int action, bool noLoop)
        {
            pendingAction = action;
            pendingFlag = noLoop;
            if (renderer != null)
            {
                renderer.SetDirection(pendingAction);
                renderer.SetNoLoop(pendingFlag);
            }
        }

        /// <summary>原版 GameEntity.setAction(byte action)：挂起下一个动作。</summary>
        private void SetAction(sbyte action)
        {
            nextAction = action;
        }

        public override void Draw(Graphics g)
        {
            g.SetClip(0, 0, GameConfig.ScreenWidth, GameConfig.ScreenHeight);
            if (attackPattern != null)
            {
                // 原版画在 drawX/drawY(屏幕坐标)上；SyncScreens 算出的 drawScreenX/Y 与之等价
                attackPattern.Draw(g, drawScreenX, drawScreenY);
                attackPattern.Tick();
            }

            for (int i = 0; i < 3; ++i)
            {
                if (projectiles[i] == null) continue;
                projectiles[i].Draw(g);
                projectiles[i].DrawShadow(g);
            }

            // 原版 drawWithHpBar 只在 BOSS 战状态(18)画血条；
            // 受击闪烁时血条也闪（isFlashing 且 flashTimer 为奇数）
            if (Level.gameState == Level.StateBoss)
            {
                DrawHpBar(g, isFlashing && flashTimer % 2 == 1);
            }
        }

        /// <summary>对应原版 advanceStory()：释放 BOSS 资源。</summary>
        public override void AdvanceStory()
        {
            // 原版这里只有一句 System.out.println("release boss  4 ")，移植时省略
            base.AdvanceStory();
        }
    }
}
