package com.xy;

import javax.microedition.lcdui.Graphics;
import javax.microedition.lcdui.Image;

public final class Boss7wolf
extends Boss1DrakEgg {
    private int phaseCounter = 0;
    private SpriteAnimator attackPattern;
    private static final int[] attackPatternData = new int[]{-30, 40, GameConfig.screenWidth * 54 / 100, 168, 80, GameConfig.screenWidth * 19 / 100};
    private Projectile[] projectiles = new Projectile[2];
    private Image[] animFrames;
    private Image imgLightningBall;

    public Boss7wolf(int unused) {
        super(20);
        for (int i = 0; i < 2; ++i) {
            this.projectiles[i] = null;
        }
        this.onUpdate();
    }

    public final void onUpdate() {
        try {
            if (GameConfig.screenWidth == 128) {
                this.animFrames = new Image[]{GameRenderer.loadPng(GameConfig.resourcePath + "boss7")};
            } else {
                this.animFrames = new Image[]{GameRenderer.loadPng(GameConfig.resourcePath + "boss7"), GameRenderer.loadPng(GameConfig.resourcePath + "lightning")};
            }
            int[] actionIds = new int[]{0};
            int[] imageIds = new int[]{};
            SpriteData animData = new SpriteData();
            animData.load(GameConfig.resourcePath + "boss7.dat", actionIds, imageIds);
            for (int i = 0; i < this.animFrames.length; ++i) {
                animData.setImage(i, this.animFrames[i]);
            }
            this.attackPattern = new SpriteAnimator(animData);
            this.renderer = this.attackPattern;
            this.tileMap = animData;
            this.setAction(0, false);
            this.imgLightningBall = GameRenderer.loadPng(GameConfig.resourcePath + "lightningball");
            //灰太狼继承 Boss1DrakEgg 的攻击流程, 会生成 LightningBolt(闪电球), 它绘制时要用基类的
            //spriteSheet(lightningball); 之前这里没加载导致 spriteSheet == null, 每帧绘制都抛 NPE,
            //闪电球画不出来, 而且整帧中断后玩家也被跳过(看起来"玩家图片消失")
            this.spriteSheet = this.imgLightningBall;
        } catch (Exception e) {
            e.printStackTrace();
           
        }
    }

    public final void onHit(byte action) {
        super.onHit(action);
        if (action == 3) {
            for (int i = 0; i < 2; ++i) {
                this.projectiles[i] = null;
            }
        } else if (this.phaseCounter == 0) {
            for (int i = 0; i < 2; ++i) {
                if (this.projectiles[i] != null) continue;
                if (GameCanvas.imgEffects[11] == null) {
                    GameCanvas.imgEffects[11] = GameConfig.screenWidth == 128 ? GameRenderer.loadPng(GameConfig.resourcePath + "e0") : GameRenderer.loadPng(GameConfig.resourcePath + "e1");
                }
                this.projectiles[i] = new Projectile(attackPatternData[i * 3], attackPatternData[i * 3 + 1], 11, attackPatternData[i * 3 + 2], GameCanvas.imgEffects[11]);
            }
        }
        this.phaseCounter = (this.phaseCounter + 1) % 160;
        for (int i = 0; i < 2; ++i) {
            if (this.projectiles[i] == null) continue;
            this.projectiles[i].update();
        }
        for (int i = 0; i < 2; ++i) {
            if (this.projectiles[i] == null || !Boss7wolf.isProjectileOffScreen(this.projectiles[i])) continue;
            this.projectiles[i] = null;
        }
    }

    public final void drawBoss(Graphics graphics) {
        super.drawBoss(graphics);
        for (int i = 0; i < 2; ++i) {
            if (this.projectiles[i] == null) continue;
            this.projectiles[i].draw(graphics);
            this.projectiles[i].drawShadow(graphics);
        }
    }

    public final void setJumpTarget(int damage) {
        if (this.isFlashing) {
            return;
        }
        this.isFlashing = true;
        this.currentHp -= damage;
        if (this.currentHp <= 0) {
            this.currentHp = 0;
            this.defeat();
            return;
        }
        this.onDefeat();
    }

    public final void advanceStory() {
        super.advanceStory();
        for (int i = 0; i < this.animFrames.length; ++i) {
            this.animFrames[i] = null;
        }
    }

}