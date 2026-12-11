package com.xy;

import javax.microedition.lcdui.Graphics;
import javax.microedition.lcdui.Image;

public final class Boss3Crab
extends Boss {
    private static int instanceCount = 0;
    private static int defeatCount = 0;
    private byte attackPhase;
    private int summonCount;
    private boolean isSummoning;
    private int movePatternIdx;
    private int[][] beePositions = new int[3][3];
    private SpriteAnimator bossAnim;

    public Boss3Crab(int unused) {
        super(20);
        if (GameConfig.screenWidth != 128) {
            if (GameConfig.screenWidth == 176) {
                instanceCount = 104;
                defeatCount = 84;
            } else if (GameConfig.screenWidth == 208) {
                instanceCount = 103;
                defeatCount = 84;
            } else if (GameConfig.screenWidth == 240) {
                instanceCount = 104;
                defeatCount = 86;
            } else if (GameConfig.screenWidth == 320) {
                instanceCount = 103;
                defeatCount = 80;
            } else if (GameConfig.screenWidth == 360) {
                instanceCount = 103;
                defeatCount = 83;
            }
        }
        this.setAction((byte)0);
        this.attackPhase = 0;
        this.summonCount = 0;
        this.isSummoning = true;
        for (int i = 0; i < 3; ++i) {
            this.beePositions[i][0] = -1;
        }
        this.onUpdate();
    }

    public final void onUpdate() {
        try {
            int[] actionIds = new int[]{0};
            int[] imageIds = new int[]{};
            Image img = GameRenderer.loadPng(GameConfig.resourcePath + "boss3");
            SpriteData animData = new SpriteData();
            animData.load(GameConfig.resourcePath + "boss3.dat", actionIds, imageIds);
            animData.setImage(0, img);
            this.tileMap = animData;
            this.bossAnim = new SpriteAnimator(animData);
            this.renderer = this.bossAnim;
            this.setAction(0, false);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public final void reset(byte action) {
        switch (action) {
            case 0: {
                this.setPosition(instanceCount, defeatCount);
                //原版 a(0, false) = 播一次就结束(动画播完才进动作 1); 本工程 setNoLoop(true) 才是播一次
                this.setAction(0, true);
                return;
            }
            case 1: {
                this.isSummoning = true;
                this.attackPhase = 0;
                this.summonCount = 0;
                return;
            }
            case 2: {
                this.movePatternIdx = 0;
            }
        }
    }

    public final void onHit(byte action) {
        hitBlock: {
            switch (action) {
                case 0: {
                    if (!this.bossAnim.isFinished()) break;
                    this.setAction((byte)1);
                    break;
                }
                case 1: {
                    if (this.isFlashing || !this.isSummoning) break;
                    this.isSummoning = false;
                    if (this.summonCount > 0) {
                        this.summonCount = 0;
                        this.attackPhase = (byte)(this.attackPhase ^ 1);
                    }
                    ++this.summonCount;
                    if (this.attackPhase == 0) {
                        this.bossAnim.setDirection(1);
                        this.bossAnim.setNoLoop(true);
                        break;
                    }
                    this.bossAnim.setDirection(2);
                    this.bossAnim.setNoLoop(true);
                    break;
                }
                case 2: {
                    if (this.movePatternIdx >= 32) {
                        GameCanvas.isScrolling = true;
                    }
                    ++this.movePatternIdx;
                }
            }
            int collisionResult = this.checkCollision();
            action = (byte)collisionResult;
            if (collisionResult == 0) {
                if (Boss3Crab.isPlayerAttacking()) {
                    Player.jumpLeft();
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
                    int playerY = Player.worldY;
                    int playerX = Player.worldX;
                    for (int i = 0; i < 3; ++i) {
                        if (this.beePositions[i][0] != -1) continue;
                        this.beePositions[i][0] = 0;
                        this.beePositions[i][1] = playerX;
                        this.beePositions[i][2] = playerY;
                        break hitBlock;
                    }
                    return;
                }
                this.checkPlayerStomp();
                return;
            }
            if (action == 2 || action == 1) {
                Boss3Crab.knockbackPlayer();
            }
        }
    }

    public final void onDefeat() {
        this.bossAnim.setDirection(3);
        this.bossAnim.setNoLoop(false);
        this.isSummoning = true;
        this.summonCount = 0;
        this.attackPhase = (byte)(this.attackPhase ^ 1);
    }

    public final void onDefeatEnd() {
        this.setAction((byte)2);
        this.bossAnim.setDirection(3);
        this.bossAnim.setNoLoop(false);
    }

    public final void drawBoss(Graphics graphics) {
        if (this.bossAnim != null) {
            //原版画在 drawX/drawY(屏幕坐标)上, 之前误用了定点坐标 posY(<<10), 螃蟹被画到屏幕外所以看不到
            this.bossAnim.draw(graphics, this.drawX + GameCanvas.touchX, this.drawY + GameCanvas.touchY);
            this.bossAnim.tick();
            if (this.bossAnim.isFinished()) {
                this.isSummoning = true;
            }
        }
        for (int i = 0; i < 3; ++i) {
            if (this.beePositions[i][0] == -1) continue;
            //imgBg2 可能已被卸载(null), 直接取宽高会抛 NPE 打断整帧绘制(玩家/血条一起消失)
            if (GameCanvas.imgBg2 == null) continue;
            int imgW = GameCanvas.imgBg2.getWidth();
            int imgH = GameCanvas.imgBg2.getHeight() / 4;
            if (GameConfig.screenWidth == 128 || GameConfig.screenWidth == 176) {
                imgH = GameCanvas.imgBg2.getHeight() / 2;
            }
            GameRenderer.drawImageRegion(graphics, GameCanvas.imgBg2, GameCanvas.worldToScreenX(this.beePositions[i][1]) - imgW / 2, GameCanvas.worldToScreenY(GameCanvas.worldToScreenYScale(this.beePositions[i][2])) - imgH / 2, 0, this.beePositions[i][0] * imgH, imgW, imgH);
            this.beePositions[i][0]++;
            if (this.beePositions[i][0] != 3) continue;
            this.beePositions[i][0] = -1;
        }
    }

    public final void advanceStory() {
        super.advanceStory();
    }
}