package com.xy;

import javax.microedition.lcdui.Graphics;
import javax.microedition.lcdui.Image;

public final class Boss6Rabbit
extends Boss {
    private byte attackPhase;
    private int chargeTimer;
    private SpriteAnimator attackPattern;
    private static final int[] attackPatternData = new int[]{24, 40, 96, 64, 64, 80};
    private Projectile[] projectiles;
    private SpriteAnimator animFrames;

    public Boss6Rabbit(int unused) {
        super(20);
        this.setAction((byte)0);
        this.attackPhase = 0;
        this.chargeTimer = 0;
        this.projectiles = new Projectile[2];
        for (int i = 0; i < 2; ++i) {
            this.projectiles[i] = null;
        }
        this.onUpdate();
    }

    public final void onUpdate() {
        this.animFrames = null;
        try {
            int[] actionIds = new int[]{0};
            int[] imageIds = new int[]{};
            Image img = GameRenderer.loadPng(GameConfig.resourcePath + "boss6");
            SpriteData animData = new SpriteData();
            animData.load(GameConfig.resourcePath + "boss6.dat", actionIds, imageIds);
            animData.setImage(0, img);
            this.tileMap = animData;
            this.attackPattern = new SpriteAnimator(animData);
            this.renderer = this.attackPattern;
            this.setAction(0, false);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public final void reset(byte action) {
        switch (action) {
            case 0: {
                this.setPosition(32, -10);
                this.setSpeed(1024);
                this.setTarget(32, 32);
                this.attackPhase = 0;
                return;
            }
            case 1: {
                return;
            }
            case 2: {
                this.attackPhase = 0;
                this.setTarget(96, 32);
                return;
            }
            case 3: {
                //原版 a(this.c >> 10, -10): c 是 posX(定点坐标)
                this.setTarget(this.posX >> 10, -10);
            }
        }
    }

    public final void onHit(byte action) {
        int slot;
        int collisionResult;
        switch (action) {
            case 0: {
                if (!this.hasReachedTarget()) break;
                this.setAction((byte)1);
                break;
            }
            case 1: {
                //原版比较的是基类 actionTick(f:S), 不是本类的 0 值字段
                if (this.actionTick < 16) break;
                this.setAction((byte)2);
                break;
            }
            case 2: {
                if (!this.hasReachedTarget()) break;
                if (this.attackPhase == 0) {
                    this.setTarget(32, 32);
                    this.attackPhase = 1;
                    break;
                }
                this.setTarget(96, 32);
                this.attackPhase = 0;
                break;
            }
            case 3: {
                if (this.hasReachedTarget()) {
                    GameCanvas.isScrolling = true;
                }
                for (int i = 0; i < 2; ++i) {
                    this.projectiles[i] = null;
                }
                break;
            }
        }
        if (action != 3 && this.chargeTimer == 0) {
            for (slot = 0; slot < 2; ++slot) {
                if (this.projectiles[slot] != null) continue;
                this.projectiles[slot] = new Projectile(attackPatternData[slot * 2], attackPatternData[slot * 2 + 1], 16, attackPatternData[slot * 2], GameCanvas.imgEffects[16]);
            }
        }
        this.chargeTimer = (this.chargeTimer + 1) % 80;
        if ((action == 1 || action == 2) && (collisionResult = this.checkCollision()) == 0) {
            if (Boss6Rabbit.isPlayerAttacking()) {
                Boss6Rabbit.hurtPlayer();
                int damage = Player.maxHp;
                if (!this.isFlashing) {
                    this.isFlashing = true;
                    this.currentHp -= damage;
                    if (this.currentHp <= 0) {
                        this.currentHp = 0;
                        this.defeat();
                    } else {
                        this.onDefeat();
                    }
                }
            } else {
                this.checkPlayerStomp();
            }
        }
        int[][] platformPositions = GameCanvas.getNearestPlatformPositions();
        for (int i = 0; i < 2; ++i) {
            if (this.projectiles[i] == null) continue;
            this.projectiles[i].update();
            if (this.projectiles[i].collectState != 0) continue;
            this.projectiles[i].worldX = (short)platformPositions[i][0];
            this.projectiles[i].worldY = (short)platformPositions[i][1];
        }
        for (int i = 0; i < 2; ++i) {
            if (this.projectiles[i] == null || !Boss6Rabbit.isProjectileOffScreen(this.projectiles[i])) continue;
            this.projectiles[i] = null;
        }
    }

    public final void onDefeat() {
        this.attackPattern.setDirection(1);
        this.attackPattern.setNoLoop(false);
    }

    public final void onDefeatEnd() {
        this.setAction((byte)3);
        this.attackPattern.setDirection(1);
        this.attackPattern.setNoLoop(false);
    }

    public final void drawBoss(Graphics graphics) {
        for (int i = 0; i < 2; ++i) {
            if (this.projectiles[i] == null) continue;
            this.projectiles[i].draw(graphics);
            this.projectiles[i].drawShadow(graphics);
        }
        if (this.attackPattern != null) {
            graphics.setClip(0, 0, GameConfig.screenWidth, GameConfig.screenHeight);
            //原版画在 drawY(屏幕坐标)上; 之前误用 chargeTimer 当 Y, BOSS 被画到屏幕顶上
            this.attackPattern.draw(graphics, this.drawX + GameCanvas.touchX, this.drawY + GameCanvas.touchY);
            this.attackPattern.tick();
        }
        
    }

    public final void advanceStory() {
        System.out.println("release boss  6 ");
        super.advanceStory();
    }

}