using Godot;

namespace Xiyangyang.Core
{
    /// <summary>
    /// 1:1 移植 java_layer/src/com/xy/Projectile.java（M4b：全部类型）。
    /// 坐标是定点世界坐标（worldToScreenX = w*360>>7, worldToScreenY = scale- scrollOffset）。
    /// type 说明：0 平台/地面、1 弹簧、2 敌人、3 弹簧(强)、4 奖励箱、5 奖励、6 关卡起点旗、
    ///            7 勋章、8 空、9 变身道具、10~16 关卡道具/敌人、17 终点旗、18 特效。
    /// </summary>
    public sealed class Projectile
    {
        private sbyte _bounceCount;
        // 原版 static { damageValue = 3; } —— 平台反弹高度
        private static sbyte _damageValue = 3;

        public short worldX;
        public short worldY;
        private short _startX;
        private short _startY;
        public sbyte type;
        private short _originX;
        public short targetX;
        private sbyte _moveDirection;
        public short width;
        public short height;
        private int _stateTimer;
        public bool isCollected;
        private Texture2D _sprite;
        private bool _isFirstBounce = true;
        private static bool _isOnSpring;
        public sbyte collectState;
        private int _bounceVelY;
        private sbyte _bounceDirX;

        private static int _playerWorldX;
        private static int _playerWorldY;

        // 旗子(6.png)序列帧动画用的时间累加器：1 秒播完 7 帧
        private const int FlagFrameCount = 7;
        private const float LogicStepSeconds = 0.06f;   // 和 Game.StepSeconds 一致(60ms/帧)
        private float _animTime;
        private int _flagFrame;

        public int StateTimer => _stateTimer;

        public Projectile(int x, int y, int typeParam, int targetParam, Texture2D image)
        {
            _originX = worldX = (short)x;
            worldY = (short)y;
            type = (sbyte)typeParam;
            width = GameConfig.ProjectileSizes[type][0];
            height = GameConfig.ProjectileSizes[type][1];
            targetX = (short)targetParam;
            _sprite = image;
            _moveDirection = (sbyte)(targetX > _originX ? 1 : 0);

            if (type == 7) _stateTimer = GameRenderer.RandomInt(0, 3);

            if (type == 16)
            {
                if (GameConfig.ScreenWidth == 360) worldY = (short)(worldY + 5);
            }
        }

        public bool IsOnScreen(int offsetY, int extraMargin)
        {
            int screenY0 = Level.WorldToScreenYScale(worldY);
            int screenY = Level.WorldToScreenY(screenY0);
            return screenY >= -height - 5 + offsetY && screenY <= GameConfig.ScreenHeight + extraMargin;
        }

        public void Update()
        {
            if (!IsOnScreen(-60, 0)) return;

            int projWidthWorld = (width << 7) / GameConfig.ScreenWidth;
            int projHeightWorld = (height << 7) / GameConfig.ScreenHeight;
            _playerWorldX = (Player.width << 7) / GameConfig.ScreenWidth;
            _playerWorldY = (Player.height << 7) / GameConfig.ScreenHeight;

            // 原版 update() 开头的水平移动：targetX > 0 的物件会左右来回移动（蜜蜂/巡逻怪就是靠它）
            if (!Player.isInvincible && targetX > 0)
            {
                if (_moveDirection == 1)
                {
                    worldX = (short)(worldX + 1);
                    if (targetX > _originX)
                    {
                        if (worldX > targetX) _moveDirection = 0;
                    }
                    else if (worldX > _originX) _moveDirection = 0;
                }
                else if (_moveDirection == 0)
                {
                    worldX = (short)(worldX - 1);
                    if (_originX < targetX)
                    {
                        if (worldX < _originX) _moveDirection = 1;
                    }
                    else if (worldX < targetX) _moveDirection = 1;
                }
            }

            switch (type)
            {
                case 0:
                    UpdatePlatform(projWidthWorld);
                    return;
                case 1:
                    UpdateSpring();
                    return;
                case 2:
                    UpdateEnemy(projWidthWorld, projHeightWorld);
                    return;
                case 3:
                    UpdateSpringStrong(projWidthWorld);
                    return;
                case 4:
                    UpdateRewardBox(projWidthWorld, projHeightWorld);
                    return;
                case 5:
                    UpdateReward(projWidthWorld, projHeightWorld);
                    return;
                case 6:
                    UpdateStartFlag();
                    return;
                case 7:
                    UpdateMedal(projWidthWorld, projHeightWorld);
                    return;
                case 8:
                    ++_stateTimer;
                    return;
                case 9:
                    UpdatePowerUp(projWidthWorld, projHeightWorld);
                    return;
                case 10:
                case 11:
                case 12:
                case 13:
                case 14:
                case 15:
                case 16:
                    UpdateItemGroup(projWidthWorld, projHeightWorld);
                    return;
                case 17:
                    return;
                case 18:
                    ++_stateTimer;
                    return;
            }
        }

        // ---------------------------------------------------------------- 各类型 update

        private void UpdatePlatform(int projWidthWorld)
        {
            if (Player.currentState != 2 && Player.currentState != 1)
            {
                _bounceCount = 0;
                _isOnSpring = false;
            }

            bool onTop = Player.currentState == 10 || Player.currentState == 11;
            if (!onTop
                || Player.worldX <= worldX - (_playerWorldX >> 2)
                || Player.worldX >= worldX + projWidthWorld + (_playerWorldX >> 2)
                || Player.worldY <= worldY
                || Player.worldY >= worldY + 8)
            {
                return;
            }

            if (targetX == -2)
            {
                Player.currentLevel = -2;
                _isOnSpring = true;
            }
            else if (targetX == -3)
            {
                Player.currentLevel = -3;
                _isOnSpring = true;
            }
            else if (targetX == -10 || targetX == -11 || targetX == -12)
            {
                // 原版会弹出道具教学窗(state 41/42/44)，M5 再接
                if (_isFirstBounce) _isFirstBounce = false;
            }

            if (Player.isInvincible)
            {
                Player.stateTimer = 0;
                Player.worldY = worldY + 1;
                Player.nextState = 0;
                Player.currentState = 0;
                return;
            }

            _bounceCount = _damageValue;
            Player.stateTimer = 0;
            Player.worldY = worldY + _bounceCount + 2;
            Player.nextState = 2;
            Player.currentState = 2;
        }

        private void UpdateSpring()
        {
            --_stateTimer;
            if (Player.currentState != 2 && Player.currentState != 1) _bounceCount = 0;

            bool onTop = Player.currentState == 10 || Player.currentState == 11;
            if (_stateTimer > 0 || !onTop
                || Player.worldX <= worldX - (_playerWorldX >> 2)
                || Player.worldX >= worldX + (width << 7) / GameConfig.ScreenWidth + (_playerWorldX >> 2)
                || Player.worldY <= worldY
                || Player.worldY >= worldY + 8)
            {
                return;
            }

            _stateTimer = 49;
            _bounceCount = _damageValue;
            Player.stateTimer = 0;
            Player.worldY = worldY + _bounceCount + 2;
            Player.nextState = 2;
            Player.currentState = 2;
        }

        private void UpdateEnemy(int projWidthWorld, int projHeightWorld)
        {
            if (Player.currentState != 2 && Player.currentState != 1) _bounceCount = 0;

            if ((Player.currentState == 10 || Player.currentState == 11)
                && Player.worldX > worldX - (_playerWorldX >> 2)
                && Player.worldX < worldX + projWidthWorld + (_playerWorldX >> 2)
                && Player.worldY > worldY && Player.worldY < worldY + 8)
            {
                _bounceCount = _damageValue;
                Player.stateTimer = 0;
                Player.worldY = worldY + _bounceCount + 2;
                Player.nextState = 2;
                Player.currentState = 2;
            }

            bool hurt = Player.currentState == 8 || Player.currentState == 9
                                                   || Player.currentState == 5 || Player.currentState == 6;
            // 原版 Projectile.java:190 的无敌判断：受击后的短暂无敌(invincibilityTimer)
            // 与光明道具变身(powerUpTimer)期间踩到尖刺/敌人都不受伤。
            // 之前漏了这一条，导致吃到光明花洒后碰尖刺仍进 state 11、炸出落叶碎屑。
            if (!hurt
                || Player.invincibilityTimer >= 0 || Player.powerUpTimer >= 0
                || Player.worldX <= worldX || Player.worldX >= worldX + projWidthWorld
                || Player.worldY - _playerWorldY >= worldY + projHeightWorld
                || Player.worldY - _playerWorldY <= worldY - 10)
            {
                return;
            }

            Player.worldY = worldY - 2;
            Player.stateTimer = 0;
            Player.nextState = 11;
        }

        private void UpdateSpringStrong(int projWidthWorld)
        {
            --_stateTimer;
            bool onTop = Player.currentState == 10 || Player.currentState == 11;
            if (!onTop
                || Player.worldX <= worldX - (_playerWorldX >> 2)
                || Player.worldX >= worldX + projWidthWorld + (_playerWorldX >> 2)
                || Player.worldY <= worldY
                || Player.worldY >= worldY + 8)
            {
                return;
            }

            _stateTimer = 3;
            Player.worldY = worldY + _damageValue + 2;
            Player.stateTimer = 0;
            Player.nextState = 3;
            Player.currentState = 4;
        }

        private void UpdateRewardBox(int projWidthWorld, int projHeightWorld)
        {
            --_stateTimer;
            bool airborne = Player.currentState == 8 || Player.currentState == 9
                            || Player.currentState == 5 || Player.currentState == 6;
            if (!airborne
                || Player.worldX <= worldX - (_playerWorldX >> 2)
                || Player.worldX >= worldX + projWidthWorld + (_playerWorldX >> 2)
                || Player.worldY - _playerWorldY >= worldY + projHeightWorld
                || Player.worldY - _playerWorldY <= worldY - 10)
            {
                return;
            }

            if (_isFirstBounce)
            {
                int cx = worldX + projWidthWorld / 2;
                if (Player.worldX > cx - 3 && Player.worldX < cx + 3)
                {
                    GiveReward(1000);
                    _stateTimer = 3;
                }
                else if (Player.worldX > cx - 6 && Player.worldX < cx + 6)
                {
                    GiveReward(600);
                    _stateTimer = 3;
                }
                else if (Player.worldX > worldX && Player.worldX < worldX + projWidthWorld)
                {
                    GiveReward(400);
                    _stateTimer = 3;
                }
            }

            Player.worldY = worldY - 2;
            Player.stateTimer = 0;
            Player.nextState = 9;
        }

        private void UpdateReward(int projWidthWorld, int projHeightWorld)
        {
            if (Player.currentState == 12) return;
            --_stateTimer;
            if (!_isFirstBounce || Player.worldY <= worldY - 6
                || Player.worldY >= worldY + projHeightWorld + 6)
            {
                return;
            }

            int cx = worldX + projWidthWorld / 2;
            if (Player.worldX > cx - 3 && Player.worldX < cx + 3)
            {
                GiveReward(1000);
                _stateTimer = 3;
                return;
            }
            if (Player.worldX > cx - 6 && Player.worldX < cx + 6)
            {
                GiveReward(800);
                _stateTimer = 3;
                return;
            }
            if (Player.worldX > cx - 9 && Player.worldX < cx + 9)
            {
                GiveReward(600);
                _stateTimer = 3;
                return;
            }
            if (Player.worldX <= worldX || Player.worldX >= worldX + projWidthWorld) return;

            GiveReward(400);
            _stateTimer = 3;
        }

        /// <summary>type 6 = 关卡起点的旗子（6.png 的序列帧动画，1 秒一轮）。</summary>
        private void UpdateStartFlag()
        {
            // 按真实时间推进：一轮 7 帧正好 1 秒（逻辑帧 60ms，所以 7 帧 ≈ 2.38 帧/秒）
            _animTime += LogicStepSeconds;
            if (_animTime >= 1.0f) _animTime -= 1.0f;
            _flagFrame = (int)(_animTime * FlagFrameCount);
            if (_flagFrame >= FlagFrameCount) _flagFrame = FlagFrameCount - 1;

            if (collectState == 0) collectState = 1;
            if (_isOnSpring)
            {
                _bounceCount = _damageValue;
                if (!_isFirstBounce) return;
                _isFirstBounce = false;
                collectState = 1;
                return;
            }
            _bounceCount = 0;
        }

        private void UpdateMedal(int projWidthWorld, int projHeightWorld)
        {
            ++_stateTimer;
            if (collectState == 0)
            {
                // 懒羊羊(角色2)变身时自动吸勋章
                if (Player.characterIndex == 2 && Player.powerUpTimer > 0 && IsOnScreen(30, 10))
                {
                    int[] velocity = GameRenderer.CalcVelocity(worldX, worldY, Player.worldX, Player.worldY, 2);
                    worldX = (short)(worldX + velocity[0]);
                    worldY = (short)(worldY + velocity[1]);
                }

                bool canPick = Player.currentState == 13 || Player.currentState == 8
                               || Player.currentState == 9 || Player.currentState == 5 || Player.currentState == 6;
                if (canPick
                    && Player.worldX > worldX - (_playerWorldX >> 1)
                    && Player.worldX < worldX + projWidthWorld + (_playerWorldX >> 1)
                    && Player.worldY - _playerWorldY < worldY + projHeightWorld
                    && Player.worldY - _playerWorldY > worldY - 10)
                {
                    CollectMedal();
                    return;
                }

                if (Player.currentState == 10
                    && Player.worldX > worldX - (_playerWorldX >> 1)
                    && Player.worldX < worldX + projWidthWorld + (_playerWorldX >> 1)
                    && Player.worldY > worldY && Player.worldY < worldY + 8)
                {
                    CollectMedal();
                }
                return;
            }

            if (collectState == 1)
            {
                if (_stateTimer >= 9) collectState = 2;
            }
        }

        private void CollectMedal()
        {
            _stateTimer = 0;
            collectState = 1;
            Player.totalMedals = (short)(Player.totalMedals + 1);
            Player.floatingText = (++Player.score) + "x100";
            Player.textCountdown = Player.textDisplayDuration;
            Player.comboCount += Player.score * 100;
            CheckExtraLife();
            // 收集特效由 case 7 的 collectState==1 分支绘制（7_1.png 三帧星星），无需额外粒子
        }

        private void UpdatePowerUp(int projWidthWorld, int projHeightWorld)
        {
            ++_stateTimer;
            if (collectState == 0)
            {
                bool canPick = Player.currentState == 13 || Player.currentState == 8
                               || Player.currentState == 9 || Player.currentState == 5
                               || Player.currentState == 6 || Player.currentState == 10;
                if (!canPick
                    || Player.worldX <= worldX - (_playerWorldX >> 1)
                    || Player.worldX >= worldX + projWidthWorld + (_playerWorldX >> 1)
                    || Player.worldY - _playerWorldY >= worldY + projHeightWorld
                    || Player.worldY <= worldY)
                {
                    return;
                }

                _isFirstBounce = false;
                _stateTimer = 0;
                collectState = 1;
                Player.powerUpTimer = 160;
                // 吃到变身道具：播特技横幅动画(big.dat) + 提示音
                Level.ShowBigBanner();
                return;
            }

            if (collectState == 1 && _stateTimer > 8) collectState = 2;
        }

        private void UpdateItemGroup(int projWidthWorld, int projHeightWorld)
        {
            ++_stateTimer;
            if (!_isFirstBounce && _stateTimer >= 3) _isFirstBounce = true;

            switch (collectState)
            {
                case 0:
                {
                    bool canPick = Player.currentState == 8 || Player.currentState == 9
                                   || Player.currentState == 5 || Player.currentState == 6;
                    if (canPick
                        && Player.worldX > worldX - (_playerWorldX >> 2)
                        && Player.worldX < worldX + projWidthWorld + (_playerWorldX >> 2)
                        && Player.worldY - _playerWorldY < worldY + projHeightWorld
                        && Player.worldY - _playerWorldY > worldY - 10)
                    {
                        OnCollect();
                    }

                    if (Player.currentState != 10
                        || Player.worldX <= worldX - (_playerWorldX >> 2)
                        || Player.worldX >= worldX + projWidthWorld + (_playerWorldX >> 2)
                        || Player.worldY <= worldY
                        || Player.worldY >= worldY + 8)
                    {
                        return;
                    }

                    if (Player.powerUpTimer > 0)
                    {
                        OnCollect();
                        return;
                    }

                    Player.worldY = worldY + _damageValue + 2;
                    Player.stateTimer = 0;
                    Player.nextState = 11;
                    Player.currentState = 11;
                    return;
                }

                case 1:
                    _moveDirection = (sbyte)(_stateTimer % 2);
                    worldX = _bounceDirX == 0 ? (short)(worldX - 3) : (short)(worldX + 3);
                    worldY = (short)(worldY + _bounceVelY);
                    _bounceVelY += 2;
                    return;
            }
        }

        // ---------------------------------------------------------------- 收集 / 奖励

        public void OnCollect()
        {
            if (Level.gameState == Level.StatePlay)
            {
                Player.floatingText = (++Player.highScore) + "x2000";
                Player.textCountdown = Player.textDisplayDuration;
                Player.comboCount += Player.highScore * 2000;
            }
            collectState = 1;
            _isFirstBounce = false;
            _stateTimer = 0;
            _startX = worldX;
            _startY = worldY;
            _bounceVelY = -12;
            _bounceDirX = (sbyte)(Player.worldX < worldX + (_playerWorldX >> 1) ? 1 : 0);
        }

        private void GiveReward(int amount)
        {
            _isFirstBounce = false;
            Player.unlockedLevel = amount;
            Player.comboCount += Player.unlockedLevel;
        }

        private static void CheckExtraLife()
        {
            if (Player.isAlive && Player.totalMedals >= 50)
            {
                Player.isAlive = false;
                Player.lives = (short)(Player.lives + 1);
            }
        }

        // ---------------------------------------------------------------- 绘制

        public void Draw(Graphics g)
        {
            int screenX = Level.WorldToScreenX(worldX);
            int screenY = Level.WorldToScreenYScale(worldY);
            screenY = Level.WorldToScreenY(screenY);
            int bounceOffset = Level.WorldToScreenYScale(_bounceCount);

            if (screenY < -height || screenY > GameConfig.ScreenHeight) return;
            if (_sprite == null) return;

            switch (type)
            {
                case 0:
                    GameRenderer.DrawImageTopLeft(g, _sprite, screenX, screenY + bounceOffset - 4);
                    return;

                case 1:
                    if (_stateTimer == 49 || _stateTimer <= 0)
                        DrawFrameAt(g, screenX, screenY + bounceOffset, GameConfig.AnimFrameIndices[0]);
                    else if (_stateTimer == 48)
                        DrawFrameAt(g, screenX, screenY + bounceOffset, GameConfig.AnimFrameIndices[1]);
                    else if (_stateTimer == 47)
                        DrawFrameAt(g, screenX, screenY + bounceOffset, GameConfig.AnimFrameIndices[2]);
                    return;

                case 2:
                    GameRenderer.DrawImageTopLeft(g, _sprite, screenX, screenY + bounceOffset);
                    return;

                case 3:
                    if (_stateTimer == 3 || _stateTimer <= 0)
                        DrawFrameAt(g, screenX, screenY + bounceOffset, 0);
                    else if (_stateTimer == 2)
                        DrawFrameAt(g, screenX, screenY + bounceOffset, height);
                    else if (_stateTimer == 1)
                        DrawFrameAt(g, screenX, screenY + bounceOffset, 2 * height);
                    return;

                case 4:
                {
                    // 原版 case 4 只画了受击特效(e4_1)的两个切片，静止时什么都不画，
                    // 所以 4.png(99x30 的"带箭头的花丛")在游戏里根本看不到。
                    // 这里按素材本意：静止时画花丛本体，被踩/收集时再播放特效。
                    if (!_isFirstBounce && _stateTimer <= 0) return;

                    if (_stateTimer == 1 || _stateTimer == 2)
                    {
                        var effect = Level.imgEffect1 ?? _sprite;
                        if (_stateTimer == 2)
                        {
                            GameRenderer.DrawImageRegion(g, effect, screenX, screenY + bounceOffset, 0,
                                GameConfig.BossFrameIndices[0], width,
                                GameConfig.BossFrameIndices[1] - GameConfig.BossFrameIndices[0]);
                        }
                        else
                        {
                            GameRenderer.DrawImageRegion(g, effect, screenX, screenY + bounceOffset, 0,
                                GameConfig.BossFrameIndices[1], width,
                                Mathf.Max(1, effect.GetHeight() - GameConfig.BossFrameIndices[1]));
                        }
                        return;
                    }

                    GameRenderer.DrawImageTopLeft(g, _sprite, screenX, screenY + bounceOffset);
                    return;
                }

                case 5:
                {
                    // 5.png(104x96) 按 effectFrameIndices={0,17,37,67} 切成四条：
                    //   0..17   藤蔓 / 平台上沿   ← 静止时由这里画
                    //   17..37  密集大绿叶         ← 静止时由 DrawShadow() 叠加画(下移 4px)
                    //   37..67  被踩后叶片散开     ← stateTimer==2
                    //   67..96  碎片飞散           ← stateTimer==1
                    // Java Projectile.draw case 5 静止只画 0..17，另一半在 drawShadow case 5，
                    // 两层叠起来才是完整的绿叶平台。之前误把静止帧改成 37..67（那其实是
                    // "散开的叶子+断枝"动画帧），所以 5.png 看起来是一丛断裂的叶子。
                    if (!_isFirstBounce && _stateTimer <= 0) return;

                    int oy;
                    int oh;
                    if (_stateTimer == 3 || _stateTimer <= 0)
                    {
                        oy = GameConfig.EffectFrameIndices[0];
                        oh = GameConfig.EffectFrameIndices[1] - oy;
                    }
                    else if (_stateTimer == 2)
                    {
                        oy = GameConfig.EffectFrameIndices[2];
                        oh = GameConfig.EffectFrameIndices[3] - oy;
                    }
                    else if (_stateTimer == 1)
                    {
                        oy = GameConfig.EffectFrameIndices[3];
                        oh = _sprite.GetHeight() - oy;
                    }
                    else return;

                    GameRenderer.DrawImageRegion(g, _sprite, screenX, screenY + bounceOffset,
                        0, oy, width, oh);
                    return;
                }

                case 6:
                {
                    // 6.png(45x300) 实测：旗面每隔 39px 出现一次，是"旗子飘扬"的序列帧，
                    // 这里按 39 高切帧播放（7 帧），底边对齐物件位置。
                    // FlagYOffset 是视觉微调：旗子数据点在平台上方 1 世界单位(5px)，
                    // 再抬 6px 让旗杆底部正好压在平台表面（原版这段是空实现，只能按美术对齐）。
                    // FlagYOffset 是视觉微调，推导过程：
                    //   平台(type 0)的世界坐标是 1171，绘制时又上移了 4px（DrawImageTopLeft 的 -4）；
                    //   旗子的世界坐标是 1172，比平台低 1 世界单位 = 5px。
                    //   所以旗子要抬 5 + 4 = 9px 才能让旗杆底部正好压在平台的"画面上表面"。
                    const int FrameHeight = 39;
                    const int FlagYOffset = -10;
                    GameRenderer.DrawImageRegion(g, _sprite,
                        screenX - width / 2, screenY + bounceOffset - FrameHeight + FlagYOffset,
                        0, _flagFrame * FrameHeight, width, FrameHeight);
                    return;
                }

                case 7:
                    if (collectState == 0)
                    {
                        GameRenderer.DrawImageRegion(g, _sprite, screenX, screenY + bounceOffset, 0,
                            _stateTimer % 8 / 2 * height, width, height);
                    }
                    else if (collectState == 1)
                    {
                        // 吃饼干时的星星炸开特效：7_1.png(102x174 = 3 帧 102x58)，
                        // 逐行对应原版 case 7 / collectState==1 的绘制（帧按 stateTimer%9/3 切换）
                        if (Level.imgPlayerSprite == null) return;
                        int pspriteW = Level.imgPlayerSprite.GetWidth();
                        int pspriteH = Level.imgPlayerSprite.GetHeight() / 3;
                        GameRenderer.DrawImageRegion(g, Level.imgPlayerSprite,
                            screenX - (pspriteW - GameConfig.ProjectileSizes[7][0]) / 2,
                            screenY + bounceOffset - (pspriteH - GameConfig.ProjectileSizes[7][1]) / 2,
                            0, _stateTimer % 9 / 3 * pspriteH, pspriteW, pspriteH);
                    }
                    return;

                case 8:
                    return;

                case 9:
                {
                    int frameW = _sprite.GetWidth();
                    int frameH = _sprite.GetHeight() / 4;
                    if (collectState == 0)
                    {
                        GameRenderer.DrawImageRegion(g, _sprite, screenX, screenY, 0,
                            _stateTimer % 8 / 2 * frameH, frameW, frameH);
                    }
                    return;
                }

                case 13:
                    if (collectState == 0 || collectState == 1)
                    {
                        if (_moveDirection == 0)
                        {
                            int oy = _stateTimer % 4 < 2 ? height : height;
                            GameRenderer.DrawImageRegion(g, _sprite, screenX, screenY,
                                _stateTimer % 4 < 2 ? 0 : width, oy, width, height);
                        }
                        else
                        {
                            GameRenderer.DrawImageRegion(g, _sprite, screenX, screenY,
                                _stateTimer % 4 < 2 ? 0 : width, 0, width, height);
                        }
                    }
                    return;

                case 16:
                    if (collectState == 0 || collectState == 1)
                    {
                        int ox = _stateTimer % 4 < 2 ? 0 : width;
                        // 这里只是boss处的小兔子(e6.png)视觉微调：绘制 y 下移 1px，让脚底贴合平台表面。
                        GameRenderer.DrawImageRegion(g, _sprite, screenX, screenY , ox, 0, width, height);
                    }
                    return;

                case 14:
                {
                    // e4.png(156x78) 是 4 帧横排的闪电，每帧 39x78，只有一行。
                    // Java 原版 draw() case14 是独立分支：oy 恒为 0、ox=stateTimer%4*width。
                    // 之前把 14 误并进 default(10/11/12/14/15) 的 oy=(moveDirection==0?height:0)，
                    // 当 moveDirection==0 时 oy=78 正好切出画布 → 出生看不见；
                    // 被角色碰过后 _moveDirection 变化才偶然画出来。
                    if (collectState == 0 || collectState == 1)
                    {
                        int ox = _stateTimer % 4 * width;
                        GameRenderer.DrawImageRegion(g, _sprite, screenX, screenY, ox, 0, width, height);
                    }
                    return;
                }

                case 17:
                {
                    // 向日葵(flower.png, 291x60, 用 levelStartFrames 切成 6 段)分两部分画：
                    //   上面 = 花头(帧动画)，下面 = 花茎/叶子。
                    // 之前只在到达终点时才画花头，所以"向日葵没有头"；现在按原版每帧都画。
                    _stateTimer = Level.gameState == Level.StateGoal ? ++_stateTimer : 4;
                    if (_stateTimer > 19) _stateTimer = 19;

                    int idx = _stateTimer % 5;
                    GameRenderer.DrawImageRegionCenterX(g, _sprite, screenX + 4,
                        screenY - _sprite.GetHeight() + 11,
                        GameConfig.LevelStartFrames[idx], 0,
                        GameConfig.LevelStartFrames[idx + 1] - GameConfig.LevelStartFrames[idx],
                        _sprite.GetHeight());

                    GameRenderer.DrawImageRegionCenterX(g, _sprite, screenX, screenY,
                        GameConfig.LevelStartFrames[5], 0,
                        _sprite.GetWidth() - GameConfig.LevelStartFrames[5],
                        _sprite.GetHeight());
                    return;
                }

                case 18:
                {
                    // 危险警告标志 warn.png(41x36)。关卡数据在枯叶平台(type 1, 0_1.png)
                    // 旁边放一个 type 18 物件，例如 enemy_1.bin 的平台 (54,1328) 对应
                    // 警告 (59,1327)，几乎重合，闪一下提示这块平台会塌/有危险。
                    // Java Projectile.draw() case 18：只闪 30 个逻辑帧，每 4 帧显示 2 帧，
                    // 之后彻底消失；update() case 18 每帧 ++stateTimer。
                    // 之前没有这个 case，会落到 default 用 _stateTimer%2*width 横向切帧、
                    // oy=height 纵向切帧，41x36 的图正好被切到画布外，所以完全看不见。
                    if (_stateTimer >= 30 || _stateTimer % 4 >= 2) return;
                    GameRenderer.DrawImageTopLeft(g, _sprite, screenX, screenY);
                    return;
                }

                default: // 10/11/12/15
                    if (collectState == 0 || collectState == 1)
                    {
                        int ox = _stateTimer % 2 * width;
                        int oy = _moveDirection == 0 ? height : 0;
                        GameRenderer.DrawImageRegion(g, _sprite, screenX, screenY, ox, oy, width, height);
                    }
                    return;
            }
        }

        private void DrawFrameAt(Graphics g, int screenX, int screenY, int srcY)
        {
            GameRenderer.DrawImageRegion(g, _sprite, screenX, screenY, 0, srcY, width, height);
        }

        /// <summary>
        /// 1:1 对应 Java Projectile.drawShadow()：方法名带 "Shadow"，其实是按 type 分支的
        /// 「第二层叠加绘制」，不是影子。case 5 负责画 5.png 的 17..36 那片大绿叶，
        /// 和 Draw() 画的 0..16 藤蔓叠起来才是完整绿叶平台（Java drawShadow case 5，
        /// yAdjust=+4）；case 10..16 才是用 imgBg2 画背景残影。
        /// 之前这里被简化成只保留 10..16 那一段，还把 `_isFirstBounce` / `imgBg2==null`
        /// 当成全局提前 return，导致 case 5 的叠加层永远画不出来。
        /// </summary>
        public void DrawShadow(Graphics g)
        {
            if (_sprite == null) return;

            int screenX = Level.WorldToScreenX(worldX);
            int screenY = Level.WorldToScreenYScale(worldY);
            screenY = Level.WorldToScreenY(screenY);
            int bounceOffset = Level.WorldToScreenYScale(_bounceCount);

            if (screenY < -_sprite.GetHeight() || screenY > GameConfig.ScreenHeight) return;

            // Java drawShadow case 5：只在静止帧叠加下半片大绿叶
            if (type == 5)
            {
                if (!_isFirstBounce && _stateTimer <= 0) return;
                if (_stateTimer != 3 && _stateTimer > 0) return;
                const int yAdjust = 4;   // 360 宽版；128/176/208 版分别是 -2/-1/-1
                GameRenderer.DrawImageRegion(g, _sprite,
                    screenX, screenY + bounceOffset + yAdjust,
                    0, GameConfig.EffectFrameIndices[1], width,
                    GameConfig.EffectFrameIndices[2] - GameConfig.EffectFrameIndices[1]);
                return;
            }

            // Java drawShadow case 10..16：collectState 0/1 且已过首次弹跳时画背景帧
            if (collectState != 0 && collectState != 1) return;
            if (_isFirstBounce) return;
            if (Level.imgBg2 == null) return;

            int bgW = Level.imgBg2.GetWidth();
            int bgH = Level.imgBg2.GetHeight() / 4;
            GameRenderer.DrawImageRegion(g, Level.imgBg2,
                Level.WorldToScreenX(_startX) - bgW / 2,
                Level.WorldToScreenY(Level.WorldToScreenYScale(_startY)) - bgH / 2,
                0, _stateTimer * bgH, bgW, bgH);
        }
    }
}
