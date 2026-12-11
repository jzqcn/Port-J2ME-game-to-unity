package com.xy;

import javax.microedition.lcdui.Graphics;
import javax.microedition.lcdui.Image;

public class Boss1DrakEgg extends Boss {
    private byte attackPhase;
    private static final short[] jumpTargets;
    public Image spriteSheet;
    private int lightningSpawnCounter;
    private int lightningBoltsRemaining;
    private LightningBolt[] lightningBolts;
    private Image[] images;

    public Boss1DrakEgg(int HP) {
        //原版 r(int) 是 super(HP) 传递血量; 这里原来写死成 10, 导致继承它的 BOSS(灰太狼等)血量都不对
        super(HP);
        this.setAction((byte)0);
        this.lightningBolts = new LightningBolt[16];
        this.attackPhase = 0;
        this.onUpdate();
    }

    public void onUpdate() {
        this.images = GameConfig.screenWidth == 128 ? new Image[1] : new Image[3];
        try {
            int[] actionPattern = new int[]{0};
            int[] movePattern = new int[]{};
            this.images[0] = GameRenderer.loadPng(GameConfig.resourcePath + "boss1");
            if (GameConfig.screenWidth != 128) {
                this.images[1] = GameRenderer.loadPng(GameConfig.resourcePath + "lightning");
                this.images[2] = GameRenderer.loadPng(GameConfig.resourcePath + "light2");
            }
            this.tileMap = new SpriteData();
            this.tileMap.load(GameConfig.resourcePath + "boss1.dat", actionPattern, movePattern);
            for (int i = 0; i < this.images.length; ++i) {
                this.tileMap.setImage(i, this.images[i]);
            }
            this.renderer = new SpriteAnimator(this.tileMap);
            this.setAction(0, false);
            this.spriteSheet = GameRenderer.loadPng(GameConfig.resourcePath + "lightningball");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public final void reset(byte action) {
        switch (action) {
            case 0: {
                this.setPosition(150, 32);
                this.setSpeed(4096);
                this.setTarget(jumpTargets[2 * this.attackPhase], jumpTargets[2 * this.attackPhase + 1]);
                return;
            }
            case 1: {
                this.lightningSpawnCounter = 0;
                this.lightningBoltsRemaining = GameRenderer.randomInt(3, 6);
                if (this.isFlashing) {
                    // 受击闪烁期间先写回攻击动作(原版是 setAction(1, true), 反编译时被误解析成 attackPhase = 1)
                    this.setAction(1, false);
                    return;
                }
                this.setAction(1, false);  // false = loop animation
                return;
            }
            case 2: {
                this.setAction(0, false);  // false = loop animation
                this.attackPhase = (byte)((this.attackPhase + 1) % 4);
                this.setTarget(jumpTargets[2 * this.attackPhase], jumpTargets[2 * this.attackPhase + 1]);
                return;
            }
            case 3: {
                this.setTarget(this.posX >> 10, -10);
            }
        }
    }

    public void onHit(byte action) {
        int collisionResult;
        switch (action) {
            case 0: {
                if (!this.hasReachedTarget()) break;
                this.setSpeed(1024);
                this.setAction((byte)1);
                break;
            }
            case 1: {
                // 原版这里比较的是基类的 actionTick(反编译时被误写成闪电球计数 lightningBoltsRemaining,
                // 而该计数只有 3~6, 永远到不了 32), 于是放完闪电球后动作一直停在 1, BOSS 就卡在原地不动.
                if (this.actionTick >= 32) {
                    if (this.isFlashing) break;
                    this.setAction((byte)2);
                    break;
                }
                if (this.isFlashing || this.lightningBoltsRemaining <= 0) break;
                if (this.lightningSpawnCounter == 0) {
                    int slot;
                    for (slot = 0; slot < 16 && this.lightningBolts[slot] != null; ++slot) {
                    }
                    if (slot < 16) {
                        this.lightningBolts[slot] = new LightningBolt(this.posX >> 10, (this.posY >> 10) - 10, this.attackPhase, this);
                    }
                    --this.lightningBoltsRemaining;
                }
                this.lightningSpawnCounter = (this.lightningSpawnCounter + 1) % 6;
                break;
            }
            case 2: {
                if (!this.hasReachedTarget()) break;
                this.setAction((byte)1);
                break;
            }
            case 3: {
                if (!this.hasReachedTarget()) break;
                GameCanvas.isScrolling = true;
            }
        }
        for (int i = 0; i < 16; ++i) {
            if (this.lightningBolts[i] == null) continue;
            this.lightningBolts[i].update();
        }
        if (action == 1 || action == 2) {
            collisionResult = this.checkCollision();
            if (collisionResult == 0) {
                if (Boss1DrakEgg.isPlayerAttacking()) {
                    Boss1DrakEgg.hurtPlayer();
                    this.setJumpTarget(Player.maxHp);
                    return;
                }
                this.checkPlayerStomp();
                return;
            }
            for (int i = 0; i < 16; ++i) {
                if (this.lightningBolts[i] == null || this.lightningBolts[i].checkCollision() != 0) continue;
                Boss1DrakEgg.knockbackPlayer();
                return;
            }
        }
    }

    public void drawBoss(Graphics graphics) {
        if (this.renderer != null) {
            this.renderer.draw(graphics, this.drawX + GameCanvas.touchX, this.drawY + GameCanvas.touchY);
            this.renderer.tick();
        }
        for (int i = 0; i < 16; ++i) {
            if (this.lightningBolts[i] == null) continue;
            this.lightningBolts[i].draw(graphics);
        }
    }

    public final void onDefeat() {
        this.renderer.setDirection(2);
        //原版 a(true) = 循环; 本工程 setNoLoop(false) 才是循环
        this.renderer.setNoLoop(false);
    }

    public final void onDefeatEnd() {
        this.setAction((byte)3);
        this.renderer.setDirection(2);
        this.renderer.setNoLoop(false);
    }

    public final void onLightningHit(LightningBolt bolt) {
        for (int i = 0; i < 16; ++i) {
            if (this.lightningBolts[i] != bolt) continue;
            this.lightningBolts[i] = null;
            return;
        }
    }

    public void setJumpTarget(int damage) {
        if (this.isFlashing) return;
        this.isFlashing = true;
        this.currentHp -= damage;
        if (this.currentHp <= 0) {
            this.currentHp = 0;
            this.defeat();
            return;
        }
        this.onDefeat();
    }

    public void advanceStory() {
        System.out.println("release boss  2 ");
        super.advanceStory();
        if (this.images != null) {
            for (int i = 0; i < this.images.length; ++i) {
                this.images[i] = null;
            }
        }
    }

    static {
        jumpTargets = new short[]{32, 32, 32, 96, 96, 96, 96, 32};
    }
}