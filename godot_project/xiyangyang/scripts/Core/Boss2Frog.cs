using Godot;

namespace Xiyangyang.Core
{
    /// <summary>
    /// 第 3 关 BOSS：青蛙（Java Boss2Frog.java 的 1:1 移植，黑大帅第二形态）。
    ///
    /// 行为（与原版一致）：
    ///  - 身体精灵 boss2_0.dat 由基类 renderer/tileMap 承载，一直画在背景之前；
    ///  - 舌头精灵 boss2_1.dat 由本类第二个 animator 承载，只在动作 2 时画（原版画在背景之后的前景层），
    ///    舌头动画播到第 8 帧就按 teleportPattern 切换一组"吐舌头"朝向，循环往复；
    ///  - 动作流转：0(待机) -> 1(准备，20 帧) -> 2(吐舌头攻击，直到被打死) -> 3(战败退场，滚屏 32 帧)。
    /// </summary>
    public sealed class Boss2Frog : Boss
    {
        private static int instanceCount = 0;
        private static int defeatCount = 0;

        // 定义动作3(战败)时的帧计数
        private int teleportX;
        // 动作2中不断累加的角度计数(原版中只累加未使用, 保留以保持行为一致)
        private int teleportY;

        // 动作状态机（原版这三个字段在 GameEntity 里）
        private sbyte currentAction = 100;
        private sbyte nextAction = 100;
        private short actionTick;

        // 对应原版 Boss.pendingAction/pendingFlag：闪烁结束后要恢复的动作
        private int pendingAction;
        private bool pendingFlag;

        // boss2_0.dat 的动画(与基类 renderer 是同一个对象)
        private SpriteAnimator animFrames;
        // boss2_1.dat 的舌头数据与动画(第二个 animator)
        private SpriteData tongueData;
        private SpriteAnimator tongueAnim;
        private Texture2D[] images;
        private readonly int[] teleportPattern = { 0, 3, 0, 3, 1, 2, 1, 2 };
        private int patternIndex = 0;

        public Boss2Frog(int unused) : base(40)
        {
            // 出生点按屏幕宽度决定（原版这里根据 screenWidth 设置 instanceCount/defeatCount）
            int screenWidth = GameConfig.ScreenWidth;
            if (screenWidth != 128)
            {
                if (screenWidth == 176)
                {
                    instanceCount = 64;
                    defeatCount = 80;
                }
                else if (screenWidth == 208)
                {
                    instanceCount = 64;
                    defeatCount = 82;
                }
                else if (screenWidth == 240)
                {
                    instanceCount = 64;
                    defeatCount = 82;
                }
                else if (screenWidth == 320)
                {
                    instanceCount = 64;
                    defeatCount = 110;
                }
                else if (screenWidth == 360)
                {
                    instanceCount = 64;
                    defeatCount = 65;
                }
            }

            SetEntityAction(0);   // 原版 this.setAction((byte)0)
            LoadSprites();        // 原版 this.onUpdate()
        }

        /// <summary>对应原版 onUpdate()：加载 boss2_0.dat(身体) 和 boss2_1.dat(舌头) 两套精灵。</summary>
        private void LoadSprites()
        {
            images = new Texture2D[1];
            images[0] = GameRenderer.LoadPng("boss2");

            // 身体: boss2_0.dat, 交给基类的 tileMap/renderer
            var bodyData = new SpriteData();
            if (!bodyData.Load("boss2_0.dat", new[] { 0 }, new int[0])) return;
            bodyData.SetImage(0, images[0]);
            tileMap = bodyData;
            renderer = new SpriteAnimator(bodyData);
            renderer.SetImages(new[] { images[0] });
            animFrames = renderer;
            // 注意: 本工程 SpriteAnimator.setNoLoop 的语义和原版 a(boolean) 相反
            // (这里 false = 循环播放, true = 播一次停在最后一帧)
            SetBossAction(0, false);

            // 舌头: boss2_1.dat, 单独一个 animator
            var tongue = new SpriteData();
            if (!tongue.Load("boss2_1.dat", new[] { 0 }, new int[0])) return;
            tongue.SetImage(0, images[0]);
            tongueData = tongue;
            tongueAnim = new SpriteAnimator(tongueData);
            tongueAnim.SetImages(new[] { images[0] });
            tongueAnim.SetDirection(0);
            tongueAnim.SetNoLoop(false);
        }

        /// <summary>对应原版 GameEntity.setAction(byte)：只登记下一帧要切换到的动作。</summary>
        private void SetEntityAction(sbyte action)
        {
            nextAction = action;
        }

        /// <summary>对应原版 Boss.setAction(int, boolean)：立即设置渲染朝向/循环标志，并记下闪烁后要恢复的动作。</summary>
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

        /// <summary>对应原版 reset(byte)：动作切换时的进入逻辑。</summary>
        private void ResetAction(sbyte action)
        {
            switch (action)
            {
                case 0:
                    // 原版 setPosition(instanceCount, defeatCount)
                    worldX = (short)instanceCount;
                    worldY = (short)defeatCount;
                    break;

                case 1:
                    SetBossAction(1, false);
                    break;

                case 2:
                    patternIndex = 1;
                    SetBossAction(2, false);
                    break;

                case 3:
                    if (animFrames != null)
                    {
                        animFrames.SetDirection(6);
                        animFrames.SetNoLoop(false);
                    }
                    teleportX = 0;
                    break;
            }
        }

        /// <summary>对应原版 onHit(byte)：每个动作每帧的行为，以及动作 2 的整套碰撞处理。</summary>
        private void OnHitAction(sbyte action)
        {
            switch (action)
            {
                case 0:
                    // 进入战斗后开始准备动作
                    if (Level.gameState != Level.StateBoss) break;
                    SetEntityAction(1);
                    break;

                case 1:
                    // 准备 20 帧后进入吐舌头攻击（原版比较的是基类 actionTick）
                    if (actionTick < 20) break;
                    SetEntityAction(2);
                    break;

                case 2:
                    if (isFlashing) break;
                    teleportY = (teleportY + 11) % 1440;
                    break;

                case 3:
                    // 战败退场：滚动 32 帧后推进剧情
                    if (teleportX >= 32)
                    {
                        IsFinished = true;   // 原版 GameCanvas.isScrolling = true
                    }
                    ++teleportX;
                    break;
            }

            if (action != 2) return;

            int collisionResult = CheckCollision();
            if (collisionResult == 0)
            {
                if (GameEntity.IsPlayerAttacking())
                {
                    GameEntity.HurtPlayer();
                    int damage = Player.maxHp;
                    if (isFlashing) return;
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

                // 原版 GameEntity.checkPlayerStomp() 是 final 实例方法，C# 的 Boss 不继承 GameEntity，
                // 这里照抄它的一行逻辑
                if (Player.currentState == 10) GameEntity.KnockbackPlayer();
                return;
            }

            if (currentAction != 2) return;

            // 舌头命中玩家 -> 击退玩家
            int tongueTileIndex = GetTileIndex(tongueData, tongueAnim);
            for (int group = 0; group < 2; ++group)
            {
                short[][] rects = GetCollisionRects8(tongueData, tongueTileIndex, group);
                if (rects == null || rects.Length == 0) continue;
                for (int j = 0; j < rects.Length; ++j)
                {
                    if (Player.screenX <= drawScreenX + rects[j][0]
                        || Player.screenX >= drawScreenX + rects[j][0] + rects[j][2]
                        || Player.screenY <= drawScreenY + rects[j][1]
                        || Player.screenY - Player.height >= drawScreenY + rects[j][1] + rects[j][3])
                    {
                        continue;
                    }
                    GameEntity.KnockbackPlayer();
                    return;
                }
            }
        }

        /// <summary>对应原版 Boss.defeat()：血尽后的收尾。</summary>
        private void Defeat()
        {
            isFlashing = false;
            flashTimer = 0;
            Player.isInvincible = true;
            Player.comboCount += 10000;
            // 原版还有 GameCanvas.isGameRunning = true，本工程没有这个开关（运行中恒为 true）
            OnDefeatEnd();
        }

        /// <summary>对应原版 onDefeat()：受击但没死时的表现。</summary>
        private void OnDefeat()
        {
            if (animFrames != null)
            {
                animFrames.SetDirection(6);
                animFrames.SetNoLoop(false);
            }
        }

        /// <summary>对应原版 onDefeatEnd()：切到动作 3(战败退场)。</summary>
        private void OnDefeatEnd()
        {
            SetEntityAction(3);
            if (animFrames != null)
            {
                animFrames.SetDirection(6);
                animFrames.SetNoLoop(false);
            }
        }

        /// <summary>对应原版 Boss.checkCollision()：身体碰撞检测，返回命中的碰撞组号（没命中返回 -1）。</summary>
        private int CheckCollision()
        {
            if (Player.currentState != 5 && Player.currentState != 6 && Player.currentState != 10 &&
                Player.currentState != 8)
            {
                return -1;
            }

            int tileIndex = GetTileIndex(tileMap, renderer);
            for (int rectGroup = 0; rectGroup < 5; ++rectGroup)
            {
                short[][] rects = GetCollisionRects8(tileMap, tileIndex, rectGroup);
                if (rects == null || rects.Length == 0) continue;
                for (int i = 0; i < rects.Length; ++i)
                {
                    if (Player.screenX <= drawScreenX + rects[i][0]
                        || Player.screenX >= drawScreenX + rects[i][0] + rects[i][2]
                        || Player.screenY <= drawScreenY + rects[i][1]
                        || Player.screenY - Player.height >= drawScreenY + rects[i][1] + rects[i][3])
                    {
                        continue;
                    }
                    return rectGroup;
                }
            }
            return -1;
        }

        /// <summary>
        /// 对应原版 SpriteAnimator.getFrameCount()。名字有误导：它返回的是"当前帧的 tile 索引"
        /// (frameData[0] &amp; 0xFF)，原版正是拿这个索引去查每个方向各自的碰撞组。
        /// </summary>
        private static int GetTileIndex(SpriteData data, SpriteAnimator anim)
        {
            if (data == null || anim == null) return 0;
            FrameDef[] frames = data.GetFrames(anim.GetAction(), anim.GetDirection());
            int frame = anim.GetFrame();
            if (frames == null || frame < 0 || frame >= frames.Length) return 0;
            return frames[frame].TileIndex & 0xFF;
        }

        /// <summary>
        /// 对应原版 SpriteData.getCollisionRects8(0, direction, frameIdx, ...)：取某一帧的全部碰撞矩形。
        /// TODO: C# 版 SpriteData 没有移植 getCollisionRects8（GetCollisionRect 的 rectIdx 参数不生效，
        /// 每组只能取到第 0 块矩形），所以这里返回的数组只有一块；要完整还原舌头/身体的多矩形碰撞，
        /// 需要给 SpriteData 补一个 GetCollisionRects8。
        /// </summary>
        private static short[][] GetCollisionRects8(SpriteData data, int direction, int frameIdx)
        {
            if (data == null) return null;
            short[] rect = data.GetCollisionRect(0, direction, frameIdx, 0, 0, 0, 0, 0, 0);
            if (rect == null) return null;
            return new[] { rect };
        }

        public override void Update()
        {
            // ---- 基类 Boss.update()：受击闪烁计时 ----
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

            // ---- 基类 GameEntity.update()：动作状态机 ----
            if (currentAction != nextAction)
            {
                actionTick = 0;
                currentAction = nextAction;
                ResetAction(currentAction);
            }
            OnHitAction(currentAction);
            actionTick = (short)(actionTick + 1);

            // 动画推进必须走 60ms 逻辑帧，不能放在 Draw() 里：
            // boss2_1.dat 舌头每帧 delay 全是 0/1，Tick() 一调用就前进一帧。
            // Godot 的 _Draw 是 60fps，原版 paint 是 sleep(60) 的 16fps，
            // 若跟着绘制走舌头会快约 3.6 倍（伸舌头一闪而过）。
            if (renderer != null)
            {
                renderer.Tick();
            }
            if (currentAction == 2 && tongueAnim != null && !isFlashing)
            {
                tongueAnim.Tick();
                if (tongueAnim.GetFrame() == 8)
                {
                    renderer?.SetDirection(2 + teleportPattern[patternIndex]);
                    renderer?.SetNoLoop(false);
                    tongueAnim.SetDirection(teleportPattern[patternIndex]);
                    tongueAnim.SetNoLoop(true);
                    patternIndex = patternIndex < teleportPattern.Length - 1 ? patternIndex + 1 : 0;
                }
            }

            SyncScreens();
        }

        /// <summary>
        /// 原版把 BOSS 的绘制拆成两次调用：drawWithHpBar(身体 + 血条，在背景之前) 和
        /// drawTeleportEffect(舌头 + 血条，在背景之后)。这里按同样的顺序合成一个 Draw。
        /// </summary>
        public override void Draw(Graphics g)
        {
            SyncScreens();

            g.SetClip(0, 0, GameConfig.ScreenWidth, GameConfig.ScreenHeight);
            DrawBoss(g);
            DrawTeleportEffect(g);

            // 原版 drawWithHpBar 和 drawTeleportEffect 末尾各画一次血条（同一位置重叠），这里只画一次
            if (Level.gameState == Level.StateBoss)
            {
                DrawHpBar(g, isFlashing && flashTimer % 2 == 1);
            }
        }

        /// <summary>身体画在背景之前(原版顺序)，因此 Y 用地图卷动值补偿。动画 Tick 已移到 Update()。</summary>
        private void DrawBoss(Graphics g)
        {
            if (renderer != null)
            {
                renderer.Draw(g, screenX, screenY - StageMap.ScrollY);
            }
        }

        /// <summary>舌头画在背景之后(前景层)。Tick 与朝向切换已移到 Update()，这里只负责绘制。</summary>
        private void DrawTeleportEffect(Graphics g)
        {
            if (currentAction != 2 || tongueAnim == null)
            {
                return;
            }

            g.SetClip(0, 0, GameConfig.ScreenWidth, GameConfig.ScreenHeight);
            tongueAnim.Draw(g, screenX, screenY);
        }

        /// <summary>对应原版 advanceStory()：清理舌头和图片引用。</summary>
        public override void AdvanceStory()
        {
            base.AdvanceStory();
            tongueData = null;
            tongueAnim = null;
            if (images != null)
            {
                for (int i = 0; i < images.Length; ++i)
                {
                    images[i] = null;
                }
            }
        }
    }
}
