package com.xy;

import javax.microedition.lcdui.Graphics;
import javax.microedition.lcdui.Image;

public final class Boss4Cloud
extends Boss {
    private byte attackPhase;
    private int curseRadius;
    private int curseTimer;
    private int curseAngle;
    private SpriteAnimator attackPattern;
    private static final int[] attackPatternData = new int[]{24, 74, 56, 74, 88, 74};
    private Projectile[] projectiles;
    private SpriteAnimator animFrames;

    public Boss4Cloud(int unused) {
        //原版 m.<init> 就是 super(80)
        super(20);
        this.setAction((byte)0);
        this.attackPhase = 0;
        this.curseAngle = 0;
        this.projectiles = new Projectile[3];
        for (int i = 0; i < 3; ++i) {
            this.projectiles[i] = null;
        }
        this.onUpdate();
    }

    public final void onUpdate() {
        this.animFrames = null;
        try {
            int[] actionIds = new int[]{0};
            int[] imageIds = new int[]{};
            Image img = GameRenderer.loadPng(GameConfig.resourcePath + "boss4");
            SpriteData animData = new SpriteData();
            animData.load(GameConfig.resourcePath + "boss4.dat", actionIds, imageIds);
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
                this.setTarget(32, 48);
                this.attackPhase = 0;
                return;
            }
            case 1: {
                return;
            }
            case 2: {
                this.curseRadius = GameRenderer.randomInt(32, 80);
                this.curseTimer = 16;
                this.attackPhase = 0;
                this.setTarget(96, 48);
                return;
            }
            case 3: {
                //原版 a(this.c >> 10, -10): c 是 posX(定点), 不是 drawX
                this.setTarget(this.posX >> 10, -10);
            }
        }
    }

    public final void onHit(byte action) {
        int i;
        int slot;
        int collisionResult;
        switch (action) {
            case 0: {
                if (!this.hasReachedTarget()) break;
                this.setAction((byte)1);
                break;
            }
            case 1: {
                //原版比较的是基类 actionTick(f:S), 不是 curseTimer; 之前写成 curseTimer 导致永远进不了动作 2,
                //BOSS 就只会停在原地不左右移动
                if (this.actionTick < 16) break;
                this.setAction((byte)2);
                break;
            }
            case 2: {
                if (this.hasReachedTarget()) {
                    if (this.attackPhase == 0) {
                        this.setTarget(32, 48);
                        this.attackPhase = 1;
                    } else {
                        this.setTarget(96, 48);
                        this.attackPhase = 0;
                    }
                }
                if (this.curseRadius > 0) {
                    --this.curseRadius;
                    break;
                }
                if (this.curseTimer > 0) {
                    //原版条件: curseTimer == 16 且没在受击闪烁时, 才切回攻击动作(循环)
                    if (this.curseTimer == 16 && !this.isFlashing) {
                        this.setAction(1, false);
                    }
                    --this.curseTimer;
                    break;
                }
                if (!this.isFlashing) {
                    this.setAction(0, false);
                }
                this.curseRadius = GameRenderer.randomInt(32, 80);
                this.curseTimer = 16;
                break;
            }
            case 3: {
                if (this.hasReachedTarget()) {
                    GameCanvas.isScrolling = true;
                }
                for (i = 0; i < 3; ++i) {
                    this.projectiles[i] = null;
                }
                break;
            }
        }
        if (action != 3 && this.curseAngle == 0) {
            for (slot = 0; slot < 3; ++slot) {
                if (this.projectiles[slot] != null) continue;
                this.projectiles[slot] = new Projectile(attackPatternData[slot * 2], attackPatternData[slot * 2 + 1], 14, attackPatternData[slot * 2], GameCanvas.imgEffects[14]);
            }
        }
        this.curseAngle = (this.curseAngle + 1) % 160;
        if ((action == 1 || action == 2) && (collisionResult = this.checkCollision()) == 0) {
            if (Boss4Cloud.isPlayerAttacking()) {
                Boss4Cloud.hurtPlayer();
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
        for (i = 0; i < 3; ++i) {
            if (this.projectiles[i] == null) continue;
            this.projectiles[i].update();
        }
        for (i = 0; i < 3; ++i) {
            if (this.projectiles[i] == null || !Boss4Cloud.isProjectileOffScreen(this.projectiles[i])) continue;
            this.projectiles[i] = null;
        }
    }

    public final void onDefeat() {
        this.attackPattern.setDirection(2);
        this.attackPattern.setNoLoop(false);
    }

    public final void onDefeatEnd() {
        this.setAction((byte)3);
        this.attackPattern.setDirection(2);
        this.attackPattern.setNoLoop(false);
    }

    public final void drawBoss(Graphics graphics) {
        if (this.attackPattern != null) {
            //原版画在 drawX/drawY(屏幕坐标)上; 之前误用 curseRadius 当 Y, 云 BOSS 被画到屏幕顶上
            this.attackPattern.draw(graphics, this.drawX + GameCanvas.touchX, this.drawY + GameCanvas.touchY);
            this.attackPattern.tick();
        }
        for (int i = 0; i < 3; ++i) {
            if (this.projectiles[i] == null) continue;
            this.projectiles[i].draw(graphics);
            this.projectiles[i].drawShadow(graphics);
        }
    }

    public final void advanceStory() {
        System.out.println("release boss  4 ");
        super.advanceStory();
    }

}