package com.xy;

import javax.microedition.lcdui.Graphics;
import javax.microedition.lcdui.Image;

public final class Boss0beeKing {
    private int currentHp = 80;
    private int maxHp = 80;
    private int attackTimer;
    private short worldX;
    private short worldY;
    private short screenX;
    private short screenY;
    private short drawScreenX;

    private short drawScreenY;
    private byte attackDir;
    private int animFrame;

    private byte state;
    public SpriteData tileMap;
    public SpriteAnimator renderer;
    private int[] attackPattern = new int[]{0};
    private int[] movePattern = new int[0];

    private Projectile[] projectiles = new Projectile[4];
    private int projectileSpawnTimer = 80;
    Image[] images;

    public Boss0beeKing(int unused) {
        this.worldX = 64;
        this.worldY = -10;
        this.attackDir = 0;
        try {
            this.images = new Image[1];
            this.images[0] = GameRenderer.loadPng(GameConfig.resourcePath + "boss0");
            this.tileMap = new SpriteData();
            this.tileMap.load(GameConfig.resourcePath + "boss0.dat", this.attackPattern, this.movePattern);
            this.tileMap.setImage(0, this.images[0]);
            this.renderer = new SpriteAnimator(this.tileMap);
            this.renderer.setDirection(0);
            //原版 a(true) = 循环; 本工程 setNoLoop(false) 才是循环
            this.renderer.setNoLoop(false);
            this.attackDir = 0;
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public final void update() {
        switch (this.state) {
            case 0: {
                this.worldY = (short)(this.worldY + 2);
                if (this.worldY > 32) {
                    this.state = 1;
                }
                break;
            }
            case 1: {
                int playerColliding = 0;
                short[] rect = this.tileMap.getCollisionRect(0, this.renderer.getFrameCount(), 0, 0, 0, 0, 0, 0, 0);
                if (rect != null && Player.screenX > this.drawScreenX + rect[0] && Player.screenX < this.drawScreenX + rect[0] + rect[2] && Player.screenY > this.drawScreenY + rect[1] && Player.screenY - Player.height < this.drawScreenY + rect[1] + rect[3]) {
                    playerColliding = 1;
                }
                if (playerColliding != 0) {
                    if (Player.currentState == 5 || Player.currentState == 6) {
                        Player.jumpRight();
                        this.currentHp -= Player.maxHp;
                        this.attackTimer = 0;
                        this.renderer.setDirection(1);
                        this.renderer.setNoLoop(false);
                        this.state = 2;
                    } else if (Player.currentState == 10) {
                        Player.stateTimer = 0;
                        Player.nextState = 11;
                        Player.currentState = 11;
                    }
                }
                this.moveLeftRight();
                break;
            }
            case 2: {
                ++this.attackTimer;
                if (this.attackTimer > 20) {
                    this.renderer.setDirection(0);
                    this.renderer.setNoLoop(false);
                    this.state = 1;
                }
                if (this.currentHp > 0) {
                    this.moveLeftRight();
                    break;
                }
                this.animFrame = 0;
                Player.comboCount += 10000;
                this.state = 3;
                GameCanvas.isGameRunning = true;
                break;
            }
            case 3: {
                ++this.animFrame;
                Player.isInvincible = true;
                for (int i = 0; i < this.projectiles.length; ++i) {
                    this.projectiles[i] = null;
                }
                if (this.animFrame > 20) {
                    this.worldY = (short)(this.worldY - 1);
                    if (this.worldY < -10) {
                        GameCanvas.isScrolling = true;
                    }
                }
            }
        }

        ++this.projectileSpawnTimer;
        if (this.projectileSpawnTimer > 80) {
            for (int i = 0; i < this.projectiles.length; ++i) {
                if (this.projectiles[i] != null) continue;
                int spawnY = GameRenderer.randomInt(50, 80);
                int[] spawnXValues = new int[]{-30, -50, 128, 148};
                int[] spawnYValues = new int[]{108, 118, 10, 20};
                int spawnIndex = GameRenderer.randomInt(0, 3);
                this.projectiles[i] = new Projectile(spawnXValues[spawnIndex], spawnY, 10, spawnYValues[spawnIndex], GameCanvas.imgEffects[10]);
            }
            this.projectileSpawnTimer = 0;
        }
        for (int i = 0; i < this.projectiles.length; ++i) {
            if (this.projectiles[i] == null) continue;
            this.projectiles[i].update();
        }
        for (int i = 0; i < this.projectiles.length; ++i) {
            if (this.projectiles[i] == null) continue;
            int projScreenY = GameCanvas.worldToScreenY(GameCanvas.worldToScreenYScale(this.projectiles[i].worldY));
            if (projScreenY > GameConfig.screenHeight) {
                this.projectiles[i] = null;
            }
        }
        this.screenX = (short)GameCanvas.worldToScreenX(this.worldX);
        this.screenY = (short)GameCanvas.worldToScreenYScale(this.worldY);
        this.drawScreenX = this.screenX;
        this.drawScreenY = (short)GameCanvas.worldToScreenY(this.screenY);
    }

    private void moveLeftRight() {
        if (this.attackDir == 0) {
            this.worldX = (short)(this.worldX - 2);
            if (this.worldX < 25) {
                this.attackDir = 1;
            }
        } else {
            this.worldX = (short)(this.worldX + 2);
            if (this.worldX > 102) {
                this.attackDir = 0;
            }
        }
    }

    public final void draw(Graphics graphics) {
        this.screenX = (short)GameCanvas.worldToScreenX(this.worldX);
        this.screenY = (short)GameCanvas.worldToScreenYScale(this.worldY);
        this.drawScreenX = this.screenX;
        this.drawScreenY = (short)GameCanvas.worldToScreenY(this.screenY);
        graphics.setClip(0, 0, GameConfig.screenWidth, GameConfig.screenHeight);
        this.renderer.draw(graphics, this.screenX + GameCanvas.touchX, this.screenY + GameCanvas.touchY);
        this.renderer.tick();

        for (int i = 0; i < this.projectiles.length; ++i) {
            if (this.projectiles[i] == null) continue;
            this.projectiles[i].draw(graphics);
            this.projectiles[i].drawShadow(graphics);
        }
        if (this.state == 2 && this.attackTimer % 2 != 0) {
            this.drawHpBarFlashing(graphics);
            return;
        }
        this.drawHpBar(graphics);
    }

    /** 血条填充宽度: 先乘后除, 否则整数除法只会得到 0/1, 血条就成了空槽 */
    private int hpFillWidth(int width) {
        if (this.maxHp <= 0) {
            return 0;
        }
        int value = width * this.currentHp / this.maxHp;
        return value < 0 ? 0 : value;
    }

    private void drawHpBarFlashing(Graphics graphics) {
        int barX = GameConfig.screenWidth >> 2;
        int barY = GameConfig.screenHeight - 11;
        int barWidth = GameConfig.screenWidth >> 1;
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
    }

    private void drawHpBar(Graphics graphics) {
        int barX = GameConfig.screenWidth >> 2;
        int barY = GameConfig.screenHeight - 11;
        int barWidth = GameConfig.screenWidth >> 1;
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
}