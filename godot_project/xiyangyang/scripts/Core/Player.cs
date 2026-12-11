using Godot;
using System.Collections.Generic;

namespace Xiyangyang.Core
{
    /// <summary>
    /// 1:1 移植 java_layer/src/com/xy/Player.java。
    /// 坐标是定点：worldX/worldY 是 0..128 的世界坐标（x 为横向 0..128，y 沿关卡向下增长），
    /// 屏幕坐标由 Level.WorldToScreenX / WorldToScreenYScale / WorldToScreenY 换算。
    ///
    /// M4a 说明：叶子粒子(LeafParticle)已移植；潇洒哥"画圈圈"(attractItems)也已移植，
    /// 对应 Java Player.java:338-361 的 attractItems + Point 列表。
    /// </summary>
    public static class Player
    {
        /// <summary>潇洒哥画圈圈：一枚飞行的圈圈(p5.png)锁定一个 type10~16 物件，命中即收集。</summary>
        private sealed class AttractPoint
        {
            public int x;
            public int y;
            public bool active;
            public Projectile proj;   // 原版用两个平行 Vector，这里合并到同一结构
        }
        private static readonly List<AttractPoint> _attractPositions = new List<AttractPoint>();
        public static int width;
        public static int height;
        public static int characterIndex;
        public static int worldX;
        public static int worldY;
        private static int _screenXRaw;
        public static int screenYRaw;
        public static int screenX;
        public static int screenY;
        private static int _facingDir;
        public static int stateTimer;
        private static short _jumpCount;
        public static short maxHp;

        public static bool isInvincible;
        public static string floatingText = "";
        public static int textDisplayDuration = 30;
        public static int textCountdown;
        public static int score;
        public static int highScore;
        private static int _textX;
        private static int _textY;
        private static int _textVelY;

        public static int[] levelScores = new int[16];
        public static short stageMedals;
        public static short totalMedals;
        public static int comboCount;
        public static int comboScore;
        public static int comboMultiplier;
        public static int currentStageScore;
        public static int extraLifeThreshold = 300;
        public static int scoreMultiplier = 12000;
        public static int totalScore;
        public static int displayScore;
        public static int selectedLevel = -1;
        public static int unlockedLevel;
        public static short lives = 10;
        public static bool isAlive;
        public static short currentLevel = -1;

        private static bool _isMovementLocked;
        private static int _moveSpeed = 8;
        private static int _leftMoveCounter = 8;
        private static int _rightMoveCounter = 8;
        private static int _velX;
        private static int _velY;
        private static int _jumpVelChar2 = -19;
        private static int _fallVelocity = -13;
        private static int _doubleJumpVel = -9;
        private static int _normalJumpVel = -5;
        private static int _knockbackVelY = -6;

        public static int invincibilityTimer;
        public static int powerUpTimer;
        public static bool isVisible;
        public static short nextState;
        public static short currentState;

        public static Texture2D spriteImage;
        private static LeafParticle[] _leafParticles;

        public static void FullReset(int action, int direction, int startX, int startY)
        {
            stageMedals = 0;
            totalMedals = 0;
            comboCount = 0;
            Init(action, direction, startX, startY);
        }

        public static void Init(int action, int direction, int startX, int startY)
        {
            // 原版在 fullReset 里把 maxHp 设为 10；本工程进关走的是 Init，
            // 少了这句会让 maxHp 永远是 0 —— BOSS 被踩时扣血就是 -0，血条纹丝不动。
            if (maxHp <= 0) maxHp = 10;
            isAlive = true;
            isInvincible = false;
            isVisible = true;
            powerUpTimer = 0;
            _velX = 0;
            currentState = (short)action;
            nextState = (short)action;
            stateTimer = 0;
            _facingDir = direction;
            worldX = startX;
            worldY = startY;
            currentStageScore = extraLifeThreshold;
            _velY = 0;
            // 清空潇洒哥上一关残留的圈圈（原版初始化时清空 attractPositions/attractedItems）
            _attractPositions.Clear();
        }

        public static void ResetLives()
        {
            lives = 10;
            currentLevel = -1;
        }

        /// <summary>
        /// 潇洒哥特技"画圈圈诅咒附近的敌人"（1:1 移植 Java Player.java:338-361 attractItems）。
        /// 吃光明道具(powerUpTimer>0)且角色为潇洒哥(characterIndex==3)时，
        /// 给屏内每个未被收集的 type10~16 物件发一枚圈圈；圈圈从角色位置飞向物件中心，
        /// 命中后调用 proj.OnCollect() 直接收集（得分/动画），并把该圈圈标记为完成。
        /// </summary>
        private static void AttractItems()
        {
            // 1) 发射：锁定屏内未被收集的关卡道具/敌人（type 10~16）
            if (characterIndex == 3 && powerUpTimer > 0)
            {
                for (int i = 0; i < Level.projectiles.Length; ++i)
                {
                    var proj = Level.projectiles[i];
                    if (proj == null || proj.type < 10 || proj.type > 16
                        || !proj.IsOnScreen(GameConfig.ScreenHeight / 10, 0)
                        || proj.isCollected) continue;
                    proj.isCollected = true;
                    _attractPositions.Add(new AttractPoint { x = worldX, y = worldY, proj = proj });
                }
            }

            // 2) 推进每一枚圈圈飞向目标
            for (int i = 0; i < _attractPositions.Count; ++i)
            {
                var point = _attractPositions[i];
                if (point.active) continue;
                var proj = point.proj;
                int targetY = proj.worldY + (proj.height / 2 << 7) / GameConfig.ScreenHeight;
                int targetX = proj.worldX + (proj.width / 2 << 7) / GameConfig.ScreenWidth;
                int[] velocity = GameRenderer.CalcVelocity(point.x, point.y, targetX, targetY, GameConfig.ScreenWidth >> 7);
                point.x += velocity[0];
                point.y += velocity[1];

                int projW = (proj.width << 7) / GameConfig.ScreenWidth;
                int projH = (proj.height << 7) / GameConfig.ScreenHeight;
                if (point.x <= proj.worldX || point.x >= proj.worldX + projW
                    || point.y <= proj.worldY || point.y >= proj.worldY + projH
                    || proj.collectState != 0) continue;

                proj.OnCollect();
                point.active = true;
            }
        }

        public static void Update()
        {
            currentState = nextState;
            --invincibilityTimer;
            --powerUpTimer;
            // 原版在多个状态 case 内调用 attractItems；统一在每帧推进一次，
            // 保证圈圈在所有状态（含站立）都持续飞行并命中，效果与原版一致。
            AttractItems();

            switch (currentState)
            {
                case 0:
                    HandleJumpInput();
                    break;

                case 1:
                    HandleJumpInput();
                    stateTimer = 0;
                    nextState = 5;
                    break;

                case 2:
                    HandleJumpInput();
                    stateTimer = 0;
                    _velX = 0;
                    nextState = 1;
                    break;

                case 3:
                    HandleJumpInput();
                    stateTimer = 0;
                    nextState = 8;
                    break;

                case 4:
                    HandleJumpInput();
                    stateTimer = 0;
                    _velX = 0;
                    nextState = 3;
                    break;

                case 5:
                    if (++stateTimer == 1)
                    {
                        HandleJumpInput();
                        _jumpCount = 0;
                        _velY = characterIndex == 1 && powerUpTimer > 0 ? -11 : _doubleJumpVel;
                        worldY += _velY;
                        break;
                    }
                    HandleMovementInput();
                    if (CanDoubleJump()) break;
                    if (stateTimer > 2) ++_velY;
                    worldY += _velY;
                    if (_velY <= 1) break;
                    stateTimer = 0;
                    nextState = 10;
                    break;

                case 6:
                    HandleMovementInput();
                    if (++stateTimer == 1)
                    {
                        _velY = _normalJumpVel;
                        if (_jumpCount == 2) _velY = -7;
                    }
                    if (CanDoubleJump()) break;
                    worldY += _velY;
                    if (++_velY <= 1) break;
                    stateTimer = 0;
                    nextState = 10;
                    break;

                case 8:
                    HandleMovementInput();
                    if (++stateTimer == 1)
                    {
                        _jumpCount = 0;
                        _velY = _fallVelocity;
                        worldY += _velY;
                        break;
                    }
                    if (CanDoubleJump()) break;
                    if (stateTimer > 2) ++_velY;
                    worldY += _velY;
                    if (_velY <= 1) break;
                    stateTimer = 0;
                    nextState = 10;
                    break;

                case 9:
                    HandleMovementInput();
                    if (++stateTimer == 1)
                    {
                        _jumpCount = 0;
                        _velY = _jumpVelChar2;
                        worldY += _velY;
                        ++_velY;
                        break;
                    }
                    if (CanDoubleJump()) break;
                    worldY += _velY;
                    if (++_velY <= 1) break;
                    stateTimer = 0;
                    nextState = 10;
                    break;

                case 10:
                    ++stateTimer;
                    HandleMovementInput();
                    if (CanDoubleJump()) break;
                    if (stateTimer == 1)
                    {
                        worldY += ++_velY;
                        break;
                    }
                    if (++_velY > 7) _velY = 7;
                    worldY += _velY;
                    if (screenY <= GameConfig.ScreenHeight + 20) break;
                    stateTimer = 0;
                    nextState = 12;
                    break;

                case 11:
                    HandleMovementInput();
                    if (++stateTimer == 1)
                    {
                        invincibilityTimer = 50;
                        _velY = _knockbackVelY;
                        // 受击落叶：10 枚以上勋章炸 10 片，否则 4 片（原版逻辑）
                        if (totalMedals >= 10) _leafParticles = new LeafParticle[10];
                        else if (totalMedals > 0) _leafParticles = new LeafParticle[4];

                        if (_leafParticles != null)
                        {
                            for (int i = 0; i < _leafParticles.Length; ++i)
                            {
                                _leafParticles[i] = new LeafParticle(screenX, screenY);
                            }
                        }

                        if (totalMedals == 0)
                        {
                            stateTimer = 0;
                            nextState = 12;
                            break;
                        }
                        totalMedals = (short)(totalMedals - 10);
                        if (totalMedals < 0) totalMedals = 0;
                        break;
                    }
                    if (++_velY > 7) _velY = 7;
                    worldY += _velY;
                    if (screenY <= GameConfig.ScreenHeight + 20) break;
                    stateTimer = 0;
                    nextState = 12;
                    break;

                case 12:
                    if (++stateTimer == 1)
                    {
                        _velY = _fallVelocity;
                        break;
                    }
                    if (++_velY > 7)
                    {
                        _velY = 7;
                        if (screenY > GameConfig.ScreenHeight + 20)
                        {
                            stateTimer = 0;
                            lives = (short)(lives - 1);
                            // 原版是 lives<=0 时置 100（反编译出来的哨兵值）；这里改成 0，
                            // 由 Level 判断"还有命就重开本关，没命就进失败结算"。
                            if (lives < 0) lives = 0;
                            Level.ChangeState(lives > 0 ? Level.StateDeath : Level.StateGameOver);
                        }
                    }
                    worldY += _velY;
                    break;

                case 13:
                    ++stateTimer;
                    HandleMovementInput();
                    worldY -= 5;
                    if (Level.currentProjectile == null || Level.scrollOffset > GameConfig.ScreenHeight / 4) break;
                    stateTimer = 0;
                    nextState = 10;
                    break;
            }

            _screenXRaw = Level.WorldToScreenX(worldX);
            screenYRaw = Level.WorldToScreenYScale(worldY);
            screenX = _screenXRaw;
            screenY = Level.WorldToScreenY(screenYRaw);

            // 落叶特效推进（原版在 update 末尾做）
            if (_leafParticles != null)
            {
                for (int i = 0; i < _leafParticles.Length; ++i)
                {
                    _leafParticles[i]?.Update();
                }
            }
        }

        private static bool CanDoubleJump()
        {
            int maxJumps = 1;
            if (characterIndex == 0 && powerUpTimer > 0) maxJumps = 2;

            var keys = InputManager.Instance.keyStates;
            if (_jumpCount < maxJumps &&
                (keys[4] == 1 || keys[0] == 1 || keys[8] == 1 || keys[9] == 1) &&
                _velY > _normalJumpVel)
            {
                _jumpCount = (short)(_jumpCount + 1);
                stateTimer = 0;
                nextState = 6;
                worldY += _normalJumpVel;
                return true;
            }
            return false;
        }

        public static void JumpRight()
        {
            if (_velX > 0)
            {
                _isMovementLocked = true;
                stateTimer = 0;
                nextState = 6;
                currentState = 6;
                _velX = -6;
                _rightMoveCounter = _moveSpeed;
                return;
            }
            _isMovementLocked = true;
            stateTimer = 0;
            nextState = 6;
            currentState = 6;
            _velX = 6;
            _leftMoveCounter = _moveSpeed;
        }

        public static void JumpLeft()
        {
            _isMovementLocked = true;
            stateTimer = 0;
            nextState = 6;
            currentState = 6;
            _velX = -6;
            _rightMoveCounter = _moveSpeed;
        }

        private static void HandleJumpInput()
        {
            var keys = InputManager.Instance.keyStates;
            if (keys[2] == 1 || keys[8] == 1) _leftMoveCounter = 0;
            if (keys[3] == 1 || keys[9] == 1) _rightMoveCounter = 0;
        }

        /// <summary>处理移动按键 + 应用速度（左右加速/减速逻辑照搬原版）。</summary>
        private static void HandleMovementInput()
        {
            var keys = InputManager.Instance.keyStates;
            if (!_isMovementLocked)
            {
                if (keys[2] == -1 || keys[8] == -1) _leftMoveCounter = _moveSpeed;
                if (keys[3] == -1 || keys[9] == -1) _rightMoveCounter = _moveSpeed;

                if (keys[2] == 1 || keys[8] == 1)
                {
                    _facingDir = 0;
                    _velX = -2;
                    _leftMoveCounter = 0;
                }
                if (keys[2] == 2 || keys[8] == 2)
                {
                    if (_leftMoveCounter <= 0)
                    {
                        _facingDir = 0;
                        _velX = -4;
                    }
                    else --_leftMoveCounter;
                }
                if (keys[3] == 1 || keys[9] == 1)
                {
                    _facingDir = 1;
                    _velX = 2;
                    _rightMoveCounter = 0;
                }
                if (keys[3] == 2 || keys[9] == 2)
                {
                    if (_rightMoveCounter <= 0)
                    {
                        _facingDir = 1;
                        _velX = 4;
                    }
                    else --_rightMoveCounter;
                }

                worldX += _velX;
                if (_velX > 0)
                {
                    if (Level.frameCounter % 2 == 0) --_velX;
                }
                else if (_velX < 0 && Level.frameCounter % 2 == 0) ++_velX;
            }

            _isMovementLocked = false;
            if (worldX <= 0)
            {
                worldX = 0;
                return;
            }
            if (worldX >= 128) worldX = 128;
        }

        public static void Draw(Graphics g)
        {
            _screenXRaw = Level.WorldToScreenX(worldX);
            screenYRaw = Level.WorldToScreenYScale(worldY);
            screenX = _screenXRaw;
            screenY = Level.WorldToScreenY(screenYRaw);

            if (powerUpTimer > 0 && Level.imgBg3 != null)
            {
                int imgH = Level.imgBg3.GetHeight() / 4;
                GameRenderer.DrawImageRegionCenterX(g, Level.imgBg3, screenX, screenY + 5, 0,
                    imgH * (Level.frameCounter % 4), Level.imgBg3.GetWidth(), imgH);
            }

            var frames = GameConfig.PlayerAnimFrames[characterIndex];
            switch (currentState)
            {
                case 0:
                    DrawFrame(g, frames[_facingDir * 9]);
                    break;

                case 1:
                case 2:
                case 3:
                case 4:
                    DrawFrame(g, frames[3 + _facingDir * 9]);
                    break;

                case 5:
                case 6:
                case 8:
                {
                    int idx = stateTimer % 3;
                    int frame = idx == 0 ? 5 : idx == 1 ? 8 : 7;
                    DrawFrame(g, frames[frame + _facingDir * 9]);
                    break;
                }

                case 9:
                    if (_velY > _doubleJumpVel)
                    {
                        int idx = stateTimer % 3;
                        int frame = idx == 0 ? 5 : idx == 1 ? 8 : 7;
                        GameRenderer.DrawImageRegionCenterX(g, spriteImage, screenX, screenY,
                            frames[frame + _facingDir * 9][0], frames[frame + _facingDir * 9][1],
                            frames[frame + _facingDir * 9][2], frames[frame + _facingDir * 9][3]);
                    }
                    else
                    {
                        GameRenderer.DrawImageRegionCenterX(g, spriteImage, screenX, screenY,
                            frames[1 + _facingDir * 9][0], frames[1 + _facingDir * 9][1],
                            frames[1 + _facingDir * 9][2], frames[1 + _facingDir * 9][3]);
                    }
                    width = frames[1 + _facingDir * 9][2];
                    height = frames[1 + _facingDir * 9][3];
                    break;

                case 10:
                    DrawFrame(g, frames[2 + _facingDir * 9]);
                    break;

                case 11:
                    if (invincibilityTimer <= 0 || invincibilityTimer % 2 != 0) break;
                    DrawFrame(g, frames[4 + _facingDir * 9]);
                    break;

                case 12:
                    DrawFrame(g, frames[6 + _facingDir * 9]);
                    break;

                case 13:
                {
                    int idx = stateTimer % 3;
                    int frame = idx == 0 ? 5 : idx == 1 ? 8 : 7;
                    DrawFrame(g, frames[frame + _facingDir * 9]);
                    break;
                }
            }

            // 变身光环第二层（原版 imgBg4 = p28，画在角色之后；imgBg3 是背后那层）
            if (powerUpTimer > 0 && Level.imgBg4 != null)
            {
                int imgH4 = Level.imgBg4.GetHeight() / 4;
                GameRenderer.DrawImageRegionCenterX(g, Level.imgBg4, screenX, screenY + 5, 0,
                    imgH4 * (Level.frameCounter % 4), Level.imgBg4.GetWidth(), imgH4);
            }

            // 跳跃特效（原版 imgBg5 / imgBg6）
            if (currentState == 6)
            {
                if (_jumpCount == 0 || _jumpCount == 1)
                {
                    if (Level.imgBg5 != null)
                    {
                        int imgW = Level.imgBg5.GetWidth() / 2;
                        int imgH = Level.imgBg5.GetHeight() / 4;
                        GameRenderer.DrawImageRegionCenterX(g, Level.imgBg5, screenX, screenY + 5,
                            _facingDir * imgW, imgH * (Level.frameCounter % 4), imgW, imgH);
                    }
                }
                else if (_jumpCount == 2 && Level.imgBg6 != null)
                {
                    int imgH = Level.imgBg6.GetHeight() / 4;
                    int imgW = Level.imgBg6.GetWidth() / 2;
                    GameRenderer.DrawImageRegionCenterX(g, Level.imgBg6, screenX, screenY + 5,
                        _facingDir * imgW, imgH * (Level.frameCounter % 4), imgW, imgH);
                }
            }

            // 受击落叶
            if (_leafParticles != null)
            {
                for (int i = 0; i < _leafParticles.Length; ++i)
                {
                    _leafParticles[i]?.Draw(g);
                }
            }

            // 潇洒哥画圈圈：每枚飞行中的圈圈用 imgPlatform(p5.png) 居中画（Java Player.java:608-614）
            for (int i = 0; i < _attractPositions.Count; ++i)
            {
                var point = _attractPositions[i];
                if (point.active) continue;
                int attractX = Level.WorldToScreenX(point.x);
                int attractY = Level.WorldToScreenY(Level.WorldToScreenYScale(point.y));
                GameRenderer.DrawImageCenterX(g, Level.imgPlatform, attractX, attractY);
            }

            // 飘字（+分数）
            int textBaseY = screenY - 26;            int textBaseX = screenX;
            int textLen = floatingText.Length;
            int textPixelWidth = textLen * 13;
            if (--textCountdown == textDisplayDuration - 1)
            {
                _textVelY = -20;
                _textX = textBaseX;
                _textY = textBaseY;
            }
            _textY += _textVelY;
            _textVelY += 5;
            if (textCountdown > 0 && Level.imgBitmapFont != null && textLen > 0)
            {
                int x = _textX + textPixelWidth > GameConfig.ScreenWidth
                    ? GameConfig.ScreenWidth - textPixelWidth - 10
                    : _textX - 6;
                GameRenderer.DrawBitmapText(Level.imgBitmapFont, GameStrings.CharSetDigitsX, g,
                    floatingText, x, _textY, 13, 21, 11, 0, 20, 0);
            }
            if (_textY > GameConfig.ScreenHeight)
            {
                score = 0;
                highScore = 0;
            }
        }

        private static void DrawFrame(Graphics g, short[] f)
        {
            GameRenderer.DrawImageRegionCenterX(g, spriteImage, screenX, screenY, f[0], f[1], f[2], f[3]);
            width = f[2];
            height = f[3];
        }
    }
}
