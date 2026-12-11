package com.xy;

import javax.microedition.lcdui.Graphics;

public class Boss extends GameEntity {
    public int currentHp;
    private int maxHp;
    public SpriteData tileMap;
    public SpriteAnimator renderer;
    public boolean isFlashing;
    public short flashTimer;
    //待执行动作ID
    public int pendingAction;
    public boolean pendingFlag;

    public Boss(int hp) {
        this.currentHp = hp;
        this.maxHp = hp;
        this.flashTimer = 0;
        this.isFlashing = false;
    }

    public void update() {
        if (this.isFlashing) {
            this.flashTimer = (short)(this.flashTimer + 1);
            if (this.flashTimer >= 32) {
                this.isFlashing = false;
                this.flashTimer = 0;
                this.setAction(this.pendingAction, this.pendingFlag);
            }
        }
        super.update();
    }

    public final void drawWithHpBar(Graphics graphics) {
        graphics.setClip(0, 0, GameConfig.screenWidth, GameConfig.screenHeight);
        this.drawBoss(graphics);
        if (GameCanvas.gameState == 18) {
            this.drawHpBar(graphics);
        }
    }

    public void drawBoss(Graphics graphics) {
    }

    public final void setAction(int action, boolean noLoop) {
        this.pendingAction = action;
        this.pendingFlag = noLoop;
        if (this.renderer != null) {
            this.renderer.setDirection(this.pendingAction);
            this.renderer.setNoLoop(this.pendingFlag);
        }
    }

    public void onDefeat() {
    }

    public final void defeat() {
        this.isFlashing = false;
        this.flashTimer = 0;
        Player.isInvincible = true;
        Player.comboCount += 10000;
        GameCanvas.isGameRunning = true;
        this.onDefeatEnd();
    }

    public void onDefeatEnd() {
    }

    public final int checkCollision() {
        if (Player.currentState != 5 && Player.currentState != 6 && Player.currentState != 10 && Player.currentState != 8) {
            return -1;
        }
        for (int rectGroup = 0; rectGroup < 5; ++rectGroup) {
            short[][] rects = this.tileMap.getCollisionRects8(0, this.renderer.getFrameCount(), rectGroup, 0, 0, 0, 0, 0);
            if (rects == null || rects.length == 0) continue;
            for (int i = 0; i < rects.length; ++i) {
                if (Player.screenX <= this.drawX + rects[i][0] || Player.screenX >= this.drawX + rects[i][0] + rects[i][2] || Player.screenY <= this.drawY + rects[i][1] || Player.screenY - Player.height >= this.drawY + rects[i][1] + rects[i][3]) continue;
                return rectGroup;
            }
        }
        return -1;
    }

    /** 血条填充宽度: 原版是 width * currentHp / maxHp(先乘后除), 若先除再乘整数除法只会得到 0 或 1, 血条就变成空槽 */
    private int hpFillWidth(int width) {
        if (this.maxHp <= 0) {
            return 0;
        }
        int value = width * this.currentHp / this.maxHp;
        return value < 0 ? 0 : value;
    }

    public final void drawHpBar(Graphics graphics) {
        int barX = GameConfig.screenWidth >> 2;
        int barY = GameConfig.screenHeight - 11;
        int barWidth = GameConfig.screenWidth >> 1;
        if (this.isFlashing && this.flashTimer % 2 == 1) {
            if (GameCanvas.imgBar1 != null && GameCanvas.imgBar3 != null) {
                int barImgWidth = GameCanvas.imgBar1.getWidth();
                int imgX = (GameConfig.screenWidth - barImgWidth) / 2;
                GameRenderer.drawImageTopLeft(graphics, GameCanvas.imgBar3, imgX - GameCanvas.imgBar3.getWidth() + 4, GameConfig.screenHeight - 20);
                GameRenderer.drawImageRegion(graphics, GameCanvas.imgBar1, imgX, GameConfig.screenHeight - 20, 0, 25, barImgWidth, 14);
                GameRenderer.drawImageRegion(graphics, GameCanvas.imgBar1, imgX, GameConfig.screenHeight - 15, 0, 20, this.hpFillWidth(barImgWidth), 5);
                return;
            }
            graphics.setClip(barX, barY, barWidth, 8);
            graphics.setColor(0xFFFF9C);
            graphics.fillRect(barX, barY, barWidth, 8);
            graphics.setColor(65535);
            graphics.fillRect(barX + 2, barY + 2, this.hpFillWidth(barWidth - 4), 4);
            return;
        }
        if (GameCanvas.imgBar1 != null && GameCanvas.imgBar3 != null) {
            int barImgWidth = GameCanvas.imgBar1.getWidth();
            int imgX = (GameConfig.screenWidth - barImgWidth) / 2;
            GameRenderer.drawImageTopLeft(graphics, GameCanvas.imgBar3, imgX - GameCanvas.imgBar3.getWidth() + 4, GameConfig.screenHeight - 20);
            GameRenderer.drawImageRegion(graphics, GameCanvas.imgBar1, imgX, GameConfig.screenHeight - 20, 0, 0, barImgWidth, 14);
            GameRenderer.drawImageRegion(graphics, GameCanvas.imgBar1, imgX, GameConfig.screenHeight - 15, 0, 20, this.hpFillWidth(barImgWidth), 5);
            return;
        }
        graphics.setClip(barX, barY, barWidth, 8);
        graphics.setColor(100);
        graphics.fillRect(barX, barY, barWidth, 8);
        graphics.setColor(0xFF0000);
        graphics.fillRect(barX + 2, barY + 2, this.hpFillWidth(barWidth - 4), 4);
    }

    //推进剧情, 清理tileMap/renderer
    public void advanceStory() {
        this.tileMap.clearImages();
        this.tileMap = null;
        this.renderer = null;
    }
}