package com.xy;

import javax.microedition.lcdui.Graphics;

public final class LightningBolt
extends GameEntity {
    private Boss1DrakEgg owner;
    private int animFrame;

    public LightningBolt(int x, int y, int phase, Boss1DrakEgg owner) {
        this.setPosition(x, y);
        this.setSpeed(4096);
        int targetX = 0;
        int targetY = 0;
        switch (phase) {
            // 原版字节码(y + (148 - x) 等): 这里按原始参数 x/y 计算目标点, 原先误用了 y 和 phase
            case 0: {
                targetX = 148;
                targetY = y + (148 - x);
                break;
            }
            case 1: {
                targetX = 148;
                targetY = y - (148 - x);
                break;
            }
            case 2: {
                targetX = -20;
                targetY = y - (x + 20);
                break;
            }
            case 3: {
                targetX = -20;
                targetY = y + (x + 20);
            }
        }
        this.setTarget(targetX, targetY);
        this.owner = owner;
        this.animFrame = 0;
        this.setAction((byte)0);
    }

    public final void reset(byte action) {
        switch (action) {
            case 0: {
                this.animFrame = 0;
            }
        }
    }

    public final void onHit(byte action) {
        switch (action) {
            case 0: {
                if (!this.hasReachedTarget()) break;
                this.owner.onLightningHit(this);
            }
        }
    }

    public final void draw(Graphics graphics) {
        graphics.setClip(0, 0, GameConfig.screenWidth, GameConfig.screenHeight);
        //spriteSheet 为 null 时直接跳过, 不要抛 NPE 打断整帧绘制(否则玩家/HUD 都会画不出来)
        if (this.owner == null || this.owner.spriteSheet == null) {
            return;
        }
        int spriteWidth = this.owner.spriteSheet.getWidth();
        int spriteHeight = this.owner.spriteSheet.getHeight() / 3;
        GameRenderer.drawImageRegion(graphics, this.owner.spriteSheet, this.drawX - spriteWidth / 2, this.drawY - spriteHeight / 2, 0, this.animFrame * spriteHeight, spriteWidth, spriteHeight);
        this.animFrame = (this.animFrame + 1) % 3;
    }

    public final int checkCollision() {
        if (Player.screenX > this.drawX - 20 && Player.screenX < this.drawX + 20 && Player.screenY > this.drawY - 20 && Player.screenY < this.drawY + 20) {
            return 0;
        }
        return -1;
    }
}