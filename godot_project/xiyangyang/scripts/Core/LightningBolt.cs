namespace Xiyangyang.Core
{
    /// <summary>
    /// 龙蛋 BOSS 发射的闪电球（Java LightningBolt.java 的 1:1 移植）。
    /// 从 BOSS 身上按 4 种斜角直线飞出，飞到目标点后通知 BOSS 回收自己；
    /// 画面上是 3 帧循环的闪电贴图，碰到玩家则把玩家击退。
    /// </summary>
    public sealed class LightningBolt : GameEntity
    {
        private Boss1DrakEgg owner;
        private int animFrame;

        public LightningBolt(int x, int y, int phase, Boss1DrakEgg owner)
        {
            SetPosition(x, y);
            SetSpeed(4096);

            int targetX = 0;
            int targetY = 0;
            switch (phase)
            {
                // 原版字节码(y + (148 - x) 等): 这里按原始参数 x/y 计算目标点, 原先误用了 y 和 phase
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

        /// <summary>对应 Java 的 reset(byte action)。</summary>
        public override void Reset(sbyte action)
        {
            switch (action)
            {
                case 0:
                    animFrame = 0;
                    break;
            }
        }

        /// <summary>对应 Java 的 onHit(byte action)：飞到目标点就通知 BOSS 回收。</summary>
        public override void OnHit(sbyte action)
        {
            switch (action)
            {
                case 0:
                    if (!HasReachedTarget()) break;
                    owner?.OnLightningHit(this);
                    break;
            }
        }

        public override void Draw(Graphics g)
        {
            g.SetClip(0, 0, GameConfig.ScreenWidth, GameConfig.ScreenHeight);
            // spriteSheet 为 null 时直接跳过，不要抛空引用打断整帧绘制（否则玩家/HUD 都会画不出来）
            if (owner == null || owner.spriteSheet == null)
            {
                return;
            }
            int spriteWidth = owner.spriteSheet.GetWidth();
            int spriteHeight = owner.spriteSheet.GetHeight() / 3;
            GameRenderer.DrawImageRegion(g, owner.spriteSheet,
                drawX - spriteWidth / 2, drawY - spriteHeight / 2,
                0, animFrame * spriteHeight, spriteWidth, spriteHeight);
            animFrame = (animFrame + 1) % 3;
        }

        /// <summary>对应 Java 的 checkCollision()：玩家中心点落在闪电球 ±20 的方框内算命中。</summary>
        public override int CheckCollision()
        {
            if (Player.screenX > drawX - 20 && Player.screenX < drawX + 20 &&
                Player.screenY > drawY - 20 && Player.screenY < drawY + 20)
            {
                return 0;
            }
            return -1;
        }
    }
}
