package com.xy;

import java.util.Vector;

import javax.microedition.lcdui.Graphics;
import javax.microedition.lcdui.Image;

public final class Player {
    public static int width;
    public static int height;
    public static short characterIndex;
    public static int worldX;
    public static int worldY;
    private static int screenXRaw;
    public static int screenYRaw;
    public static int screenX;
    public static int screenY;
    private static int facingDir;
    public static int stateTimer;
    private static short jumpCount;
    public static short maxHp;
    //无敌状态
    public static boolean isInvincible;
    public static String floatingText;
    public static int textDisplayDuration;
    public static int textCountdown;
    public static int score;
    public static int highScore;
    private static int textX;
    private static int textY;
    private static int textVelY;
    private static LeafParticle[] leafParticles;
    private static Vector attractedItems;
    //道具吸引位置
    private static Vector attractPositions;
    public static int[] levelScores;
    //当前关卡勋章数
    public static short stageMedals;
    //总勋章数
    public static short totalMedals;
    public static int comboCount;
    public static int comboScore;
    public static int comboMultiplier;
    public static int currentStageScore;
    public static int extraLifeThreshold;
    public static int scoreMultiplier;
    public static int totalScore;
    public static int displayScore;
    public static int selectedLevel;
    public static int unlockedLevel;
    public static short lives;
    public static boolean isAlive;
    public static short currentLevel;
    private static boolean isMovementLocked;
    private static int moveSpeed;
    private static int leftMoveCounter;
    private static int rightMoveCounter;
    private static int velX;
    private static int velY;
    private static int jumpVelChar2;
    private static int fallVelocity;
    private static int doubleJumpVel;
    private static int normalJumpVel;
    //击退Y速度
    private static int knockbackVelY;
    //受击后无敌帧数
    public static int invincibilityTimer;
    public static int powerUpTimer;
    public static boolean isVisible;
    public static short nextState;
    public static short currentState;
    public static Image spriteImage;

    public static void fullReset(byte action, int direction, int startX, int startY) {
        stageMedals = 0;
        totalMedals = 0;
        comboCount = 0;
        Player.init((byte)0, direction, startX, startY);
    }

    public static void init(byte action, int direction, int startX, int startY) {
        isAlive = true;
        isInvincible = false;
        isVisible = true;
        powerUpTimer = 0;
        velX = 0;
        currentState = action;
        nextState = action;
        stateTimer = 0;
        facingDir = direction;
        worldX = startX;
        worldY = startY;
        currentStageScore = extraLifeThreshold;
        velY = 0;
        attractPositions.removeAllElements();
        attractedItems.removeAllElements();
    }

    public static void resetLives() {
        lives = (short)3;
        currentLevel = (short)-1;
    }

    public static void update() {
        int i;
        currentState = nextState;
        --invincibilityTimer;
        --powerUpTimer;
        switch (currentState) {
            case 0: {
                Player.handleJumpInput();
                break;
            }
            case 1: {
                Player.handleJumpInput();
                Player.attractItems();
                ++stateTimer;
                stateTimer = 0;
                nextState = (short)5;
                break;
            }
            case 2: {
                Player.handleJumpInput();
                Player.attractItems();
                ++stateTimer;
                stateTimer = 0;
                velX = 0;
                nextState = 1;
                break;
            }
            case 3: {
                Player.handleJumpInput();
                Player.attractItems();
                ++stateTimer;
                stateTimer = 0;
                nextState = (short)8;
                break;
            }
            case 4: {
                Player.handleJumpInput();
                Player.attractItems();
                ++stateTimer;
                stateTimer = 0;
                velX = 0;
                nextState = (short)3;
                break;
            }
            case 5: {
                Player.attractItems();
                if (++stateTimer == 1) {
                    Player.handleJumpInput();
                    jumpCount = 0;
                    velY = characterIndex == 1 && powerUpTimer > 0 ? -11 : doubleJumpVel;
                    worldY += velY;
                    break;
                }
                Player.handleMovementInput();
                if (Player.canDoubleJump()) break;
                if (stateTimer > 2) {
                    ++velY;
                }
                worldY += velY;
                if (velY <= 1) break;
                stateTimer = 0;
                nextState = (short)10;
                break;
            }
            case 6: {
                Player.attractItems();
                Player.handleMovementInput();
                if (++stateTimer == 1) {
                    velY = normalJumpVel;
                    if (jumpCount == 2) {
                        velY = -7;
                    }
                }
                if (Player.canDoubleJump()) break;
                worldY += velY;
                if (++velY <= 1) break;
                stateTimer = 0;
                nextState = (short)10;
                break;
            }
            case 8: {
                Player.attractItems();
                Player.handleMovementInput();
                if (++stateTimer == 1) {
                    jumpCount = 0;
                    velY = fallVelocity;
                    worldY += velY;
                    break;
                }
                if (Player.canDoubleJump()) break;
                if (stateTimer > 2) {
                    ++velY;
                }
                worldY += velY;
                if (velY <= 1) break;
                stateTimer = 0;
                nextState = (short)10;
                break;
            }
            case 9: {
                Player.attractItems();
                Player.handleMovementInput();
                if (++stateTimer == 1) {
                    jumpCount = 0;
                    velY = jumpVelChar2;
                    worldY += velY;
                    ++velY;
                    break;
                }
                if (Player.canDoubleJump()) break;
                worldY += velY;
                if (++velY <= 1) break;
                stateTimer = 0;
                nextState = (short)10;
                break;
            }
            case 10: {
                Player.attractItems();
                ++stateTimer;
                Player.handleMovementInput();
                if (Player.canDoubleJump()) break;
                if (stateTimer == 1) {
                    worldY += ++velY;
                    break;
                }
                if (++velY > 7) {
                    velY = 7;
                }
                worldY += velY;
                if (screenY <= GameConfig.screenHeight + 20) break;
                stateTimer = 0;
                nextState = (short)12;
                break;
            }
            case 11: {
                Player.handleMovementInput();
                if (++stateTimer == 1) {
                    GameRenderer.vibrate();
                    invincibilityTimer = 50;
                    velY = knockbackVelY;
                    if (totalMedals >= 10) {
                        leafParticles = new LeafParticle[10];
                    } else if (totalMedals > 0) {
                        leafParticles = new LeafParticle[4];
                    }
                    if (leafParticles != null) {
                        for (i = 0; i < leafParticles.length; ++i) {
                        Player.leafParticles[i] = new LeafParticle(screenX, screenY);
                        }
                    }
                    if (totalMedals == 0) {
                        stateTimer = 0;
                        nextState = (short)12;
                        break;
                    }
                    if ((totalMedals = (short)(totalMedals - 10)) >= 0) break;
                    totalMedals = 0;
                    break;
                }
                if (++velY > 7) {
                    velY = 7;
                }
                worldY += velY;
                if (screenY <= GameConfig.screenHeight + 20) break;
                stateTimer = 0;
                nextState = (short)12;
                break;
            }
            case 12: {
                if (++stateTimer == 1) {
                    velY = fallVelocity;
                    break;
                }
                if (++velY > 7) {
                    velY = 7;
                    if (screenY > GameConfig.screenHeight + 20) {
                        stateTimer = 0;
                        if ((lives = (short)(lives - 1)) <= 0) {
                            lives = 3;
                        }
                        GameCanvas.changeState((byte)20, true);
                    }
                }
                worldY += velY;
                break;
            }
            case 13: {
                ++stateTimer;
                Player.handleMovementInput();
                worldY -= 5;
                if (GameCanvas.currentProjectile == null || GameCanvas.scrollOffset > GameConfig.screenHeight / 4) break;
                stateTimer = 0;
                nextState = (short)10;
            }
        }
        if (leafParticles != null) {
            for (i = 0; i < leafParticles.length; ++i) {
                if (leafParticles[i] == null) continue;
                leafParticles[i].update();
            }
        }
        if (leafParticles != null) {
            for (i = 0; i < leafParticles.length; ++i) {
                int[] pos;
                if (leafParticles[i] == null || (pos = leafParticles[i].getPosition())[1] >= GameConfig.screenHeight + 30) {
                    continue;
                }
                break;
            }
        } else {
            leafParticles = null;
        }
        screenXRaw = GameCanvas.worldToScreenX(worldX);
        screenYRaw = GameCanvas.worldToScreenYScale(worldY);
        screenX = screenXRaw;
        screenY = GameCanvas.worldToScreenY(screenYRaw);
    }

    private static boolean canDoubleJump() {
        int maxJumps = 1;
        if (characterIndex == 0 && powerUpTimer > 0) {
            maxJumps = 2;
        }
        if (jumpCount < maxJumps && (InputManager.keyStates[4] == 1 || InputManager.keyStates[0] == 1 || InputManager.keyStates[8] == 1 || InputManager.keyStates[9] == 1) && velY > normalJumpVel) {
            jumpCount = (short)(jumpCount + 1);
            stateTimer = 0;
            nextState = (short)6;
            worldY += normalJumpVel;
            return true;
        }
        return false;
    }

    //吸引附近道具(懒羊羊特技)
    private static void attractItems() {
        int i;
        if (characterIndex == 3 && powerUpTimer > 0) {
            for (i = 0; i < GameCanvas.projectiles.length; ++i) {
                if (GameCanvas.projectiles[i] == null || GameCanvas.projectiles[i].type < 10 || GameCanvas.projectiles[i].type > 16 || !GameCanvas.projectiles[i].isOnScreen(GameConfig.screenHeight / 10, 0) || GameCanvas.projectiles[i].isCollected) continue;
                GameCanvas.projectiles[i].isCollected = true;
                attractedItems.addElement(GameCanvas.projectiles[i]);
                attractPositions.addElement(new Point(worldX, worldY));
            }
        }
        for (i = 0; i < attractPositions.size(); ++i) {
            Point attractPoint = (Point)attractPositions.elementAt(i);
            if (attractPoint.active) continue;
            Projectile proj = (Projectile)attractedItems.elementAt(i);
            int targetY = proj.worldY + (proj.height / 2 << 7) / GameConfig.screenHeight;
            int targetX = proj.worldX + (proj.width / 2 << 7) / GameConfig.screenWidth;
            int[] velocity = GameRenderer.calcVelocity(attractPoint.x, attractPoint.y, targetX, targetY, 1 * GameConfig.screenWidth >> 7);
            attractPoint.x += velocity[0];
            attractPoint.y += velocity[1];
            if (attractPoint.x <= proj.worldX || attractPoint.x >= proj.worldX + (proj.width << 7) / GameConfig.screenWidth || attractPoint.y <= proj.worldY || attractPoint.y >= proj.worldY + (proj.height << 7) / GameConfig.screenHeight || proj.collectState != 0) continue;
            proj.onCollect();
            attractPoint.active = true;
        }
    }

    public static void jumpRight() {
        if (velX > 0) {
            isMovementLocked = true;
            stateTimer = 0;
            nextState = (short)6;
            currentState = (short)6;
            velX = -6;
            rightMoveCounter = moveSpeed;
            return;
        }
        isMovementLocked = true;
        stateTimer = 0;
        nextState = (short)6;
        currentState = (short)6;
        velX = 6;
        leftMoveCounter = moveSpeed;
    }

    public static void jumpLeft() {
        isMovementLocked = true;
        stateTimer = 0;
        nextState = (short)6;
        currentState = (short)6;
        velX = -6;
        rightMoveCounter = moveSpeed;
    }

    private static void handleJumpInput() {
        if (InputManager.keyStates[2] == 1 || InputManager.keyStates[8] == 1) {
            leftMoveCounter = 0;
        }
        if (InputManager.keyStates[3] == 1 || InputManager.keyStates[9] == 1) {
            rightMoveCounter = 0;
        }
    }


    //处理移动按键+应用速度
    private static void handleMovementInput() {
        if (!isMovementLocked) {
            if (InputManager.keyStates[2] == -1 || InputManager.keyStates[8] == -1) {
                leftMoveCounter = moveSpeed;
            }
            if (InputManager.keyStates[3] == -1 || InputManager.keyStates[9] == -1) {
                rightMoveCounter = moveSpeed;
            }
            if (InputManager.keyStates[2] == 1 || InputManager.keyStates[8] == 1) {
                facingDir = 0;
                velX = -2;
                leftMoveCounter = 0;
            }
            if (InputManager.keyStates[2] == 2 || InputManager.keyStates[8] == 2) {
                if (leftMoveCounter <= 0) {
                    facingDir = 0;
                    velX = -4;
                } else {
                    --leftMoveCounter;
                }
            }
            if (InputManager.keyStates[3] == 1 || InputManager.keyStates[9] == 1) {
                facingDir = 1;
                velX = 2;
                rightMoveCounter = 0;
            }
            if (InputManager.keyStates[3] == 2 || InputManager.keyStates[9] == 2) {
                if (rightMoveCounter <= 0) {
                    facingDir = 1;
                    velX = 4;
                } else {
                    --rightMoveCounter;
                }
            }
            worldX += velX;
            if (velX > 0) {
                if (GameCanvas.frameCounter % 2 == 0) {
                    --velX;
                }
            } else if (velX < 0 && GameCanvas.frameCounter % 2 == 0) {
                ++velX;
            }
        }
        isMovementLocked = false;
        if (worldX <= 0) {
            worldX = 0;
            return;
        }
        if (worldX >= 128) {
            worldX = 128;
        }
    }

    public static void draw(Graphics graphics) {
        int imgW;
        int imgH;
        screenXRaw = GameCanvas.worldToScreenX(worldX);
        screenYRaw = GameCanvas.worldToScreenYScale(worldY);
        screenX = screenXRaw;
        screenY = GameCanvas.worldToScreenY(screenYRaw);
        if (powerUpTimer > 0 && GameCanvas.imgBg3 != null) {
            imgH = GameCanvas.imgBg3.getHeight() / 4;
            GameRenderer.drawImageRegionCenterX(graphics, GameCanvas.imgBg3, screenX, screenY + 5, 0, imgH * (GameCanvas.frameCounter % 4), GameCanvas.imgBg3.getWidth(), imgH);
        }
        stateBlock: switch (currentState) {
            case 0: {
                GameRenderer.drawImageRegionCenterX(graphics, spriteImage, screenX, screenY, GameConfig.playerAnimFrames[characterIndex][facingDir * 9][0], GameConfig.playerAnimFrames[characterIndex][facingDir * 9][1], GameConfig.playerAnimFrames[characterIndex][facingDir * 9][2], GameConfig.playerAnimFrames[characterIndex][facingDir * 9][3]);
                width = GameConfig.playerAnimFrames[characterIndex][facingDir * 9][2];
                height = GameConfig.playerAnimFrames[characterIndex][facingDir * 9][3];
                break;
            }
            case 1: 
            case 2: 
            case 3: 
            case 4: {
                GameRenderer.drawImageRegionCenterX(graphics, spriteImage, screenX, screenY, GameConfig.playerAnimFrames[characterIndex][3 + facingDir * 9][0], GameConfig.playerAnimFrames[characterIndex][3 + facingDir * 9][1], GameConfig.playerAnimFrames[characterIndex][3 + facingDir * 9][2], GameConfig.playerAnimFrames[characterIndex][3 + facingDir * 9][3]);
                width = GameConfig.playerAnimFrames[characterIndex][3 + facingDir * 9][2];
                height = GameConfig.playerAnimFrames[characterIndex][3 + facingDir * 9][3];
                break;
            }
            case 5: 
            case 6: 
            case 8: {
                switch (stateTimer % 3) {
                    case 0: {
                        GameRenderer.drawImageRegionCenterX(graphics, spriteImage, screenX, screenY, GameConfig.playerAnimFrames[characterIndex][5 + facingDir * 9][0], GameConfig.playerAnimFrames[characterIndex][5 + facingDir * 9][1], GameConfig.playerAnimFrames[characterIndex][5 + facingDir * 9][2], GameConfig.playerAnimFrames[characterIndex][5 + facingDir * 9][3]);
                        width = GameConfig.playerAnimFrames[characterIndex][5 + facingDir * 9][2];
                        height = GameConfig.playerAnimFrames[characterIndex][5 + facingDir * 9][3];
                        break;
                    }
                    case 1: {
                        GameRenderer.drawImageRegionCenterX(graphics, spriteImage, screenX, screenY, GameConfig.playerAnimFrames[characterIndex][8 + facingDir * 9][0], GameConfig.playerAnimFrames[characterIndex][8 + facingDir * 9][1], GameConfig.playerAnimFrames[characterIndex][8 + facingDir * 9][2], GameConfig.playerAnimFrames[characterIndex][8 + facingDir * 9][3]);
                        width = GameConfig.playerAnimFrames[characterIndex][8 + facingDir * 9][2];
                        height = GameConfig.playerAnimFrames[characterIndex][8 + facingDir * 9][3];
                        break;
                    }
                    case 2: {
                        GameRenderer.drawImageRegionCenterX(graphics, spriteImage, screenX, screenY, GameConfig.playerAnimFrames[characterIndex][7 + facingDir * 9][0], GameConfig.playerAnimFrames[characterIndex][7 + facingDir * 9][1], GameConfig.playerAnimFrames[characterIndex][7 + facingDir * 9][2], GameConfig.playerAnimFrames[characterIndex][7 + facingDir * 9][3]);
                        width = GameConfig.playerAnimFrames[characterIndex][7 + facingDir * 9][2];
                        height = GameConfig.playerAnimFrames[characterIndex][7 + facingDir * 9][3];
                    }
                }
                break;
            }
            case 9: {
                if (velY > doubleJumpVel) {
                    switch (stateTimer % 3) {
                        case 0: {
                            GameRenderer.drawImageRegionCenterX(graphics, spriteImage, screenX, screenY, GameConfig.playerAnimFrames[characterIndex][5 + facingDir * 9][0], GameConfig.playerAnimFrames[characterIndex][5 + facingDir * 9][1], GameConfig.playerAnimFrames[characterIndex][5 + facingDir * 9][2], GameConfig.playerAnimFrames[characterIndex][5 + facingDir * 9][3]);
                            width = GameConfig.playerAnimFrames[characterIndex][5 + facingDir * 9][2];
                            height = GameConfig.playerAnimFrames[characterIndex][5 + facingDir * 9][3];
                            break;
                        }
                        case 1: {
                            GameRenderer.drawImageRegionCenterX(graphics, spriteImage, screenX, screenY, GameConfig.playerAnimFrames[characterIndex][8 + facingDir * 9][0], GameConfig.playerAnimFrames[characterIndex][8 + facingDir * 9][1], GameConfig.playerAnimFrames[characterIndex][8 + facingDir * 9][2], GameConfig.playerAnimFrames[characterIndex][8 + facingDir * 9][3]);
                            width = GameConfig.playerAnimFrames[characterIndex][8 + facingDir * 9][2];
                            height = GameConfig.playerAnimFrames[characterIndex][8 + facingDir * 9][3];
                            break;
                        }
                        case 2: {
                            GameRenderer.drawImageRegionCenterX(graphics, spriteImage, screenX, screenY, GameConfig.playerAnimFrames[characterIndex][7 + facingDir * 9][0], GameConfig.playerAnimFrames[characterIndex][7 + facingDir * 9][1], GameConfig.playerAnimFrames[characterIndex][7 + facingDir * 9][2], GameConfig.playerAnimFrames[characterIndex][7 + facingDir * 9][3]);
                            width = GameConfig.playerAnimFrames[characterIndex][7 + facingDir * 9][2];
                            height = GameConfig.playerAnimFrames[characterIndex][7 + facingDir * 9][3];
                        }
                    }
                } else {
                    GameRenderer.drawImageRegionCenterX(graphics, spriteImage, screenX, screenY, GameConfig.playerAnimFrames[characterIndex][1 + facingDir * 9][0], GameConfig.playerAnimFrames[characterIndex][1 + facingDir * 9][1], GameConfig.playerAnimFrames[characterIndex][1 + facingDir * 9][2], GameConfig.playerAnimFrames[characterIndex][1 + facingDir * 9][3]);
                }
                width = GameConfig.playerAnimFrames[characterIndex][1 + facingDir * 9][2];
                height = GameConfig.playerAnimFrames[characterIndex][1 + facingDir * 9][3];
                break;
            }
            case 10: {
                GameRenderer.drawImageRegionCenterX(graphics, spriteImage, screenX, screenY, GameConfig.playerAnimFrames[characterIndex][2 + facingDir * 9][0], GameConfig.playerAnimFrames[characterIndex][2 + facingDir * 9][1], GameConfig.playerAnimFrames[characterIndex][2 + facingDir * 9][2], GameConfig.playerAnimFrames[characterIndex][2 + facingDir * 9][3]);
                width = GameConfig.playerAnimFrames[characterIndex][2 + facingDir * 9][2];
                height = GameConfig.playerAnimFrames[characterIndex][2 + facingDir * 9][3];
                break;
            }
            case 11: {
                if (invincibilityTimer <= 0 || invincibilityTimer % 2 != 0) break;
                GameRenderer.drawImageRegionCenterX(graphics, spriteImage, screenX, screenY, GameConfig.playerAnimFrames[characterIndex][4 + facingDir * 9][0], GameConfig.playerAnimFrames[characterIndex][4 + facingDir * 9][1], GameConfig.playerAnimFrames[characterIndex][4 + facingDir * 9][2], GameConfig.playerAnimFrames[characterIndex][4 + facingDir * 9][3]);
                width = GameConfig.playerAnimFrames[characterIndex][4 + facingDir * 9][2];
                height = GameConfig.playerAnimFrames[characterIndex][4 + facingDir * 9][3];
                break;
            }
            case 12: {
                GameRenderer.drawImageRegionCenterX(graphics, spriteImage, screenX, screenY, GameConfig.playerAnimFrames[characterIndex][6 + facingDir * 9][0], GameConfig.playerAnimFrames[characterIndex][6 + facingDir * 9][1], GameConfig.playerAnimFrames[characterIndex][6 + facingDir * 9][2], GameConfig.playerAnimFrames[characterIndex][6 + facingDir * 9][3]);
                width = GameConfig.playerAnimFrames[characterIndex][6 + facingDir * 9][2];
                height = GameConfig.playerAnimFrames[characterIndex][6 + facingDir * 9][3];
                break;
            }
            case 13: {
                switch (stateTimer % 3) {
                    case 0: {
                        GameRenderer.drawImageRegionCenterX(graphics, spriteImage, screenX, screenY, GameConfig.playerAnimFrames[characterIndex][5 + facingDir * 9][0], GameConfig.playerAnimFrames[characterIndex][5 + facingDir * 9][1], GameConfig.playerAnimFrames[characterIndex][5 + facingDir * 9][2], GameConfig.playerAnimFrames[characterIndex][5 + facingDir * 9][3]);
                        width = GameConfig.playerAnimFrames[characterIndex][5 + facingDir * 9][2];
                        height = GameConfig.playerAnimFrames[characterIndex][5 + facingDir * 9][3];
                        break stateBlock;
                    }
                    case 1: {
                        GameRenderer.drawImageRegionCenterX(graphics, spriteImage, screenX, screenY, GameConfig.playerAnimFrames[characterIndex][8 + facingDir * 9][0], GameConfig.playerAnimFrames[characterIndex][8 + facingDir * 9][1], GameConfig.playerAnimFrames[characterIndex][8 + facingDir * 9][2], GameConfig.playerAnimFrames[characterIndex][8 + facingDir * 9][3]);
                        width = GameConfig.playerAnimFrames[characterIndex][8 + facingDir * 9][2];
                        height = GameConfig.playerAnimFrames[characterIndex][8 + facingDir * 9][3];
                        break stateBlock;
                    }
                    case 2: {
                        GameRenderer.drawImageRegionCenterX(graphics, spriteImage, screenX, screenY, GameConfig.playerAnimFrames[characterIndex][7 + facingDir * 9][0], GameConfig.playerAnimFrames[characterIndex][7 + facingDir * 9][1], GameConfig.playerAnimFrames[characterIndex][7 + facingDir * 9][2], GameConfig.playerAnimFrames[characterIndex][7 + facingDir * 9][3]);
                        width = GameConfig.playerAnimFrames[characterIndex][7 + facingDir * 9][2];
                        height = GameConfig.playerAnimFrames[characterIndex][7 + facingDir * 9][3];
                    }
                }
            }
        }
        if (leafParticles != null) {
            for (int i = 0; i < leafParticles.length; ++i) {
                if (leafParticles[i] == null) continue;
                leafParticles[i].draw(graphics);
            }
        }
        if (powerUpTimer > 0 && GameCanvas.imgBg4 != null) {
            if (GameConfig.screenWidth == 176) {
                imgH = GameCanvas.imgBg4.getHeight() / 2;
                GameRenderer.drawImageRegionCenterX(graphics, GameCanvas.imgBg4, screenX, screenY + 5, 0, imgH * (GameCanvas.frameCounter / 2 % 2), GameCanvas.imgBg4.getWidth(), imgH);
            } else {
                imgH = GameCanvas.imgBg4.getHeight() / 4;
                GameRenderer.drawImageRegionCenterX(graphics, GameCanvas.imgBg4, screenX, screenY + 5, 0, imgH * (GameCanvas.frameCounter % 4), GameCanvas.imgBg4.getWidth(), imgH);
            }
        }
        if (currentState == 6) {
            if (jumpCount == 0 || jumpCount == 1) {
                if (GameCanvas.imgBg5 != null) {
                    if (GameConfig.screenWidth == 176) {
                        imgW = GameCanvas.imgBg5.getWidth();
                        imgH = GameCanvas.imgBg5.getHeight() / 2;
                        GameRenderer.drawImageRegionCenterX(graphics, GameCanvas.imgBg5, screenX, screenY + 5, 0, imgH * (GameCanvas.frameCounter / 2 % 2), imgW, imgH);
                    } else {
                        imgW = GameCanvas.imgBg5.getWidth() / 2;
                        imgH = GameCanvas.imgBg5.getHeight() / 4;
                        GameRenderer.drawImageRegionCenterX(graphics, GameCanvas.imgBg5, screenX, screenY + 5, facingDir * imgW, imgH * (GameCanvas.frameCounter % 4), imgW, imgH);
                    }
                }
            } else if (jumpCount == 2 && GameCanvas.imgBg6 != null) {
                imgH = GameCanvas.imgBg6.getHeight() / 4;
                imgW = GameCanvas.imgBg6.getWidth() / 2;
                GameRenderer.drawImageRegionCenterX(graphics, GameCanvas.imgBg6, screenX, screenY + 5, facingDir * imgW, imgH * (GameCanvas.frameCounter % 4), imgW, imgH);
            }
        }
        for (int i = 0; i < attractPositions.size(); ++i) {
            Point attractPoint = (Point)attractPositions.elementAt(i);
            if (attractPoint.active) continue;
            int screenAttractX = GameCanvas.worldToScreenX(attractPoint.x);
            int screenAttractY = GameCanvas.worldToScreenY(GameCanvas.worldToScreenYScale(attractPoint.y));
            GameRenderer.drawImageCenterX(graphics, GameCanvas.imgPlatform, screenAttractX, screenAttractY);
        }
        int textBaseY = screenY - 26;
        int textBaseX = screenX;
        int textLen = floatingText.length();
        int textPixelWidth = textLen * 13;
        if (--textCountdown == textDisplayDuration - 1) {
            textVelY = -20;
            textX = textBaseX;
            textY = textBaseY;
        }
        textY += textVelY;
        textVelY += 5;
        if (textCountdown > 0) {
            if (textX + textPixelWidth > GameConfig.screenWidth) {
                GameRenderer.drawBitmapText(GameCanvas.imgBitmapFont, com.xy.GameStrings.charSetDigitsX, graphics, floatingText, GameConfig.screenWidth - textPixelWidth - 10, textY, 13, 21, 11, 0, 20, 0);
            } else {
                GameRenderer.drawBitmapText(GameCanvas.imgBitmapFont, com.xy.GameStrings.charSetDigitsX, graphics, floatingText, textX - 6, textY, 13, 21, 11, 0, 20, 0);
            }
        }
        if (textY > GameConfig.screenHeight) {
            score = 0;
            highScore = 0;
        }
    }

    static {
        maxHp = (short)10;
        floatingText = "";
        textDisplayDuration = 30;
        attractedItems = new Vector();
        attractPositions = new Vector();
        levelScores = new int[16];
        extraLifeThreshold = 300;
        scoreMultiplier = 12000;
        selectedLevel = -1;
        lives = (short)3;
        currentLevel = (short)-1;
        moveSpeed = 8;
        leftMoveCounter = 8;
        rightMoveCounter = moveSpeed;
        jumpVelChar2 = -19;
        fallVelocity = -13;
        doubleJumpVel = -9;
        normalJumpVel = -5;
        knockbackVelY = -6;
    }
}