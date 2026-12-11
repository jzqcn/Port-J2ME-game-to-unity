using Godot;

namespace Xiyangyang.Core
{
    /// <summary>
    /// 第 4 大关 BOSS：螃蟹（java_layer/src/com/xy/Boss3Crab.java 的 1:1 移植）。
    /// 行为：
    ///  - 登场：动作 0 在 (103, 83) 落地并"播一次"动画，播完后切到动作 1；
    ///  - 动作 1 召唤循环：受击时把玩家当前位置登记到 3 个空召唤槽之一（beePositions），
    ///    槽里画的是 p26 那张 4 帧小螃蟹贴图（从左往右逐帧播放，画完 3 帧就清空）；
    ///  - 每受两次攻击（attackPhase 异或一次）在动作 1 里切换朝向 1/2 播一次喷吐动画；
    ///  - 掉光一次血（onDefeat）后朝 3 播放并清空召唤计数，继续循环；
    ///  - 彻底死亡后切到动作 2，movePatternIdx 累加到 32 时把 IsFinished 置位，恢复关卡滚动。
    /// 原始数据里螃蟹不会移动，位置在整个战斗过程中固定不变。
    /// </summary>
    public sealed class Boss3Crab : Boss
    {
        private static int instanceCount = 0;
        private static int defeatCount = 0;

        private byte attackPhase;
        private int summonCount;
        private bool isSummoning;
        private int movePatternIdx;
        private readonly int[][] beePositions = new int[3][];

        /// <summary>原版单独的 bossAnim 引用（和 renderer 指向同一个 SpriteAnimator）。</summary>
        private SpriteAnimator bossAnim;

        // 原版继承自 GameEntity 的动作状态机字段：本工程 Boss 基类不继承 GameEntity，故就地保留。
        private sbyte currentAction = 100;
        private sbyte nextAction = 100;
        private short actionTick;

        // 原版 Boss.pendingAction / Boss.pendingFlag，配合 Boss.setAction(int, boolean) 使用。
        private int pendingAction;
        private bool pendingFlag;

        public Boss3Crab(int unused) : base(20)
        {
            // 原版按机身屏幕宽度改写出生点；本工程屏幕固定 360，实际只会命中 360 这一档。
            // 这里先取到局部变量，避免常量折叠把其余分支判成"无法访问的代码"（CS0162），分支表保持原样。
            int screenWidth = GameConfig.ScreenWidth;
            if (screenWidth != 128)
            {
                if (screenWidth == 176)
                {
                    instanceCount = 104;
                    defeatCount = 84;
                }
                else if (screenWidth == 208)
                {
                    instanceCount = 103;
                    defeatCount = 84;
                }
                else if (screenWidth == 240)
                {
                    instanceCount = 104;
                    defeatCount = 86;
                }
                else if (screenWidth == 320)
                {
                    instanceCount = 103;
                    defeatCount = 80;
                }
                else if (screenWidth == 360)
                {
                    instanceCount = 103;
                    defeatCount = 83;
                }
            }

            SetAction((sbyte)0);
            attackPhase = 0;
            summonCount = 0;
            isSummoning = true;
            for (int i = 0; i < 3; ++i)
            {
                beePositions[i] = new int[3];
                beePositions[i][0] = -1;
            }

            OnUpdate();
        }

        /// <summary>对应 Java onUpdate()：装载 boss3.dat 的 0 号动作 + boss3 贴图。</summary>
        public void OnUpdate()
        {
            int[] actionIds = { 0 };
            int[] imageIds = new int[0];
            Texture2D image = GameRenderer.LoadPng("boss3");
            tileMap = new SpriteData();
            // 原版 load 失败会走 catch 并打印堆栈，这里用返回值判断（失败则 bossAnim 保持 null，绘制时跳过）
            if (tileMap.Load("boss3.dat", actionIds, imageIds))
            {
                tileMap.SetImage(0, image);
                bossAnim = new SpriteAnimator(tileMap);
                renderer = bossAnim;
                SetBossAction(0, false);
            }
        }

        /// <summary>对应原版 GameEntity.setAction(byte)：设置"待执行动作"，下一帧 Update 才真正切换。</summary>
        private void SetAction(sbyte action) => nextAction = action;

        /// <summary>
        /// 对应原版 Boss.setAction(int action, boolean noLoop)：记下挂起动作并立刻切动画方向。
        /// TODO: 本工程 Boss 基类没有 pendingAction/pendingFlag 和这个重载，就地实现。
        /// </summary>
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

        /// <summary>
        /// 本工程 SpriteAnimator 没有 getFrameCount()，用它等价还原：
        /// 原版 getFrameCount() 返回的其实是"当前帧的 tile 组下标"（frames[frame][0][0] &amp; 0xFF）。
        /// </summary>
        private int GetFrameCount()
        {
            if (tileMap == null || renderer == null) return 0;
            FrameDef[] frames = tileMap.GetFrames(renderer.GetAction(), renderer.GetDirection());
            int frame = renderer.GetFrame();
            if (frames == null || frame < 0 || frame >= frames.Length) return 0;
            return frames[frame].TileIndex & 0xFF;
        }

        public override void Update()
        {
            // 原版 Boss.update()：受击闪烁计时 32 帧，结束后补执行挂起的动作。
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

            // 原版 GameEntity.update()：动作切换 → reset() → onHit() → 帧计数 → 坐标同步。
            if (currentAction != nextAction)
            {
                actionTick = 0;
                currentAction = nextAction;
                Reset(currentAction);
            }
            OnHit(currentAction);
            actionTick = (short)(actionTick + 1);
            SyncScreens();
        }

        /// <summary>对应原版 reset(byte action)。</summary>
        private void Reset(sbyte action)
        {
            switch (action)
            {
                case 0:
                    // 原版 setPosition(instanceCount, defeatCount)（定点 <<10）；Boss 基类用 worldX/worldY 直接存世界坐标。
                    worldX = (short)instanceCount;
                    worldY = (short)defeatCount;
                    // 原版 a(0, false) = 播一次就结束（动画播完才进动作 1）；本工程 SetNoLoop(true) 才是播一次。
                    SetBossAction(0, true);
                    return;
                case 1:
                    isSummoning = true;
                    attackPhase = 0;
                    summonCount = 0;
                    return;
                case 2:
                    movePatternIdx = 0;
                    break;
            }
        }

        /// <summary>对应原版 onHit(byte action)：每帧的动作逻辑 + 碰撞/受击结算。</summary>
        private void OnHit(sbyte action)
        {
            switch (action)
            {
                case 0:
                    if (bossAnim == null || !bossAnim.IsFinished()) break;
                    SetAction((sbyte)1);
                    break;

                case 1:
                    if (isFlashing || !isSummoning) break;
                    isSummoning = false;
                    if (summonCount > 0)
                    {
                        summonCount = 0;
                        attackPhase = (byte)(attackPhase ^ 1);
                    }
                    ++summonCount;
                    if (attackPhase == 0)
                    {
                        bossAnim?.SetDirection(1);
                        bossAnim?.SetNoLoop(true);
                        break;
                    }
                    bossAnim?.SetDirection(2);
                    bossAnim?.SetNoLoop(true);
                    break;

                case 2:
                    if (movePatternIdx >= 32)
                    {
                        IsFinished = true;   // 原版 GameCanvas.isScrolling = true
                    }
                    ++movePatternIdx;
                    break;
            }

            int collisionResult = CheckCollision();
            action = (sbyte)collisionResult;
            if (collisionResult == 0)
            {
                if (GameEntity.IsPlayerAttacking())
                {
                    Player.JumpLeft();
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
                    int playerY = Player.worldY;
                    int playerX = Player.worldX;
                    for (int i = 0; i < 3; ++i)
                    {
                        if (beePositions[i][0] != -1) continue;
                        beePositions[i][0] = 0;
                        beePositions[i][1] = playerX;
                        beePositions[i][2] = playerY;
                        // 原版这里 break hitBlock 直接跳出整个方法，等价于直接 return。
                        return;
                    }
                    // 3 个槽都占满时原版也是 return。
                    return;
                }
                // 原版 this.checkPlayerStomp()（GameEntity 的实例方法）；TODO: Boss 不继承 GameEntity，就地实现。
                if (Player.currentState == 10) GameEntity.KnockbackPlayer();
                return;
            }
            if (action == 2 || action == 1)
            {
                GameEntity.KnockbackPlayer();
            }
        }

        /// <summary>对应原版 Boss.checkCollision()：逐组检查碰撞矩形，返回命中的组号（0..4），没命中返回 -1。</summary>
        private int CheckCollision()
        {
            if (Player.currentState != 5 && Player.currentState != 6 && Player.currentState != 10 &&
                Player.currentState != 8)
            {
                return -1;
            }

            int tileSetIndex = GetFrameCount();
            for (int rectGroup = 0; rectGroup < 5; ++rectGroup)
            {
                // TODO: 本工程 SpriteData 还没有 getCollisionRects8()（一次返回该帧的全部矩形），
                //       这里用 getCollisionRect 只取该帧第 0 个矩形；已核对 boss3.dat 每帧最多 1 个矩形，结果与原版一致。
                short[] rect = tileMap?.GetCollisionRect(0, tileSetIndex, rectGroup, 0, 0, 0, 0, 0, 0);
                if (rect == null || rect.Length == 0) continue;
                if (Player.screenX <= drawScreenX + rect[0] || Player.screenX >= drawScreenX + rect[0] + rect[2] ||
                    Player.screenY <= drawScreenY + rect[1] ||
                    Player.screenY - Player.height >= drawScreenY + rect[1] + rect[3]) continue;
                return rectGroup;
            }
            return -1;
        }

        /// <summary>
        /// 对应原版 Boss.defeat()（玩家把血打空的那一刻）。
        /// TODO: 本工程 Boss 基类没有 defeat()，这里按 Java 版逐行实现。
        /// </summary>
        private void Defeat()
        {
            isFlashing = false;
            flashTimer = 0;
            Player.isInvincible = true;
            Player.comboCount += 10000;
            // 原版 GameCanvas.isGameRunning = true；本工程的关卡循环由 Level 接管，这里不需要额外处理。
            OnDefeatEnd();
        }

        /// <summary>对应原版 onDefeat()：血掉光但还没死，朝 3 播放并重置召唤循环。</summary>
        private void OnDefeat()
        {
            bossAnim?.SetDirection(3);
            bossAnim?.SetNoLoop(false);
            isSummoning = true;
            summonCount = 0;
            attackPhase = (byte)(attackPhase ^ 1);
        }

        /// <summary>对应原版 onDefeatEnd()：切到动作 2（移动/收尾阶段）。</summary>
        private void OnDefeatEnd()
        {
            SetAction((sbyte)2);
            bossAnim?.SetDirection(3);
            bossAnim?.SetNoLoop(false);
        }

        public override void Draw(Graphics g)
        {
            // 原版 GameEntity.update 每帧同步屏幕坐标；这里再同步一次，保证 Draw 先于 Update 被调用时也能画对位置。
            SyncScreens();

            // 原版 Boss.drawWithHpBar 先做整屏裁剪。
            g.SetClip(0, 0, GameConfig.ScreenWidth, GameConfig.ScreenHeight);

            if (bossAnim != null)
            {
                // 原版画在 drawX/drawY（屏幕坐标）上；触屏偏移 touchX/touchY 在本工程恒为 0，故省略。
                bossAnim.Draw(g, drawScreenX, drawScreenY);
                bossAnim.Tick();
                if (bossAnim.IsFinished())
                {
                    isSummoning = true;
                }
            }

            for (int i = 0; i < 3; ++i)
            {
                if (beePositions[i][0] == -1) continue;
                // 原版 GameCanvas.imgBg2 就是 p26 贴图，本工程对应 Level.imgBg2（Battle 前可能未加载，先判空跳过）。
                if (Level.imgBg2 == null) continue;
                int imgW = Level.imgBg2.GetWidth();
                int imgH = Level.imgBg2.GetHeight() / 4;
                int screenWidth = GameConfig.ScreenWidth;
                if (screenWidth == 128 || screenWidth == 176)
                {
                    imgH = Level.imgBg2.GetHeight() / 2;
                }
                GameRenderer.DrawImageRegion(g, Level.imgBg2,
                    Level.WorldToScreenX(beePositions[i][1]) - imgW / 2,
                    Level.WorldToScreenY(Level.WorldToScreenYScale(beePositions[i][2])) - imgH / 2,
                    0, beePositions[i][0] * imgH, imgW, imgH);
                beePositions[i][0]++;
                if (beePositions[i][0] != 3) continue;
                beePositions[i][0] = -1;
            }

            // 原版 Boss.drawWithHpBar 只在 BOSS 战状态（state 18）画血条；
            // 闪烁条件同 Java drawHpBar：isFlashing 且 flashTimer 为奇数。
            if (Level.gameState == Level.StateBoss)
            {
                bool flashing = isFlashing && flashTimer % 2 != 0;
                DrawHpBar(g, flashing);
            }
        }

        /// <summary>对应原版 advanceStory()：只是清掉动画资源的空实现转发。</summary>
        public override void AdvanceStory()
        {
            base.AdvanceStory();
        }
    }
}
