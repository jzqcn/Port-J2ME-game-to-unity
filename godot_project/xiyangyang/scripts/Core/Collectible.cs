namespace Xiyangyang.Core
{
    /// <summary>
    /// BOSS5「深海」抛出的"心"（Java Collectible.java 的 1:1 移植）。
    /// 在屏幕内随机选目标点游走；hp 在每一帧都会减 1（原版就是这样把 hp 当存活帧数用），
    /// 减到 0 后通知 BOSS 把自己从槽位移除；玩家碰到它会被击退。
    /// </summary>
    public sealed class Collectible : GameEntity
    {
        private int hp;
        private int animFrame;
        private Boss5DeepSea owner;

        public Collectible(int x, int y, Boss5DeepSea owner)
        {
            SetPosition(x, y);
            SetSpeed(1228);
            SetAction((sbyte)0);
            this.owner = owner;
            animFrame = 0;
        }

        /// <summary>对应原版 reset(byte)：随机血量（存活帧数）、随机目标点、动画帧归零。</summary>
        public override void Reset(sbyte action)
        {
            switch (action)
            {
                case 0:
                {
                    hp = GameRenderer.RandomInt(64, 96);
                    RandomTarget();
                    animFrame = 0;
                    break;
                }
            }
        }

        /// <summary>对应原版 onHit(byte)：每帧扣一点 hp，归零后通知 BOSS 移除自己。</summary>
        public override void OnHit(sbyte action)
        {
            switch (action)
            {
                case 0:
                {
                    if (hp <= 0)
                    {
                        owner.OnCollectibleDestroyed(this);
                        return;
                    }
                    if (HasReachedTarget())
                    {
                        RandomTarget();
                    }
                    --hp;
                    break;
                }
            }
        }

        public override void Draw(Graphics graphics)
        {
            // 原版直接访问 owner.spriteSheet，资源缺失时会空指针；移植版加个保护
            if (owner == null || owner.spriteSheet == null) return;
            graphics.SetClip(0, 0, GameConfig.ScreenWidth, GameConfig.ScreenHeight);
            int frameRow = animFrame / 3;
            int spriteWidth = owner.spriteSheet.GetWidth();
            int spriteHeight = owner.spriteSheet.GetHeight() / 2;
            GameRenderer.DrawImageRegion(graphics, owner.spriteSheet,
                drawX - spriteWidth / 2, drawY - spriteHeight / 2,
                0, frameRow * spriteHeight, spriteWidth, spriteHeight);
            animFrame = (animFrame + 1) % 6;
        }

        /// <summary>对应原版 randomTarget()：在 0~127 的网格里随机选一个目标点。</summary>
        private void RandomTarget()
        {
            int targetX = GameRenderer.RandomInt(0, 127);
            int targetY = GameRenderer.RandomInt(0, 127);
            SetTarget(targetX, targetY);
        }

        /// <summary>对应原版 checkCollision()：玩家中心点落在"心"周围 ±15 像素内即判定碰撞。</summary>
        public override int CheckCollision()
        {
            if (Player.screenX > drawX - 15 && Player.screenX < drawX + 15 &&
                Player.screenY > drawY - 15 && Player.screenY < drawY + 15)
            {
                return 0;
            }
            return -1;
        }
    }
}
