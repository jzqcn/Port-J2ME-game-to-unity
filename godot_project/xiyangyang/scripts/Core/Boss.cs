using Godot;

namespace Xiyangyang.Core
{
    /// <summary>
    /// BOSS 基类（对应 Java 的 Boss.java + 各 BossXxx 里的公共部分）。
    /// 每个 BOSS 的 update/draw 逻辑各自实现，这里只放血条、坐标换算等共用代码。
    /// </summary>
    public abstract class Boss
    {
        public int currentHp;
        public int maxHp;
        public SpriteData tileMap;
        public SpriteAnimator renderer;
        public bool isFlashing;
        public short flashTimer;

        public short worldX;
        public short worldY;
        public short screenX;
        public short screenY;
        public short drawScreenX;
        public short drawScreenY;

        /// <summary>BOSS 战结束（原版的 GameCanvas.isScrolling = true）。</summary>
        public bool IsFinished;

        protected Boss(int hp)
        {
            currentHp = hp;
            maxHp = hp;
        }

        public abstract void Update();

        public abstract void Draw(Graphics g);

        /// <summary>坐标换算（每次 update/draw 前同步一次）。</summary>
        protected void SyncScreens()
        {
            screenX = (short)Level.WorldToScreenX(worldX);
            screenY = (short)Level.WorldToScreenYScale(worldY);
            drawScreenX = screenX;
            drawScreenY = (short)Level.WorldToScreenY(screenY);
        }

        /// <summary>血条填充宽度：先乘后除，避免整数除法把血条算成 0。</summary>
        protected int HpFillWidth(int width)
        {
            if (maxHp <= 0) return 0;
            int value = width * currentHp / maxHp;
            return value < 0 ? 0 : value;
        }

        /// <summary>对应原版的 drawHpBar/drawHpBarFlashing（imgBar1 底槽 + imgBar3 左侧图标）。</summary>
        protected void DrawHpBar(Graphics g, bool flashing)
        {
            int barX = GameConfig.ScreenWidth >> 2;
            int barY = GameConfig.ScreenHeight - 11;
            int barWidth = GameConfig.ScreenWidth >> 1;

            if (Level.imgBar1 != null && Level.imgBar3 != null)
            {
                int barImgWidth = Level.imgBar1.GetWidth();
                int imgX = (GameConfig.ScreenWidth - barImgWidth) / 2;
                GameRenderer.DrawImageTopLeft(g, Level.imgBar3, imgX - Level.imgBar3.GetWidth() + 4,
                    GameConfig.ScreenHeight - 20);
                GameRenderer.DrawImageRegion(g, Level.imgBar1, imgX, GameConfig.ScreenHeight - 20,
                    0, flashing ? 25 : 0, barImgWidth, 14);
                GameRenderer.DrawImageRegion(g, Level.imgBar1, imgX, GameConfig.ScreenHeight - 15,
                    0, 20, HpFillWidth(barImgWidth), 5);
                return;
            }

            g.SetClip(barX, barY, barWidth, 8);
            g.SetColor(flashing ? 0xFFFF9C : 100);
            g.FillRect(barX, barY, barWidth, 8);
            g.SetColor(flashing ? 65535 : 0xFF0000);
            g.FillRect(barX + 2, barY + 2, HpFillWidth(barWidth - 4), 4);
        }

        public virtual void AdvanceStory()
        {
            tileMap = null;
            renderer = null;
        }
    }
}
