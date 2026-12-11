package com.xy;

import javax.microedition.lcdui.Graphics;
import javax.microedition.lcdui.Image;

public final class Projectile {
    private byte bounceCount = 0;
    private static byte damageValue;
    public short worldX;
    public short worldY;
    private short startX;
    private short startY;
    public byte type;
    private short originX;
    public short targetX;
    private byte moveDirection;
    public short width;
    public short height;
    private int stateTimer;
    public boolean isCollected;
    private Image sprite;
    private boolean isFirstBounce = true;
    private static boolean isOnSpring;
    public byte collectState = 0;
    private int bounceVelY;
    private byte bounceDirX;
    private static int playerWorldX;
    private static int playerWorldY;

    // type 6 起点旗（6.png，实测 45x300）的飘动序列帧：7 帧，每帧 39px，1 秒一轮。
    // Godot 版已按此修好；Java 版原来在 360 宽下走 drawParticles(g,x,null)，
    // 而 GameRenderer.drawParticles 在 imageArray==null 时只更新粒子状态、不画任何图，
    // 所以旗子完全不出现。这里改为直接切 6.png 的帧。
    private static final int FLAG_FRAME_COUNT = 7;
    private static final int FLAG_FRAME_HEIGHT = 39;
    private static final int FLAG_Y_OFFSET = -10;
    private float flagAnimTime;
    private int flagFrame;

    public Projectile(int x, int y, int typeParam, int targetParam, Image image) {
        this.originX = this.worldX = (short)x;
        this.worldY = (short)y;
        this.type = (byte)typeParam;
        this.width = GameConfig.projectileSizes[this.type][0];
        this.height = GameConfig.projectileSizes[this.type][1];
        this.targetX = (short)targetParam;
        this.sprite = image;
        this.moveDirection = this.targetX > this.originX ? (byte)1 : 0;
        if (this.type == 7) {
            this.stateTimer = GameRenderer.randomInt(0, 3);
        }
        if (this.type == 16) {
            if (GameConfig.screenWidth == 320) {
                this.worldY = (short)(this.worldY - 6);
            }
            if (GameConfig.screenWidth == 360) {
                this.worldY = (short)(this.worldY + 5);
            }
        }
    }

    public final boolean isOnScreen(int offsetY, int extraMargin) {
        int screenY = GameCanvas.worldToScreenYScale(this.worldY);
        return (screenY = GameCanvas.worldToScreenY(screenY)) >= -this.height - 5 + offsetY
                && screenY <= GameConfig.screenHeight + extraMargin;
    }

    public final void update() {
        // 注意: 水平移动必须放在"是否在屏幕内"的判断之前。
        // 灰太狼 BOSS 的闪电球是从屏幕外(x=-30 / 168)飞进画面的, 如果先因为纵向不在屏幕内就 return,
        // 它就永远不会移动、也永远进不了画面(表现为"闪电球图片不出现")。
        if (!Player.isInvincible && this.targetX > 0) {
            if (this.moveDirection == 1) {
                this.worldX = (short)(this.worldX + 1);
                if (this.targetX > this.originX) {
                    if (this.worldX > this.targetX) {
                        this.moveDirection = 0;
                    }
                } else if (this.worldX > this.originX) {
                    this.moveDirection = 0;
                }
            } else if (this.moveDirection == 0) {
                this.worldX = (short)(this.worldX - 1);
                if (this.originX < this.targetX) {
                    if (this.worldX < this.originX) {
                        this.moveDirection = 1;
                    }
                } else if (this.worldX < this.targetX) {
                    this.moveDirection = 1;
                }
            }
        }
        if (!this.isOnScreen(-60, 0)) {
            return;
        }
        int projWidthWorld = (this.width << 7) / GameConfig.screenWidth;
        int projHeightWorld = (this.height << 7) / GameConfig.screenHeight;
        playerWorldX = (Player.width << 7) / GameConfig.screenWidth;
        playerWorldY = (Player.height << 7) / GameConfig.screenHeight;

        switch (this.type) {
            case 0: {
                if (Player.currentState != 2 && Player.currentState != 1) {
                    this.bounceCount = 0;
                    isOnSpring = false;
                }
                if (Player.currentState != 10 && Player.currentState != 11
                        || Player.worldX <= this.worldX - (playerWorldX >> 2)
                        || Player.worldX >= this.worldX + projWidthWorld + (playerWorldX >> 2)
                        || Player.worldY <= this.worldY || Player.worldY >= this.worldY + 8)
                    break;
                if (this.targetX == -2) {
                    Player.currentLevel = (short)-2;
                    isOnSpring = true;
                } else if (this.targetX == -3) {
                    Player.currentLevel = (short)-3;
                    isOnSpring = true;
                } else if (this.targetX == -10) {
                    if (this.isFirstBounce) {
                        this.isFirstBounce = false;
                        if (GameCanvas.currentStage == 0 && GameConfig.itemFlags[1] == 0) {
                            GameConfig.itemFlags[1] = 1;
                            GameCanvas.saveOptions();
                            GameCanvas.changeState((byte)41, true);
                        }
                    }
                } else if (this.targetX == -11) {
                    if (this.isFirstBounce) {
                        this.isFirstBounce = false;
                        if (GameCanvas.currentStage == 0 && GameConfig.itemFlags[2] == 0) {
                            GameConfig.itemFlags[2] = 1;
                            GameCanvas.saveOptions();
                            GameCanvas.changeState((byte)42, true);
                        }
                    }
                } else if (this.targetX == -12 && this.isFirstBounce) {
                    this.isFirstBounce = false;
                    if (GameCanvas.currentStage == 0 && GameConfig.itemFlags[3] == 0) {
                        GameConfig.itemFlags[3] = 1;
                        GameCanvas.saveOptions();
                        GameCanvas.changeState((byte)44, true);
                    }
                }
                if (Player.isInvincible) {
                    Player.stateTimer = 0;
                    Player.worldY = this.worldY + 1;
                    Player.nextState = 0;
                    Player.currentState = 0;
                    return;
                }
                this.bounceCount = damageValue;
                Player.stateTimer = 0;
                Player.worldY = this.worldY + this.bounceCount + 2;
                Player.nextState = (short)2;
                Player.currentState = (short)2;
                return;
            }
            case 1: {
                --this.stateTimer;
                if (Player.currentState != 2 && Player.currentState != 1) {
                    this.bounceCount = 0;
                }
                if (this.stateTimer > 0 || Player.currentState != 10 && Player.currentState != 11
                        || Player.worldX <= this.worldX - (playerWorldX >> 2)
                        || Player.worldX >= this.worldX + projWidthWorld + (playerWorldX >> 2)
                        || Player.worldY <= this.worldY || Player.worldY >= this.worldY + 8)
                    break;
                this.stateTimer = 49;
                this.bounceCount = damageValue;
                Player.stateTimer = 0;
                Player.worldY = this.worldY + this.bounceCount + 2;
                Player.nextState = (short)2;
                Player.currentState = (short)2;
                return;
            }
            case 2: {
                if (Player.currentState != 2 && Player.currentState != 1) {
                    this.bounceCount = 0;
                }
                if ((Player.currentState == 10 || Player.currentState == 11)
                        && Player.worldX > this.worldX - (playerWorldX >> 2)
                        && Player.worldX < this.worldX + projWidthWorld + (playerWorldX >> 2)
                        && Player.worldY > this.worldY && Player.worldY < this.worldY + 8) {
                    this.bounceCount = damageValue;
                    Player.stateTimer = 0;
                    Player.worldY = this.worldY + this.bounceCount + 2;
                    Player.nextState = (short)2;
                    Player.currentState = (short)2;
                }
                if (Player.invincibilityTimer >= 0 || Player.powerUpTimer >= 0
                        || Player.currentState != 8 && Player.currentState != 9
                                && Player.currentState != 5 && Player.currentState != 6
                        || Player.worldX <= this.worldX || Player.worldX >= this.worldX + projWidthWorld
                        || Player.worldY - playerWorldY >= this.worldY + projHeightWorld
                        || Player.worldY - playerWorldY <= this.worldY - 10)
                    break;
                Player.worldY = this.worldY - 2;
                Player.stateTimer = 0;
                Player.nextState = (short)11;
                return;
            }
            case 3: {
                --this.stateTimer;
                if (Player.currentState != 10 && Player.currentState != 11
                        || Player.worldX <= this.worldX - (playerWorldX >> 2)
                        || Player.worldX >= this.worldX + projWidthWorld + (playerWorldX >> 2)
                        || Player.worldY <= this.worldY || Player.worldY >= this.worldY + 8)
                    break;
                this.stateTimer = 3;
                Player.worldY = this.worldY + damageValue + 2;
                Player.stateTimer = 0;
                Player.nextState = (short)3;
                Player.currentState = (short)4;
                return;
            }
            case 4: {
                --this.stateTimer;
                if (Player.currentState != 8 && Player.currentState != 9 && Player.currentState != 5
                        && Player.currentState != 6
                        || Player.worldX <= this.worldX - (playerWorldX >> 2)
                        || Player.worldX >= this.worldX + projWidthWorld + (playerWorldX >> 2)
                        || Player.worldY - playerWorldY >= this.worldY + projHeightWorld
                        || Player.worldY - playerWorldY <= this.worldY - 10)
                    break;
                if (this.isFirstBounce) {
                    if (Player.worldX > this.worldX + projWidthWorld / 2 - 3
                            && Player.worldX < this.worldX + projWidthWorld / 2 + 3) {
                        this.giveReward(1000);
                        this.stateTimer = 3;
                    } else if (Player.worldX > this.worldX + projWidthWorld / 2 - 6
                            && Player.worldX < this.worldX + projWidthWorld / 2 + 6) {
                        this.giveReward(800);
                        this.stateTimer = 3;
                    } else if (Player.worldX > this.worldX + projWidthWorld / 2 - 9
                            && Player.worldX < this.worldX + projWidthWorld / 2 + 9) {
                        this.giveReward(600);
                        this.stateTimer = 3;
                    } else if (Player.worldX > this.worldX
                            && Player.worldX < this.worldX + projWidthWorld) {
                        this.giveReward(400);
                        this.stateTimer = 3;
                    }
                }
                Player.worldY = this.worldY - 2;
                Player.stateTimer = 0;
                Player.nextState = (short)9;
                return;
            }
            case 5: {
                if (Player.currentState == 12) {
                    return;
                }
                --this.stateTimer;
                if (!this.isFirstBounce || Player.worldY <= this.worldY - 6
                        || Player.worldY >= this.worldY + projHeightWorld + 6)
                    break;
                if (Player.worldX > this.worldX + projWidthWorld / 2 - 3
                        && Player.worldX < this.worldX + projWidthWorld / 2 + 3) {
                    this.giveReward(1000);
                    this.stateTimer = 3;
                    return;
                }
                if (Player.worldX > this.worldX + projWidthWorld / 2 - 6
                        && Player.worldX < this.worldX + projWidthWorld / 2 + 6) {
                    this.giveReward(800);
                    this.stateTimer = 3;
                    return;
                }
                if (Player.worldX > this.worldX + projWidthWorld / 2 - 9
                        && Player.worldX < this.worldX + projWidthWorld / 2 + 9) {
                    this.giveReward(600);
                    this.stateTimer = 3;
                    return;
                }
                if (Player.worldX <= this.worldX || Player.worldX >= this.worldX + projWidthWorld)
                    break;
                this.giveReward(400);
                this.stateTimer = 3;
                return;
            }
            case 6: {
                // 旗子飘动：按逻辑帧 60ms 推进，7 帧一轮正好 1 秒（与 Godot 版 UpdateStartFlag 一致）
                this.flagAnimTime += 0.06f;
                if (this.flagAnimTime >= 1.0f) this.flagAnimTime -= 1.0f;
                this.flagFrame = (int)(this.flagAnimTime * FLAG_FRAME_COUNT);
                if (this.flagFrame >= FLAG_FRAME_COUNT) this.flagFrame = FLAG_FRAME_COUNT - 1;

                switch (this.collectState) {
                    case 0: {
                        if (GameCanvas.renderer == null) break;
                        //原版 x.a.b(0) + x.a.a(true): 设朝向 0, 循环播放
                        GameCanvas.renderer.setDirection(0);
                        GameCanvas.renderer.setNoLoop(false);
                        break;
                    }
                    case 1: {
                        if (GameCanvas.renderer == null
                                || !GameCanvas.renderer.isScrollAtEnd()) break;
                        GameCanvas.renderer.setDirection(2);
                        GameCanvas.renderer.setNoLoop(false);
                        this.collectState = (byte)2;
                    }
                }
                if (isOnSpring) {
                    this.bounceCount = damageValue;
                    if (!this.isFirstBounce) break;
                    this.isFirstBounce = false;
                    if (GameCanvas.renderer != null) {
                        //原版 x.a.b(1) + x.a.a(false): 设朝向 1, 播一次
                        GameCanvas.renderer.setDirection(1);
                        GameCanvas.renderer.setNoLoop(true);
                    }
                    this.collectState = 1;
                    return;
                }
                this.bounceCount = 0;
                return;
            }
            case 7: {
                ++this.stateTimer;
                switch (this.collectState) {
                    case 0: {
                        if (Player.characterIndex == 2 && Player.powerUpTimer > 0
                                && this.isOnScreen(30, 10)) {
                            int[] velocity = GameRenderer.calcVelocity(this.worldX,
                                    this.worldY, Player.worldX, Player.worldY, 2);
                            this.worldX = (short)(this.worldX + velocity[0]);
                            this.worldY = (short)(this.worldY + velocity[1]);
                        }
                        if ((Player.currentState == 13 || Player.currentState == 8
                                || Player.currentState == 9 || Player.currentState == 5
                                || Player.currentState == 6)
                                && Player.worldX > this.worldX - (playerWorldX >> 1)
                                && Player.worldX < this.worldX + projWidthWorld
                                        + (playerWorldX >> 1)
                                && Player.worldY - playerWorldY < this.worldY + projHeightWorld
                                && Player.worldY - playerWorldY > this.worldY - 10) {
                            this.stateTimer = 0;
                            this.collectState = 1;
                            Player.totalMedals = (short)(Player.totalMedals + 1);
                            Player.floatingText = ++Player.score + "x100";
                            Player.textCountdown = Player.textDisplayDuration;
                            Player.comboCount += Player.score * 100;
                            Projectile.checkExtraLife();
                        }
                        if (Player.currentState != 10
                                || Player.worldX <= this.worldX - (playerWorldX >> 1)
                                || Player.worldX >= this.worldX + projWidthWorld
                                        + (playerWorldX >> 1)
                                || Player.worldY <= this.worldY
                                || Player.worldY >= this.worldY + 8)
                            break;
                        this.stateTimer = 0;
                        this.collectState = 1;
                        Player.totalMedals = (short)(Player.totalMedals + 1);
                        Player.floatingText = ++Player.score + "x100";
                        Player.textCountdown = Player.textDisplayDuration;
                        Player.comboCount += Player.score * 100;
                        Projectile.checkExtraLife();
                        break;
                    }
                    case 1: {
                        if (GameConfig.screenWidth == 128) {
                            if (this.stateTimer < 4) break;
                            this.collectState = (byte)2;
                            break;
                        }
                        if (this.stateTimer < 9) break;
                        this.collectState = (byte)2;
                    }
                }
                return;
            }
            case 8: {
                ++this.stateTimer;
                return;
            }
            case 9: {
                ++this.stateTimer;
                switch (this.collectState) {
                    case 0: {
                        if (Player.currentState != 13 && Player.currentState != 8
                                && Player.currentState != 9 && Player.currentState != 5
                                && Player.currentState != 6 && Player.currentState != 10
                                || Player.worldX <= this.worldX - (playerWorldX >> 1)
                                || Player.worldX >= this.worldX + projWidthWorld
                                        + (playerWorldX >> 1)
                                || Player.worldY - playerWorldY >= this.worldY + projHeightWorld
                                || Player.worldY <= this.worldY)
                            break;
                        this.isFirstBounce = false;
                        this.stateTimer = 0;
                        this.collectState = 1;
                        Player.powerUpTimer = 160;
                        GameCanvas.changeState((byte)43, true);
                        break;
                    }
                    case 1: {
                        if (this.stateTimer <= 8) break;
                        this.collectState = (byte)2;
                    }
                }
                return;
            }
            case 10:
            case 11:
            case 12:
            case 13:
            case 14:
            case 15:
            case 16: {
                ++this.stateTimer;
                if (!this.isFirstBounce && this.stateTimer >= 3) {
                    this.isFirstBounce = true;
                }
                switch (this.collectState) {
                    case 0: {
                        if ((Player.currentState == 8 || Player.currentState == 9
                                || Player.currentState == 5 || Player.currentState == 6)
                                && Player.worldX > this.worldX - (playerWorldX >> 2)
                                && Player.worldX < this.worldX + projWidthWorld
                                        + (playerWorldX >> 2)
                                && Player.worldY - playerWorldY < this.worldY + projHeightWorld
                                && Player.worldY - playerWorldY > this.worldY - 10) {
                            this.onCollect();
                        }
                        if (Player.currentState != 10
                                || Player.worldX <= this.worldX - (playerWorldX >> 2)
                                || Player.worldX >= this.worldX + projWidthWorld
                                        + (playerWorldX >> 2)
                                || Player.worldY <= this.worldY
                                || Player.worldY >= this.worldY + 8)
                            break;
                        if (Player.powerUpTimer > 0) {
                            this.onCollect();
                            break;
                        }
                        Player.worldY = this.worldY + damageValue + 2;
                        Player.stateTimer = 0;
                        Player.nextState = (short)11;
                        Player.currentState = (short)11;
                        break;
                    }
                    case 1: {
                        this.moveDirection = (byte)(this.stateTimer % 2);
                        this.worldX = this.bounceDirX == 0
                                ? (short)(this.worldX - 3) : (short)(this.worldX + 3);
                        this.worldY = (short)(this.worldY + this.bounceVelY);
                        this.bounceVelY += 2;
                    }
                }
                return;
            }
            case 17: {
                return;
            }
            case 18: {
                ++this.stateTimer;
            }
        }
    }

    public final void onCollect() {
        if (GameCanvas.gameState == 14) {
            Player.floatingText = ++Player.highScore + "x2000";
            Player.textCountdown = Player.textDisplayDuration;
            Player.comboCount += Player.highScore * 2000;
        }
        this.collectState = 1;
        this.isFirstBounce = false;
        this.stateTimer = 0;
        this.startX = this.worldX;
        this.startY = this.worldY;
        this.bounceVelY = -12;
        this.bounceDirX = Player.worldX < this.worldX + (playerWorldX >> 1) ? (byte)1 : 0;
        GameRenderer.vibrate();
    }

    private void giveReward(int rewardAmount) {
        this.isFirstBounce = false;
        Player.selectedLevel = 19;
        Player.unlockedLevel = rewardAmount;
        GameCanvas.levelFileNames[0] = "奖励";
        GameCanvas.levelFileNames[1] = "" + Player.unlockedLevel;
        Player.comboCount += Player.unlockedLevel;
    }

    private static void checkExtraLife() {
        Player.selectedLevel = 19;
        if (Player.isAlive && Player.totalMedals >= 50) {
            Player.isAlive = false;
            Player.lives = (short)(Player.lives + 1);
            GameCanvas.levelFileNames[0] = "奖励生命";
            GameCanvas.levelFileNames[1] = "";
        }
    }

    public final void draw(Graphics g) {
        int screenX = GameCanvas.worldToScreenX(this.worldX);
        int screenY = GameCanvas.worldToScreenYScale(this.worldY);
        screenY = GameCanvas.worldToScreenY(screenY);
        int bounceOffset = GameCanvas.worldToScreenYScale(this.bounceCount);
        if (screenY < -this.height || screenY > GameConfig.screenHeight) {
            return;
        }

        switch (this.type) {
            case 0: {
                if (GameCanvas.currentStage == 10 || GameCanvas.currentStage == 11) {
                    GameRenderer.drawImageTopLeft(g, this.sprite,
                            screenX + GameCanvas.touchX,
                            screenY + bounceOffset - 4 + GameCanvas.touchY);
                    return;
                }
                GameRenderer.drawImageTopLeft(g, this.sprite,
                        screenX + GameCanvas.touchX,
                        screenY + bounceOffset + GameCanvas.touchY);
                return;
            }
            case 1: {
                if (this.stateTimer == 49 || this.stateTimer <= 0) {
                    GameRenderer.drawImageRegion(g, this.sprite,
                            screenX + GameCanvas.touchX,
                            screenY + bounceOffset + GameCanvas.touchY, 0,
                            GameConfig.animFrameIndices[0], this.width, this.height);
                    return;
                }
                if (this.stateTimer == 48) {
                    GameRenderer.drawImageRegion(g, this.sprite,
                            screenX + GameCanvas.touchX,
                            screenY + bounceOffset + GameCanvas.touchY, 0,
                            GameConfig.animFrameIndices[1], this.width, this.height);
                    return;
                }
                if (this.stateTimer != 47) break;
                GameRenderer.drawImageRegion(g, this.sprite,
                        screenX + GameCanvas.touchX,
                        screenY + bounceOffset + GameCanvas.touchY, 0,
                        GameConfig.animFrameIndices[2], this.width, this.height);
                return;
            }
            case 2: {
                GameRenderer.drawImageTopLeft(g, this.sprite,
                        screenX + GameCanvas.touchX,
                        screenY + bounceOffset + GameCanvas.touchY);
                return;
            }
            case 3: {
                if (this.stateTimer == 3 || this.stateTimer <= 0) {
                    GameRenderer.drawImageRegion(g, this.sprite,
                            screenX + GameCanvas.touchX,
                            screenY + bounceOffset + GameCanvas.touchY,
                            0, 0, this.width, this.height);
                }
                if (this.stateTimer == 2) {
                    GameRenderer.drawImageRegion(g, this.sprite,
                            screenX + GameCanvas.touchX,
                            screenY + bounceOffset + GameCanvas.touchY,
                            0, this.height, this.width, this.height);
                }
                if (this.stateTimer != 1) break;
                GameRenderer.drawImageRegion(g, this.sprite,
                        screenX + GameCanvas.touchX,
                        screenY + bounceOffset + GameCanvas.touchY,
                        0, 2 * this.height, this.width, this.height);
                return;
            }
            case 4: {
                if (!this.isFirstBounce && this.stateTimer <= 0) {
                    return;
                }
                if (this.stateTimer == 2) {
                    GameRenderer.drawImageRegion(g, GameCanvas.imgEffect1,
                            screenX + GameCanvas.touchX,
                            screenY + bounceOffset + GameCanvas.touchY, 0,
                            GameConfig.bossFrameIndices[0], this.width,
                            GameConfig.bossFrameIndices[1] - GameConfig.bossFrameIndices[0]);
                }
                if (this.stateTimer != 1) break;
                GameRenderer.drawImageRegion(g, GameCanvas.imgEffect1,
                        screenX + GameCanvas.touchX,
                        screenY + bounceOffset + GameCanvas.touchY, 0,
                        GameConfig.bossFrameIndices[1], this.width,
                        this.sprite.getHeight() - GameConfig.bossFrameIndices[1]);
                return;
            }
            case 5: {
                if (!this.isFirstBounce && this.stateTimer <= 0) {
                    return;
                }
                if (GameConfig.screenWidth == 128 || GameConfig.screenWidth == 176) {
                    GameRenderer.drawImageTopLeft(g, this.sprite,
                            screenX + GameCanvas.touchX,
                            screenY + bounceOffset + GameCanvas.touchY);
                    return;
                }
                if (this.stateTimer == 3 || this.stateTimer <= 0) {
                    GameRenderer.drawImageRegion(g, this.sprite,
                            screenX + GameCanvas.touchX,
                            screenY + bounceOffset + GameCanvas.touchY, 0,
                            GameConfig.effectFrameIndices[0], this.width,
                            GameConfig.effectFrameIndices[1] - GameConfig.effectFrameIndices[0]);
                }
                if (this.stateTimer == 2) {
                    GameRenderer.drawImageRegion(g, this.sprite,
                            screenX + GameCanvas.touchX,
                            screenY + bounceOffset + GameCanvas.touchY, 0,
                            GameConfig.effectFrameIndices[2], this.width,
                            GameConfig.effectFrameIndices[3] - GameConfig.effectFrameIndices[2]);
                }
                if (this.stateTimer != 1) break;
                GameRenderer.drawImageRegion(g, this.sprite,
                        screenX + GameCanvas.touchX,
                        screenY + bounceOffset + GameCanvas.touchY, 0,
                        GameConfig.effectFrameIndices[3], this.width,
                        this.sprite.getHeight() - GameConfig.effectFrameIndices[3]);
                return;
            }
            case 6: {
                if (GameConfig.screenWidth == 128 || GameConfig.screenWidth == 176) {
                    GameRenderer.drawImageTopLeft(g, this.sprite,
                            screenX + GameCanvas.touchX,
                            screenY + bounceOffset - this.height + GameCanvas.touchY);
                    return;
                }
                if (GameConfig.screenWidth == 208) {
                    GameRenderer.drawImageRegion(g, this.sprite,
                            screenX + GameCanvas.touchX,
                            screenY + bounceOffset - this.height + GameCanvas.touchY,
                            0, this.stateTimer % 2 / 2 * this.height, this.width,
                            this.height);
                    return;
                }
                if (GameConfig.screenWidth != 240 && GameConfig.screenWidth != 320
                        && GameConfig.screenWidth != 360)
                    break;
                // 原移植在这里调用 drawParticles(g, screenX, null)：
                // GameRenderer.drawParticles 的 imageArray==null 分支只更新粒子、不调用 drawImage，
                // 所以 360 宽下旗子完全不画。改为和 Godot 版一致，直接切 6.png 的飘动帧。
                // FlagYOffset=-10：旗子数据点比平台低 5px(1 世界单位)，平台绘制又上移 4px，
                // 再留 1px 让旗杆底边正好压在平台的画面上表面。
                GameRenderer.drawImageRegion(g, this.sprite,
                        screenX + GameCanvas.touchX - this.width / 2,
                        screenY + bounceOffset - FLAG_FRAME_HEIGHT + FLAG_Y_OFFSET + GameCanvas.touchY,
                        0, this.flagFrame * FLAG_FRAME_HEIGHT, this.width, FLAG_FRAME_HEIGHT);
                g.setClip(0, 0, GameConfig.screenWidth, GameConfig.screenHeight);
                return;
            }
            case 7: {
                switch (this.collectState) {
                    case 0: {
                        GameRenderer.drawImageRegion(g, this.sprite,
                                screenX + GameCanvas.touchX,
                                screenY + bounceOffset + GameCanvas.touchY, 0,
                                this.stateTimer % 8 / 2 * this.height, this.width,
                                this.height);
                    }
                }
                return;
            }
            case 8: {
                return;
            }
            case 9: {
                int frameW = this.sprite.getWidth();
                int frameH = this.sprite.getHeight() / 4;
                switch (this.collectState) {
                    case 0: {
                        GameRenderer.drawImageRegion(g, this.sprite,
                                screenX + GameCanvas.touchX,
                                screenY + GameCanvas.touchY, 0,
                                this.stateTimer % 8 / 2 * frameH, frameW, frameH);
                    }
                }
                return;
            }
            case 13: {
                switch (this.collectState) {
                    case 0:
                    case 1: {
                        if (this.moveDirection == 0) {
                            if (this.stateTimer % 4 < 2) {
                                GameRenderer.drawImageRegion(g, this.sprite,
                                        screenX + GameCanvas.touchX,
                                        screenY + GameCanvas.touchY, 0,
                                        this.height, this.width, this.height);
                                break;
                            }
                            GameRenderer.drawImageRegion(g, this.sprite,
                                    screenX + GameCanvas.touchX,
                                    screenY + GameCanvas.touchY,
                                    this.width, this.height, this.width,
                                    this.height);
                            break;
                        }
                        if (this.stateTimer % 4 < 2) {
                            GameRenderer.drawImageRegion(g, this.sprite,
                                    screenX + GameCanvas.touchX,
                                    screenY + GameCanvas.touchY,
                                    0, 0, this.width, this.height);
                            break;
                        }
                        GameRenderer.drawImageRegion(g, this.sprite,
                                screenX + GameCanvas.touchX,
                                screenY + GameCanvas.touchY,
                                this.width, 0, this.width, this.height);
                    }
                }
                return;
            }
            case 14: {
                switch (this.collectState) {
                    case 0:
                    case 1: {
                        if (GameConfig.screenWidth == 128) {
                            GameRenderer.drawImageRegion(g, this.sprite,
                                    screenX + GameCanvas.touchX,
                                    screenY + GameCanvas.touchY,
                                    this.stateTimer % 2 * this.width, 0, this.width,
                                    this.height);
                            break;
                        }
                        GameRenderer.drawImageRegion(g, this.sprite,
                                screenX + GameCanvas.touchX,
                                screenY + GameCanvas.touchY,
                                this.stateTimer % 4 * this.width, 0, this.width,
                                this.height);
                    }
                }
                return;
            }
            case 16: {
                switch (this.collectState) {
                    case 0:
                    case 1: {
                        if (this.stateTimer % 4 < 2) {
                            GameRenderer.drawImageRegion(g, this.sprite,
                                    screenX + GameCanvas.touchX,
                                    screenY + GameCanvas.touchY,
                                    0, 0, this.width, this.height);
                            break;
                        }
                        GameRenderer.drawImageRegion(g, this.sprite,
                                screenX + GameCanvas.touchX,
                                screenY + GameCanvas.touchY,
                                this.width, 0, this.width, this.height);
                    }
                }
                return;
            }
            case 10:
            case 11:
            case 12:
            case 15: {
                switch (this.collectState) {
                    case 0:
                    case 1: {
                        if (this.moveDirection == 0) {
                            if (GameConfig.screenWidth == 128) {
                                GameRenderer.drawImageRegion(g, this.sprite,
                                        screenX + GameCanvas.touchX,
                                        screenY + GameCanvas.touchY, 0,
                                        this.height, this.width, this.height);
                                break;
                            }
                            GameRenderer.drawImageRegion(g, this.sprite,
                                    screenX + GameCanvas.touchX,
                                    screenY + GameCanvas.touchY,
                                    this.stateTimer % 2 * this.width, this.height,
                                    this.width, this.height);
                            break;
                        }
                        if (GameConfig.screenWidth == 128) {
                            GameRenderer.drawImageRegion(g, this.sprite,
                                    screenX + GameCanvas.touchX,
                                    screenY + GameCanvas.touchY,
                                    0, 0, this.width, this.height);
                            break;
                        }
                        GameRenderer.drawImageRegion(g, this.sprite,
                                screenX + GameCanvas.touchX,
                                screenY + GameCanvas.touchY,
                                this.stateTimer % 2 * this.width, 0, this.width,
                                this.height);
                    }
                }
                return;
            }
            case 17: {
                if (GameConfig.screenWidth == 128) {
                    GameRenderer.drawImageCenterBottom(g, this.sprite,
                            screenX + GameCanvas.touchX,
                            screenY + GameCanvas.touchY);
                    return;
                }
                this.stateTimer = GameCanvas.gameState == 15
                        ? ++this.stateTimer : 4;
                if (this.stateTimer > 19) {
                    this.stateTimer = 19;
                }
                GameRenderer.drawImageRegionCenterX(g, this.sprite,
                        screenX + 4 + GameCanvas.touchX,
                        screenY - this.sprite.getHeight() + 11
                                + GameCanvas.touchY,
                        GameConfig.levelStartFrames[this.stateTimer % 5], 0,
                        GameConfig.levelStartFrames[this.stateTimer % 5 + 1]
                                - GameConfig.levelStartFrames[this.stateTimer % 5],
                        this.sprite.getHeight());
                GameRenderer.drawImageRegionCenterX(g, this.sprite,
                        screenX + GameCanvas.touchX,
                        screenY + GameCanvas.touchY,
                        GameConfig.levelStartFrames[5], 0,
                        this.sprite.getWidth() - GameConfig.levelStartFrames[5],
                        this.sprite.getHeight());
            }
        }
    }

    public final void drawShadow(Graphics g) {
        int screenX = GameCanvas.worldToScreenX(this.worldX);
        int screenY = GameCanvas.worldToScreenYScale(this.worldY);
        screenY = GameCanvas.worldToScreenY(screenY);
        screenX += GameCanvas.touchX;
        screenY += GameCanvas.touchY;
        int bounceOffset = GameCanvas.worldToScreenYScale(this.bounceCount);
        if (this.sprite == null || screenY < -this.sprite.getHeight()
                || screenY > GameConfig.screenHeight) {
            return;
        }
        switch (this.type) {
            case 4: {
                if (!this.isFirstBounce && this.stateTimer <= 0) {
                    return;
                }
                if (this.stateTimer != 3 && this.stateTimer > 0) return;
                GameRenderer.drawImageTopLeft(g, this.sprite,
                        screenX + GameCanvas.touchX,
                        screenY + bounceOffset + GameCanvas.touchY);
                return;
            }
            case 5: {
                if (GameConfig.screenWidth == 128 || GameConfig.screenWidth == 176)
                    return;
                if (!this.isFirstBounce && this.stateTimer <= 0) {
                    return;
                }
                if (this.stateTimer != 3 && this.stateTimer > 0) return;
                int yAdjust = GameConfig.screenWidth == 128 ? -2
                        : (GameConfig.screenWidth == 176 || GameConfig.screenWidth == 208
                                ? -1 : 4);
                GameRenderer.drawImageRegion(g, this.sprite,
                        screenX + GameCanvas.touchX,
                        screenY + bounceOffset + yAdjust + GameCanvas.touchY, 0,
                        GameConfig.effectFrameIndices[1], this.width,
                        GameConfig.effectFrameIndices[2]
                                - GameConfig.effectFrameIndices[1]);
                return;
            }
            case 7: {
                switch (this.collectState) {
                    case 1: {
                        if (GameConfig.screenWidth == 128) {
                            GameRenderer.drawImageTopLeft(g,
                                    GameCanvas.imgPlayerSprite,
                                    screenX - (this.width
                                            - GameConfig.projectileSizes[7][0])
                                            / 2 + GameCanvas.touchX,
                                    screenY + bounceOffset
                                            - (this.height
                                                    - GameConfig.projectileSizes[7][1])
                                            / 2 + GameCanvas.touchY);
                            return;
                        }
                        if (GameCanvas.imgPlayerSprite == null) {
                            return;
                        }
                        int pspriteW = GameCanvas.imgPlayerSprite.getWidth();
                        int pspriteH = GameCanvas.imgPlayerSprite.getHeight() / 3;
                        GameRenderer.drawImageRegion(g,
                                GameCanvas.imgPlayerSprite,
                                screenX - (pspriteW - GameConfig.projectileSizes[7][0])
                                        / 2 + GameCanvas.touchX,
                                screenY + bounceOffset
                                        - (pspriteH - GameConfig.projectileSizes[7][1])
                                        / 2 + GameCanvas.touchY,
                                0, this.stateTimer % 9 / 3 * pspriteH, pspriteW,
                                pspriteH);
                    }
                }
                return;
            }
            case 8: {
                if (this.stateTimer >= 20 || this.stateTimer % 2 != 0) return;
                GameRenderer.drawImageTopLeft(g, this.sprite,
                        screenX + GameCanvas.touchX,
                        GameConfig.screenHeight / 2);
                return;
            }
            case 9: {
                int frameW = this.sprite.getWidth();
                int frameH = this.sprite.getHeight() / 4;
                if (GameCanvas.imgBg1 == null) return;
                int bgW = GameCanvas.imgBg1.getWidth();
                int bgH = GameCanvas.imgBg1.getHeight() / 4;
                if (GameConfig.screenWidth == 176) {
                    bgH = GameCanvas.imgBg1.getHeight() / 2;
                }
                switch (this.collectState) {
                    case 1: {
                        GameRenderer.drawImageRegion(g, GameCanvas.imgBg1,
                                screenX + (frameW - bgW) / 2 + GameCanvas.touchX,
                                screenY + (frameH - bgH) / 2 + GameCanvas.touchY,
                                0, this.stateTimer / 2 * bgH, bgW, bgH);
                    }
                }
                return;
            }
            case 18: {
                if (this.stateTimer >= 30 || this.stateTimer % 4 >= 2) return;
                GameRenderer.drawImageTopLeft(g, this.sprite,
                        screenX + GameCanvas.touchX,
                        screenY + GameCanvas.touchY);
                return;
            }
            case 10:
            case 11:
            case 12:
            case 13:
            case 14:
            case 15:
            case 16: {
                switch (this.collectState) {
                    case 0:
                    case 1: {
                        if (this.isFirstBounce) return;
                        //imgBg2 可能在某关被卸载(为 null), 直接取宽高会抛 NPE 打断整帧绘制,
                        //导致这一帧后面的玩家/HUD 都画不出来(看起来像"玩家图片消失")
                        if (GameCanvas.imgBg2 == null) return;
                        int bgW2 = GameCanvas.imgBg2.getWidth();
                        int bgH2 = GameCanvas.imgBg2.getHeight() / 4;
                        if (GameConfig.screenWidth == 128
                                || GameConfig.screenWidth == 176) {
                            bgH2 = GameCanvas.imgBg2.getHeight() / 2;
                        }
                        GameRenderer.drawImageRegion(g, GameCanvas.imgBg2,
                                GameCanvas.worldToScreenX(this.startX) - bgW2 / 2,
                                GameCanvas.worldToScreenY(
                                        GameCanvas.worldToScreenYScale(
                                                this.startY))
                                        - bgH2 / 2,
                                0, this.stateTimer * bgH2, bgW2, bgH2);
                    }
                }
            }
        }
    }

    static {
        damageValue = (byte)3;
    }
}