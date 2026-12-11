using Godot;

namespace Xiyangyang.Core
{
    /// <summary>
    /// 第 2 大关 BOSS：龙蛋（Java Boss1DrakEgg.java 的 1:1 移植）。
    /// 行为：在 4 个跳跃点之间轮流弹跳（attackPhase 0~3 循环），落地后切到攻击动作，
    /// 每隔 6 帧朝当前阶段对应的斜角发射一颗闪电球（一次共 3~6 颗），放完再跳；
    /// 被玩家踩到会掉血并闪烁 32 帧，血量归零后向上飞走并解除关卡滚动锁定。
    /// </summary>
    public sealed class Boss1DrakEgg : Boss
    {
        /// <summary>4 个跳跃点，按 x、y 成对存放（对应 Java 的 jumpTargets）。</summary>
        private static readonly short[] jumpTargets = { 32, 32, 32, 96, 96, 96, 96, 32 };

        private byte attackPhase;
        private int lightningSpawnCounter;
        private int lightningBoltsRemaining;
        private readonly LightningBolt[] lightningBolts = new LightningBolt[16];
        private Texture2D[] images;

        /// <summary>闪电球用的贴图（LightningBolt 会直接读它）。</summary>
        public Texture2D spriteSheet;

        // 对应原版 Boss.setAction(int, boolean) 里的"待执行动作 / 是否播一次"，
        // 受击闪烁结束时（flashTimer >= 32）会把它写回到 renderer。
        private int pendingAction;
        private bool pendingFlag;

        private readonly Body body;

        /// <summary>
        /// 定点数移动与动作切换的载体。
        /// C# 的 Boss 基类并没有继承 GameEntity（Java 里 Boss extends GameEntity），
        /// 为了不修改 Boss.cs，这里用 GameEntity 的子类复用已经逐行移植好的
        /// posX/target/sin 查表运动逻辑，再把 reset/onHit 回调转回本 BOSS 的状态机。
        /// </summary>
        private sealed class Body : GameEntity
        {
            private readonly Boss1DrakEgg owner;

            public Body(Boss1DrakEgg owner)
            {
                this.owner = owner;
            }

            // 对应 Java GameEntity.update() 里对 reset(byte) 的虚调用
            public override void Reset(sbyte action) => owner.ResetAction(action);

            // 对应 Java GameEntity.update() 里对 onHit(byte) 的虚调用
            public override void OnHit(sbyte action) => owner.HitAction(action);
        }

        public Boss1DrakEgg(int hp) : base(hp)
        {
            body = new Body(this);
            body.SetAction(0);          // 原版 this.setAction((byte)0)
            attackPhase = 0;
            LoadResources();            // 原版构造函数里调用的 onUpdate()
        }

        /// <summary>对应 Java 的 onUpdate()：读贴图和 boss1.dat（原版的 try/catch 只是打印堆栈）。</summary>
        private void LoadResources()
        {
            images = GameConfig.ScreenWidth == 128 ? new Texture2D[1] : new Texture2D[3];
            images[0] = GameRenderer.LoadPng("boss1");
            if (GameConfig.ScreenWidth != 128)
            {
                images[1] = GameRenderer.LoadPng("lightning");
                images[2] = GameRenderer.LoadPng("light2");
            }

            tileMap = new SpriteData();
            tileMap.Load("boss1.dat", new[] { 0 }, new int[0]);
            for (int i = 0; i < images.Length; ++i)
            {
                tileMap.SetImage(i, images[i]);
            }

            renderer = new SpriteAnimator(tileMap);
            renderer.SetImages(images);
            SetActionNoLoop(0, false);   // 原版 this.setAction(0, false)：direction=0、循环播放

            spriteSheet = GameRenderer.LoadPng("lightningball");
        }

        public override void Update()
        {
            // 对应 Java Boss.update() 的受击闪烁计时：满 32 帧后熄灭并写回待执行动作
            if (isFlashing)
            {
                flashTimer = (short)(flashTimer + 1);
                if (flashTimer >= 32)
                {
                    isFlashing = false;
                    flashTimer = 0;
                    SetActionNoLoop(pendingAction, pendingFlag);
                }
            }

            // 对应 super.update()（GameEntity.update：动作切换 -> onHit -> 坐标换算）
            body.Update();

            // 把定点坐标同步给基类用的 world 坐标，再换算屏幕坐标
            // （原版 drawX/drawY 就等于 screenX / worldToScreenY(screenY)）
            worldX = (short)(body.posX >> 10);
            worldY = (short)(body.posY >> 10);
            SyncScreens();
        }

        /// <summary>对应 Java 的 reset(byte action)：每次切换动作时先执行一次。</summary>
        private void ResetAction(sbyte action)
        {
            switch (action)
            {
                case 0:
                    body.SetPosition(150, 32);
                    body.SetSpeed(4096);
                    body.SetTarget(jumpTargets[2 * attackPhase], jumpTargets[2 * attackPhase + 1]);
                    return;

                case 1:
                    lightningSpawnCounter = 0;
                    lightningBoltsRemaining = GameRenderer.RandomInt(3, 6);
                    if (isFlashing)
                    {
                        // 受击闪烁期间先写回攻击动作（原版是 setAction(1, true)，反编译时被误解析成 attackPhase = 1）
                        SetActionNoLoop(1, false);
                        return;
                    }
                    SetActionNoLoop(1, false);   // false = 循环动画
                    return;

                case 2:
                    SetActionNoLoop(0, false);   // false = 循环动画
                    attackPhase = (byte)((attackPhase + 1) % 4);
                    body.SetTarget(jumpTargets[2 * attackPhase], jumpTargets[2 * attackPhase + 1]);
                    return;

                case 3:
                    body.SetTarget(body.posX >> 10, -10);
                    return;
            }
        }

        /// <summary>对应 Java 的 onHit(byte action)：每帧的动作逻辑。</summary>
        private void HitAction(sbyte action)
        {
            switch (action)
            {
                case 0:
                    if (!body.HasReachedTarget()) break;
                    body.SetSpeed(1024);
                    body.SetAction(1);
                    break;

                case 1:
                    // 原版这里比较的是基类的 actionTick（反编译时被误写成闪电球计数 lightningBoltsRemaining，
                    // 而该计数只有 3~6，永远到不了 32），于是放完闪电球后动作一直停在 1，BOSS 就卡在原地不动。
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
                        for (slot = 0; slot < 16 && lightningBolts[slot] != null; ++slot)
                        {
                        }
                        if (slot < 16)
                        {
                            lightningBolts[slot] = new LightningBolt(body.posX >> 10, (body.posY >> 10) - 10,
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

            for (int i = 0; i < 16; ++i)
            {
                if (lightningBolts[i] == null) continue;
                lightningBolts[i].Update();
            }

            if (action == 1 || action == 2)
            {
                int collisionResult = CheckCollision();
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
                for (int i = 0; i < 16; ++i)
                {
                    if (lightningBolts[i] == null || lightningBolts[i].CheckCollision() != 0) continue;
                    GameEntity.KnockbackPlayer();
                    return;
                }
            }
        }

        public override void Draw(Graphics g)
        {
            SyncScreens();

            // 对应原版 Boss.drawWithHpBar：先整屏裁剪，再画 BOSS 本体，最后画血条
            g.SetClip(0, 0, GameConfig.ScreenWidth, GameConfig.ScreenHeight);
            DrawBossSprite(g);

            // 原版只在 BOSS 战状态下画血条（GameCanvas.gameState == 18）
            if (Level.gameState == Level.StateBoss)
            {
                DrawHpBar(g, isFlashing && flashTimer % 2 == 1);
            }
        }

        /// <summary>对应 Java 的 drawBoss()：本体动画 + 全部闪电球（touchX/touchY 在移植版恒为 0，直接省略）。</summary>
        private void DrawBossSprite(Graphics g)
        {
            if (renderer != null)
            {
                renderer.Draw(g, drawScreenX, drawScreenY);
                renderer.Tick();
            }

            for (int i = 0; i < 16; ++i)
            {
                if (lightningBolts[i] == null) continue;
                lightningBolts[i].Draw(g);
            }
        }

        /// <summary>对应 Java 的 onDefeat()：被打中但还没死时切到受击朝向。</summary>
        public void OnDefeat()
        {
            renderer?.SetDirection(2);
            renderer?.SetNoLoop(false);   // 原版 a(true) = 循环；本工程 SetNoLoop(false) 才是循环
        }

        /// <summary>对应 Java 的 onDefeatEnd()：血量归零后向上飞走。</summary>
        public void OnDefeatEnd()
        {
            body.SetAction(3);
            renderer?.SetDirection(2);
            renderer?.SetNoLoop(false);
        }

        /// <summary>对应 Java 基类的 defeat()：清闪烁、给奖励分、进入死亡动作。</summary>
        private void Defeat()
        {
            isFlashing = false;
            flashTimer = 0;
            Player.isInvincible = true;
            Player.comboCount += 10000;
            // 原版这里还有 GameCanvas.isGameRunning = true（触发屏幕抖动 24 帧），
            // 抖动是靠 touchX/touchY 实现的，移植版恒为 0，所以这一句省略。
            OnDefeatEnd();
        }

        /// <summary>对应 Java 的 setJumpTarget(int damage)：扣血 + 进入闪烁。</summary>
        public void SetJumpTarget(int damage)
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

        /// <summary>对应 Java 的 onLightningHit(LightningBolt)：闪电球飞出屏幕后回收自己占的槽位。</summary>
        public void OnLightningHit(LightningBolt bolt)
        {
            for (int i = 0; i < 16; ++i)
            {
                if (lightningBolts[i] != bolt) continue;
                lightningBolts[i] = null;
                return;
            }
        }

        public override void AdvanceStory()
        {
            GD.Print("release boss  2 ");
            base.AdvanceStory();
            if (images != null)
            {
                for (int i = 0; i < images.Length; ++i)
                {
                    images[i] = null;
                }
            }
        }

        /// <summary>对应 Java 基类 Boss.setAction(int action, bool noLoop)。</summary>
        private void SetActionNoLoop(int action, bool noLoop)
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
        /// 对应 Java 基类 Boss.checkCollision()：返回命中的碰撞组下标（0 才是"踩到本体"），-1 表示没碰到。
        /// TODO: C# 的 SpriteData 没有 getCollisionRects8（一次取一组的全部矩形），
        /// 这里退化成 GetCollisionRect 每帧只取该组的第一个矩形，boss1.dat 每组正好只有 1 个矩形，结果一致。
        /// </summary>
        private int CheckCollision()
        {
            if (tileMap == null || renderer == null) return -1;

            if (Player.currentState != 5 && Player.currentState != 6 &&
                Player.currentState != 10 && Player.currentState != 8)
            {
                return -1;
            }

            int frameTileIndex = GetFrameTileIndex();
            for (int rectGroup = 0; rectGroup < 5; ++rectGroup)
            {
                short[] rect = tileMap.GetCollisionRect(0, frameTileIndex, rectGroup, 0, 0, 0, 0, 0, 0);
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

        /// <summary>
        /// 对应 Java SpriteAnimator.getFrameCount()：取当前帧的 tileIndex（也就是 .dat 里的 tile 组下标）。
        /// TODO: C# 的 SpriteAnimator 没有这个方法，这里用 SpriteData.GetFrames 还原。
        /// </summary>
        private int GetFrameTileIndex()
        {
            var frames = tileMap?.GetFrames(renderer.GetAction(), renderer.GetDirection());
            int frame = renderer.GetFrame();
            if (frames == null || frame < 0 || frame >= frames.Length) return 0;
            return frames[frame].TileIndex & 0xFF;
        }
    }
}
