package com.xy;


import javax.microedition.lcdui.Graphics;
import javax.microedition.lcdui.Image;

public final class Boss5DeepSea
extends Boss {
    private Collectible[] collectibles;
    private byte attackPhase;
    public Image spriteSheet;
    private SpriteAnimator animFrames;
    private SpriteAnimator bossAnim;

    public Boss5DeepSea(int unused) {
        super(20);
        this.setAction((byte)0);
        this.attackPhase = 0;
        this.collectibles = new Collectible[8];
        for (int i = 0; i < 8; ++i) {
            this.collectibles[i] = null;
        }
        this.onUpdate();
    }

    public final void onUpdate() {
        this.animFrames = null;
        try {
            int[] actionIds = new int[]{0};
            int[] imageIds = new int[]{};
            Image img = GameRenderer.loadPng(GameConfig.resourcePath + "boss5");
            SpriteData animData = new SpriteData();
            animData.load(GameConfig.resourcePath + "boss5.dat", actionIds, imageIds);
            animData.setImage(0, img);
            this.tileMap = animData;
            this.bossAnim = new SpriteAnimator(animData);
            this.renderer = this.bossAnim;
            this.setAction(0, false);
            this.spriteSheet = GameRenderer.loadPng(GameConfig.resourcePath + "heart");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public final void reset(byte action) {
        switch (action) {
            case 0: {
                this.attackPhase = 0;
                this.setPosition(64, -10);
                this.setSpeed(1024);
                this.setTarget(64, 32);
                return;
            }
            case 1: {
                return;
            }
            case 2: {
                return;
            }
            case 3: {
                this.attackPhase = 0;
                this.setTarget(96, 64);
                return;
            }
            case 4: {
                //原版 a(this.c >> 10, -10): c 是 posX(定点坐标)
                this.setTarget(this.posX >> 10, -10);
            }
        }
    }

    public final void onHit(byte action) {
        switch (action) {
            case 0: {
                if (!this.hasReachedTarget()) break;
                this.setAction((byte)1);
                break;
            }
            case 1: {
                //原版比较的是基类 actionTick(f:S), 不是本类的 0 值字段
                if (this.actionTick < 16) break;
                this.setAction((byte)3);
                this.spawnCollectibles();
                this.setAction(1, false);
                break;
            }
            case 2: {
                if (this.actionTick < 48) break;
                this.setAction((byte)3);
                this.spawnCollectibles();
                this.setAction(1, false);
                break;
            }
            case 3: {
                if (!this.hasReachedTarget()) break;
                if (this.attackPhase == 0) {
                    this.setTarget(64, 96);
                } else if (this.attackPhase == 1) {
                    this.setTarget(32, 64);
                } else if (this.attackPhase == 2) {
                    this.setTarget(64, 32);
                    this.spawnCollectibles();
                } else {
                    this.setAction((byte)2);
                    this.setAction(0, false);
                }
                this.attackPhase = (byte)(this.attackPhase + 1);
                break;
            }
            case 4: {
                if (this.hasReachedTarget()) {
                    GameCanvas.isScrolling = true;
                }
                for (int i = 0; i < 8; ++i) {
                    this.collectibles[i] = null;
                }
                break;
            }
        }
        for (int i = 0; i < 8; ++i) {
            if (this.collectibles[i] == null) continue;
            this.collectibles[i].update();
        }
        int collisionResult = this.checkCollision();
        action = (byte)collisionResult;
        if (collisionResult == 0) {
            if (!Boss5DeepSea.isPlayerAttacking()) {
                this.checkPlayerStomp();
                return;
            }
            Boss5DeepSea.hurtPlayer();
            short damage = Player.maxHp;
            //原版: if (!isFlashing) { flashTimer=0; isFlashing=true; currentHp-=damage; ... }
            //之前写成了 if (!isFlashing) return; currentHp = 0; —— 白送一条命还打不掉血
            if (!this.isFlashing) {
                this.flashTimer = 0;
                this.isFlashing = true;
                this.currentHp -= damage;
                if (this.currentHp <= 0) {
                    this.currentHp = 0;
                    this.defeat();
                    return;
                }
                this.onDefeat();
                return;
            }
            return;
        }
        int slot = 0;
        while (slot < 8) {
            if (this.collectibles[slot] != null) {
                int collectibleCollision = this.collectibles[slot].checkCollision();
                action = (byte)collectibleCollision;
                if (collectibleCollision == 0) {
                    Boss5DeepSea.knockbackPlayer();
                    return;
                }
            }
            ++slot;
        }
    }

    public final void onDefeat() {
        this.bossAnim.setDirection(2);
        this.bossAnim.setNoLoop(false);
    }

    public final void onDefeatEnd() {
        this.setAction((byte)4);
        this.bossAnim.setDirection(2);
        this.bossAnim.setNoLoop(false);
    }

    public final void drawBoss(Graphics graphics) {
        if (this.bossAnim != null) {
            this.bossAnim.draw(graphics, this.drawX + GameCanvas.touchX, this.drawY + GameCanvas.touchY);
            this.bossAnim.tick();
        }

        for (int i = 0; i < 8; ++i) {
            if (this.collectibles[i] == null) continue;
            this.collectibles[i].draw(graphics);
        }
    }

    private void spawnCollectibles() {
        for (int i = 0; i < 3; ++i) {
            int slot;
            for (slot = 0; slot < 8 && this.collectibles[slot] != null; ++slot) {
            }
            if (slot >= 8) {
                return;
            }
            this.collectibles[slot] = new Collectible(this.posX >> 10, this.posY >> 10, this);
        }
    }

    public final void onCollectibleDestroyed(Collectible collectible) {
        for (int i = 0; i < 8; ++i) {
            if (this.collectibles[i] != collectible) continue;
            this.collectibles[i] = null;
            return;
        }
    }

    public final void advanceStory() {
        System.out.println("release boss  5 ");
        super.advanceStory();
    }
}