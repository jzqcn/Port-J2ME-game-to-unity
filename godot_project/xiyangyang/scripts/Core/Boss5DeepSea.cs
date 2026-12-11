using Godot;

namespace Xiyangyang.Core
{
    /// <summary>
    /// 第 6 大关 BOSS：深海（Java Boss5DeepSea.java 的 1:1 移植）。
    /// 行为：从海面降下 → 在几个固定点之间按 posX/posY 定点坐标移动并抛出一批"心"（Collectible）
    /// → 被玩家攻击掉血（每命中一次掉 Player.maxHp 点），血尽后上浮并恢复画面滚动。
    ///
    /// 说明：Java 的 Boss 继承自 GameEntity；C# 的 Boss 基类只保留血条与坐标换算，
    /// 所以这里用一个内部 GameEntity 核心来执行原版的"动作状态机 + 定点移动"，
    /// 调用顺序、速度值、目标点都和 Java 完全一致。
    /// </summary>
    public sealed class Boss5DeepSea : Boss
    {
        private Collectible[] collectibles;
        private byte attackPhase;
        public Texture2D spriteSheet;        // 原版 Image spriteSheet（Collectible 绘制时要用）
        public SpriteAnimator animFrames;   // 原版遗留字段：只在 onUpdate 里置 null，从未参与逻辑
        private SpriteAnimator bossAnim;

        // 对应原版 Boss 基类的待执行动作字段（setAction(int action, boolean noLoop) 用）
        private int pendingAction;
        private bool pendingFlag;

        /// <summary>原版 Boss5DeepSea 继承 GameEntity 后得到的定点坐标/移动能力，这里用一个内部核心承载。</summary>
        private readonly EntityCore core;

        /// <summary>
        /// GameEntity 的内部实现：把动作切换回调转发给 BOSS 本体，
        /// 这样动作 tick、目标点、速度的推进顺序和 Java 的 GameEntity.update() 完全相同。
        /// </summary>
        private sealed class EntityCore : GameEntity
        {
            private readonly Boss5DeepSea _boss;

            public EntityCore(Boss5DeepSea boss)
            {
                _boss = boss;
            }

            public override void Reset(sbyte action) => _boss.OnActionReset(action);

            public override void OnHit(sbyte action) => _boss.OnActionHit(action);
        }

        public Boss5DeepSea(int unused) : base(80)
        {
            core = new EntityCore(this);
            core.SetAction(0);
            attackPhase = 0;
            collectibles = new Collectible[8];
            for (int i = 0; i < 8; ++i)
            {
                collectibles[i] = null;
            }
            OnUpdate();
        }

        /// <summary>对应原版 onUpdate()：加载 BOSS 本体动画（boss5.dat）和"心"的贴图（heart）。</summary>
        public void OnUpdate()
        {
            animFrames = null;
            // 原版这里是 try/catch + printStackTrace；SpriteData.Load 内部已有异常保护，这里沿用 Boss0BeeKing 的写法
            var image = GameRenderer.LoadPng("boss5");
            tileMap = new SpriteData();
            if (tileMap.Load("boss5.dat", new[] { 0 }, new int[0]))
            {
                tileMap.SetImage(0, image);
                bossAnim = new SpriteAnimator(tileMap);
                renderer = bossAnim;
                renderer.SetImages(new[] { image });
                SetBossAction(0, false);   // 原版 setAction(0, false)：朝向 0、循环播放
                spriteSheet = GameRenderer.LoadPng("heart");
            }
        }

        /// <summary>对应原版 reset(byte)：动作切换时重置目标点/速度。</summary>
        public void OnActionReset(sbyte action)
        {
            switch (action)
            {
                case 0:
                {
                    attackPhase = 0;
                    core.SetPosition(64, -10);
                    core.SetSpeed(1024);
                    core.SetTarget(64, 32);
                    return;
                }
                case 1:
                {
                    return;
                }
                case 2:
                {
                    return;
                }
                case 3:
                {
                    attackPhase = 0;
                    core.SetTarget(96, 64);
                    return;
                }
                case 4:
                {
                    // 原版 a(this.c >> 10, -10)：c 是 posX（定点坐标）
                    core.SetTarget(core.posX >> 10, -10);
                    break;
                }
            }
        }

        /// <summary>对应原版 onHit(byte)：原版的攻击循环、碰撞判定和受伤结算全在每帧这里。</summary>
        public void OnActionHit(sbyte action)
        {
            switch (action)
            {
                case 0:
                {
                    if (!core.HasReachedTarget()) break;
                    core.SetAction(1);
                    break;
                }
                case 1:
                {
                    // 原版比较的是基类 actionTick（f:S），不是本类的 0 值字段
                    if (core.actionTick < 16) break;
                    core.SetAction(3);
                    SpawnCollectibles();
                    SetBossAction(1, false);
                    break;
                }
                case 2:
                {
                    if (core.actionTick < 48) break;
                    core.SetAction(3);
                    SpawnCollectibles();
                    SetBossAction(1, false);
                    break;
                }
                case 3:
                {
                    if (!core.HasReachedTarget()) break;
                    if (attackPhase == 0)
                    {
                        core.SetTarget(64, 96);
                    }
                    else if (attackPhase == 1)
                    {
                        core.SetTarget(32, 64);
                    }
                    else if (attackPhase == 2)
                    {
                        core.SetTarget(64, 32);
                        SpawnCollectibles();
                    }
                    else
                    {
                        core.SetAction(2);
                        SetBossAction(0, false);
                    }
                    attackPhase = (byte)(attackPhase + 1);
                    break;
                }
                case 4:
                {
                    if (core.HasReachedTarget())
                    {
                        IsFinished = true;   // 原版 GameCanvas.isScrolling = true
                    }
                    for (int i = 0; i < 8; ++i)
                    {
                        collectibles[i] = null;
                    }
                    break;
                }
            }

            // 先推进所有"心"（原版 collectibles[i].update()）
            for (int i = 0; i < 8; ++i)
            {
                if (collectibles[i] == null) continue;
                collectibles[i].Update();
            }

            int collisionResult = CheckBossCollision();
            action = (sbyte)collisionResult;   // 原版把结果写回参数（保留原样，后面并未用到这个参数）
            if (collisionResult == 0)
            {
                if (!GameEntity.IsPlayerAttacking())
                {
                    core.CheckPlayerStomp();
                    return;
                }
                GameEntity.HurtPlayer();
                short damage = Player.maxHp;
                // 原版：if (!isFlashing) { flashTimer=0; isFlashing=true; currentHp-=damage; ... }
                if (!isFlashing)
                {
                    flashTimer = 0;
                    isFlashing = true;
                    currentHp -= damage;
                    if (currentHp <= 0)
                    {
                        currentHp = 0;
                        Defeat();
                        return;
                    }
                    OnDefeat();
                    return;
                }
                return;
            }

            int slot = 0;
            while (slot < 8)
            {
                if (collectibles[slot] != null)
                {
                    int collectibleCollision = collectibles[slot].CheckCollision();
                    action = (sbyte)collectibleCollision;   // 同上，原版写回参数
                    if (collectibleCollision == 0)
                    {
                        GameEntity.KnockbackPlayer();
                        return;
                    }
                }
                ++slot;
            }
        }

        /// <summary>对应原版 onDefeat()：非致命受伤后的表现。</summary>
        public void OnDefeat()
        {
            bossAnim?.SetDirection(2);
            bossAnim?.SetNoLoop(false);
        }

        /// <summary>对应原版 onDefeatEnd()：血尽后切到上浮动作。</summary>
        public void OnDefeatEnd()
        {
            core.SetAction(4);
            bossAnim?.SetDirection(2);
            bossAnim?.SetNoLoop(false);
        }

        /// <summary>对应原版 Boss.defeat()（Java 基类的 final 方法，C# 的 Boss 基类没有）。</summary>
        private void Defeat()
        {
            isFlashing = false;
            flashTimer = 0;
            Player.isInvincible = true;
            Player.comboCount += 10000;
            // TODO: 原版这里还有 GameCanvas.isGameRunning = true（BOSS 战的屏幕抖动开关），C# 侧暂无等价开关
            OnDefeatEnd();
        }

        public override void Update()
        {
            // 对应原版 Boss.update() 的受伤闪烁计时：闪满 32 帧后恢复待执行动作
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

            // 对应原版 GameEntity.update()：动作切换 -> onHit -> actionTick++ -> 屏幕坐标同步
            core.Update();

            // 把内部实体算出的屏幕坐标同步到 Boss 基类字段（Draw 和碰撞都用这套坐标）
            screenX = core.screenX;
            screenY = core.screenY;
            drawScreenX = core.drawX;
            drawScreenY = core.drawY;
            worldX = (short)(core.posX >> 10);
            worldY = (short)(core.posY >> 10);
        }

        public override void Draw(Graphics g)
        {
            // 对应原版 Boss.drawWithHpBar 的裁剪
            g.SetClip(0, 0, GameConfig.ScreenWidth, GameConfig.ScreenHeight);
            if (bossAnim != null)
            {
                // 原版 drawBoss: draw(g, drawX + GameCanvas.touchX, drawY + GameCanvas.touchY)
                // 移植版没有触摸抖动，touchX/touchY 恒为 0
                bossAnim.Draw(g, drawScreenX, drawScreenY);
                bossAnim.Tick();
            }

            for (int i = 0; i < 8; ++i)
            {
                if (collectibles[i] == null) continue;
                collectibles[i].Draw(g);
            }

            if (Level.gameState == Level.StateBoss)
            {
                // 原版血条闪烁条件在 Boss.drawHpBar 内部判断：isFlashing && flashTimer % 2 == 1
                DrawHpBar(g, isFlashing && flashTimer % 2 == 1);
            }
        }

        /// <summary>对应原版 spawnCollectibles()：最多补 3 个"心"，找空槽放入。</summary>
        private void SpawnCollectibles()
        {
            for (int i = 0; i < 3; ++i)
            {
                int slot;
                for (slot = 0; slot < 8 && collectibles[slot] != null; ++slot)
                {
                }
                if (slot >= 8)
                {
                    return;
                }
                collectibles[slot] = new Collectible(core.posX >> 10, core.posY >> 10, this);
            }
        }

        /// <summary>对应原版 onCollectibleDestroyed()：把阵亡的"心"从槽位里清掉。</summary>
        public void OnCollectibleDestroyed(Collectible collectible)
        {
            for (int i = 0; i < 8; ++i)
            {
                if (collectibles[i] != collectible) continue;
                collectibles[i] = null;
                return;
            }
        }

        public override void AdvanceStory()
        {
            GD.Print("release boss  5 ");
            base.AdvanceStory();
        }

        /// <summary>对应原版 Boss.setAction(int action, boolean noLoop)：记录待执行动作并立即改动画朝向。</summary>
        private void SetBossAction(int action, bool noLoop)
        {
            pendingAction = action;
            pendingFlag = noLoop;
            if (renderer != null)
            {
                renderer.SetDirection(action);
                renderer.SetNoLoop(noLoop);
            }
        }

        /// <summary>
        /// 对应原版 Boss.checkCollision()：玩家处于攻击/踩踏状态时，
        /// 用 5 组碰撞矩形依次与玩家判断，命中则返回组号（0 表示命中第 0 组），否则 -1。
        /// 原版用 getCollisionRects8(0, renderer.getFrameCount(), rectGroup, ...)，
        /// 其中 getFrameCount() 返回的是当前帧的 tile 索引；C# 的 SpriteData 没有这个多矩形接口，
        /// 但每个 (direction, frameIdx) 只保留一个矩形，所以这里用 GetCollisionRect 逐个组取。
        /// </summary>
        private int CheckBossCollision()
        {
            if (Player.currentState != 5 && Player.currentState != 6 && Player.currentState != 10 &&
                Player.currentState != 8)
            {
                return -1;
            }
            if (tileMap == null || renderer == null) return -1;

            int tileIndex = GetCurrentTileIndex();
            for (int rectGroup = 0; rectGroup < 5; ++rectGroup)
            {
                short[] rect = tileMap.GetCollisionRect(0, tileIndex, rectGroup, 0, 0, 0, 0, 0, 0);
                if (rect == null) continue;

                if (Player.screenX <= drawScreenX + rect[0] ||
                    Player.screenX >= drawScreenX + rect[0] + rect[2] ||
                    Player.screenY <= drawScreenY + rect[1] ||
                    Player.screenY - Player.height >= drawScreenY + rect[1] + rect[3])
                {
                    continue;
                }
                return rectGroup;
            }
            return -1;
        }

        /// <summary>对应原版 SpriteAnimator.getFrameCount()：取当前动作/朝向/帧的 tile 索引。</summary>
        private int GetCurrentTileIndex()
        {
            if (tileMap == null || renderer == null) return 0;
            FrameDef[] frames = tileMap.GetFrames(renderer.GetAction(), renderer.GetDirection());
            int frame = renderer.GetFrame();
            if (frames == null || frame < 0 || frame >= frames.Length) return 0;
            return frames[frame].TileIndex & 0xFF;
        }
    }
}
