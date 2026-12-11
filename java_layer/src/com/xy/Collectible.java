package com.xy;

import javax.microedition.lcdui.Graphics;

public final class Collectible
extends GameEntity {
    private int hp;
    private int animFrame;
    private Boss5DeepSea owner;

    public Collectible(int x, int y, Boss5DeepSea owner) {
        this.setPosition(x, y);
        this.setSpeed(1228);
        this.setAction((byte)0);
        this.owner = owner;
        this.animFrame = 0;
    }

    public final void reset(byte action) {
        switch (action) {
            case 0: {
                this.hp = GameRenderer.randomInt(64, 96);
                this.randomTarget();
                this.animFrame = 0;
            }
        }
    }

    public final void onHit(byte action) {
        switch (action) {
            case 0: {
                if (this.hp <= 0) {
                    this.owner.onCollectibleDestroyed(this);
                    return;
                }
                if (this.hasReachedTarget()) {
                    this.randomTarget();
                }
                --this.hp;
            }
        }
    }

    public final void draw(Graphics graphics) {
        graphics.setClip(0, 0, GameConfig.screenWidth, GameConfig.screenHeight);
        int frameRow = this.animFrame / 3;
        int spriteWidth = this.owner.spriteSheet.getWidth();
        int spriteHeight = this.owner.spriteSheet.getHeight() / 2;
        GameRenderer.drawImageRegion(graphics, this.owner.spriteSheet, this.drawX - spriteWidth / 2, this.drawY - spriteHeight / 2, 0, frameRow * spriteHeight, spriteWidth, spriteHeight);
        this.animFrame = (this.animFrame + 1) % 6;
    }

    private void randomTarget() {
        int targetX = GameRenderer.randomInt(0, 127);
        int targetY = GameRenderer.randomInt(0, 127);
        this.setTarget(targetX, targetY);
    }

    public final int checkCollision() {
        if (Player.screenX > this.drawX - 15 && Player.screenX < this.drawX + 15 && Player.screenY > this.drawY - 15 && Player.screenY < this.drawY + 15) {
            return 0;
        }
        return -1;
    }
}