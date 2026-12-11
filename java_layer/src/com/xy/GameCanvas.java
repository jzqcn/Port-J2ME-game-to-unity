package com.xy;

import java.io.DataInputStream;
import java.io.IOException;

import javax.microedition.lcdui.Canvas;
import javax.microedition.lcdui.Graphics;
import javax.microedition.lcdui.Image;

public final class GameCanvas
        extends Canvas
        implements Runnable {

    public static String debugText;
    private static GameCanvas instance;
    public static boolean isTouchPressed;
    private static Projectile nearestProjectile;
    public static Projectile currentProjectile;
    private int menuItemHeight;
    private int menuStartY;
    private int menuItemCount;
    private int touchHitFlags;
    //临时开关: 原版要求"前14关都拿到50枚以上勋章"才能进入最后一大关(14/15关).
    //置为 false 可直接进入, 不弹"每一关都拿到50枚以上的勋章"提示; 恢复原版限制改成 true 即可.
    private static final boolean REQUIRE_MEDALS_FOR_FINAL_STAGE = false;
    //临时开关: 跳过开头的"开启音效提示 + 移动logo版权动画"(TitleScreen), 直接进入加载->主菜单,
    //并默认把音效打开. 现在为 false = 走完整原版开场(g/gj.dat 厂商 logo 动画 + "开启声音？"询问).
    //想再跳过改成 true 即可.
    private static final boolean SKIP_TITLE_SCREEN = false;
    private Image[] imgButtons = new Image[8];
    private int menuDirection = 1;
    private int scrollX;
    public static int touchX;
    public static int touchY;
    private int selectedMenuIdx;
    private static boolean isIntroComplete;
    private SaveManager progressSave;
    private SaveManager gameSave;
    private static SaveManager optionSave;
    private SpriteData spriteData1;
    private static SpriteAnimator renderer2;
    private boolean isConfirmDialog;
    private SpriteData spriteData2;
    private static SpriteAnimator renderer3;
    private SpriteData spriteData3;
    public static SpriteAnimator renderer;
    private SpriteData spriteData4;
    private SpriteAnimator animator3;
    private SpriteAnimator animator4;
    private SpriteAnimator animator5;
    private SpriteData spriteData5;
    private SpriteAnimator renderer5;
    private boolean isStorySkippable;
    private SpriteData spriteData6;
    private SpriteAnimator renderer6;
    private SpriteData spriteData7;
    private SpriteAnimator renderer7;
    private SpriteData spriteData8;
    private SpriteAnimator renderer8;
    private Image imgZone0;
    private Image imgZone1;
    private Image imgZone2;
    private Image imgZone3;
    private Image imgZone4;
    private SpriteData[] spriteDatas = new SpriteData[5];
    private SpriteAnimator[] renderers = new SpriteAnimator[5];
    private int[] menuItemX = new int[5];
    private int[] menuItemY = new int[5];
    private int[] menuItemW = new int[5];
    private int[] menuItemSelected = new int[5];
    private boolean isFirstPlay = true;
    public static boolean isGameRunning;
    private static int stateTimer;
    public static int frameCounter;
    private static int stateFrame;
    public SoundManager soundManager = new SoundManager();
    private int slideOffset;
    private boolean isTransitioning = false;
    private int storyScrollY;
    private byte currentMenuIdx;
    private byte hoveredMenuIdx;
    private byte touchZoneCount;
    private Thread gameThread;
    public static boolean isPaused;
    private boolean isKeyHandled = false;
    private int loopErrorCount = 0;
    public static byte gameState;
    public static byte prevGameState;
    private static byte nextStage;
    public static byte pendingGameState;
    private byte transitionPhase;
    public static byte currentStage;
    private TextTyper storyText;
    private byte levelPageIdx;
    private int flashTimer;
    private TitleScreen titleScreen;
    public static Projectile[] projectiles;
    public static int scrollOffset;
    public static boolean isScrolling;
    private int gameSubState;
    public static String[] levelFileNames;
    private static short cheatCodeProgress;
    private Boss0beeKing boss0Wolf;
    private Boss1DrakEgg boss1Frog;
    private Boss2Frog boss2DarkMage;
    private Boss3Crab boss3BeeKing;
    private Boss4Cloud boss4Xiaosage;
    private Boss5DeepSea boss5DeepSea;
    private Boss6Rabbit boss6DesertKing;
    private Boss7wolf boss7ChickenClaw;
    private int[] rainX = new int[10];
    private int[] rainY = new int[10];
    private int[] rainFrame = new int[10];
    private boolean[] rainActive = new boolean[10];
    private int cloudScrollX;
    private int titleScrollX;
    private int titleScrollDir = 1;
    public static Graphics bufferGraphics;
    private Image imgEnding;
    private Image imgBuffer;
    public static Image imgEffect1;
    private Image imgMenuItem;
    private static Image imgTitleBg;
    public static Image imgPlatform;
    private Image imgMenuBg;
    private Image imgDialogBg;
    private Image imgSettingsBg;
    private Image imgHelpBg;
    private Image imgAboutBg;
    private Image imgPauseBg;
    private Image imgGameOverBg;
    private Image imgVictoryBg;
    private Image imgLevelSelectBg;
    private Image imgStoryBg;
    private Image imgRankBg;
    private Image imgPlayer;
    private Image imgBoss;
    private Image[] imgLeaves = new Image[3];
    private Image imgCloud;
    private Image imgGround;
    public static Image imgBg1;
    public static Image imgBg2;
    public static Image imgBg3;
    public static Image imgBg4;
    public static Image imgBg5;
    public static Image imgBg6;
    private Image imgDecor1;
    private Image imgViewBg;
    private Image imgTitleLogo;
    private Image imgSubTitle;
    public static Image[] imgEffects;
    public static Image imgPlayerSprite;
    public static Image imgBossSprite;
    private static Image imgFontMain;
    private static Image imgFontExtra;
    private static Image imgFontDigits;
    public static Image imgBitmapFont;
    public static Image imgSoftKey;
    private static Image imgFontDigitsX;
    public static Image imgBar1;
    private static Image imgBar2;
    public static Image imgBar3;

    private void setAction(Graphics g) {
    }

    private void k(Graphics g) {
    }

    //原版 x.a(Graphics,String,int): 以屏幕中线+滑入偏移为基准, 用 bmf1 字模画一行标题
    private void drawParticles(Graphics g, String text, int y) {
        GameRenderer.drawBitmapText(imgFontMain, GameStrings.charSetMain, g, text, GameConfig.screenWidth / 2 + this.slideOffset, y, 20, 20, 9, 0, 17, 0);
    }

    //原版 x.a(Graphics,String): 画提示对话框 + 自动折行的说明文字(各分辨率各自的位置/尺寸)
    private void updateRecord(Graphics g, String text) {
        if (GameConfig.screenWidth == 128) {
            this.drawDialogFrame(g, 120, GameConfig.screenHeight - 5);
            if (GameConfig.screenHeight == 128 || GameConfig.screenHeight == 149) {
                GameRenderer.drawScrollableText(g, text, 10 + this.slideOffset, 15, 102, 89, 0);
                return;
            }
            GameRenderer.drawScrollableText(g, text, 10 + this.slideOffset, 28, 102, 98, 0);
            return;
        }
        if (GameConfig.screenWidth == 176) {
            this.drawDialogFrame(g, 160, 204);
            GameRenderer.drawScrollableText(g, text, 32 + this.slideOffset, 44, 115, 130, 0);
            return;
        }
        if (GameConfig.screenWidth == 208) {
            this.drawDialogFrame(g, 160, 204);
            GameRenderer.drawScrollableText(g, text, 42 + this.slideOffset, 54, 128, 105, 0);
            return;
        }
        if (GameConfig.screenWidth == 240) {
            this.drawDialogFrame(g, 220, 260);
            GameRenderer.drawScrollableText(g, text, 42 + this.slideOffset, 74, 158, 185, 0);
            return;
        }
        if (GameConfig.screenWidth == 320) {
            this.drawDialogFrame(g, 260, 240);
            GameRenderer.drawScrollableText(g, text, 62 + this.slideOffset, 40, 198, 160, 0);
            return;
        }
        if (GameConfig.screenWidth == 360) {
            this.drawDialogFrame(g, 320, 430);
            GameRenderer.drawScrollableText(g, text, 76 + this.slideOffset, 178, 212, 320, 0);
        }
    }

    //原版 x.h(Graphics): 关卡开场/标题上方循环放的烟花动画
    private void h(Graphics g) {
        this.drawFireworks(g);
    }

    //原版 q(Graphics): 绘制关卡背景图(view_x)以及各关的落叶/雨点/云层.
    //移植时这个方法被留空, 而 2/3、10/11、14/15 关是不加载 tilemap 的(只有底色), 于是打 3 关 BOSS(黑大帅)时背景整片消失.
    private void q(Graphics g) {
        this.drawStageBackground(g);
    }

    public GameCanvas() {
        instance = this;
        this.setFullScreenMode(true);
        gameState = 0;
        this.loadScoreSave();
        this.loadGameSave();
        optionSave = new SaveManager("xyyoption");
        int recordCount = optionSave.getRecordCount();
        if (recordCount == 0) {
            // 首次启动默认静音：开场 TitleScreen 会先问「是否开启音效」，
            // 用户点「是」(keyStates[4/6]) 才把音量设成 2，点「否」(keyStates[5]) 保持 0。
            // 原来这里直接给 2，等于一进游戏 BGM 就响了，询问界面形同虚设。
            SoundManager.volumeLevel = 0;
            optionSave.addRecord(GameRenderer.intToBytes(SoundManager.volumeLevel));
            optionSave.addRecord(GameConfig.itemFlags);
            optionSave.addRecord(GameConfig.bossDefeatFlags);
        } else {
            byte[] data = optionSave.readRecord(1);
            SoundManager.volumeLevel = GameRenderer.bytesToInt(data);
            data = optionSave.readRecord(2);
            GameConfig.itemFlags[0] = data[0];
            GameConfig.itemFlags[1] = data[1];
            GameConfig.itemFlags[2] = data[2];
            GameConfig.itemFlags[3] = data[3];
            GameConfig.itemFlags[4] = data[4];
            GameConfig.bossDefeatFlags = optionSave.readRecord(3);
        }
        System.out.println("Integer.MAX_VALUE = 2147483647");
    }

    private void loadScoreSave() {
        this.progressSave = new SaveManager("xyyscore");
        int recordCount = this.progressSave.getRecordCount();
        if (recordCount == 0) {
            byte[] scoreData = new byte[64];
            int offset = 0;
            for (int i = 0; i < GameConfig.levelScores.length; ++i) {
                byte[] scoreBytes = GameRenderer.intToBytes(GameConfig.levelScores[i]);
                scoreData[offset++] = scoreBytes[0];
                scoreData[offset++] = scoreBytes[1];
                scoreData[offset++] = scoreBytes[2];
                scoreData[offset++] = scoreBytes[3];
            }
            this.progressSave.addRecord(scoreData);
            this.progressSave.addRecord(GameRenderer.intToBytes(0));
            return;
        }
        byte[] scoreData = this.progressSave.readRecord(1);
        int offset = 0;
        for (int i = 0; i < GameConfig.levelScores.length; ++i) {
            byte[] scoreBytes = new byte[4];
            scoreBytes[0] = scoreData[offset++];
            scoreBytes[1] = scoreData[offset++];
            scoreBytes[2] = scoreData[offset++];
            scoreBytes[3] = scoreData[offset++];
            GameConfig.levelScores[i] = GameRenderer.bytesToInt(scoreBytes);
        }
        Player.comboScore = GameRenderer.bytesToInt(this.progressSave.readRecord(2));
    }

    private void loadGameSave() {
        int i;
        this.gameSave = new SaveManager("xyygame");
        int recordCount = this.gameSave.getRecordCount();
        if (recordCount == 0) {
            this.gameSave.addRecord(GameConfig.tutorialFlags);
            this.gameSave.addRecord(GameConfig.levelUnlockFlags);
            this.gameSave.addRecord(GameConfig.difficultyFlags);
            return;
        }
        byte[] tutorialData = this.gameSave.readRecord(1);
        byte[] unlockData = this.gameSave.readRecord(2);
        byte[] difficultyData = this.gameSave.readRecord(3);
        for (i = 0; i < tutorialData.length; ++i) {
            GameConfig.tutorialFlags[i] = tutorialData[i];
        }
        for (i = 0; i < unlockData.length; ++i) {
            GameConfig.levelUnlockFlags[i] = unlockData[i];
        }
        GameConfig.difficultyFlags[0] = difficultyData[0];
    }

    public final void startGameThread() {
        this.gameThread = new Thread(this);
        this.gameThread.start();
    }

    protected final void keyPressed(int keyCode) {
        InputManager.onKeyPress(keyCode);
    }

    protected final void keyReleased(int keyCode) {
        InputManager.onKeyRelease(keyCode);
    }

    protected final void pointerPressed(int n2, int n3) {
        GameCanvas x2;
        int n4;
        if (gameState != 14 && gameState != 18 && gameState != 15) {
            if (n2 < 100 && n3 > 580) {
                n4 = -6;
                x2 = this;
                InputManager.onKeyPress(n4);
            }
            if (n2 > GameConfig.screenWidth - 100 && n3 > 580) {
                n4 = -7;
                x2 = this;
                InputManager.onKeyPress(n4);
            }
        }
        switch (gameState) {
            case 8:
            case 12:
            case 13:
            case 17:
            case 19:
            case 20:
            case 21:
            case 35:
            case 36:
            case 37:
            case 38:
            case 40:
            case 41:
            case 42:
            case 43:
            case 44:
            case 45:
            case 46: {
                if (n3 > 580) {
                    break;
                }
                n4 = -5;
                x2 = this;
                InputManager.onKeyPress(n4);
                break;
            }
            case 9:
            case 16:
            case 25:
            case 26:
            case 27:
            case 31:
            case 32:
            case 33:
            case 34: {
                for (n2 = 0; n2 < this.menuItemCount; ++n2) {
                    if (n3 <= this.menuStartY + n2 * this.menuItemHeight || n3 >= this.menuStartY + (n2 + 1) * this.menuItemHeight) {
                        continue;
                    }
                    this.hoveredMenuIdx = (byte) n2;
                    if (this.currentMenuIdx != this.hoveredMenuIdx) {
                        continue;
                    }
                    n4 = -5;
                    x2 = this;
                    InputManager.onKeyPress(n4);
                }
                break;
            }
            case 28:
            case 29:
            case 30:
            case 50:
            case 51: {
                if (n3 < GameConfig.screenHeight / 2) {
                    n4 = -3;
                    x2 = this;
                    InputManager.onKeyPress(n4);
                    break;
                }
                n4 = -4;
                x2 = this;
                InputManager.onKeyPress(n4);
                break;
            }
            case 23: {
                if (n2 < GameConfig.screenWidth / 2) {
                    n4 = -2;
                    x2 = this;
                    InputManager.onKeyPress(n4);
                    break;
                }
                n4 = -1;
                x2 = this;
                InputManager.onKeyPress(n4);
                break;
            }
            case 10: {
                if (n3 > 160 && n3 < 245) {
                    if (GameConfig.tutorialFlags[0] != 1) {
                        break;
                    }
                    this.hoveredMenuIdx = 0;
                    if (this.currentMenuIdx != this.hoveredMenuIdx) {
                        break;
                    }
                    n4 = -5;
                    x2 = this;
                    InputManager.onKeyPress(n4);
                    break;
                }
                if (n3 < 330) {
                    if (GameConfig.tutorialFlags[1] != 1) {
                        break;
                    }
                    this.hoveredMenuIdx = 1;
                    if (this.currentMenuIdx != this.hoveredMenuIdx) {
                        break;
                    }
                    n4 = -5;
                    x2 = this;
                    InputManager.onKeyPress(n4);
                    break;
                }
                if (n3 < 415) {
                    if (GameConfig.tutorialFlags[2] != 1) {
                        break;
                    }
                    this.hoveredMenuIdx = (byte) 2;
                    if (this.currentMenuIdx != this.hoveredMenuIdx) {
                        break;
                    }
                    n4 = -5;
                    x2 = this;
                    InputManager.onKeyPress(n4);
                    break;
                }
                if (n3 >= 500 || GameConfig.tutorialFlags[3] != 1) {
                    break;
                }
                this.hoveredMenuIdx = (byte) 3;
                if (this.currentMenuIdx != this.hoveredMenuIdx) {
                    break;
                }
                n4 = -5;
                x2 = this;
                InputManager.onKeyPress(n4);
                break;
            }
            case 11: {
                if (n2 > 134 && n2 < 200) {
                    for (n2 = 0; n2 < 8; ++n2) {
                        if (n3 <= 121 + n2 * 48 || n3 >= 121 + (n2 + 1) * 48 || GameConfig.levelUnlockFlags[n2 << 1] == 0) {
                            continue;
                        }
                        this.hoveredMenuIdx = (byte) (n2 << 1);
                        if (this.currentMenuIdx != this.hoveredMenuIdx) {
                            continue;
                        }
                        n4 = -5;
                        x2 = this;
                        InputManager.onKeyPress(n4);
                    }
                } else {
                    if (n2 >= 266) {
                        break;
                    }
                    for (n2 = 0; n2 < 8; ++n2) {
                        if (n3 <= 121 + n2 * 48 || n3 >= 121 + (n2 + 1) * 48 || GameConfig.levelUnlockFlags[(n2 << 1) + 1] == 0) {
                            continue;
                        }
                        this.hoveredMenuIdx = (byte) ((n2 << 1) + 1);
                        if (this.currentMenuIdx != this.hoveredMenuIdx) {
                            continue;
                        }
                        n4 = -5;
                        x2 = this;
                        InputManager.onKeyPress(n4);
                    }
                }
                break;
            }
            case 14:
            case 15:
            case 18: {
                if (GameConfig.isSoundEnabled && n2 > 290) {
                    if (n3 < 75) {
                        n4 = 42;
                        x2 = this;
                        InputManager.onKeyPress(n4);
                    } else if (n3 < 150) {
                        n4 = 35;
                        x2 = this;
                        InputManager.onKeyPress(n4);
                    } else if (n3 < 225) {
                        n4 = 48;
                        x2 = this;
                        InputManager.onKeyPress(n4);
                    }
                }
                if (n3 > 580 && n2 > 0 && n2 < 110) {
                    n4 = -2;
                    x2 = this;
                    InputManager.onKeyPress(n4);
                    this.touchHitFlags |= 1;
                    break;
                }
                if (n3 > 555 && n2 > 140 && n2 < 240) {
                    n4 = -5;
                    x2 = this;
                    InputManager.onKeyPress(n4);
                    this.touchHitFlags |= 4;
                    break;
                }
                if (n3 > 580 && n2 > 220) {
                    n4 = -1;
                    x2 = this;
                    InputManager.onKeyPress(n4);
                    this.touchHitFlags |= 2;
                    break;
                }
                if (n3 > 0 && n3 < 60 && n2 > 120 && n2 < 240) {
                    n4 = -7;
                    x2 = this;
                    InputManager.onKeyPress(n4);
                    this.touchHitFlags |= 8;
                    break;
                }
                if (n3 > 410 && n3 < 580 && n2 > 0 && n2 < 110) {
                    n4 = 49;
                    x2 = this;
                    InputManager.onKeyPress(n4);
                    this.touchHitFlags |= 0x10;
                    break;
                }
                if (n3 <= 410 || n3 >= 580 || n2 <= 220) {
                    break;
                }
                n4 = 51;
                x2 = this;
                InputManager.onKeyPress(n4);
                this.touchHitFlags |= 0x20;
            }
        }
        this.currentMenuIdx = this.hoveredMenuIdx;
    }

    protected final void pointerReleased(int n2, int n3) {
        switch (gameState) {
            case 14:
            case 18: {
                this.resetInputFlags();
            }
        }
    }

    // ---- 供 Unity / Android 桥接调用的触控入口(坐标使用游戏画面坐标系 360x640) ----
    // 按下会同时模拟对应按键并置 touchHitFlags 位, 绘制时虚拟按键切成"按下"图;
    // 抬起/取消会释放全部按键并清位。
    public static void onTouchDown(int x, int y) {
        if (instance != null) {
            instance.pointerPressed(x, y);
        }
    }

    public static void onTouchUp(int x, int y) {
        if (instance != null) {
            instance.pointerReleased(x, y);
        }
    }

    /** 触控被系统取消(App 切后台/多指冲突)时调用, 否则按键会卡在按下状态 */
    public static void onTouchCancel() {
        if (instance != null) {
            instance.resetInputFlags();
        }
    }

    public final void showNotify() {
        System.out.println("-= showNotify =-");
        if (isPaused && gameState != 0 && gameState != 39) {
            pendingGameState = (byte) 38;
            gameState = (byte) 38;
        }
        isPaused = false;
    }

    public final void hideNotify() {
        System.out.println("-= hideNotify =-");
        isPaused = true;
        SoundManager.stopCurrentSound();
        if (pendingGameState != 38) {
            prevGameState = gameState;
        }
        InputManager.reset();
    }

    private void updateGameState() {
        if (Runtime.getRuntime().freeMemory() < 30000L) {
            System.gc();
        }
        ++frameCounter;
        stateBlock:
        switch (gameState) {
            case 79: {
                return;
            }
            case 0: {
                if (titleScreen == null) {
                    titleScreen = new TitleScreen(this);
                    soundManager.loadAllSounds();
                    if (SKIP_TITLE_SCREEN) {
                        //直接开启音效并跳到加载流程, 跳过"开启音效"提示和移动 logo 动画
                        if (SoundManager.volumeLevel == 0) {
                            SoundManager.volumeLevel = 2;
                        }
                        GameCanvas.changeState((byte) 2, true);
                        return;
                    }
                }
                titleScreen.update();
                return;
            }
            case 2: {
                imgLevelSelectBg = GameRenderer.loadPng(GameConfig.resourcePath + "p15");
                if (GameConfig.screenWidth != 128) {
                    imgDialogBg = GameRenderer.loadPng(GameConfig.resourcePath + "p8");
                    imgVictoryBg = GameRenderer.loadPng(GameConfig.resourcePath + "p14");
                }
                imgStoryBg = GameRenderer.loadPng(GameConfig.resourcePath + "p16");
                imgRankBg = GameRenderer.loadPng(GameConfig.resourcePath + "p17");
                imgPlayer = GameRenderer.loadPng(GameConfig.resourcePath + "p18");
                spriteData2 = new SpriteData();
                spriteData2.load(GameConfig.resourcePath + "failed.dat", null, new int[]{});
                Image[] imageArray = new Image[1];
                imageArray[0] = GameRenderer.loadPng(GameConfig.resourcePath + "failed");
                spriteData2.setImage(0, imageArray[0]);
                animator3 = new SpriteAnimator(spriteData2);
                animator3.setNoLoop(false);
                if (GameConfig.screenWidth == 240 || GameConfig.screenWidth == 360) {
                    imgFontDigitsX = GameRenderer.loadPng(GameConfig.resourcePath + "bar0");
                    imgBar1 = GameRenderer.loadPng(GameConfig.resourcePath + "bar1");
                    imgBar2 = GameRenderer.loadPng(GameConfig.resourcePath + "bar2");
                    imgBar3 = GameRenderer.loadPng(GameConfig.resourcePath + "bar3");
                    imgCloud = GameRenderer.loadPng(GameConfig.resourcePath + "p22");
                    imgGround = GameRenderer.loadPng(GameConfig.resourcePath + "p23");
                }
                imgFontMain = GameRenderer.loadPng(GameConfig.resourcePath + "bmf1");
                imgFontExtra = GameRenderer.loadPng(GameConfig.resourcePath + "bmf2");
                imgFontDigits = GameRenderer.loadPng(GameConfig.resourcePath + "bmf3");
                imgBitmapFont = GameRenderer.loadPng(GameConfig.resourcePath + "bmf4");
                imgSoftKey = GameRenderer.loadPng(GameConfig.resourcePath + "softkey");
                loadOpenAnim();
                animator4.setDirection(0);
                animator4.setNoLoop(false);
                GameCanvas.changeState((byte) 6, true);
                System.out.println("updateGameState case 2");
                return;
            }
            case 6: {
                if (++stateFrame == 1) {
                    if (TitleScreen.tileMap != null) {
                        TitleScreen.tileMap.advancePage();
                        TitleScreen.tileMap = null;
                    }
                    TitleScreen.renderer = null;
                    //开场动画只播一次(不是循环): 播完 tick 会自动把帧停在最后一帧并置 isFinished。
                    //注意顺序! resetFrame() 内部会调用 setNoLoop(false)(即重新打开循环), 所以
                    //必须"先 resetFrame 再 setNoLoop(true)", 否则动画会一直循环, 永远等不到 isFinished。
                    animator4.setPaused(false);
                    animator4.resetFrame(0);
                    animator4.setNoLoop(true);
                }
                GameRenderer.setControlIndices(-1, 2);
                if (InputManager.keyStates[5] == 1) {
                    GameCanvas.changeState((byte) 8, true);
                    break;
                }
                this.animator4.tick();
                if (animator4.isFinished() || stateFrame > 600) {
                    System.out.println("updateGameState case 6 animator4 finished");
                    animator4.setPaused(true);
                    GameCanvas.changeState((byte) 8, true);
                }
                soundManager.playSound(GameConfig.soundIds[13], -1);
                System.out.println("updateGameState case 6");
                return;
            }
            case 8: {
                if (++stateFrame == 1) {
                    if (TitleScreen.tileMap != null) {
                        TitleScreen.tileMap.advancePage();
                        TitleScreen.tileMap = null;
                    }
                    TitleScreen.renderer = null;
                    if (animator4 == null) {
                        loadOpenAnim();
                    }
                    //原来的写法是切到 direction 1 再从头播一次(8帧), 播完停在最后一帧, 但那一帧画面
                    //几乎是空的 —— 于是"灰太狼冲上天空之后屏幕上什么都没有"。
                    //这里改成: 什么都不重设(注意 setAction/setDirection 内部都会 resetFrame(0),
                    //会把 state 6 停住的最后一帧冲掉), 只保持暂停, 让拼好的标题画面停在屏幕上。
                    animator4.setPaused(true);
                    if (GameConfig.screenWidth != 128 && imgDialogBg == null) {
                        imgDialogBg = GameRenderer.loadPng(GameConfig.resourcePath + "p8");
                    }
                }
                if (InputManager.keyStates[4] == 1 || InputManager.keyStates[6] == 1) {
                    GameCanvas.changeState((byte) 9, true);
                }
                soundManager.playSound(GameConfig.soundIds[13], -1);
                System.out.println("updateGameState case 8");
                return;
            }
            case 9: {
                System.out.println("updateGameState case 9 1");
                soundManager.playSound(GameConfig.soundIds[13], -1);
                animateSlideIn();
                animator4.tick();
                if (++stateFrame == 1) {
                    cheatCodeProgress = 0;
                    imgEnding = null;
                    imgBuffer = null;
                    imgDialogBg = null;
                    unloadStageResources();
                    Player.resetLives();
                    if (animator4 == null) {
                        loadOpenAnim();
                    }
                    // open.dat 只有 4 个 action，action 1 不含任何帧序列，setAction(1) 会让
                    // draw()/tick() 里的 direction >= sequences.length 直接 return，主菜单背景一片空白。
                    // 标题画面的循环动画是 action 0 / direction 1 的 8 帧(全部由 type 6 引用帧拼成)。
                    animator4.setAction(0);
                    animator4.setDirection(1);
                    animator4.setPaused(false);   //开场动画在 state 6/8 里被暂停过, 进主菜单要恢复播放
                    animator4.setNoLoop(false);
                    System.out.println("updateGameState case 9 2");
                    currentMenuIdx = hoveredMenuIdx = 0;
                    System.gc();
                    break;
                }
                GameCanvas.checkCheatCode();
                GameRenderer.setControlIndices(0, -1);
                System.out.println("updateGameState case 9 3");
                if (isTransitioning) {
                    navigateMenu(GameConfig.mainMenuItems.length);
                    if (InputManager.keyStates[4] == 1 || InputManager.keyStates[6] == 1) {
                        switch (hoveredMenuIdx) {
                            case 0: {
                                System.out.println("updateGameState case 9 10");
                                GameCanvas.changeState((byte) 10, true);
                                break stateBlock;
                            }
                            case 1: {
                                System.out.println("updateGameState case 9 34");
                                GameCanvas.changeState((byte) 34, true);
                                break stateBlock;
                            }
                            case 2: {
                                System.out.println("updateGameState case 9 23");
                                GameCanvas.changeState((byte) 23, true);
                                break stateBlock;
                            }
                            case 3: {
                                System.out.println("updateGameState case 9 25");
                                GameCanvas.changeState((byte) 25, true);
                                break stateBlock;
                            }
                            case 4: {
                                transitionPhase = 0;
                                GameCanvas.changeState((byte) 27, true);
                                break stateBlock;
                            }
                            case 5: {
                                GameCanvas.changeState((byte) 30, true);
                                break stateBlock;
                            }
                            case 6: {
                                GameCanvas.changeState((byte) 33, true);
                            }
                        }
                    }
                }
                return;
            }
            case 22: {
                if (++stateFrame == 1) {
                    currentMenuIdx = hoveredMenuIdx = 0;
                }
                GameRenderer.setControlIndices(0, 3);
                animateSlideIn();
                if (isTransitioning) {
                    navigateMenu(2);
                    if (InputManager.keyStates[4] == 1 || InputManager.keyStates[6] == 1) {
                        switch (hoveredMenuIdx) {
                            case 0: {
                                GameCanvas.changeState((byte) 24, true);
                                break;
                            }
                            case 1: {
                                GameCanvas.changeState((byte) 23, true);
                            }
                        }
                    }
                    if (InputManager.keyStates[5] == 1) {
                        GameCanvas.changeState((byte) 9, true);
                    }
                }
                soundManager.playSound(GameConfig.soundIds[13], -1);
                return;
            }
            case 23: {
                this.updateLevelSelect();
                return;
            }
            case 25: {
                if (++stateFrame == 1) {
                    currentMenuIdx = hoveredMenuIdx = 0;
                }
                GameRenderer.setControlIndices(0, 3);
                animateSlideIn();
                if (isTransitioning) {
                    navigateMenu(GameConfig.settingsItems.length);
                    if (InputManager.keyStates[4] == 1 || InputManager.keyStates[6] == 1) {
                        switch (hoveredMenuIdx) {
                            case 0: {
                                if (++SoundManager.volumeLevel > 3) {
                                    SoundManager.volumeLevel = 0;
                                }
                                GameCanvas.saveOptions();
                                break;
                            }
                            case 1: {
                                GameConfig.bossDefeatFlags[0] = (byte) ((GameConfig.bossDefeatFlags[0] + 1) % 2);
                                GameCanvas.saveOptions();
                                break;
                            }
                            case 2: {
                                GameCanvas.changeState((byte) 26, true);
                            }
                        }
                    }
                    if (InputManager.keyStates[5] == 1) {
                        GameCanvas.changeState((byte) 9, true);
                    }
                }
                SoundManager.stopCurrentSound();
                return;
            }
            case 26: {
                if (++stateFrame == 1) {
                    currentMenuIdx = hoveredMenuIdx = 1;
                }
                GameRenderer.setControlIndices(0, 3);
                animateSlideIn();
                if (isTransitioning) {
                    navigateMenu(2);
                    if (InputManager.keyStates[4] == 1 || InputManager.keyStates[6] == 1) {
                        switch (hoveredMenuIdx) {
                            case 0: {
                                GameCanvas.changeState((byte) 25, true);
                                resetAllProgress();
                                break;
                            }
                            case 1: {
                                GameCanvas.changeState((byte) 25, true);
                            }
                        }
                    }
                    if (InputManager.keyStates[5] == 1) {
                        GameCanvas.changeState((byte) 25, true);
                    }
                }
                soundManager.playSound(GameConfig.soundIds[13], -1);
                return;
            }
            case 27: {
                if (++stateFrame == 1) {
                    currentMenuIdx = hoveredMenuIdx = 0;
                }
                GameRenderer.setControlIndices(0, 3);
                animateSlideIn();
                if (isTransitioning) {
                    navigateMenu(2);
                    if (InputManager.keyStates[4] == 1 || InputManager.keyStates[6] == 1) {
                        switch (hoveredMenuIdx) {
                            case 0: {
                                GameCanvas.changeState((byte) 28, true);
                                break;
                            }
                            case 1: {
                                GameCanvas.changeState((byte) 29, true);
                            }
                        }
                    }
                    if (InputManager.keyStates[5] == 1) {
                        switch (transitionPhase) {
                            case 0: {
                                GameCanvas.changeState((byte) 9, true);
                                break;
                            }
                            case 1: {
                                GameCanvas.changeState((byte) 16, true);
                            }
                        }
                    }
                }
                if (transitionPhase == 0) {
                    soundManager.playSound(GameConfig.soundIds[13], -1);
                }
                return;
            }
            case 28: {
                if (++stateFrame == 1) {
                    currentMenuIdx = hoveredMenuIdx = 0;
                    GameRenderer.resetScroll();
                }
                GameRenderer.setControlIndices(-1, 3);
                animateSlideIn();
                if (isTransitioning) {
                    if (InputManager.keyStates[5] == 1) {
                        GameCanvas.changeState((byte) 27, true);
                    }
                    if (InputManager.keyStates[0] == 1) {
                        GameRenderer.scrollUp();
                    }
                    if (InputManager.keyStates[1] == 1) {
                        GameRenderer.scrollDown();
                    }
                }
                if (transitionPhase == 0) {
                    soundManager.playSound(GameConfig.soundIds[13], -1);
                }
                return;
            }
            case 29: {
                if (++stateFrame == 1) {
                    currentMenuIdx = hoveredMenuIdx = 0;
                    GameRenderer.resetScroll();
                }
                GameRenderer.setControlIndices(-1, 3);
                animateSlideIn();
                if (isTransitioning) {
                    if (InputManager.keyStates[5] == 1) {
                        GameCanvas.changeState((byte) 27, true);
                    }
                    if (InputManager.keyStates[0] == 1) {
                        GameRenderer.scrollUp();
                    }
                    if (InputManager.keyStates[1] == 1) {
                        GameRenderer.scrollDown();
                    }
                }
                if (transitionPhase == 0) {
                    soundManager.playSound(GameConfig.soundIds[13], -1);
                }
                return;
            }
            case 30: {
                if (++stateFrame == 1) {
                    currentMenuIdx = hoveredMenuIdx = 0;
                    GameRenderer.resetScroll();
                }
                GameRenderer.setControlIndices(-1, 3);
                animateSlideIn();
                if (isTransitioning) {
                    if (InputManager.keyStates[5] == 1) {
                        GameCanvas.changeState((byte) 9, true);
                    }
                    if (InputManager.keyStates[0] == 1) {
                        GameRenderer.scrollUp();
                    }
                    if (InputManager.keyStates[1] == 1) {
                        GameRenderer.scrollDown();
                    }
                }
                soundManager.playSound(GameConfig.soundIds[13], -1);
                return;
            }
            case 33: {
                if (++stateFrame == 1) {
                    if (imgBuffer == null) {
                        String suffix = GameConfig.screenWidth == 128 ? "g/3" : "g/7";
                        imgBuffer = GameRenderer.loadPng(GameConfig.resourcePath + suffix);
                    }
                    SoundManager.stopCurrentSound();
                    break;
                }
                if (InputManager.keyStates[6] == 1) {
                    GameCanvas.changeState((byte) 39, true);
                }
                if (InputManager.keyStates[5] == 1) {
                    GameCanvas.changeState((byte) 9, true);
                }
                return;
            }
            case 39: {
                if (++stateFrame == 1) {
                    if (imgEnding == null) {
                        imgEnding = GameRenderer.loadPng(GameConfig.resourcePath + "g/last");
                        break;
                    }
                } else {
                    if (InputManager.keyStates[6] == 1) {
                        isKeyHandled = true;
                        isTouchPressed = true;
                    }
                    if (InputManager.keyStates[5] == 1) {
                        isKeyHandled = true;
                        isTouchPressed = false;
                    }
                }
                return;
            }
            case 34: {
                if (++stateFrame == 1) {
                    currentMenuIdx = hoveredMenuIdx = 1;
                }
                GameRenderer.setControlIndices(0, 3);
                animateSlideIn();
                if (isTransitioning) {
                    navigateMenu(2);
                    if (InputManager.keyStates[4] == 1 || InputManager.keyStates[6] == 1) {
                        switch (hoveredMenuIdx) {
                            case 0: {
                                isKeyHandled = true;
                                isTouchPressed = true;
                                break;
                            }
                            case 1: {
                                GameCanvas.changeState((byte) 9, true);
                            }
                        }
                    }
                    if (InputManager.keyStates[5] == 1) {
                        GameCanvas.changeState((byte) 9, true);
                    }
                }
                SoundManager.stopCurrentSound();
                return;
            }
            case 38: {
                GameRenderer.setControlIndices(0, -1);
                if (++stateFrame == 1) {
                    SoundManager.stopCurrentSound();
                } else if (InputManager.keyStates[4] == 1 || InputManager.keyStates[6] == 1) {
                    GameCanvas.changeState(prevGameState, false);
                }
                SoundManager.stopCurrentSound();
                return;
            }
            case 10: {
                this.updateCharSelect();
                return;
            }
            case 11: {
                this.updateStageSelect();
                return;
            }
            case 12: {
                if (++stateFrame == 1) {
                    isStorySkippable = true;
                    if (renderer5 == null) {
                        loadStoryAnim();
                    }
                    storyText = null;
                    if (GameConfig.screenWidth == 128) {
                        storyText = new TextTyper(GameStrings.storyTexts[currentStage / 2], 20, 25, 90);
                    } else if (GameConfig.screenWidth == 176) {
                        storyText = new TextTyper(GameStrings.storyTexts[currentStage / 2], 34, 65, 112);
                    } else if (GameConfig.screenWidth == 208) {
                        storyText = new TextTyper(GameStrings.storyTexts[currentStage / 2], 44, 80, 132);
                    } else if (GameConfig.screenWidth == 240) {
                        storyText = new TextTyper(GameStrings.storyTexts[currentStage / 2], 54, 108, 132);
                    } else if (GameConfig.screenWidth == 320) {
                        storyText = new TextTyper(GameStrings.storyTexts[currentStage / 2], 54, 84, 204);
                    } else if (GameConfig.screenWidth == 360) {
                        storyText = new TextTyper(GameStrings.storyTexts[currentStage / 2], 66, 216, 218);
                    }
                    storyText.setLineHeight(22);
                    storyText.setTypeSpeed(2);
                    unloadZoneAnim();
                    if (imgAboutBg == null) {
                        imgAboutBg = GameRenderer.loadPng(GameConfig.resourcePath + "p11");
                    }
                    if (imgGameOverBg == null) {
                        imgGameOverBg = GameRenderer.loadPng(GameConfig.resourcePath + "p13");
                    }
                    if (imgPauseBg == null && GameConfig.screenWidth != 128) {
                        imgPauseBg = GameRenderer.loadPng(GameConfig.resourcePath + "p12");
                    }
                    storyScrollY = -360;
                    GameRenderer.resetScroll();
                } else {
                    GameRenderer.setControlIndices(0, 2);
                    ++storyScrollY;
                    if (storyScrollY > 170) {
                        storyScrollY = -550;
                    }
                    if (InputManager.keyStates[5] == 1) {
                        isIntroComplete = false;
                        GameCanvas.changeState((byte) 13, true);
                    }
                    if (InputManager.keyStates[4] == 1 || InputManager.keyStates[6] == 1) {
                        if (storyText.advancePage()) {
                            isIntroComplete = false;
                            GameCanvas.changeState((byte) 13, true);
                        } else if (isStorySkippable && storyText.pageIndex == 2) {
                            isStorySkippable = false;
                            if (renderer5 != null) {
                                renderer5.setAction(1);
                                renderer5.setDirection(0);
                            }
                        }
                    }
                }
                soundManager.playSound(GameConfig.soundIds[14], -1);
                return;
            }
            case 13: {
                GameRenderer.setControlIndices(0, -1);
                if (++stateFrame == 1) {
                    unloadZoneAnim();
                    if (spriteData5 != null) {
                        spriteData5.advancePage();
                        spriteData5 = null;
                    }
                    renderer5 = null;
                    imgAboutBg = null;
                    imgPauseBg = null;
                    imgGameOverBg = null;
                    releaseAllBosses();
                    byte by = currentStage;
                    gameSubState = 0;
                    isScrolling = false;
                    isFirstPlay = true;
                    isGameRunning = false;
                    stateTimer = 0;
                    currentStage = by;
                    if (imgMenuBg == null) {
                        imgMenuBg = GameRenderer.loadPng(GameConfig.resourcePath + "p6");
                    }
                    if (imgDecor1 == null) {
                        imgDecor1 = GameRenderer.loadPng(GameConfig.resourcePath + "p31");
                    }
                    if (imgBg1 == null && GameConfig.screenWidth != 128) {
                        imgBg1 = GameRenderer.loadPng(GameConfig.resourcePath + "p25");
                    }
                    if (imgBg2 == null) {
                        imgBg2 = GameRenderer.loadPng(GameConfig.resourcePath + "p26");
                    }
                    if (imgBg3 == null && GameConfig.screenWidth != 128 && GameConfig.screenWidth != 176) {
                        imgBg3 = GameRenderer.loadPng(GameConfig.resourcePath + "p27");
                    }
                    if (imgBg4 == null && GameConfig.screenWidth != 128) {
                        imgBg4 = GameRenderer.loadPng(GameConfig.resourcePath + "p28");
                    }
                    if (imgBg5 == null && GameConfig.screenWidth != 128) {
                        imgBg5 = GameRenderer.loadPng(GameConfig.resourcePath + "p29");
                    }
                    if (imgEffect1 == null) {
                        imgEffect1 = GameRenderer.loadPng(GameConfig.resourcePath + "e4_1");
                    }
                    if (imgTitleBg == null) {
                        imgTitleBg = GameRenderer.loadPng(GameConfig.resourcePath + "p4");
                    }
                    if (imgPlatform == null) {
                        imgPlatform = GameRenderer.loadPng(GameConfig.resourcePath + "p5");
                    }
                    if (imgBg6 == null) {
                        imgBg6 = GameRenderer.loadPng(GameConfig.resourcePath + "p30");
                    }
                    if (imgButtons[0] == null) {
                        imgButtons[0] = GameRenderer.loadPng(GameConfig.resourcePath + "leftkey_0");
                    }
                    if (imgButtons[1] == null) {
                        imgButtons[1] = GameRenderer.loadPng(GameConfig.resourcePath + "leftkey_1");
                    }
                    if (imgButtons[2] == null) {
                        imgButtons[2] = GameRenderer.loadPng(GameConfig.resourcePath + "ok_key_0");
                    }
                    if (imgButtons[3] == null) {
                        imgButtons[3] = GameRenderer.loadPng(GameConfig.resourcePath + "ok_key_1");
                    }
                    if (imgButtons[4] == null) {
                        imgButtons[4] = GameRenderer.loadPng(GameConfig.resourcePath + "pause_0");
                    }
                    if (imgButtons[5] == null) {
                        imgButtons[5] = GameRenderer.loadPng(GameConfig.resourcePath + "pause_1");
                    }
                    if (imgButtons[6] == null) {
                        imgButtons[6] = GameRenderer.loadPng(GameConfig.resourcePath + "leftkey_2");
                    }
                    if (imgButtons[7] == null) {
                        imgButtons[7] = GameRenderer.loadPng(GameConfig.resourcePath + "leftkey_3");
                    }
                    switch (currentStage) {
                        case 0:
                        case 1: {
                            if (TileMap.tilesetImage == null) {
                                TileMap.reset();
                                TileMap.setTilesetImage(GameRenderer.loadPng(GameConfig.resourcePath + "stage_0"));
                                TileMap.load(GameConfig.resourcePath + "stage_0.bin", true);
                                TileMap.setViewport(GameConfig.screenWidth, GameConfig.screenHeight);
                            }
                            TileMap.totalTilesPerRow = 2880 * GameConfig.screenHeight / 320;
                            break;
                        }
                        case 2:
                        case 3: {
                            TileMap.reset();
                            TileMap.totalTilesPerRow = 2880 * GameConfig.screenHeight / 320;
                            break;
                        }
                        case 4: {
                            if (TileMap.tilesetImage == null) {
                                TileMap.reset();
                                TileMap.setTilesetImage(GameRenderer.loadPng(GameConfig.resourcePath + "stage_" + currentStage / 2));
                                TileMap.load(GameConfig.resourcePath + "stage_2_0.bin", true);
                                TileMap.setViewport(GameConfig.screenWidth, GameConfig.screenHeight);
                            }
                            TileMap.totalTilesPerRow = 2976 * GameConfig.screenHeight / 320;
                            break;
                        }
                        case 5: {
                            if (TileMap.tilesetImage == null) {
                                TileMap.reset();
                                TileMap.setTilesetImage(GameRenderer.loadPng(GameConfig.resourcePath + "stage_" + currentStage / 2));
                                TileMap.load(GameConfig.resourcePath + "stage_2_1.bin", true);
                                TileMap.setViewport(GameConfig.screenWidth, GameConfig.screenHeight);
                            }
                            TileMap.totalTilesPerRow = 2976 * GameConfig.screenHeight / 320;
                            break;
                        }
                        case 6: {
                            if (TileMap.tilesetImage == null) {
                                TileMap.reset();
                                TileMap.setTilesetImage(GameRenderer.loadPng(GameConfig.resourcePath + "stage_" + currentStage / 2));
                                TileMap.load(GameConfig.resourcePath + "stage_3_0.bin", true);
                                TileMap.setViewport(GameConfig.screenWidth, GameConfig.screenHeight);
                            }
                            TileMap.totalTilesPerRow = 2976 * GameConfig.screenHeight / 320;
                            break;
                        }
                        case 7: {
                            if (TileMap.tilesetImage == null) {
                                TileMap.reset();
                                TileMap.setTilesetImage(GameRenderer.loadPng(GameConfig.resourcePath + "stage_" + currentStage / 2));
                                TileMap.load(GameConfig.resourcePath + "stage_3_1.bin", true);
                                TileMap.setViewport(GameConfig.screenWidth, GameConfig.screenHeight);
                            }
                            TileMap.totalTilesPerRow = 2976 * GameConfig.screenHeight / 320;
                            break;
                        }
                        case 8: {
                            if (TileMap.tilesetImage == null) {
                                TileMap.reset();
                                TileMap.setTilesetImage(GameRenderer.loadPng(GameConfig.resourcePath + "stage_" + currentStage / 2));
                                TileMap.load(GameConfig.resourcePath + "stage_4_0.bin", true);
                                TileMap.setViewport(GameConfig.screenWidth, GameConfig.screenHeight);
                            }
                            TileMap.totalTilesPerRow = 3200 * GameConfig.screenHeight / 320;
                            break;
                        }
                        case 9: {
                            if (TileMap.tilesetImage == null) {
                                TileMap.reset();
                                TileMap.setTilesetImage(GameRenderer.loadPng(GameConfig.resourcePath + "stage_" + currentStage / 2));
                                TileMap.load(GameConfig.resourcePath + "stage_4_1.bin", true);
                                TileMap.setViewport(GameConfig.screenWidth, GameConfig.screenHeight);
                            }
                            TileMap.totalTilesPerRow = 3200 * GameConfig.screenHeight / 320;
                            break;
                        }
                        case 10:
                        case 11: {
                            TileMap.reset();
                            TileMap.totalTilesPerRow = 3520 * GameConfig.screenHeight / 320;
                            break;
                        }
                        case 12:
                        case 13: {
                            if (TileMap.tilesetImage == null) {
                                TileMap.reset();
                                TileMap.setTilesetImage(GameRenderer.loadPng(GameConfig.resourcePath + "stage_6"));
                                TileMap.load(GameConfig.resourcePath + "stage_6.bin", true);
                                TileMap.setViewport(GameConfig.screenWidth, GameConfig.screenHeight);
                            }
                            TileMap.totalTilesPerRow = 3680 * GameConfig.screenHeight / 320;
                            break;
                        }
                        case 14:
                        case 15: {
                            TileMap.reset();
                            TileMap.totalTilesPerRow = 3840 * GameConfig.screenHeight / 320;
                            break;
                        }
                        default: {
                            TileMap.totalTilesPerRow = 4000 * GameConfig.screenHeight / 320;
                        }
                    }
                    System.out.println("Maps.mapHeight = " + TileMap.totalTilesPerRow);
                    imgBoss = null;
                    imgTitleLogo = null;
                    imgSubTitle = null;
                    if (imgViewBg == null) {
                        imgViewBg = GameRenderer.loadPng(GameConfig.resourcePath + "view_" + currentStage / 2);
                    }
                    switch (currentStage) {
                        case 2:
                        case 3: {
                            imgLeaves[0] = GameRenderer.loadPng(GameConfig.resourcePath + "leaf0");
                            imgLeaves[1] = GameRenderer.loadPng(GameConfig.resourcePath + "leaf1");
                            imgLeaves[2] = GameRenderer.loadPng(GameConfig.resourcePath + "leaf2");
                            GameRenderer.initParticles();
                            break;
                        }
                        case 6:
                        case 7: {
                            imgBoss = GameRenderer.loadPng(GameConfig.resourcePath + "p19");
                            break;
                        }
                        case 10: {
                            imgTitleLogo = GameRenderer.loadPng(GameConfig.resourcePath + "view_5_0");
                            break;
                        }
                        case 11: {
                            imgTitleLogo = GameRenderer.loadPng(GameConfig.resourcePath + "view_5_0");
                            imgSubTitle = GameRenderer.loadPng(GameConfig.resourcePath + "view_5_1");
                        }
                    }
                    loadFireworksAnim();
                    initRainDrops();
                    loadStageEffects();
                    TileMap.scrollX = 0;
                    Projectile c2 = GameCanvas.findProjectileByTargetX(Player.currentLevel);
                    if (c2 != null) {
                        int n2 = c2.worldX + (c2.width << 7) / GameConfig.screenWidth / 2;
                        int n3 = 1;
                        if (n2 > 64) {
                            n3 = 0;
                        }
                        if (isIntroComplete) {
                            Player.init((byte) 0, n3, n2, c2.worldY + 2);
                        } else {
                            Player.fullReset((byte) 0, n3, n2, c2.worldY + 2);
                        }
                        Player.update();
                    }
                    switch (Player.currentLevel) {
                        case -1: {
                            scrollOffset = 2 * TileMap.totalTilesPerRow - GameConfig.screenHeight;
                            break;
                        }
                        case -3:
                        case -2: {
                            scrollOffset = GameCanvas.worldToScreenYScale(c2.worldY) - GameConfig.screenHeight * 9 / 10;
                            break;
                        }
                        case -4: {
                            scrollOffset = 0;
                        }
                    }
                    if (scrollOffset < 0) {
                        scrollOffset = 0;
                    }
                    GameCanvas.updateCameraScroll();
                    System.gc();
                    if (currentStage == 5) {
                        boss2DarkMage = new Boss2Frog(80);
                    }
                    soundManager.playSound(GameConfig.soundIds[12], 1);
                } else {
                    Player.update();
                    if (InputManager.keyStates[4] == 1 || InputManager.keyStates[6] == 1) {
                        GameCanvas.changeState((byte) 14, true);
                    }
                }
                GameCanvas.updateCameraScroll();
                return;
            }
            case 14: {
                GameRenderer.setControlIndices(-1, 1);
                nextStage = (byte) 14;
                if (++stateFrame == 1) {
                    nearestProjectile = null;
                    currentProjectile = null;
                    nearestProjectile = GameCanvas.findProjectileByTargetX(-4);
                    currentProjectile = GameCanvas.findProjectileByTargetX(-5);
                    Player.nextState = 1;
                    Player.currentStageScore = Player.extraLifeThreshold;
                } else {
                    if (InputManager.keyStates[5] == 1) {
                        GameCanvas.changeState((byte) 16, true);
                    }
                    if (currentStage == 0 && Player.currentLevel == -1 && stateFrame == 2 && GameConfig.itemFlags[0] == 0) {
                        GameConfig.itemFlags[0] = 1;
                        GameCanvas.saveOptions();
                        GameCanvas.changeState((byte) 40, true);
                    }
                    if (frameCounter % 16 == 0) {
                        --Player.currentStageScore;
                    }
                    if (Player.currentStageScore <= 0) {
                        GameCanvas.changeState((byte) 19, true);
                        Player.currentStageScore = 0;
                        Player.stateTimer = 0;
                        Player.nextState = (short) 12;
                    }
                    if (GameConfig.isSoundEnabled) {
                        if (InputManager.keyStates[7] == 1) {
                            GameCanvas.changeState((byte) 17, true);
                        }
                        if (InputManager.keyStates[12] == 1) {
                            Player.totalMedals = (short) (Player.totalMedals + 100);
                        }
                        if (InputManager.keyStates[13] == 1) {
                            Player.lives = (short) (Player.lives + 1);
                        }
                    }
                    if (currentStage == 5 && boss2DarkMage != null) {
                        boss2DarkMage.update();
                    }
                    Player.update();
                    GameCanvas.updateAllProjectiles();
                    if (currentProjectile != null && Player.worldY < GameCanvas.currentProjectile.worldY && gameState != 18) {
                        GameCanvas.changeState((byte) 15, true);
                    }
                    if (nearestProjectile != null && Player.worldY < GameCanvas.nearestProjectile.worldY && currentProjectile != null && Player.worldY > GameCanvas.currentProjectile.worldY && Player.isVisible) {
                        Player.isVisible = false;
                        Player.nextState = (short) 13;
                    }
                }
                GameCanvas.updateCameraScroll();
                playStageBgm();
                return;
            }
            case 15: {
                if (++stateFrame == 1) {
                    System.gc();
                } else {
                    if (currentStage % 2 == 0) {
                        Player.isInvincible = true;
                        if (stateFrame > 32) {
                            GameCanvas.changeState((byte) 17, true);
                        }
                    } else {
                        if ((scrollOffset -= 3) < 0) {
                            scrollOffset = 0;
                        }
                        if (stateFrame == 22) {
                            imgBg1 = null;
                            imgMenuBg = null;
                            imgBg4 = null;
                            GameCanvas.imgEffects[4] = null;
                            GameCanvas.imgEffects[5] = null;
                            GameCanvas.imgEffects[6] = null;
                            GameCanvas.imgEffects[8] = null;
                            GameCanvas.imgEffects[9] = null;
                            GameCanvas.imgEffects[11] = null;
                            GameCanvas.imgEffects[12] = null;
                            GameCanvas.imgEffects[13] = null;
                            GameCanvas.imgEffects[15] = null;
                            System.gc();
                        }
                        if (stateFrame == 23) {
                            switch (currentStage) {
                                case 1: {
                                    boss0Wolf = new Boss0beeKing(80);
                                    break;
                                }
                                case 3: {
                                    boss1Frog = new Boss1DrakEgg(80);
                                    break;
                                }
                                case 5: {
                                    break;
                                }
                                case 7: {
                                    boss3BeeKing = new Boss3Crab(80);
                                    break;
                                }
                                case 9: {
                                    boss4Xiaosage = new Boss4Cloud(80);
                                    break;
                                }
                                case 11: {
                                    boss5DeepSea = new Boss5DeepSea(80);
                                    break;
                                }
                                case 13: {
                                    boss6DesertKing = new Boss6Rabbit(80);
                                    break;
                                }
                                case 15: {
                                    boss7ChickenClaw = new Boss7wolf(80);
                                }
                            }
                            GameCanvas.changeState((byte) 18, true);
                        }
                    }
                    Player.update();
                    GameCanvas.updateAllProjectiles();
                }
                GameCanvas.updateCameraScroll();
                if (currentStage % 2 == 0) {
                    soundManager.playSound(GameConfig.soundIds[11], 1);
                    break;
                }
                soundManager.playSound(GameConfig.soundIds[8], 1);
                return;
            }
            case 40: {
                if (++stateFrame == 1) {
                    GameRenderer.resetScroll();
                }
                GameRenderer.setControlIndices(0, -1);
                animateSlideIn();
                if (isTransitioning) {
                    if (InputManager.keyStates[4] == 1 || InputManager.keyStates[6] == 1) {
                        GameCanvas.changeState((byte) 14, false);
                    }
                    if (InputManager.keyStates[0] == 1) {
                        GameRenderer.scrollUp();
                    }
                    if (InputManager.keyStates[1] == 1) {
                        GameRenderer.scrollDown();
                    }
                }
                return;
            }
            case 41: {
                if (++stateFrame == 1) {
                    GameRenderer.resetScroll();
                }
                GameRenderer.setControlIndices(0, -1);
                animateSlideIn();
                if (isTransitioning) {
                    if (InputManager.keyStates[4] == 1 || InputManager.keyStates[6] == 1) {
                        GameCanvas.changeState((byte) 14, false);
                    }
                    if (InputManager.keyStates[0] == 1) {
                        GameRenderer.scrollUp();
                    }
                    if (InputManager.keyStates[1] == 1) {
                        GameRenderer.scrollDown();
                    }
                }
                return;
            }
            case 42: {
                if (++stateFrame == 1) {
                    GameRenderer.resetScroll();
                }
                GameRenderer.setControlIndices(0, -1);
                animateSlideIn();
                if (isTransitioning) {
                    if (InputManager.keyStates[4] == 1 || InputManager.keyStates[6] == 1) {
                        GameCanvas.changeState((byte) 14, false);
                    }
                    if (InputManager.keyStates[0] == 1) {
                        GameRenderer.scrollUp();
                    }
                    if (InputManager.keyStates[1] == 1) {
                        GameRenderer.scrollDown();
                    }
                }
                return;
            }
            case 43: {
                if (++stateFrame == 1) {
                    loadBigAnim();
                }
                // Wait ~60 frames then auto-advance back to gameplay
                if (stateFrame > 60 || (InputManager.keyStates[4] == 1 || InputManager.keyStates[6] == 1)) {
                    GameCanvas.changeState((byte) 14, false);
                }
                return;
            }
            case 44: {
                if (++stateFrame == 1) {
                    GameRenderer.resetScroll();
                }
                GameRenderer.setControlIndices(0, -1);
                animateSlideIn();
                if (isTransitioning) {
                    if (InputManager.keyStates[4] == 1 || InputManager.keyStates[6] == 1) {
                        GameCanvas.changeState((byte) 14, false);
                    }
                    if (InputManager.keyStates[0] == 1) {
                        GameRenderer.scrollUp();
                    }
                    if (InputManager.keyStates[1] == 1) {
                        GameRenderer.scrollDown();
                    }
                }
                return;
            }
            case 45: {
                animateSlideIn();
                if (++stateFrame == 1) {
                    GameRenderer.resetScroll();
                    break;
                }
                if (InputManager.keyStates[4] == 1 || InputManager.keyStates[6] == 1) {
                    checkDifficultyAndAdvance();
                }
                if (InputManager.keyStates[0] == 1) {
                    GameRenderer.scrollUp();
                }
                if (InputManager.keyStates[1] == 1) {
                    GameRenderer.scrollDown();
                }
                return;
            }
            case 46: {
                GameRenderer.setControlIndices(0, -1);
                animateSlideIn();
                if (++stateFrame == 1) {
                    GameRenderer.resetScroll();
                    break;
                }
                if (isTransitioning && (InputManager.keyStates[4] == 1 || InputManager.keyStates[6] == 1)) {
                    GameCanvas.changeState((byte) 11, true);
                }
                return;
            }
            case 47: {
                GameRenderer.setControlIndices(0, -1);
                slideOffset = 0;
                if (++stateFrame == 1) {
                    GameRenderer.resetScroll();
                } else if (getHeight() > getWidth()) {
                    GameCanvas.changeState(prevGameState, false);
                }
                SoundManager.stopCurrentSound();
                return;
            }
            case 50: {
                animateSlideIn();
                GameRenderer.setControlIndices(-1, 3);
                if (++stateFrame == 1) {
                    GameRenderer.resetScroll();
                    GameConfig.endingFlags[0] = (byte) (GameConfig.endingFlags[0] + 1);
                    saveEndingFlags();
                    break;
                }
                if (isTransitioning) {
                    if (InputManager.keyStates[0] == 1) {
                        GameRenderer.scrollUp();
                    }
                    if (InputManager.keyStates[1] == 1) {
                        GameRenderer.scrollDown();
                    }
                    if (GameRenderer.isScrollAtEnd()) {
                        GameRenderer.setControlIndices(0, 3);
                        if (InputManager.keyStates[6] == 1) {
                            GameCanvas.changeState((byte) 53, true);
                        }
                    }
                    if (InputManager.keyStates[5] == 1) {
                        GameCanvas.changeState((byte) 8, true);
                    }
                }
                return;
            }
            case 51: {
                animateSlideIn();
                GameRenderer.setControlIndices(-1, 3);
                if (++stateFrame == 1) {
                    GameRenderer.resetScroll();
                    if (prevGameState != 53) {
                        GameConfig.endingFlags[0] = (byte) (GameConfig.endingFlags[0] + 1);
                    }
                    saveEndingFlags();
                    break;
                }
                if (isTransitioning) {
                    if (InputManager.keyStates[0] == 1) {
                        GameRenderer.scrollUp();
                    }
                    if (InputManager.keyStates[1] == 1) {
                        GameRenderer.scrollDown();
                    }
                    if (GameRenderer.isScrollAtEnd()) {
                        GameRenderer.setControlIndices(0, 3);
                        if (InputManager.keyStates[6] == 1) {
                            GameCanvas.changeState((byte) 54, true);
                        }
                    }
                    if (InputManager.keyStates[5] == 1) {
                        GameCanvas.changeState((byte) 8, true);
                    }
                }
                return;
            }
            case 52: {
                this.updateHelpScreen();
                return;
            }
            case 53: {
                this.updateSmsBuyGame0();
                return;
            }
            case 54: {
                this.updateSmsBuyGame1();
                return;
            }
            case 55: {
                this.updateSmsRevive();
                return;
            }
            case 56: {
                this.updateUnlockAll();
                return;
            }
            case 57: {
                this.updateRetryConfirm();
                return;
            }
            case 58: {
                this.updateQuitConfirm();
                return;
            }
            case 16: {
                this.updatePauseMenu();
                return;
            }
            case 31: {
                this.updateGameOverMenu();
                return;
            }
            case 17: {
                this.updateStageComplete();
                return;
            }
            case 18: {
                this.updateBossStage();
                return;
            }
            case 19: {
                this.updateNormalStage();
                return;
            }
            case 20: {
                this.updateDeathScreen();
                return;
            }
            case 32: {
                this.updateRetryMenu();
                return;
            }
            case 21: {
                this.updateScoreScreen();
                return;
            }
            case 35: {
                this.updateTutorialUnlock();
                return;
            }
            case 36: {
                this.updateEndingUnlock();
                return;
            }
            case 37: {
                this.updateEndingStory();
                return;
            }
            case 24: {
                ++stateFrame;
            }
        }
    }

    protected final void paint(Graphics g) {
        bufferGraphics = g;
        switch (gameState) {
            case 79: {
                GameRenderer.fillScreen(g, 1161469);
                g.setColor(0);
                g.drawString("= " + debugText, 0, 40, 20);
                return;
            }
            case 0: {
                if (this.titleScreen != null) {
                    this.titleScreen.draw(g);
                }
                return;
            }
            case 2: {
                GameRenderer.fillScreen(g, 0xFFFFFF);
                GameRenderer.drawTextWithShadow(g, "加载中...", GameConfig.screenWidth >> 1, (GameConfig.screenHeight >> 1) - 10, 0, -1, 33);
                return;
            }
            case 6: {
                GameRenderer.fillScreen(g, 6149375);
                if (this.animator4.getFrame() >= 8) {
                    GameRenderer.drawHpBar(g);
                }
                g.setClip(0, 0, GameConfig.screenWidth, GameConfig.screenHeight);
                if (this.animator4 != null) {
                    this.animator4.draw(g, 0, 0);
                    this.animator4.tick();
                }
                GameRenderer.drawControls(g, 0);
                return;
            }
            case 8: {
                this.drawMenuBackground(g);
                if (frameCounter % 15 <= 7) {
                    if (GameConfig.screenWidth == 128) {
                        GameRenderer.drawTextWithShadow(g, "按确定键继续", GameConfig.screenWidth / 2, GameConfig.screenHeight - 10, 0xFFFFFF, -1, 33);
                        GameRenderer.drawTextWithShadow(g, "按确定键继续", GameConfig.screenWidth / 2, GameConfig.screenHeight - 11, 0, -1, 33);
                        break;
                    }
                    if (GameConfig.screenHeight == 320) {
                        GameRenderer.drawImageCenterX(g, this.imgDialogBg, GameConfig.screenWidth >> 1, 280);
                        break;
                    }
                    GameRenderer.drawImageCenterX(g, this.imgDialogBg, GameConfig.screenWidth >> 1, GameConfig.screenHeight * 75 / 100);
                }
                return;
            }
            case 9: {
                this.drawMenuBackground(g);
                int[] nArray = new int[2];
                if (GameConfig.screenWidth == 128) {
                    GameRenderer.resetScroll();
                    this.drawDialogFrame(g, 120, GameConfig.screenHeight - 5);
                    nArray[0] = -50;
                    nArray[1] = 15;
                } else if (GameConfig.screenWidth == 176) {
                    GameRenderer.resetScroll();
                    this.drawDialogFrame(g, 160, 204);
                    if (GameConfig.mainMenuItems.length == 6) {
                        nArray[1] = nArray[1] + 20;
                    }
                } else if (GameConfig.screenWidth == 208) {
                    GameRenderer.resetScroll();
                    this.drawDialogFrame(g, 180, 204);
                    nArray[0] = 5;
                    nArray[1] = 35;
                } else if (GameConfig.screenWidth == 240) {
                    GameRenderer.resetScroll();
                    this.drawDialogFrame(g, 230, 260);
                    nArray[0] = 40;
                    nArray[1] = 80;
                } else if (GameConfig.screenWidth == 320) {
                    GameRenderer.resetScroll();
                    this.drawDialogFrame(g, 260, 240);
                    nArray[0] = 11;
                    nArray[1] = 51;
                } else if (GameConfig.screenWidth == 360) {
                    GameRenderer.resetScroll();
                    this.drawDialogFrame(g, 320, 430);
                    nArray[0] = 119;
                    nArray[1] = 190;
                }
                GameRenderer.drawBitmapText(imgFontMain, GameStrings.charSetMain, g, "主菜单", this.slideOffset + GameConfig.screenWidth / 2, nArray[0], 20, 20, 9, 0, 17, 0);
                int[] mainMenuFlags = new int[GameConfig.mainMenuItems.length];
                for (int mi = 0; mi < mainMenuFlags.length; mi++) {
                    mainMenuFlags[mi] = mi == 1 ? 1 : 0;
                }
                this.drawMenuItems(g, GameConfig.mainMenuItems, nArray[1], mainMenuFlags);
                GameRenderer.drawControls(g, 0);
                return;
            }
            case 22: {
                this.drawMenuBackground(g);
                int[] nArray = new int[2];
                if (GameConfig.screenWidth == 128) {
                    GameRenderer.resetScroll();
                    nArray[0] = 11;
                    nArray[1] = 90;
                } else if (GameConfig.screenWidth == 176) {
                    GameRenderer.resetScroll();
                    nArray[0] = 11;
                    nArray[1] = 90;
                } else if (GameConfig.screenWidth == 208) {
                    GameRenderer.resetScroll();
                    nArray[0] = 11;
                    nArray[1] = 90;
                } else if (GameConfig.screenWidth == 240) {
                    GameRenderer.resetScroll();
                    nArray[0] = 40;
                    nArray[1] = 136;
                } else if (GameConfig.screenWidth == 320) {
                    GameRenderer.resetScroll();
                    nArray[0] = 40;
                    nArray[1] = 136;
                } else if (GameConfig.screenWidth == 360) {
                    GameRenderer.resetScroll();
                    nArray[0] = 124;
                    nArray[1] = 265;
                }
                GameRenderer.drawBitmapText(imgFontMain, GameStrings.charSetMain, g, "排行榜", nArray[0], 0, 20, 20, 9, 0, 17, 0);
                String[] stringArray = new String[]{"QQ排行榜", "排行榜"};
                int[] nArray3 = new int[]{0, 0, 0};
                GameRenderer.drawBitmapText(imgFontMain, "", g, GameStrings.charSetMain, nArray[1], 0, 20, 20, 9, 0, 20, 0);
                GameRenderer.drawControls(g, 0);
                return;
            }
            case 23: {
                this.drawLevelSelectScreen(bufferGraphics);
                return;
            }
            case 25: {
                this.drawMenuBackground(g);
                int[] nArray = new int[2];
                if (GameConfig.screenWidth == 128) {
                    GameRenderer.resetScroll();
                    this.drawDialogFrame(g, 120, 120);
                    nArray[0] = 25;
                    nArray[1] = 50;
                } else if (GameConfig.screenWidth == 176) {
                    GameRenderer.resetScroll();
                    this.drawDialogFrame(g, 160, 140);
                } else if (GameConfig.screenWidth == 208) {
                    GameRenderer.resetScroll();
                    this.drawDialogFrame(g, 180, 180);
                    nArray[0] = 16;
                    nArray[1] = 90;
                } else if (GameConfig.screenWidth == 240) {
                    GameRenderer.resetScroll();
                    this.drawDialogFrame(g, 220, 180);
                    nArray[0] = 80;
                    nArray[1] = 136;
                } else if (GameConfig.screenWidth == 320) {
                    GameRenderer.resetScroll();
                    this.drawDialogFrame(g, 260, 180);
                    nArray[0] = 42;
                    nArray[1] = 108;
                } else if (GameConfig.screenWidth == 360) {
                    GameRenderer.resetScroll();
                    this.drawDialogFrame(g, 320, 430);
                    nArray[0] = 119;
                    nArray[1] = 280;
                }
                this.drawCenteredTitle(g, "设置", nArray[0]);
                String[] stringArray = new String[GameConfig.settingsItems.length];
                switch (SoundManager.volumeLevel) {
                    case 0: {
                        stringArray[0] = GameConfig.settingsItems[0] + " 关";
                        break;
                    }
                    case 1: {
                        stringArray[0] = GameConfig.settingsItems[0] + " 小";
                        break;
                    }
                    case 2: {
                        stringArray[0] = GameConfig.settingsItems[0] + " 中";
                        break;
                    }
                    case 3: {
                        stringArray[0] = GameConfig.settingsItems[0] + " 大";
                    }
                }
                stringArray[1] = GameConfig.bossDefeatFlags[0] == 1 ? GameConfig.settingsItems[1] + " 开" : GameConfig.settingsItems[1] + " 关";
                stringArray[2] = GameConfig.settingsItems[2];
                int[] nArray4 = new int[]{0, 0, 0};
                this.drawMenuItems(g, stringArray, nArray[1], nArray4);
                GameRenderer.drawControls(g, 0);
                return;
            }
            case 26: {
                this.drawMenuBackground(g);
                int[] nArray = new int[4];
                if (GameConfig.screenWidth == 128) {
                    GameRenderer.resetScroll();
                    this.drawDialogFrame(g, 120, 128);
                    if (GameConfig.screenHeight == 128) {
                        nArray[0] = 5;
                        nArray[1] = 28;
                        nArray[2] = 48;
                        nArray[3] = 75;
                    } else {
                        nArray[0] = 25;
                        nArray[1] = 48;
                        nArray[2] = 68;
                        nArray[3] = 95;
                    }
                } else if (GameConfig.screenWidth == 176) {
                    GameRenderer.resetScroll();
                    this.drawDialogFrame(g, 160, 160);
                    nArray[1] = 65;
                    nArray[2] = 88;
                    nArray[3] = 123;
                } else if (GameConfig.screenWidth == 208) {
                    GameRenderer.resetScroll();
                    this.drawDialogFrame(g, 180, 180);
                    nArray[0] = 21;
                    nArray[1] = 69;
                    nArray[2] = 89;
                    nArray[3] = 125;
                } else if (GameConfig.screenWidth == 240) {
                    GameRenderer.resetScroll();
                    this.drawDialogFrame(g, 220, 160);
                    nArray[0] = 90;
                    nArray[1] = 121;
                    nArray[2] = 143;
                    nArray[3] = 176;
                } else if (GameConfig.screenWidth == 320) {
                    GameRenderer.resetScroll();
                    this.drawDialogFrame(g, 260, 200);
                    nArray[0] = 32;
                    nArray[1] = 70;
                    nArray[2] = 92;
                    nArray[3] = 133;
                } else if (GameConfig.screenWidth == 360) {
                    GameRenderer.resetScroll();
                    this.drawDialogFrame(g, 320, 430);
                    nArray[0] = 119;
                    nArray[1] = 175;
                    nArray[2] = 226;
                    nArray[3] = 338;
                }
                this.drawCenteredTitle(g, "重置游戏", nArray[0]);
                this.drawCenteredTitle(g, "删除所有", nArray[1]);
                this.drawCenteredTitle(g, "游戏数据?", nArray[2]);
                String[] stringArray = new String[]{"是", "否"};
                int[] nArray5 = new int[]{0, 0, 0};
                this.drawMenuItems(g, stringArray, nArray[3], nArray5);
                GameRenderer.drawControls(g, 0);
                return;
            }
            case 27: {
                switch (this.transitionPhase) {
                    case 0: {
                        GameRenderer.scrollUp();
                        break;
                    }
                    case 1: {
                        GameRenderer.scrollDown();
                    }
                }
                this.drawMenuBackground(g);
                int[] nArray = new int[2];
                if (GameConfig.screenWidth == 128) {
                    GameRenderer.resetScroll();
                    this.drawDialogFrame(g, 120, 110);
                    nArray[0] = 25;
                    nArray[1] = 63;
                } else if (GameConfig.screenWidth == 176) {
                    GameRenderer.resetScroll();
                    this.drawDialogFrame(g, 160, 130);
                    nArray[1] = 88;
                } else if (GameConfig.screenWidth == 208) {
                    GameRenderer.resetScroll();
                    this.drawDialogFrame(g, 180, 180);
                    nArray[0] = 16;
                    nArray[1] = 88;
                } else if (GameConfig.screenWidth == 240) {
                    GameRenderer.resetScroll();
                    this.drawDialogFrame(g, 220, 160);
                    nArray[0] = 90;
                    nArray[1] = 144;
                } else if (GameConfig.screenWidth == 320) {
                    GameRenderer.resetScroll();
                    this.drawDialogFrame(g, 260, 160);
                    nArray[0] = 52;
                    nArray[1] = 114;
                } else if (GameConfig.screenWidth == 360) {
                    GameRenderer.resetScroll();
                    this.drawDialogFrame(g, 320, 430);
                    nArray[0] = 119;
                    nArray[1] = 290;
                }
                this.drawCenteredTitle(g, "帮助", nArray[0]);
                String[] stringArray = new String[]{"操作说明", "角色特技"};
                int[] nArray6 = new int[]{0, 0, 0};
                this.drawMenuItems(g, stringArray, nArray[1], nArray6);
                GameRenderer.drawControls(g, 0);
                return;
            }
            case 28: {
                Graphics graphics = bufferGraphics;
                switch (this.transitionPhase) {
                    case 0: {
                        setAction(graphics);
                        break;
                    }
                    case 1: {
                        k(graphics);
                    }
                }
                int n2 = 0;
                if (GameConfig.screenWidth == 128) {
                    n2 = 10;
                } else if (GameConfig.screenWidth == 176) {
                    n2 = 9;
                } else if (GameConfig.screenWidth == 208) {
                    n2 = 8;
                } else if (GameConfig.screenWidth == 240) {
                    n2 = 40;
                } else if (GameConfig.screenWidth == 320) {
                    n2 = 13;
                } else if (GameConfig.screenWidth == 360) {
                    n2 = 119;
                }
                this.drawCenteredTitle(g, "操作说明", n2);
                if (GameConfig.screenWidth == 128) {
                    this.drawDialogFrame(g, 120, GameConfig.screenHeight - 5);
                    if (GameConfig.screenHeight == 128) {
                        GameRenderer.drawScrollableText(g, GameConfig.helpText, 10 + this.slideOffset, 15, 102, 89, 0);
                    } else if (GameConfig.screenHeight == 149) {
                        GameRenderer.drawScrollableText(g, GameConfig.helpText, 10 + this.slideOffset, 15, 102, 89, 0);
                    } else {
                        GameRenderer.drawScrollableText(g, GameConfig.helpText, 10 + this.slideOffset, 28, 102, 98, 0);
                    }
                } else if (GameConfig.screenWidth == 176) {
                    this.drawDialogFrame(g, 160, 204);
                    GameRenderer.drawScrollableText(g, GameConfig.helpText, 32 + this.slideOffset, 44, 115, 130, 0);
                } else if (GameConfig.screenWidth == 208) {
                    this.drawDialogFrame(g, 160, 204);
                    GameRenderer.drawScrollableText(g, GameConfig.helpText, 42 + this.slideOffset, 54, 128, 105, 0);
                } else if (GameConfig.screenWidth == 240) {
                    this.drawDialogFrame(g, 220, 260);
                    GameRenderer.drawScrollableText(g, GameConfig.helpText, 42 + this.slideOffset, 74, 158, 185, 0);
                } else if (GameConfig.screenWidth == 320) {
                    this.drawDialogFrame(g, 260, 240);
                    GameRenderer.drawScrollableText(g, GameConfig.helpText, 62 + this.slideOffset, 40, 198, 160, 0);
                } else if (GameConfig.screenWidth == 360) {
                    this.drawDialogFrame(g, 320, 430);
                    GameRenderer.drawScrollableText(g, GameConfig.helpText, 76 + this.slideOffset, 178, 212, 320, 0);
                }
                GameRenderer.drawControls(graphics, 0);
                return;
            }
            case 29: {
                switch (this.transitionPhase) {
                    case 0: {
                        GameRenderer.scrollUp();
                        break;
                    }
                    case 1: {
                        GameRenderer.scrollDown();
                    }
                }
                int n3 = 0;
                if (GameConfig.screenWidth == 128) {
                    n3 = 10;
                } else if (GameConfig.screenWidth == 176) {
                    n3 = 9;
                } else if (GameConfig.screenWidth == 208) {
                    n3 = 8;
                } else if (GameConfig.screenWidth == 240) {
                    n3 = 40;
                } else if (GameConfig.screenWidth == 320) {
                    n3 = 13;
                } else if (GameConfig.screenWidth == 360) {
                    n3 = 119;
                }
                this.drawCenteredTitle(g, "角色特技", n3);
                if (GameConfig.screenWidth == 128) {
                    this.drawDialogFrame(g, 120, GameConfig.screenHeight - 5);
                    if (GameConfig.screenHeight == 128) {
                        GameRenderer.drawScrollableText(g, GameConfig.skillDescription, 10 + this.slideOffset, 15, 102, 89, 0);
                    } else if (GameConfig.screenHeight == 149) {
                        GameRenderer.drawScrollableText(g, GameConfig.skillDescription, 10 + this.slideOffset, 15, 102, 89, 0);
                    } else {
                        GameRenderer.drawScrollableText(g, GameConfig.skillDescription, 10 + this.slideOffset, 28, 102, 98, 0);
                    }
                } else if (GameConfig.screenWidth == 176) {
                    this.drawDialogFrame(g, 160, 204);
                    GameRenderer.drawScrollableText(g, GameConfig.skillDescription, 32 + this.slideOffset, 44, 115, 130, 0);
                } else if (GameConfig.screenWidth == 208) {
                    this.drawDialogFrame(g, 160, 204);
                    GameRenderer.drawScrollableText(g, GameConfig.skillDescription, 42 + this.slideOffset, 54, 128, 105, 0);
                } else if (GameConfig.screenWidth == 240) {
                    this.drawDialogFrame(g, 220, 260);
                    GameRenderer.drawScrollableText(g, GameConfig.skillDescription, 42 + this.slideOffset, 74, 158, 185, 0);
                } else if (GameConfig.screenWidth == 320) {
                    this.drawDialogFrame(g, 260, 240);
                    GameRenderer.drawScrollableText(g, GameConfig.skillDescription, 62 + this.slideOffset, 40, 198, 160, 0);
                } else if (GameConfig.screenWidth == 360) {
                    this.drawDialogFrame(g, 320, 430);
                    GameRenderer.drawScrollableText(g, GameConfig.skillDescription, 76 + this.slideOffset, 178, 212, 320, 0);
                }
                GameRenderer.drawControls(g, 0);
                return;
            }
            case 30: {
                this.drawMenuBackground(g);
                int n4 = 0;
                if (GameConfig.screenWidth == 128) {
                    n4 = 10;
                } else if (GameConfig.screenWidth == 176) {
                    n4 = 9;
                } else if (GameConfig.screenWidth == 208) {
                    n4 = 8;
                } else if (GameConfig.screenWidth == 240) {
                    n4 = 40;
                } else if (GameConfig.screenWidth == 320) {
                    n4 = 13;
                } else if (GameConfig.screenWidth == 360) {
                    n4 = 119;
                }
                this.drawCenteredTitle(g, "关于", n4);
                if (GameConfig.screenWidth == 128) {
                    this.drawDialogFrame(g, 120, GameConfig.screenHeight - 5);
                    if (GameConfig.screenHeight == 128) {
                        GameRenderer.drawScrollableText(g, GameStrings.aboutText, 10 + this.slideOffset, 15, 102, 89, 0);
                    } else if (GameConfig.screenHeight == 149) {
                        GameRenderer.drawScrollableText(g, GameStrings.aboutText, 10 + this.slideOffset, 15, 102, 89, 0);
                    } else {
                        GameRenderer.drawScrollableText(g, GameStrings.aboutText, 10 + this.slideOffset, 28, 102, 98, 0);
                    }
                } else if (GameConfig.screenWidth == 176) {
                    this.drawDialogFrame(g, 160, 204);
                    GameRenderer.drawScrollableText(g, GameStrings.aboutText, 32 + this.slideOffset, 44, 115, 130, 0);
                } else if (GameConfig.screenWidth == 208) {
                    this.drawDialogFrame(g, 160, 204);
                    GameRenderer.drawScrollableText(g, GameStrings.aboutText, 42 + this.slideOffset, 54, 128, 105, 0);
                } else if (GameConfig.screenWidth == 240) {
                    this.drawDialogFrame(g, 220, 260);
                    GameRenderer.drawScrollableText(g, GameStrings.aboutText, 42 + this.slideOffset, 74, 158, 185, 0);
                } else if (GameConfig.screenWidth == 320) {
                    this.drawDialogFrame(g, 260, 240);
                    GameRenderer.drawScrollableText(g, GameStrings.aboutText, 62 + this.slideOffset, 40, 198, 160, 0);
                } else if (GameConfig.screenWidth == 360) {
                    this.drawDialogFrame(g, 320, 430);
                    GameRenderer.drawScrollableText(g, GameStrings.aboutText, 76 + this.slideOffset, 178, 212, 320, 0);
                }
                GameRenderer.drawControls(g, 0);
                return;
            }
            case 33: {
                GameRenderer.fillScreen(g, 0);
                GameRenderer.drawTextWithShadow(g, "确认退出", GameConfig.screenWidth / 2, GameConfig.screenHeight / 2, 0xFFFFFF, -1, 17);
                if (this.imgBuffer != null) {
                    int n5 = this.imgBuffer.getWidth();
                    int n6 = this.imgBuffer.getHeight() / 4;
                    GameRenderer.drawImageRegion(g, this.imgBuffer, 0, GameConfig.screenHeight - n6, 0, 0, n5, n6);
                    GameRenderer.drawImageRegion(g, this.imgBuffer, GameConfig.screenWidth - n5, GameConfig.screenHeight - n6, 0, n6, n5, n6);
                }
                return;
            }
            case 39: {
                if (this.imgEnding != null) {
                    GameRenderer.drawImageTopLeft(g, this.imgEnding, 0, 0);
                } else {
                    GameRenderer.fillScreen(g, 0);
                    GameRenderer.drawTextWithShadow(g, "更多精彩游戏", GameConfig.screenWidth / 2, GameConfig.screenHeight / 2 - 35, 0xFFFFFF, -1, 17);
                    GameRenderer.drawTextWithShadow(g, "尽在游戏频道", GameConfig.screenWidth / 2, GameConfig.screenHeight / 2 - 10, 0xFFFFFF, -1, 17);
                    GameRenderer.drawTextWithShadow(g, "wap.d.cn", GameConfig.screenWidth / 2, GameConfig.screenHeight / 2 + 15, 0xFFFFFF, -1, 17);
                }
                if (this.imgBuffer != null) {
                    int n7 = this.imgBuffer.getWidth();
                    int n8 = this.imgBuffer.getHeight() / 4;
                    GameRenderer.drawImageRegion(g, this.imgBuffer, 0, GameConfig.screenHeight - n8, 0, n8 * 2, n7, n8);
                    GameRenderer.drawImageRegion(g, this.imgBuffer, GameConfig.screenWidth - n7, GameConfig.screenHeight - n8, 0, n8 * 3, n7, n8);
                }
                return;
            }
            case 34: {
                this.drawMenuBackground(g);
                int[] nArray = new int[2];
                if (GameConfig.screenWidth == 128) {
                    GameRenderer.resetScroll();
                    this.drawDialogFrame(g, 120, 128);
                    nArray[0] = 35;
                    nArray[1] = 80;
                } else if (GameConfig.screenWidth == 176) {
                    GameRenderer.resetScroll();
                    this.drawDialogFrame(g, 160, 160);
                    nArray[0] = 66;
                    nArray[1] = 119;
                } else if (GameConfig.screenWidth == 208) {
                    GameRenderer.resetScroll();
                    this.drawDialogFrame(g, 160, 160);
                    nArray[0] = 66;
                    nArray[1] = 119;
                } else if (GameConfig.screenWidth == 240) {
                    GameRenderer.resetScroll();
                    this.drawDialogFrame(g, 220, 160);
                    nArray[0] = 123;
                    nArray[1] = 180;
                } else if (GameConfig.screenWidth == 320) {
                    GameRenderer.resetScroll();
                    this.drawDialogFrame(g, 260, 160);
                    nArray[0] = 90;
                    nArray[1] = 125;
                } else if (GameConfig.screenWidth == 360) {
                    GameRenderer.resetScroll();
                    this.drawDialogFrame(g, 320, 430);
                    nArray[0] = 225;
                    nArray[1] = 318;
                }
                GameRenderer.drawTextWithShadow(g, "退出游戏并", GameConfig.screenWidth / 2 + this.slideOffset, nArray[0], 9136484, -1, 17);
                GameRenderer.drawTextWithShadow(g, "访问网络?", GameConfig.screenWidth / 2 + this.slideOffset, nArray[0] + GameRenderer.defaultFont.getHeight(), 9136484, -1, 17);
                String[] stringArray = new String[]{"是", "否"};
                int[] nArray7 = new int[]{0, 0, 0};
                this.drawMenuItems(g, stringArray, nArray[1], nArray7);
                GameRenderer.drawControls(g, 0);
                return;
            }
            case 38: {
                GameRenderer.fillScreen(bufferGraphics, 0);
                GameRenderer.drawBitmapText(imgFontMain, GameStrings.charSetMain, bufferGraphics, "暂停", GameConfig.screenWidth >> 1, (GameConfig.screenHeight >> 1) - 25, 20, 20, 9, 0, 17, 0);
                GameRenderer.drawBitmapText(imgFontMain, GameStrings.charSetMain, bufferGraphics, "回到游戏", GameConfig.screenWidth >> 1, (GameConfig.screenHeight >> 1) + 15, 20, 20, 9, 0, 17, 0);
                GameRenderer.drawControls(bufferGraphics, 0xFFFFFF);
                return;
            }
            case 10: {
                this.drawCharSelectScreen(bufferGraphics);
                return;
            }
            case 11: {
                this.drawZoneSelectScreen(bufferGraphics);
                return;
            }
            case 12: {
                int[][] nArrayArray = new int[][]{{62, 150}, {223, 106}, {308, 137}, {423, 123}};
                if (GameConfig.screenWidth == 360) {
                    nArrayArray[0][0] = 94;
                    nArrayArray[0][1] = 255;
                    nArrayArray[1][0] = 333;
                    nArrayArray[1][1] = 180;
                    nArrayArray[2][0] = 460;
                    nArrayArray[2][1] = 232;
                    nArrayArray[3][0] = 630;
                    nArrayArray[3][1] = 210;
                }
                GameRenderer.fillScreen(g, 15058605);
                GameRenderer.drawImageTopLeft(g, this.imgGameOverBg, 0, 0);
                GameRenderer.drawImageTopLeft(g, this.imgAboutBg, this.storyScrollY + nArrayArray[0][0], nArrayArray[0][1]);
                GameRenderer.drawImageTopLeft(g, this.imgAboutBg, this.storyScrollY + nArrayArray[1][0], nArrayArray[1][1]);
                GameRenderer.drawImageTopLeft(g, this.imgAboutBg, this.storyScrollY + nArrayArray[2][0], nArrayArray[2][1]);
                GameRenderer.drawImageTopLeft(g, this.imgAboutBg, this.storyScrollY + nArrayArray[3][0], nArrayArray[3][1]);
                g.setClip(0, 0, GameConfig.screenWidth, GameConfig.screenHeight);
                if (this.animator5 != null) {
                    this.animator5.draw(g, 0, 0);
                }
                GameRenderer.initParticles();
                this.storyText.draw(g);
                GameRenderer.drawImageTopLeft(g, this.imgPauseBg, 0, 0);
                GameRenderer.drawControls(g, 0);
                return;
            }
            case 13: {
                this.drawGameHud(g);
                GameRenderer.drawBitmapText(imgFontExtra, GameStrings.charSetExtra, g, GameStrings.levelNames[currentStage / 2], GameConfig.screenWidth >> 1, (GameConfig.screenHeight >> 1) - 44, 25, 25, 11, 0, 17, 0);
                if (currentStage % 2 == 0) {
                    GameRenderer.drawBitmapText(imgFontExtra, GameStrings.charSetExtra, g, "上篇", GameConfig.screenWidth >> 1, GameConfig.screenHeight >> 1, 25, 25, 11, 0, 17, 0);
                } else {
                    GameRenderer.drawBitmapText(imgFontExtra, GameStrings.charSetExtra, g, "下篇", GameConfig.screenWidth >> 1, GameConfig.screenHeight >> 1, 25, 25, 11, 0, 17, 0);
                }
                GameRenderer.drawControls(g, 0);
                return;
            }
            case 14: {
                Graphics graphics = bufferGraphics;
                this.drawGameHud(g);
                //原版是 k(g) 画场景 + a(graphics, h) 画虚拟按键; 之前被误映射成 drawScrollableText(触控标志位)
                this.drawTouchControls(g, this.touchHitFlags);
                return;
            }
            case 15: {
                this.drawGameHud(g);
                this.drawTouchControls(g, this.touchHitFlags);
                return;
            }
            case 40: {
                Graphics graphics = bufferGraphics;
                this.drawGameHud(graphics);
                int n9 = 40;
                if (GameConfig.screenWidth == 128) {
                    n9 = 11;
                } else if (GameConfig.screenWidth == 176) {
                    n9 = 6;
                } else if (GameConfig.screenWidth == 208) {
                    n9 = 11;
                } else if (GameConfig.screenWidth == 240) {
                    n9 = 40;
                } else if (GameConfig.screenWidth == 320) {
                    n9 = 12;
                } else if (GameConfig.screenWidth == 360) {
                    n9 = 123;
                }
                drawParticles(graphics, "操作说明", n9);
                updateRecord(graphics, GameConfig.tipJumpMove);
                GameRenderer.drawControls(graphics, 0);
                return;
            }
            case 41: {
                Graphics graphics = bufferGraphics;
                this.drawGameHud(graphics);
                int n10 = 0;
                if (GameConfig.screenWidth == 128) {
                    n10 = 11;
                } else if (GameConfig.screenWidth == 176) {
                    n10 = 9;
                } else if (GameConfig.screenWidth == 208) {
                    n10 = 11;
                } else if (GameConfig.screenWidth == 240) {
                    n10 = 40;
                } else if (GameConfig.screenWidth == 320) {
                    n10 = 12;
                } else if (GameConfig.screenWidth == 360) {
                    n10 = 123;
                }
                drawParticles(graphics, "操作说明", n10);
                updateRecord(graphics, GameConfig.tipDoubleJump);
                GameRenderer.drawControls(graphics, 0);
                return;
            }
            case 42: {
                Graphics graphics = bufferGraphics;
                this.drawGameHud(graphics);
                int n11 = 40;
                if (GameConfig.screenWidth == 128) {
                    n11 = 11;
                } else if (GameConfig.screenWidth == 176) {
                    n11 = 9;
                } else if (GameConfig.screenWidth == 208) {
                    n11 = 11;
                } else if (GameConfig.screenWidth == 240) {
                    n11 = 40;
                } else if (GameConfig.screenWidth == 320) {
                    n11 = 12;
                } else if (GameConfig.screenWidth == 360) {
                    n11 = 123;
                }
                drawParticles(graphics, "特技说明", n11);
                updateRecord(graphics, GameConfig.skillDescription);
                GameRenderer.drawControls(graphics, 0);
                return;
            }
            case 43: {
                Graphics graphics = bufferGraphics;
                this.drawGameHud(graphics);
                graphics.setClip(0, 0, GameConfig.screenWidth, GameConfig.screenHeight);
                if (GameConfig.screenWidth == 240) {
                    GameRenderer.drawImageTopLeft(graphics, this.imgDecor1, 0, 0);
                } else if (GameConfig.screenWidth == 360) {
                    GameRenderer.drawImageTopLeft(graphics, this.imgDecor1, 0, 0);
                    GameRenderer.drawImageTopLeft(graphics, this.imgDecor1, 240, 0);
                    GameRenderer.drawImageTopLeft(graphics, this.imgDecor1, 0, 320);
                    GameRenderer.drawImageTopLeft(graphics, this.imgDecor1, 240, 320);
                }
                if (this.renderer6 != null) {
                    if (this.renderer6.getFrame() > 0) {
                        graphics.setClip(0, 0, GameConfig.screenWidth, GameConfig.screenHeight);
                        int n12 = 0;
                        int n13 = 0;
                        if (GameConfig.screenWidth == 240) {
                            n12 = GameConfig.screenHeight / 6 + 18;
                            n13 = 33;
                        } else if (GameConfig.screenWidth == 360) {
                            n12 = 0 + (GameConfig.screenHeight / 6 + 69);
                            n13 = 72;
                        }
                        if (frameCounter % 2 == 0) {
                            graphics.setColor(16711541);
                            graphics.fillRect(0, n12, GameConfig.screenWidth, n13);
                            graphics.setColor(16765782);
                            graphics.fillRect(0, n12 + 11, GameConfig.screenWidth, n13 / 3);
                        } else {
                            graphics.setColor(16765782);
                            graphics.fillRect(0, n12, GameConfig.screenWidth, n13);
                            graphics.setColor(16711541);
                            graphics.fillRect(0, n12 + 11, GameConfig.screenWidth, n13 / 3);
                        }
                    }
                    if (GameConfig.screenWidth == 240 || GameConfig.screenWidth == 360) {
                        if (GameConfig.screenWidth == 240) {
                            this.renderer6.draw(graphics, 0, 0);
                        } else if (GameConfig.screenWidth == 360) {
                            this.renderer6.draw(graphics, 0, 104);
                        }
                    }
                    this.renderer6.tick();
                }
                return;
            }
            case 44: {
                Graphics graphics = bufferGraphics;
                this.drawGameHud(graphics);
                updateRecord(graphics, GameStrings.tipMedals);
                GameRenderer.drawControls(graphics, 0);
                return;
            }
            case 45: {
                Graphics graphics = bufferGraphics;
                this.drawGameHud(graphics);
                String string = GameStrings.tipMedalsLow;
                if (Player.totalMedals >= 50) {
                    string = GameStrings.tipMedalsHigh;
                }
                updateRecord(graphics, string);
                GameRenderer.drawControls(graphics, 0);
                return;
            }
            case 46: {
                Graphics graphics = bufferGraphics;
                this.drawZoneSelectScreen(graphics);
                updateRecord(graphics, GameStrings.tipMedalsRequired);
                GameRenderer.drawControls(graphics, 0);
                return;
            }
            case 47: {
                Graphics graphics = bufferGraphics;
                graphics.setClip(0, 0, GameConfig.screenHeight, GameConfig.screenHeight);
                graphics.setColor(0);
                graphics.fillRect(0, 0, GameConfig.screenHeight, GameConfig.screenHeight);
                GameRenderer.drawScrollableText(graphics, GameStrings.tipOrientation, this.getWidth() / 4, 25, this.getWidth() / 2, 150, 0xFFFFFF);
                return;
            }
            case 50: 
            case 51: {
                Graphics graphics = bufferGraphics;
                switch (this.selectedMenuIdx) {
                    case 0: {
                        setAction(graphics);
                        break;
                    }
                    case 1: {
                        k(graphics);
                        break;
                    }
                    case 2: {
                        k(graphics);
                    }
                }
                String string = "";
                updateRecord(graphics, string);
                GameRenderer.drawControls(graphics, 0);
                return;
            }
            case 52: {
                Graphics graphics = bufferGraphics;
                this.drawGameHud(graphics);
                updateRecord(graphics, GameStrings.smsText4);
                GameRenderer.drawControls(graphics, 0);
                return;
            }
            case 53: 
            case 54: {
                Graphics graphics = bufferGraphics;
                switch (this.selectedMenuIdx) {
                    case 0: {
                        setAction(graphics);
                        break;
                    }
                    case 1: {
                        k(graphics);
                        break;
                    }
                    case 2: {
                        k(graphics);
                    }
                }
                updateRecord(graphics, GameStrings.smsText2);
                GameRenderer.drawControls(graphics, 0);
                return;
            }
            case 55: {
                Graphics graphics = bufferGraphics;
                this.drawGameHud(graphics);
                updateRecord(graphics, GameStrings.smsText2);
                GameRenderer.drawControls(graphics, 0);
                return;
            }
            case 56: {
                Graphics graphics = bufferGraphics;
                if (GameConfig.endingFlags[0] >= 5) {
                    setAction(graphics);
                } else {
                    k(graphics);
                }
                updateRecord(graphics, GameStrings.smsText1);
                GameRenderer.drawControls(graphics, 0);
                return;
            }
            case 57: {
                Graphics graphics = bufferGraphics;
                this.drawGameHud(graphics);
                updateRecord(graphics, GameStrings.smsText5);
                GameRenderer.drawControls(graphics, 0);
                return;
            }
            case 58: {
                Graphics graphics = bufferGraphics;
                switch (this.selectedMenuIdx) {
                    case 0: {
                        setAction(graphics);
                        break;
                    }
                    case 1: {
                        k(graphics);
                        break;
                    }
                    case 2: {
                        k(graphics);
                    }
                }
                updateRecord(graphics, GameStrings.smsText3);
                GameRenderer.drawControls(graphics, 0);
                return;
            }
            case 16: {
                this.drawPauseMenu(bufferGraphics);
                return;
            }
            case 31: {
                Graphics graphics = bufferGraphics;
                this.drawGameHud(graphics);
                int[] nArray = new int[3];
                if (GameConfig.screenWidth == 128) {
                    drawDialogFrame(graphics, 120, 128);
                    nArray[0] = 25;
                    nArray[1] = 45;
                    nArray[2] = 75;
                } else if (GameConfig.screenWidth == 176) {
                    drawDialogFrame(graphics, 160, 120);
                    nArray[1] = 76;
                    nArray[2] = 106;
                } else if (GameConfig.screenWidth == 208) {
                    drawDialogFrame(graphics, 180, 180);
                    nArray[0] = 50;
                    nArray[1] = 74;
                    nArray[2] = 105;
                } else if (GameConfig.screenWidth == 240) {
                    drawDialogFrame(graphics, 220, 160);
                    nArray[0] = 90;
                    nArray[1] = 121;
                    nArray[2] = 176;
                } else if (GameConfig.screenWidth == 320) {
                    drawDialogFrame(graphics, 260, 170);
                    nArray[0] = 47;
                    nArray[1] = 82;
                    nArray[2] = 117;
                } else if (GameConfig.screenWidth == 360) {
                    drawDialogFrame(graphics, 320, 430);
                    nArray[0] = 125;
                    nArray[1] = 213;
                    nArray[2] = 298;
                }
                GameRenderer.drawBitmapText(imgFontMain, GameStrings.charSetMain, graphics, "回主菜单", GameConfig.screenWidth / 2, nArray[0], 20, 20, 9, 0, 17, 0);
                GameRenderer.drawBitmapText(imgFontMain, GameStrings.charSetMain, graphics, "是否确定?", GameConfig.screenWidth / 2, nArray[1], 20, 20, 9, 0, 17, 0);
                GameRenderer.drawBitmapText(imgFontMain, GameStrings.charSetMain, graphics, "是", GameConfig.screenWidth / 2 - 30, nArray[2], 20, 20, 9, 0, 17, 0);
                GameRenderer.drawBitmapText(imgFontMain, GameStrings.charSetMain, graphics, "否", GameConfig.screenWidth / 2 + 30, nArray[2], 20, 20, 9, 0, 17, 0);
                GameRenderer.drawControls(graphics, 0);
                return;
            }
            case 17: {
                Graphics graphics = bufferGraphics;
                this.drawGameHud(graphics);
                if (currentStage % 2 == 0) {
                    h(graphics);
                }
                int[] nArray = new int[4];
                if (GameConfig.screenWidth == 128) {
                    nArray[0] = 35;
                    nArray[1] = 55;
                    nArray[2] = 85;
                    nArray[3] = 105;
                } else if (GameConfig.screenWidth == 176) {
                    nArray[0] = 40;
                    nArray[1] = 80;
                    nArray[2] = 120;
                    nArray[3] = 160;
                } else if (GameConfig.screenWidth == 208) {
                    nArray[0] = 40;
                    nArray[1] = 80;
                    nArray[2] = 120;
                    nArray[3] = 160;
                } else if (GameConfig.screenWidth == 240) {
                    nArray[0] = 80;
                    nArray[1] = 125;
                    nArray[2] = 170;
                    nArray[3] = 215;
                } else if (GameConfig.screenWidth == 320) {
                    nArray[0] = 56;
                    nArray[1] = 84;
                    nArray[2] = 135;
                    nArray[3] = 188;
                } else if (GameConfig.screenWidth == 360) {
                    nArray[0] = 180;
                    nArray[1] = 225;
                    nArray[2] = 270;
                    nArray[3] = 315;
                }
                GameRenderer.drawBitmapText(imgFontExtra, GameStrings.charSetExtra, graphics, GameStrings.levelNames[currentStage / 2], GameConfig.screenWidth >> 1, nArray[0], 25, 25, 11, 0, 17, 0);
                if (currentStage % 2 == 0) {
                    GameRenderer.drawBitmapText(imgFontExtra, GameStrings.charSetExtra, graphics, "上篇", GameConfig.screenWidth >> 1, nArray[1], 25, 25, 11, 0, 17, 0);
                } else {
                    GameRenderer.drawBitmapText(imgFontExtra, GameStrings.charSetExtra, graphics, "下篇", GameConfig.screenWidth >> 1, nArray[1], 25, 25, 11, 0, 17, 0);
                }
                GameRenderer.drawBitmapText(imgFontExtra, GameStrings.charSetExtra, graphics, "通关", GameConfig.screenWidth >> 1, nArray[2], 25, 25, 11, 0, 17, 0);
                if (this.flashTimer > 10 && Player.displayScore > Player.levelScores[currentStage] && this.flashTimer % 6 < 3) {
                    GameRenderer.drawBitmapText(imgFontExtra, GameStrings.charSetExtra, graphics, "新纪录", GameConfig.screenWidth >> 1, nArray[3], 25, 25, 11, 0, 17, 0);
                }
                return;
            }
            case 18: {
                Graphics graphics = bufferGraphics;
                GameRenderer.fillScreen(graphics, 0xFFFFFF);
                q(graphics);
                if (this.isFirstPlay) {
                    switch (currentStage) {
                        case 5: {
                            GameRenderer.drawRadialEffect(graphics, GameConfig.screenWidth / 2, GameConfig.screenHeight / 2, 16417601, 16567140);
                            break;
                        }
                        case 7: {
                            GameRenderer.drawRadialEffect(graphics, GameConfig.screenWidth, GameConfig.screenHeight / 2, 16417601, 16567140);
                            break;
                        }
                        case 11: {
                            GameRenderer.drawRadialEffect(graphics, GameConfig.screenWidth / 2, 0, 16417601, 16567140);
                            break;
                        }
                        case 3:
                        case 15: {
                            GameRenderer.drawRadialEffect(graphics, GameConfig.screenWidth, 50, 16417601, 16567140);
                            break;
                        }
                        case 9: {
                            GameRenderer.drawRadialEffect(graphics, 60, 0, 16417601, 16567140);
                        }
                    }
                }
                if (isGameRunning && (currentStage == 5 || currentStage == 7 || currentStage == 11 || currentStage == 3 || currentStage == 9 || currentStage == 15)) {
                    if (frameCounter % 4 < 2) {
                        GameRenderer.fillScreen(graphics, 0);
                    } else {
                        GameRenderer.fillScreen(graphics, 0xFF0000);
                    }
                }
                if (currentStage == 5) {
                    this.boss2DarkMage.drawWithHpBar(graphics);
                }
                TileMap.drawBackground(0 + touchX, TileMap.scrollY + touchY);
                if (this.isFirstPlay) {
                    switch (currentStage) {
                        case 1: {
                            GameRenderer.drawRadialEffect(graphics, GameConfig.screenWidth / 2, 0, 16417601, 16567140);
                            break;
                        }
                        case 13: {
                            GameRenderer.drawRadialEffect(graphics, 60, 0, 16417601, 16567140);
                        }
                    }
                }
                if (isGameRunning && (currentStage == 1 || currentStage == 13)) {
                    if (frameCounter % 4 < 2) {
                        GameRenderer.fillScreen(graphics, 0);
                    } else {
                        GameRenderer.fillScreen(graphics, 0xFF0000);
                    }
                }
                GameCanvas.drawAllProjectiles(graphics);
                switch (currentStage) {
                    case 1: {
                        this.boss0Wolf.draw(graphics);
                        break;
                    }
                    case 3: {
                        this.boss1Frog.drawWithHpBar(graphics);
                        break;
                    }
                    case 5: {
                        this.boss2DarkMage.drawTeleportEffect(graphics);
                        break;
                    }
                    case 7: {
                        this.boss3BeeKing.drawWithHpBar(graphics);
                        break;
                    }
                    case 9: {
                        this.boss4Xiaosage.drawWithHpBar(graphics);
                        break;
                    }
                    case 11: {
                        this.boss5DeepSea.drawWithHpBar(graphics);
                        break;
                    }
                    case 13: {
                        this.boss6DesertKing.drawWithHpBar(graphics);
                        break;
                    }
                    case 15: {
                        this.boss7ChickenClaw.drawWithHpBar(graphics);
                    }
                }
                Player.draw(graphics);
                GameCanvas.drawAllShadows(graphics);
                drawScrollBar(graphics);
                drawMedalCount(graphics);
                drawCharacterHud(graphics);
                drawStageTimer(graphics);
                drawComboCount(graphics);
                drawLevelNotification(graphics);
                //原版这里调的是 a(Graphics,int) = 画屏幕触控按键(drawTouchControls), 之前被误映射成 updateRecord,
                //结果实现 updateRecord 之后游戏里会弹出提示对话框(看起来像"菜单窗口")
                this.drawTouchControls(graphics, this.touchHitFlags);
                return;
            }
            case 19: {
                Graphics graphics = bufferGraphics;
                this.drawGameHud(graphics);
                GameRenderer.drawBitmapText(imgFontExtra, GameStrings.charSetExtra, graphics, "时间到!", (GameConfig.screenWidth >> 1) + 10, GameConfig.screenHeight >> 1, 25, 25, 11, 0, 17, 0);
                return;
            }
            case 20: {
                Graphics graphics = bufferGraphics;
                this.drawGameHud(graphics);
                if (Player.currentStageScore <= 0) {
                    String string = "时间到!";
                    GameRenderer.drawBitmapText(imgFontExtra, GameStrings.charSetExtra, graphics, string, (GameConfig.screenWidth >> 1) + 10, GameConfig.screenHeight >> 1, 25, 25, 11, 0, 17, 0);
                } else {
                    graphics.setClip(0, 0, GameConfig.screenWidth, GameConfig.screenHeight);
                    animator3.draw(graphics, 0, 0);
                    GameRenderer.initParticles();
                }
                GameRenderer.drawControls(graphics, 0);
                return;
            }
            case 32: {
                Graphics graphics = bufferGraphics;
                this.drawGameHud(graphics);
                int[] nArray = new int[2];
                if (GameConfig.screenWidth == 128) {
                    drawDialogFrame(graphics, 120, 128);
                    nArray[0] = 34;
                    nArray[1] = 58;
                } else if (GameConfig.screenWidth == 176) {
                    drawDialogFrame(graphics, 160, 120);
                } else if (GameConfig.screenWidth == 208) {
                    drawDialogFrame(graphics, 180, 180);
                    nArray[0] = 51;
                    nArray[1] = 90;
                } else if (GameConfig.screenWidth == 240) {
                    drawDialogFrame(graphics, 220, 160);
                    nArray[0] = 90;
                    nArray[1] = 144;
                } else if (GameConfig.screenWidth == 320) {
                    drawDialogFrame(graphics, 260, 140);
                    nArray[0] = 63;
                    nArray[1] = 115;
                } else if (GameConfig.screenWidth == 360) {
                    drawDialogFrame(graphics, 320, 430);
                    nArray[0] = 125;
                    nArray[1] = 282;
                }
                GameRenderer.drawBitmapText(imgFontMain, GameStrings.charSetMain, graphics, "游戏结束", this.slideOffset + GameConfig.screenWidth / 2, nArray[0], 20, 20, 9, 0, 17, 0);
                String[] retryMenuItems = new String[]{"重新挑战", "回主菜单"};
                int[] retryMenuFlags = new int[]{0, 0};
                this.drawMenuItems(graphics, retryMenuItems, nArray[1], retryMenuFlags);
                GameRenderer.drawControls(graphics, 0);
                return;
            }
            case 21: {
                this.drawScoreScreen(bufferGraphics);
                return;
            }
            case 35: {
                Graphics graphics = bufferGraphics;
                this.drawScoreScreen(graphics);
                graphics.setClip(0, 0, GameConfig.screenWidth, GameConfig.screenHeight);
                /* 
                if (GameConfig.screenWidth == 240) {
                    n14 = 175;
                } else if (GameConfig.screenWidth == 320) {
                    n14 = 175;
                } else if (GameConfig.screenWidth == 360) {
                    n14 = 310;
                }
                */
                this.renderer7.draw(graphics, GameConfig.screenWidth >> 1, 0);
                this.renderer7.tick();
                return;
            }
            case 36: {
                Graphics graphics = bufferGraphics;
                this.drawZoneSelectScreen(graphics);
                graphics.setClip(0, 0, GameConfig.screenWidth, GameConfig.screenHeight);
                int n15 = 0;
                if (GameConfig.screenWidth == 240) {
                    n15 = 175;
                } else if (GameConfig.screenWidth == 320) {
                    n15 = 175;
                } else if (GameConfig.screenWidth == 360) {
                    n15 = 310;
                }
                this.renderer7.draw(graphics, GameConfig.screenWidth >> 1, 0);
                this.renderer7.tick();
                return;
            }
            case 37: {
                Graphics graphics = bufferGraphics;

                int[][] nArrayArray = new int[][]{{62, 150}, {223, 106}, {308, 137}, {423, 123}};
                if (GameConfig.screenWidth == 360) {
                    nArrayArray[0][0] = 94;
                    nArrayArray[0][1] = 255;
                    nArrayArray[1][0] = 333;
                    nArrayArray[1][1] = 180;
                    nArrayArray[2][0] = 460;
                    nArrayArray[2][1] = 232;
                    nArrayArray[3][0] = 630;
                    nArrayArray[3][1] = 210;
                }
                GameRenderer.fillScreen(graphics, 15058605);
                GameRenderer.drawImageTopLeft(graphics, imgGameOverBg, 0, 0);
                GameRenderer.drawImageTopLeft(graphics, imgAboutBg, storyScrollY + nArrayArray[0][0], nArrayArray[0][1]);
                GameRenderer.drawImageTopLeft(graphics, imgAboutBg, storyScrollY + nArrayArray[1][0], nArrayArray[1][1]);
                GameRenderer.drawImageTopLeft(graphics, imgAboutBg, storyScrollY + nArrayArray[2][0], nArrayArray[2][1]);
                GameRenderer.drawImageTopLeft(graphics, imgAboutBg, storyScrollY + nArrayArray[3][0], nArrayArray[3][1]);
                graphics.setClip(0, 0, GameConfig.screenWidth, GameConfig.screenHeight);
                if (GameConfig.screenWidth == 240 || GameConfig.screenWidth == 360) {
                    renderer2.draw(graphics, 0, 0);
                }
                renderer2.tick();
                storyText.draw(graphics);
                GameRenderer.drawImageTopLeft(graphics, imgPauseBg, 0, 0);
                GameRenderer.drawControls(graphics, 0);
                return;
            }
            case 24: {
                this.drawSmsProgress(bufferGraphics);
                return;
            }
            case 80: {
                this.drawRankScreen(bufferGraphics);
                return;
            }
            case 81: {
                this.drawSmsFailed(bufferGraphics);
            }
        }
    }

    public final void run() {
        Thread thread = Thread.currentThread();
        while (thread == this.gameThread && !this.isKeyHandled) {
            long t = System.currentTimeMillis();
            if (!isPaused) {
                try {
                    this.updateGameState();
                    InputManager.update();
                    this.repaint();
                    this.serviceRepaints();
                } catch (Throwable error) {
                    //一次异常不能把整个游戏线程打死(表现就是画面卡住).
                    //打印 gameState 和堆栈, 并把状态切到 pendingGameState 继续跑.
                    if (loopErrorCount < 20) {
                        ++loopErrorCount;
                        System.out.println("!!! game loop error at gameState=" + gameState
                                + " pending=" + pendingGameState + " : " + error);
                        error.printStackTrace();
                    }
                }
                if (gameState != pendingGameState) {
                    gameState = pendingGameState;
                }
            }
            System.currentTimeMillis();
            long tt = System.currentTimeMillis() - t;
            if (tt < 60L) {
                try {
                    Thread.sleep(60L - tt);
                } catch (Exception exception) {
                }
                continue;
            }
            Thread.yield();
        }
        SoundManager.stopCurrentSound();
        Main.exitApp();
    }

    public static void changeState(byte state, boolean resetFrame) {
        prevGameState = gameState;
        if (resetFrame) {
            stateFrame = 0;
        }
        pendingGameState = state;
        instance.resetInputFlags();
    }

    private void resetInputFlags() {
        InputManager.onKeyRelease(-2);
        this.touchHitFlags &= 0xFFFFFFFE;
        InputManager.onKeyRelease(-5);
        this.touchHitFlags &= 0xFFFFFFFB;
        InputManager.onKeyRelease(-1);
        this.touchHitFlags &= 0xFFFFFFFD;
        InputManager.onKeyRelease(-7);
        this.touchHitFlags &= 0xFFFFFFF7;
        InputManager.onKeyRelease(49);
        this.touchHitFlags &= 0xFFFFFFEF;
        InputManager.onKeyRelease(51);
        this.touchHitFlags &= 0xFFFFFFDF;
    }

    private void loadOpenAnim() {
        this.spriteData4 = new SpriteData();
        int[] emptyArray = new int[]{};
        this.spriteData4.load(GameConfig.resourcePath + "open.dat", null, emptyArray);
        Image[] images = new Image[10];
        for (int i = 0; i < images.length; ++i) {
            images[i] = GameRenderer.loadPng(GameConfig.resourcePath + "open" + i);
            this.spriteData4.setImage(i, images[i]);
        }
        this.animator4 = new SpriteAnimator(this.spriteData4);
    }

    private void loadStoryAnim() {
        this.spriteData5 = new SpriteData();
        int[] emptyArray = new int[]{};
        this.spriteData5.load(GameConfig.resourcePath + "story.dat", null, emptyArray);
        Image[] images = new Image[4];
        for (int i = 0; i < images.length; ++i) {
            images[i] = GameRenderer.loadPng(GameConfig.resourcePath + "story_" + i);
            this.spriteData5.setImage(i, images[i]);
        }
        this.renderer5 = new SpriteAnimator(this.spriteData5);
        this.renderer5.setAction(0);
        this.renderer5.setDirection(0);
    }

    private void loadBigAnim() {
        this.spriteData6 = new SpriteData();
        int[] emptyArray = new int[]{};
        this.spriteData6.load(GameConfig.resourcePath + "big.dat", null, emptyArray);
        Image[] images = new Image[4];
        for (int i = 0; i < images.length; ++i) {
            images[i] = GameRenderer.loadPng(GameConfig.resourcePath + "big" + Player.characterIndex + "_" + i);
            this.spriteData6.setImage(i, images[i]);
        }
        this.renderer6 = new SpriteAnimator(this.spriteData6);
        this.renderer6.setDirection(0);
    }

    private void loadUnlockAnim() {
        this.spriteData7 = new SpriteData();
        int[] emptyArray = new int[]{};
        this.spriteData7.load(GameConfig.resourcePath + "unlock.dat", null, emptyArray);
        Image[] images = new Image[8];
        for (int i = 0; i < images.length; ++i) {
            images[i] = GameRenderer.loadPng(GameConfig.resourcePath + "unlock_" + i);
            this.spriteData7.setImage(i, images[i]);
        }
        this.renderer7 = new SpriteAnimator(this.spriteData7);
    }

    private void loadFireworksAnim() {
        this.resetFireworksPositions();
        for (int i = 0; i < this.spriteDatas.length; ++i) {
            this.spriteDatas[i] = new SpriteData();
            int[] emptyArray = new int[]{};
            this.spriteDatas[i].load(GameConfig.resourcePath + "fireworks.dat", null, emptyArray);
            Image[] images = new Image[1];
            for (int j = 0; j < images.length; ++j) {
                images[j] = GameRenderer.loadPng(GameConfig.resourcePath + "fireworks_" + GameRenderer.randomInt(0, 2));
                this.spriteDatas[i].setImage(j, images[j]);
            }
            this.renderers[i] = new SpriteAnimator(this.spriteDatas[i]);
            this.renderers[i].setAction(0);
            this.renderers[i].setNoLoop(false);
        }
    }

    private void resetFireworksPositions() {
        for (int i = 0; i < this.menuItemX.length; ++i) {
            this.menuItemX[i] = GameRenderer.randomInt(10, GameConfig.screenWidth - 10);
            this.menuItemY[i] = GameRenderer.randomInt(10, GameConfig.screenHeight - 30);
            this.menuItemW[i] = GameRenderer.randomInt(0, 20);
            this.menuItemSelected[i] = 0;
            if (this.renderers[i] == null) {
                continue;
            }
            this.renderers[i].setAction(0);
            this.renderers[i].setNoLoop(false);
        }
    }

    private void loadZoneAnim() {
        this.spriteData8 = new SpriteData();
        int[] emptyArray = new int[]{};
        this.spriteData8.load(GameConfig.resourcePath + "zone.dat", null, emptyArray);
        Image[] images = new Image[1];
        for (int i = 0; i < images.length; ++i) {
            images[i] = GameRenderer.loadPng(GameConfig.resourcePath + "zone");
            this.spriteData8.setImage(i, images[i]);
        }
        this.renderer8 = new SpriteAnimator(this.spriteData8);
        this.renderer8.setAction(0);
        this.renderer8.setNoLoop(false);
        if (this.imgZone0 == null) {
            this.imgZone0 = GameRenderer.loadPng(GameConfig.resourcePath + "zone0");
        }
        if (this.imgZone1 == null) {
            this.imgZone1 = GameRenderer.loadPng(GameConfig.resourcePath + "zone1");
        }
        if (this.imgZone2 == null) {
            this.imgZone2 = GameRenderer.loadPng(GameConfig.resourcePath + "zone2");
        }
        if (this.imgZone3 == null) {
            this.imgZone3 = GameRenderer.loadPng(GameConfig.resourcePath + "zone3");
        }
        if (this.imgZone4 == null) {
            this.imgZone4 = GameRenderer.loadPng(GameConfig.resourcePath + "zone4");
        }
    }

    private void unloadZoneAnim() {
        this.imgZone0 = null;
        this.imgZone1 = null;
        this.imgZone2 = null;
        this.imgZone3 = null;
        this.imgZone4 = null;
        if (this.spriteData8 != null) {
            this.spriteData8.advancePage();
        }
        this.spriteData8 = null;
        this.renderer8 = null;
    }

    private void unloadStageResources() {
        int i;
        imgBg2 = null;
        imgBg3 = null;
        imgBg4 = null;
        imgBg5 = null;
        imgBg6 = null;
        TileMap.tilesetImage = null;
        for (i = 10; i < 17; ++i) {
            GameCanvas.imgEffects[i] = null;
        }
        GameCanvas.imgEffects[0] = null;
        GameCanvas.imgEffects[1] = null;
        GameCanvas.imgEffects[2] = null;
        GameCanvas.imgEffects[7] = null;
        imgBossSprite = null;
        this.imgViewBg = null;
        this.imgMenuBg = null;
        this.imgDecor1 = null;
        imgPlayerSprite = null;
        imgBossSprite = null;
        for (i = 0; i < imgEffects.length; ++i) {
            GameCanvas.imgEffects[i] = null;
        }
        for (i = 0; i < projectiles.length; ++i) {
            GameCanvas.projectiles[i] = null;
        }
    }

    private void initRainDrops() {
        for (int i = 0; i < this.rainX.length; ++i) {
            this.rainX[i] = GameRenderer.randomInt(0, GameConfig.screenWidth);
            this.rainY[i] = GameRenderer.randomInt(0, (GameConfig.screenHeight << 2) / 5);
            this.rainFrame[i] = GameRenderer.randomInt(0, 2);
        }
    }

    private void loadStageEffects() {
        DataInputStream dis;
        if (imgPlayerSprite == null) {
            imgPlayerSprite = GameRenderer.loadPng(GameConfig.resourcePath + "7_1");
        }
        if (GameConfig.screenWidth == 128) {
            if (imgEffects[0] == null) {
                GameCanvas.imgEffects[0] = GameRenderer.loadPng(GameConfig.resourcePath + "6_0");
            }
            if (imgEffects[1] == null) {
                GameCanvas.imgEffects[1] = GameRenderer.loadPng(GameConfig.resourcePath + "6_1");
            }
            if (imgEffects[2] == null) {
                GameCanvas.imgEffects[2] = GameRenderer.loadPng(GameConfig.resourcePath + "6_2");
            }
        } else {
            switch (currentStage) {
                case 0:
                case 1: {
                    if (imgEffects[0] == null) {
                        GameCanvas.imgEffects[0] = GameRenderer.loadPng(GameConfig.resourcePath + "0_0");
                    }
                    if (imgEffects[1] == null) {
                        GameCanvas.imgEffects[1] = GameRenderer.loadPng(GameConfig.resourcePath + "0_1");
                    }
                    if (imgEffects[2] != null) {
                        break;
                    }
                    GameCanvas.imgEffects[2] = GameRenderer.loadPng(GameConfig.resourcePath + "0_2");
                    break;
                }
                case 2:
                case 3: {
                    if (imgEffects[0] == null) {
                        GameCanvas.imgEffects[0] = GameRenderer.loadPng(GameConfig.resourcePath + "1_0");
                    }
                    if (imgEffects[1] == null) {
                        GameCanvas.imgEffects[1] = GameRenderer.loadPng(GameConfig.resourcePath + "1_1");
                    }
                    if (imgEffects[2] != null) {
                        break;
                    }
                    GameCanvas.imgEffects[2] = GameRenderer.loadPng(GameConfig.resourcePath + "1_2");
                    break;
                }
                case 4:
                case 5: {
                    if (imgEffects[0] == null) {
                        GameCanvas.imgEffects[0] = GameRenderer.loadPng(GameConfig.resourcePath + "2_0");
                    }
                    if (imgEffects[1] == null) {
                        GameCanvas.imgEffects[1] = GameRenderer.loadPng(GameConfig.resourcePath + "2_1");
                    }
                    if (imgEffects[2] != null) {
                        break;
                    }
                    GameCanvas.imgEffects[2] = GameRenderer.loadPng(GameConfig.resourcePath + "2_2");
                    break;
                }
                case 6:
                case 7: {
                    if (imgEffects[0] == null) {
                        GameCanvas.imgEffects[0] = GameRenderer.loadPng(GameConfig.resourcePath + "3_0");
                    }
                    if (imgEffects[1] == null) {
                        GameCanvas.imgEffects[1] = GameRenderer.loadPng(GameConfig.resourcePath + "3_1");
                    }
                    if (imgEffects[2] != null) {
                        break;
                    }
                    GameCanvas.imgEffects[2] = GameRenderer.loadPng(GameConfig.resourcePath + "3_2");
                    break;
                }
                case 8:
                case 9: {
                    if (imgEffects[0] == null) {
                        GameCanvas.imgEffects[0] = GameRenderer.loadPng(GameConfig.resourcePath + "4_0");
                    }
                    if (imgEffects[1] == null) {
                        GameCanvas.imgEffects[1] = GameRenderer.loadPng(GameConfig.resourcePath + "4_1");
                    }
                    if (imgEffects[2] != null) {
                        break;
                    }
                    GameCanvas.imgEffects[2] = GameRenderer.loadPng(GameConfig.resourcePath + "4_2");
                    break;
                }
                case 10:
                case 11: {
                    if (imgEffects[0] == null) {
                        GameCanvas.imgEffects[0] = GameRenderer.loadPng(GameConfig.resourcePath + "5_0");
                    }
                    if (imgEffects[1] == null) {
                        GameCanvas.imgEffects[1] = GameRenderer.loadPng(GameConfig.resourcePath + "5_1");
                    }
                    if (imgEffects[2] != null) {
                        break;
                    }
                    GameCanvas.imgEffects[2] = GameRenderer.loadPng(GameConfig.resourcePath + "5_2");
                    break;
                }
                case 12:
                case 13:
                case 14:
                case 15: {
                    if (imgEffects[0] == null) {
                        GameCanvas.imgEffects[0] = GameRenderer.loadPng(GameConfig.resourcePath + "6_0");
                    }
                    if (imgEffects[1] == null) {
                        GameCanvas.imgEffects[1] = GameRenderer.loadPng(GameConfig.resourcePath + "6_1");
                    }
                    if (imgEffects[2] != null) {
                        break;
                    }
                    GameCanvas.imgEffects[2] = GameRenderer.loadPng(GameConfig.resourcePath + "6_2");
                }
            }
        }
        if (imgEffects[3] == null) {
            GameCanvas.imgEffects[3] = GameRenderer.loadPng(GameConfig.resourcePath + "3");
        }
        if (imgEffects[4] == null) {
            GameCanvas.imgEffects[4] = GameRenderer.loadPng(GameConfig.resourcePath + "4");
        }
        if (imgEffects[5] == null) {
            GameCanvas.imgEffects[5] = GameRenderer.loadPng(GameConfig.resourcePath + "5");
        }
        if (GameConfig.screenWidth == 128 || GameConfig.screenWidth == 176 || GameConfig.screenWidth == 208) {
            if (imgEffects[6] == null) {
                GameCanvas.imgEffects[6] = GameRenderer.loadPng(GameConfig.resourcePath + "6");
            }
        } else if (GameConfig.screenWidth == 240 || GameConfig.screenWidth == 320 || GameConfig.screenWidth == 360) {
            if (this.spriteData3 != null) {
                this.spriteData3.advancePage();
                this.spriteData3 = null;
            }
            this.spriteData3 = new SpriteData();
            int[] loadResult = new int[]{};
            this.spriteData3.load(GameConfig.resourcePath + "flag.dat", null, loadResult);
            Image[] imageArray = new Image[1];
            // objectArray = imageArray; -- renamed to use imageArray directly
            imageArray[0] = GameRenderer.loadPng(GameConfig.resourcePath + "6");
            this.spriteData3.setImage(0, imageArray[0]);
            // 360/240/320 宽下 Projectile.draw() 的 case 6 直接切 6.png 的飘动帧，
            // 不再走 drawParticles，所以这里必须把同一张贴图交给 imgEffects[6]。
            // 原移植只在 128/176/208 分支加载它，导致 360 宽下 sprite 为 null、旗子完全不画。
            // Godot 版在 Level.LoadStage 里无条件加载 imgEffects[6]，行为与此一致。
            if (imgEffects[6] == null) {
                GameCanvas.imgEffects[6] = imageArray[0];
            }
            renderer = new SpriteAnimator(this.spriteData3);
        }
        GameCanvas.imgEffects[7] = null;
        if (GameConfig.screenWidth == 128) {
            GameCanvas.imgEffects[7] = GameRenderer.loadPng(GameConfig.resourcePath + "7a");
        } else {
            switch (currentStage) {
                case 0:
                case 1:
                case 2:
                case 3: {
                    GameCanvas.imgEffects[7] = GameRenderer.loadPng(GameConfig.resourcePath + "7b");
                    break;
                }
                case 10:
                case 11: {
                    GameCanvas.imgEffects[7] = GameRenderer.loadPng(GameConfig.resourcePath + "7c");
                    break;
                }
                case 12:
                case 13: {
                    GameCanvas.imgEffects[7] = GameRenderer.loadPng(GameConfig.resourcePath + "7d");
                    break;
                }
                case 14:
                case 15: {
                    GameCanvas.imgEffects[7] = GameRenderer.loadPng(GameConfig.resourcePath + "7e");
                    break;
                }
                default: {
                    GameCanvas.imgEffects[7] = GameRenderer.loadPng(GameConfig.resourcePath + "7a");
                }
            }
        }
        if (imgEffects[8] == null) {
            GameCanvas.imgEffects[8] = GameRenderer.loadPng(GameConfig.resourcePath + "8");
        }
        if (imgEffects[9] == null) {
            GameCanvas.imgEffects[9] = GameRenderer.loadPng(GameConfig.resourcePath + "9");
        }
        if (imgBossSprite == null) {
            switch (currentStage) {
                case 0:
                case 1:
                case 2:
                case 3: {
                    imgBossSprite = GameRenderer.loadPng(GameConfig.resourcePath + "7bb");
                    break;
                }
                case 10:
                case 11: {
                    imgBossSprite = GameRenderer.loadPng(GameConfig.resourcePath + "7cc");
                    break;
                }
                case 12:
                case 13: {
                    imgBossSprite = GameRenderer.loadPng(GameConfig.resourcePath + "7dd");
                    break;
                }
                case 14:
                case 15: {
                    imgBossSprite = GameRenderer.loadPng(GameConfig.resourcePath + "7ee");
                    break;
                }
                default: {
                    imgBossSprite = GameRenderer.loadPng(GameConfig.resourcePath + "7aa");
                }
            }
        }
        switch (currentStage) {
            case 0:
            case 1: {
                GameCanvas.imgEffects[10] = null;
                GameCanvas.imgEffects[10] = GameRenderer.loadPng(GameConfig.resourcePath + "e0");
                break;
            }
            case 2:
            case 3: {
                GameCanvas.imgEffects[11] = null;
                if (GameConfig.screenWidth == 128) {
                    GameCanvas.imgEffects[11] = GameRenderer.loadPng(GameConfig.resourcePath + "e0");
                    break;
                }
                GameCanvas.imgEffects[11] = GameRenderer.loadPng(GameConfig.resourcePath + "e1");
                break;
            }
            case 4:
            case 5: {
                GameCanvas.imgEffects[12] = null;
                GameCanvas.imgEffects[12] = GameRenderer.loadPng(GameConfig.resourcePath + "e2");
                break;
            }
            case 6:
            case 7: {
                GameCanvas.imgEffects[13] = null;
                GameCanvas.imgEffects[13] = GameRenderer.loadPng(GameConfig.resourcePath + "e3");
                break;
            }
            case 8:
            case 9: {
                GameCanvas.imgEffects[14] = null;
                GameCanvas.imgEffects[14] = GameRenderer.loadPng(GameConfig.resourcePath + "e4");
                break;
            }
            case 10:
            case 11: {
                GameCanvas.imgEffects[15] = null;
                GameCanvas.imgEffects[15] = GameRenderer.loadPng(GameConfig.resourcePath + "e5");
                break;
            }
            case 12:
            case 13: {
                GameCanvas.imgEffects[16] = null;
                GameCanvas.imgEffects[16] = GameRenderer.loadPng(GameConfig.resourcePath + "e6");
                break;
            }
            case 14:
            case 15: {
                GameCanvas.imgEffects[11] = null;
                GameCanvas.imgEffects[11] = GameConfig.screenWidth == 128 ? GameRenderer.loadPng(GameConfig.resourcePath + "e0") : GameRenderer.loadPng(GameConfig.resourcePath + "e1");
            }
        }
        GameCanvas.imgEffects[17] = null;
        if (imgEffects[17] == null && currentStage % 2 == 0 && GameConfig.screenWidth != 128) {
            GameCanvas.imgEffects[17] = GameRenderer.loadPng(GameConfig.resourcePath + "flower");
        }
        if (imgEffects[18] == null) {
            GameCanvas.imgEffects[18] = GameRenderer.loadPng(GameConfig.resourcePath + "warn");
        }
        dis = new DataInputStream(getClass().getResourceAsStream(GameConfig.resourcePath + "enemy_" + currentStage + ".bin"));
        try {
            int n2;
            int count = dis.readInt();
            for (int i = 0; i < projectiles.length; ++i) {
                GameCanvas.projectiles[i] = null;
            }
            for (int i = 0; i < count; ++i) {
                short x = dis.readShort();
                short y = dis.readShort();
                byte type = dis.readByte();
                short speed = dis.readShort();
                GameCanvas.projectiles[i] = new Projectile(x, y, type, speed, imgEffects[type]);
            }
            dis.close();
            return;
        } catch (IOException e) {
            e.printStackTrace();
            return;
        }
    }

    private static Projectile findProjectileByTargetX(int targetX) {
        for (int i = 0; i < projectiles.length; ++i) {
            if (projectiles[i] == null || GameCanvas.projectiles[i].targetX != targetX) {
                continue;
            }
            return projectiles[i];
        }
        return null;
    }

    public static int[][] getNearestPlatformPositions() {
        int[][] result = new int[2][2];
        result[0][0] = -1;
        result[0][1] = -1;
        result[1][0] = -1;
        result[1][1] = -1;
        if (currentProjectile != null) {
            for (int i = 0; i < projectiles.length; ++i) {
                if (projectiles[i] == null || GameCanvas.projectiles[i].worldY >= GameCanvas.currentProjectile.worldY) {
                    continue;
                }
                if (result[0][0] == -1 && result[0][1] == -1) {
                    result[0][0] = GameCanvas.projectiles[i].worldX + 4;
                    result[0][1] = GameCanvas.projectiles[i].worldY - (GameConfig.projectileSizes[16][1] << 7) / GameConfig.screenHeight;
                    continue;
                }
                if (result[1][0] != -1 || result[1][1] != -1) {
                    continue;
                }
                result[1][0] = GameCanvas.projectiles[i].worldX + 4;
                result[1][1] = GameCanvas.projectiles[i].worldY - (GameConfig.projectileSizes[16][1] << 7) / GameConfig.screenHeight;
            }
            return result;
        }
        return null;
    }

    private static void checkCheatCode() {
        if (cheatCodeProgress == 0 && InputManager.keyStates[8] == 1) {
            cheatCodeProgress = (short) (cheatCodeProgress | 1);
        }
        if (cheatCodeProgress == 1 && InputManager.keyStates[9] == 1) {
            cheatCodeProgress = (short) (cheatCodeProgress | 2);
        }
        if (cheatCodeProgress == 3 && InputManager.keyStates[3] == 1) {
            cheatCodeProgress = (short) (cheatCodeProgress | 4);
        }
        if (cheatCodeProgress == 7 && InputManager.keyStates[0] == 1) {
            cheatCodeProgress = (short) (cheatCodeProgress | 8);
        }
        if (cheatCodeProgress == 15 && InputManager.keyStates[8] == 1) {
            cheatCodeProgress = (short) (cheatCodeProgress | 0x10);
        }
        if (cheatCodeProgress == 31 && InputManager.keyStates[3] == 1) {
            cheatCodeProgress = (short) (cheatCodeProgress | 0x20);
        }
        if (cheatCodeProgress == 63 && InputManager.keyStates[0] == 1) {
            cheatCodeProgress = (short) (cheatCodeProgress | 0x40);
        }
        if (cheatCodeProgress == 127) {
            for (int i = 0; i < GameConfig.levelUnlockFlags.length - 3; ++i) {
                if (GameConfig.levelUnlockFlags[i] == -1) {
                    continue;
                }
                GameConfig.levelUnlockFlags[i] = 2;
            }
            GameConfig.isSoundEnabled = true;
        }
        if (cheatCodeProgress == 127 && InputManager.keyStates[7] == 1) {
            cheatCodeProgress = (short) (cheatCodeProgress | 0x80);
        }
        if (cheatCodeProgress == 255 && InputManager.keyStates[9] == 1) {
            cheatCodeProgress = (short) (cheatCodeProgress | 0x100);
        }
        if (cheatCodeProgress == 511 && InputManager.keyStates[11] == 1) {
            cheatCodeProgress = (short) (cheatCodeProgress | 0x200);
        }
        if (cheatCodeProgress == 1023 && InputManager.keyStates[4] == 1) {
            cheatCodeProgress = (short) (cheatCodeProgress | 0x400);
        }
    }

    private void updateLevelSelect() {
        if (++stateFrame == 1) {
            this.levelPageIdx = 0;
        }
        GameRenderer.setControlIndices(-1, 3);
        this.animateSlideIn();
        if (this.isTransitioning) {
            int n2;
            if (InputManager.keyStates[2] == 1) {
                for (n2 = this.levelPageIdx; n2 > 0; --n2) {
                    if (GameConfig.levelUnlockFlags[n2 - 1 << 1] == -1) {
                        continue;
                    }
                    this.levelPageIdx = (byte) (n2 - 1);
                    break;
                }
            }
            if (InputManager.keyStates[3] == 1) {
                for (n2 = this.levelPageIdx; n2 < GameConfig.levelScores.length / 2 - 1; ++n2) {
                    if (GameConfig.levelUnlockFlags[n2 + 1 << 1] == -1) {
                        continue;
                    }
                    this.levelPageIdx = (byte) (n2 + 1);
                    break;
                }
            }
            if (InputManager.keyStates[5] == 1) {
                GameCanvas.changeState((byte) 9, true);
            }
        }
        this.soundManager.playSound(GameConfig.soundIds[13], -1);
    }

    private void updateCharSelect() {
        if (++stateFrame == 1) {
            this.currentMenuIdx = this.hoveredMenuIdx = 0;
            if (this.imgMenuItem == null) {
                this.imgMenuItem = GameRenderer.loadPng(GameConfig.resourcePath + "p3");
            }
            if (this.animator4 == null) {
                this.loadOpenAnim();
            }
            // 主菜单(state 9)用的是 action0/direction1(只有 8 帧)，这里必须切回
            // direction0(29 帧)，否则下面的 resetFrame(12) 越界，draw() 直接 return、背景空白。
            this.animator4.setAction(0);
            this.animator4.setDirection(0);
            this.animator4.resetFrame(2);
            this.animator4.setNoLoop(false);
            this.animator4.resetFrame(12);
        }
        GameRenderer.setControlIndices(0, 3);
        this.animateSlideIn();
        if (this.isTransitioning) {
            int n2;
            if (InputManager.keyStates[0] == 1) {
                for (n2 = this.hoveredMenuIdx - 1; n2 >= 0; --n2) {
                    if (GameConfig.tutorialFlags[n2] != 1) {
                        continue;
                    }
                    this.currentMenuIdx = this.hoveredMenuIdx = (byte) n2;
                    break;
                }
            }
            if (InputManager.keyStates[1] == 1) {
                for (n2 = this.hoveredMenuIdx + 1; n2 < GameConfig.tutorialFlags.length; ++n2) {
                    if (n2 >= GameConfig.tutorialFlags.length || GameConfig.tutorialFlags[n2] != 1) {
                        continue;
                    }
                    this.currentMenuIdx = this.hoveredMenuIdx = (byte) n2;
                    break;
                }
            }
            if (InputManager.keyStates[4] == 1 || InputManager.keyStates[6] == 1) {
                Player.spriteImage = null;
                Player.spriteImage = GameRenderer.loadPng(GameConfig.resourcePath + "c" + this.hoveredMenuIdx);
                Player.characterIndex = this.hoveredMenuIdx;
                currentStage = 0;
                GameCanvas.changeState((byte) 11, true);
            }
            if (InputManager.keyStates[5] == 1) {
                GameCanvas.changeState((byte) 9, true);
            }
        }
        this.soundManager.playSound(GameConfig.soundIds[13], -1);
    }

    private void updateStageSelect() {
        GameRenderer.setControlIndices(0, 3);
        if (++stateFrame == 1) {
            this.imgMenuItem = null;
            if (this.spriteData7 != null) {
                this.spriteData7.advancePage();
                this.spriteData7 = null;
            }
            this.renderer7 = null;
            if (this.spriteData1 != null) {
                this.spriteData1.advancePage();
                this.spriteData1 = null;
            }
            renderer2 = null;
            this.unloadStageResources();
            Player.currentLevel = (short) -1;
            this.releaseAllBosses();
            this.imgSettingsBg = null;
            this.imgHelpBg = null;
            this.loadZoneAnim();
            this.currentMenuIdx = this.hoveredMenuIdx = 0;
            if (prevGameState == 21 || prevGameState == 35 || prevGameState == 36 || prevGameState == 45 || prevGameState == 56 || prevGameState == 84 || prevGameState == 85) {
                for (int i2 = currentStage + 1; i2 < GameConfig.levelUnlockFlags.length; ++i2) {
                    if (GameConfig.levelUnlockFlags[i2] == -1 || GameConfig.levelUnlockFlags[i2] <= 0) {
                        continue;
                    }
                    this.currentMenuIdx = this.hoveredMenuIdx = (byte) i2;
                    break;
                }
            }
            System.gc();
        } else {
            int n2;
            if (InputManager.keyStates[0] == 1) {
                for (n2 = this.hoveredMenuIdx - 2; n2 >= 0; n2 -= 2) {
                    if (this.hoveredMenuIdx - 2 < 0 || GameConfig.levelUnlockFlags[n2] == -1 || GameConfig.levelUnlockFlags[n2] <= 0) {
                        continue;
                    }
                    this.currentMenuIdx = this.hoveredMenuIdx = (byte) n2;
                    break;
                }
            }
            if (InputManager.keyStates[1] == 1) {
                for (n2 = this.hoveredMenuIdx + 2; n2 < GameConfig.levelUnlockFlags.length; n2 += 2) {
                    if (this.hoveredMenuIdx + 2 >= GameConfig.levelUnlockFlags.length || GameConfig.levelUnlockFlags[n2] == -1 || GameConfig.levelUnlockFlags[n2] <= 0) {
                        continue;
                    }
                    this.currentMenuIdx = this.hoveredMenuIdx = (byte) n2;
                    break;
                }
            }
            if (InputManager.keyStates[2] == 1) {
                for (n2 = this.hoveredMenuIdx - 1; n2 >= 0; --n2) {
                    if (this.hoveredMenuIdx - 1 < 0 || GameConfig.levelUnlockFlags[n2] == -1 || GameConfig.levelUnlockFlags[n2] <= 0) {
                        continue;
                    }
                    this.currentMenuIdx = this.hoveredMenuIdx = (byte) n2;
                    break;
                }
            }
            if (InputManager.keyStates[3] == 1) {
                for (n2 = this.hoveredMenuIdx + 1; n2 < GameConfig.levelUnlockFlags.length; ++n2) {
                    if (this.hoveredMenuIdx + 1 >= GameConfig.levelUnlockFlags.length || GameConfig.levelUnlockFlags[n2] == -1 || GameConfig.levelUnlockFlags[n2] <= 0) {
                        continue;
                    }
                    this.currentMenuIdx = this.hoveredMenuIdx = (byte) n2;
                    break;
                }
            }
            if (InputManager.keyStates[4] == 1 || InputManager.keyStates[6] == 1) {
                currentStage = this.hoveredMenuIdx;
                if (GameCanvas.REQUIRE_MEDALS_FOR_FINAL_STAGE && GameCanvas.getUnlockProgress() == 1 && currentStage == GameConfig.levelUnlockFlags.length - 2) {
                    GameCanvas.changeState((byte) 46, true);
                } else if (currentStage % 2 == 0) {
                    GameCanvas.changeState((byte) 12, true);
                } else {
                    isIntroComplete = false;
                    GameCanvas.changeState((byte) 13, true);
                }
            }
            if (InputManager.keyStates[5] == 1) {
                GameCanvas.changeState((byte) 10, true);
            }
        }
        this.soundManager.playSound(GameConfig.soundIds[13], -1);
    }

    private void playStageBgm() {
        if (Player.currentState == 12) {
            this.soundManager.playSound(GameConfig.soundIds[21], 1);
            return;
        }
        if (Player.powerUpTimer > 0 && GameConfig.soundIds[20] != -1) {
            this.soundManager.playSound(GameConfig.soundIds[20], -1);
            return;
        }
        switch (currentStage) {
            case 0:
            case 1: {
                this.soundManager.playSound(GameConfig.soundIds[0], -1);
                return;
            }
            case 2:
            case 3: {
                this.soundManager.playSound(GameConfig.soundIds[1], -1);
                return;
            }
            case 4:
            case 5: {
                this.soundManager.playSound(GameConfig.soundIds[2], -1);
                return;
            }
            case 6:
            case 7: {
                this.soundManager.playSound(GameConfig.soundIds[3], -1);
                return;
            }
            case 8:
            case 9: {
                this.soundManager.playSound(GameConfig.soundIds[4], -1);
                return;
            }
            case 10:
            case 11: {
                this.soundManager.playSound(GameConfig.soundIds[5], -1);
                return;
            }
            case 12:
            case 13: {
                this.soundManager.playSound(GameConfig.soundIds[6], -1);
                return;
            }
            case 14:
            case 15: {
                this.soundManager.playSound(GameConfig.soundIds[7], -1);
            }
        }
    }

    private void releaseAllBosses() {
        if (this.boss0Wolf != null) {
            Boss0beeKing boss = this.boss0Wolf;
            System.out.println("release boss  0 ");
            for (int i = 0; i < boss.images.length; ++i) {
                boss.images[i] = null;
            }
            boss.tileMap.advancePage();
            boss.tileMap = null;
            boss.renderer = null;
            this.boss0Wolf = null;
        }
        if (this.boss1Frog != null) {
            this.boss1Frog.advanceStory();
            this.boss1Frog = null;
        }
        if (this.boss2DarkMage != null) {
            this.boss2DarkMage.advanceStory();
            this.boss2DarkMage = null;
        }
        if (this.boss3BeeKing != null) {
            this.boss3BeeKing.advanceStory();
            this.boss3BeeKing = null;
        }
        if (this.boss4Xiaosage != null) {
            this.boss4Xiaosage.advanceStory();
            this.boss4Xiaosage = null;
        }
        if (this.boss5DeepSea != null) {
            this.boss5DeepSea.advanceStory();
            this.boss5DeepSea = null;
        }
        if (this.boss6DesertKing != null) {
            this.boss6DesertKing.advanceStory();
            this.boss6DesertKing = null;
        }
        if (this.boss7ChickenClaw != null) {
            this.boss7ChickenClaw.advanceStory();
            this.boss7ChickenClaw = null;
        }
    }

    private void updateHelpScreen() {
        this.animateSlideIn();
        if (++stateFrame == 1) {
            GameRenderer.resetScroll();
            return;
        }
        if (this.isTransitioning) {
            if (InputManager.keyStates[0] == 1) {
                GameRenderer.scrollUp();
            }
            if (InputManager.keyStates[1] == 1) {
                GameRenderer.scrollDown();
            }
            if (GameRenderer.isScrollAtEnd()) {
                GameRenderer.setControlIndices(0, 3);
                if (InputManager.keyStates[6] == 1) {
                    GameCanvas.changeState((byte) 55, true);
                }
            } else {
                GameRenderer.setControlIndices(-1, 3);
            }
            if (InputManager.keyStates[5] == 1) {
                GameCanvas.changeState((byte) 32, true);
            }
        }
    }

    private void updateSmsBuyGame0() {
        GameRenderer.setControlIndices(-1, -1);
        this.slideOffset = 0;
        if (++stateFrame == 1) {
            GameRenderer.resetScroll();
            SmsSender.SmsSender("buy game 0", GameConfig.smsNumber);
            return;
        }
        if (stateFrame == 2) {
            InputManager.reset();
            SmsSender.sendAsync();
            return;
        }
        if (SmsSender.getSendStatus() == 0) {
            GameCanvas.changeState((byte) 58, true);
            return;
        }
        if (SmsSender.getSendStatus() == 1) {
            GameConfig.collectibleFlags[0] = 1;
            this.saveEndingFlags();
        }
    }

    private void updateSmsBuyGame1() {
        GameRenderer.setControlIndices(-1, -1);
        this.slideOffset = 0;
        if (++stateFrame == 1) {
            GameRenderer.resetScroll();
            SmsSender.SmsSender("buy game 1", GameConfig.smsNumber);
            return;
        }
        if (stateFrame == 2) {
            InputManager.reset();
            SmsSender.sendAsync();
            return;
        }
        if (SmsSender.getSendStatus() == 0) {
            GameCanvas.changeState((byte) 58, true);
            return;
        }
        if (SmsSender.getSendStatus() == 1) {
            GameCanvas.changeState((byte) 56, true);
        }
    }

    private void updateSmsRevive() {
        GameRenderer.setControlIndices(-1, -1);
        this.slideOffset = 0;
        if (++stateFrame == 1) {
            GameRenderer.resetScroll();
            SmsSender.SmsSender("revive", GameConfig.smsNumber);
            return;
        }
        if (stateFrame == 2) {
            InputManager.reset();
            SmsSender.sendAsync();
            return;
        }
        if (SmsSender.getSendStatus() == 0) {
            GameCanvas.changeState((byte) 58, true);
            return;
        }
        if (SmsSender.getSendStatus() == 1) {
            GameCanvas.changeState((byte) 57, true);
        }
    }

    private void updateUnlockAll() {
        GameRenderer.setControlIndices(0, -1);
        this.slideOffset = 0;
        if (++stateFrame == 1) {
            GameRenderer.resetScroll();
            GameConfig.collectibleFlags[0] = 1;
            GameConfig.collectibleFlags[1] = 1;
            this.saveEndingFlags();
        }
    }

    private void updateRetryConfirm() {
        GameRenderer.setControlIndices(0, -1);
        this.slideOffset = 0;
        if (++stateFrame == 1) {
            GameRenderer.resetScroll();
            return;
        }
        if (InputManager.keyStates[6] == 1) {
            Player.currentLevel = (short) (Player.currentLevel - 1);
            if (currentStage % 2 == 0) {
                if (Player.currentLevel < -2) {
                    Player.currentLevel = (short) -2;
                }
            } else if (Player.currentLevel < -3) {
                Player.currentLevel = (short) -3;
            }
            isIntroComplete = true;
            Player.lives = (short) 3;
            GameCanvas.changeState((byte) 13, true);
        }
    }

    private void updateQuitConfirm() {
        GameRenderer.setControlIndices(0, -1);
        this.slideOffset = 0;
        if (++stateFrame == 1) {
            GameRenderer.resetScroll();
            return;
        }
        if (InputManager.keyStates[6] == 1) {
            switch (this.selectedMenuIdx) {
                case 0: {
                    GameCanvas.changeState((byte) 8, true);
                    return;
                }
                case 1: {
                    GameCanvas.changeState((byte) 8, true);
                    return;
                }
                case 2: {
                    GameCanvas.changeState((byte) 8, true);
                }
            }
        }
    }

    private void updatePauseMenu() {
        if (++stateFrame == 1) {
            this.currentMenuIdx = this.hoveredMenuIdx = 0;
        }
        GameRenderer.setControlIndices(0, 3);
        this.animateSlideIn();
        if (this.isTransitioning) {
            this.navigateMenu(GameConfig.pauseMenuItems.length);
            if (InputManager.keyStates[4] == 1 || InputManager.keyStates[6] == 1) {
                switch (this.hoveredMenuIdx) {
                    case 0: {
                        GameCanvas.changeState(nextStage, false);
                        break;
                    }
                    case 1: {
                        Player.resetLives();
                        isIntroComplete = false;
                        GameCanvas.changeState((byte) 13, true);
                        break;
                    }
                    case 2: {
                        if (++SoundManager.volumeLevel > 3) {
                            SoundManager.volumeLevel = 0;
                        }
                        GameCanvas.saveOptions();
                        break;
                    }
                    case 3: {
                        GameConfig.bossDefeatFlags[0] = (byte) ((GameConfig.bossDefeatFlags[0] + 1) % 2);
                        GameCanvas.saveOptions();
                        break;
                    }
                    case 4: {
                        this.transitionPhase = 1;
                        GameCanvas.changeState((byte) 27, true);
                        break;
                    }
                    case 5: {
                        //暂停菜单选"主菜单": 直接回主菜单, 不再走那个"回主菜单/是否确定?"的确认弹窗
                        //(该弹窗的绘制/状态衔接在原版里也不一致, 直接跳过更省事)
                        SoundManager.stopCurrentSound();
                        GameCanvas.changeState((byte) 9, true);
                    }
                }
            } else if (InputManager.keyStates[5] == 1) {
                GameCanvas.changeState(nextStage, false);
            }
        }
        SoundManager.stopCurrentSound();
    }

    private void updateGameOverMenu() {
        if (++stateFrame == 1) {
            this.currentMenuIdx = this.hoveredMenuIdx = 1;
        }
        GameRenderer.setControlIndices(0, 3);
        this.animateSlideIn();
        if (this.isTransitioning) {
            this.navigateMenu(2);
            if (InputManager.keyStates[4] == 1 || InputManager.keyStates[6] == 1) {
                switch (this.hoveredMenuIdx) {
                    case 0: {
                        GameCanvas.changeState((byte) 9, true);
                        break;
                    }
                    case 1: {
                        GameCanvas.changeState((byte) 16, true);
                    }
                }
            }
            if (InputManager.keyStates[5] == 1) {
                GameCanvas.changeState((byte) 16, true);
            }
        }
    }

    private void updateStageComplete() {
        if (++stateFrame == 1) {
            this.flashTimer = 0;
            Player.totalScore = Player.scoreMultiplier - (Player.extraLifeThreshold - Player.currentStageScore) * 100;
            if (Player.totalScore < 0) {
                Player.totalScore = 0;
            }
            if ((Player.displayScore = Player.comboCount + Player.totalMedals * 100 + Player.totalScore) > GameConfig.levelScores[currentStage]) {
                GameConfig.levelScores[GameCanvas.currentStage] = Player.displayScore;
            }
            Player.comboScore = 0;
            for (int i2 = 0; i2 < GameConfig.levelScores.length; ++i2) {
                Player.comboScore += GameConfig.levelScores[i2];
            }
            this.saveScores();
            if (Player.totalMedals >= 50) {
                GameConfig.levelUnlockFlags[GameCanvas.currentStage] = 2;
            }

            int n2 = currentStage + 1;
            while (n2 < GameConfig.levelUnlockFlags.length) {
                if (n2 >= GameConfig.levelUnlockFlags.length) {
                    continue;
                }
                if (GameConfig.levelUnlockFlags[n2] == -1) {
                    ++n2;
                    continue;
                }
                if (GameConfig.levelUnlockFlags[n2] != 0) {
                    break;
                }
                GameConfig.levelUnlockFlags[n2] = 1;
                break;
            }
            saveGameFlags();
        } else {
            ++this.flashTimer;
            if (InputManager.keyStates[4] == 1) {
                GameCanvas.changeState((byte) 21, true);
            }
        }

        switch (Player.characterIndex) {
            case 0: {
                soundManager.playSound(GameConfig.soundIds[16], 1);
                return;
            }
            case 1: {
                soundManager.playSound(GameConfig.soundIds[17], 1);
                return;
            }
            case 2: {
                soundManager.playSound(GameConfig.soundIds[18], 1);
                return;
            }
            case 3: {
                soundManager.playSound(GameConfig.soundIds[19], 1);
            }
        }
    }

    private void updateBossStage() {
        GameRenderer.setControlIndices(-1, 1);
        nextStage = (byte) 18;
        if (++stateFrame > 20) {
            this.isFirstPlay = false;
        }
        if (isGameRunning) {
            if (++stateTimer > 24) {
                isGameRunning = false;
            }
            touchX = GameRenderer.randomInt(1, 3);
            touchY = GameRenderer.randomInt(1, 3);
            if (GameRenderer.randomInt(0, 1) == 0) {
                touchX = -touchX;
            }
            if (GameRenderer.randomInt(0, 1) == 0) {
                touchY = -touchY;
            }
        } else {
            touchX = 0;
            touchY = 0;
        }
        if (stateFrame != 1) {
            if (isScrolling) {
                ++this.gameSubState;
            }
            if (this.gameSubState > 20) {
                GameCanvas.changeState((byte) 17, true);
            }
            if (frameCounter % 16 == 0) {
                --Player.currentStageScore;
            }
            if (Player.currentStageScore <= 0) {
                GameCanvas.changeState((byte) 19, true);
                Player.currentStageScore = 0;
                Player.stateTimer = 0;
                Player.nextState = (short) 12;
            }
            Player.update();
            GameCanvas.updateAllProjectiles();
            switch (currentStage) {
                case 1: {
                    this.boss0Wolf.update();
                    break;
                }
                case 3: {
                    this.boss1Frog.update();
                    break;
                }
                case 5: {
                    this.boss2DarkMage.update();
                    break;
                }
                case 7: {
                    this.boss3BeeKing.update();
                    break;
                }
                case 9: {
                    this.boss4Xiaosage.update();
                    break;
                }
                case 11: {
                    this.boss5DeepSea.update();
                    break;
                }
                case 13: {
                    this.boss6DesertKing.update();
                    break;
                }
                case 15: {
                    this.boss7ChickenClaw.update();
                }
            }
            if (InputManager.keyStates[5] == 1) {
                GameCanvas.changeState((byte) 16, true);
            }
        }
        GameCanvas.updateCameraScroll();
        this.soundManager.playSound(GameConfig.soundIds[9], -1);
    }

    private void updateNormalStage() {
        if (++stateFrame != 1) {
            Player.update();
            this.playStageBgm();
        }
    }

    private void updateDeathScreen() {
        if (++stateFrame == 1) {
            if (animator3 != null) {
                animator3.setDirection(0);
                animator3.setNoLoop(true);
            }
        } else if (animator3 != null && animator3.isFinished() || Player.currentStageScore <= 0 && (InputManager.keyStates[4] == 1 || InputManager.keyStates[6] == 1)) {
            if (Player.lives > 0) {
                isIntroComplete = false;
                GameCanvas.changeState((byte) 13, true);
            } else {
                this.selectedMenuIdx = 1;
                GameCanvas.changeState((byte) 32, true);
            }
        }
        if (animator3 != null) {
            animator3.tick();
        }
        GameRenderer.setControlIndices(0, -1);
    }

    private void updateRetryMenu() {
        if (++stateFrame == 1) {
            this.currentMenuIdx = this.hoveredMenuIdx = 0;
        }
        GameRenderer.setControlIndices(0, -1);
        this.animateSlideIn();
        if (this.isTransitioning) {
            this.navigateMenu(2);
            if (InputManager.keyStates[4] == 1 || InputManager.keyStates[6] == 1) {
                switch (this.hoveredMenuIdx) {
                    case 0: {
                        Player.resetLives();
                        isIntroComplete = false;
                        GameCanvas.changeState((byte) 13, true);
                        return;
                    }
                    case 1: {
                        GameCanvas.changeState((byte) 9, true);
                    }
                }
            }
        }
    }

    private void updateScoreScreen() {
        GameRenderer.setControlIndices(0, -1);
        this.animateSlideIn();
        if (++stateFrame == 1) {
            Player.comboMultiplier = Player.scoreMultiplier;
        }
        if (this.isTransitioning) {
            if (Player.comboMultiplier > Player.totalScore) {
                Player.comboMultiplier -= 100;
            }
            if (Player.stageMedals < Player.totalMedals) {
                Player.stageMedals = (short) (Player.stageMedals + 1);
            }
            if (Player.comboMultiplier == Player.totalScore && Player.stageMedals == Player.totalMedals) {
                if (InputManager.keyStates[4] == 1 || InputManager.keyStates[6] == 1) {
                    if (currentStage == 0 && GameConfig.itemFlags[4] == 0) {
                        GameConfig.itemFlags[4] = 1;
                        GameCanvas.saveOptions();
                        GameCanvas.changeState((byte) 45, true);
                        return;
                    }
                    if (currentStage == 1 && GameConfig.tutorialFlags[1] == 0) {
                        GameCanvas.changeState((byte) 35, true);
                        GameConfig.tutorialFlags[1] = 1;
                        return;
                    }
                    if (currentStage == 7 && GameConfig.tutorialFlags[2] == 0) {
                        GameCanvas.changeState((byte) 35, true);
                        GameConfig.tutorialFlags[2] = 1;
                        return;
                    }
                    if (currentStage == 13 && GameConfig.tutorialFlags[3] == 0) {
                        GameCanvas.changeState((byte) 35, true);
                        GameConfig.tutorialFlags[3] = 1;
                        return;
                    }
                    this.advanceToNextStage();
                    return;
                }
            } else if (InputManager.keyStates[4] == 1 || InputManager.keyStates[6] == 1) {
                Player.comboMultiplier = Player.totalScore;
                Player.stageMedals = Player.totalMedals;
            }
        }
    }

    private void advanceToNextStage() {

        if (currentStage == 15) {
            GameCanvas.changeState((byte) 37, true);
            return;
        }
        checkDifficultyAndAdvance();
    }

    private void updateTutorialUnlock() {
        GameRenderer.setControlIndices(0, -1);
        if (++stateFrame == 1) {
            this.loadUnlockAnim();
            this.renderer7.setNoLoop(false);
            switch (currentStage) {
                case 1: {
                    GameConfig.tutorialFlags[1] = 1;
                    this.renderer7.setAction(1);
                    this.renderer7.setDirection(0);
                    break;
                }
                case 7: {
                    GameConfig.tutorialFlags[2] = 1;
                    this.renderer7.setAction(2);
                    this.renderer7.setDirection(0);
                    break;
                }
                case 13: {
                    GameConfig.tutorialFlags[3] = 1;
                    this.renderer7.setAction(3);
                    this.renderer7.setDirection(0);
                }
            }
            this.saveGameFlags();
            return;
        }
        if (this.renderer7.isFinished() && (InputManager.keyStates[4] == 1 || InputManager.keyStates[6] == 1)) {
            this.advanceToNextStage();
        }
    }

    private void checkDifficultyAndAdvance() {
        if (GameConfig.difficultyFlags[0] == 0) {
            System.out.println(" haveEnoughLeaf() " + GameCanvas.getUnlockProgress());
            if (GameCanvas.getUnlockProgress() == 2) {
                GameCanvas.changeState((byte) 36, true);
                GameConfig.difficultyFlags[0] = 1;
                return;
            }
            GameCanvas.changeState((byte) 11, true);
            return;
        }
        GameCanvas.changeState((byte) 11, true);
    }

    private static int getUnlockProgress() {
        int n2;
        for (n2 = 0; n2 < GameConfig.levelUnlockFlags.length - 2; ++n2) {
            if (GameConfig.levelUnlockFlags[n2] != 0) {
                continue;
            }
            return 0;
        }
        for (n2 = 0; n2 < GameConfig.levelUnlockFlags.length - 2; ++n2) {
            if (GameConfig.levelUnlockFlags[n2] != 1) {
                continue;
            }
            return 1;
        }
        return 2;
    }

    private void updateEndingUnlock() {
        GameRenderer.setControlIndices(0, -1);
        if (++stateFrame == 1) {
            this.imgPauseBg = null;
            this.imgGameOverBg = null;
            if (this.spriteData7 != null) {
                this.spriteData7.advancePage();
            }
            this.renderer7 = null;
            this.loadZoneAnim();
            this.loadUnlockAnim();
            this.renderer7.setAction(4);
            this.renderer7.setDirection(0);
            this.renderer7.setNoLoop(false);
            this.saveGameFlags();
            return;
        }
        if (this.renderer7 != null && this.renderer7.isFinished() && (InputManager.keyStates[4] == 1 || InputManager.keyStates[6] == 1)) {
            GameCanvas.changeState((byte) 11, true);
        }
    }

    private void updateEndingStory() {
        if (++stateFrame == 1) {
            this.unloadStageResources();
            this.isConfirmDialog = true;
            if (renderer2 == null) {

                this.spriteData1 = new SpriteData();
                int[] loadResult = new int[]{};
                spriteData1.load(GameConfig.resourcePath + "endstory.dat", null, loadResult);
                Image[] imageArray = new Image[10];
                // objectArray = imageArray; -- renamed to use imageArray directly
                imageArray[0] = GameRenderer.loadPng(GameConfig.resourcePath + "open8");
                imageArray[1] = GameRenderer.loadPng(GameConfig.resourcePath + "e0");
                imageArray[2] = GameRenderer.loadPng(GameConfig.resourcePath + "e1");
                imageArray[3] = GameRenderer.loadPng(GameConfig.resourcePath + "e2");
                imageArray[4] = GameRenderer.loadPng(GameConfig.resourcePath + "e3_1");
                imageArray[5] = GameRenderer.loadPng(GameConfig.resourcePath + "e4");
                imageArray[6] = GameRenderer.loadPng(GameConfig.resourcePath + "e5");
                imageArray[7] = GameRenderer.loadPng(GameConfig.resourcePath + "e6");
                imageArray[8] = GameRenderer.loadPng(GameConfig.resourcePath + "open9");
                imageArray[9] = GameRenderer.loadPng(GameConfig.resourcePath + "story_1");
                for (int i2 = 0; i2 < imageArray.length; ++i2) {
                    spriteData1.setImage(i2, imageArray[i2]);
                }
                renderer2 = new SpriteAnimator(spriteData1);
                renderer2.setAction(0);
                renderer2.setNoLoop(false);
            }
            this.storyText = null;
            if (GameConfig.screenWidth == 128) {
                this.storyText = new TextTyper(GameStrings.storyTexts[GameStrings.storyTexts.length - 1], 20, 25, 90);
            } else if (GameConfig.screenWidth == 176) {
                this.storyText = new TextTyper(GameStrings.storyTexts[GameStrings.storyTexts.length - 1], 34, 80, 112);
            } else if (GameConfig.screenWidth == 208) {
                this.storyText = new TextTyper(GameStrings.storyTexts[GameStrings.storyTexts.length - 1], 44, 80, 132);
            } else if (GameConfig.screenWidth == 240) {
                this.storyText = new TextTyper(GameStrings.storyTexts[GameStrings.storyTexts.length - 1], 54, 108, 132);
            } else if (GameConfig.screenWidth == 320) {
                this.storyText = new TextTyper(GameStrings.storyTexts[GameStrings.storyTexts.length - 1], 54, 84, 204);
            } else if (GameConfig.screenWidth == 360) {
                this.storyText = new TextTyper(GameStrings.storyTexts[GameStrings.storyTexts.length - 1], 66, 216, 218);
            }
            this.storyText.setLineHeight(22);
            this.storyText.setTypeSpeed(2);
            this.unloadZoneAnim();
            if (this.imgAboutBg == null) {
                this.imgAboutBg = GameRenderer.loadPng(GameConfig.resourcePath + "p11");
            }
            if (this.imgGameOverBg == null) {
                this.imgGameOverBg = GameRenderer.loadPng(GameConfig.resourcePath + "p13");
            }
            if (this.imgPauseBg == null && GameConfig.screenWidth != 128) {
                this.imgPauseBg = GameRenderer.loadPng(GameConfig.resourcePath + "p12");
            }
            this.storyScrollY = -360;
            GameRenderer.resetScroll();
        } else {
            GameRenderer.setControlIndices(0, 2);
            ++this.storyScrollY;
            if (this.storyScrollY > 170) {
                this.storyScrollY = -550;
            }
            if (InputManager.keyStates[5] == 1) {
                this.checkDifficultyAndAdvance();
            }
            if (renderer2 != null && renderer2.getFrame() == 0 && renderer2.getDirection() == 0 && renderer2.isFinished()) {
                renderer2.setDirection(1);
                renderer2.setNoLoop(true);
            }
            if (InputManager.keyStates[4] == 1 || InputManager.keyStates[6] == 1) {
                if (this.storyText.advancePage()) {
                    this.checkDifficultyAndAdvance();
                } else if (this.isConfirmDialog && this.storyText.pageIndex == 3) {
                    this.isConfirmDialog = false;
                    if (renderer2 != null) {
                        renderer2.setAction(1);
                        renderer2.setDirection(0);
                        renderer2.setNoLoop(false);
                    }
                }
            }
        }
        if (GameConfig.soundIds[10] == -1) {
            this.soundManager.playSound(GameConfig.soundIds[13], -1);
            return;
        }
        this.soundManager.playSound(GameConfig.soundIds[10], -1);
    }

    private void navigateMenu(int direction) {
        if (InputManager.keyStates[0] == 1) {
            if (this.hoveredMenuIdx > 0) {
                this.hoveredMenuIdx = (byte) (this.hoveredMenuIdx - 1);
                return;
            }
            this.hoveredMenuIdx = (byte) (direction - 1);
            return;
        }
        if (InputManager.keyStates[1] == 1) {
            if (this.hoveredMenuIdx < direction - 1) {
                this.hoveredMenuIdx = (byte) (this.hoveredMenuIdx + 1);
                return;
            }
            this.hoveredMenuIdx = 0;
        }
    }

    private void animateSlideIn() {
        if (stateFrame == 1) {
            this.isTransitioning = false;
            this.slideOffset = GameConfig.screenWidth;
        }
        if (stateFrame > 1) {
            this.slideOffset -= this.slideOffset / 3;
            if (this.slideOffset <= 5) {
                this.slideOffset -= 3;
            }
            if (this.slideOffset <= 0) {
                this.isTransitioning = true;
                this.slideOffset = 0;
            }
        }
    }

    private static void updateCameraScroll() {
        if (Player.screenY < GameConfig.screenHeight * 41 / 100 && scrollOffset > Player.screenYRaw - GameConfig.screenHeight * 41 / 100 && (scrollOffset = Player.screenYRaw - GameConfig.screenHeight * 41 / 100) < 0) {
            scrollOffset = 0;
        }
        if ((TileMap.scrollY = scrollOffset - TileMap.totalTilesPerRow + ((TileMap.totalTilesPerRow << 1) - GameConfig.screenHeight - scrollOffset) / 2) < 0) {
            TileMap.scrollY = 0;
        }
    }

    private void saveScores() {
        byte[] scoreData = new byte[64];
        int offset = 0;
        for (int i = 0; i < GameConfig.levelScores.length; ++i) {
            byte[] scoreBytes = GameRenderer.intToBytes(GameConfig.levelScores[i]);
            scoreData[offset++] = scoreBytes[0];
            scoreData[offset++] = scoreBytes[1];
            scoreData[offset++] = scoreBytes[2];
            scoreData[offset++] = scoreBytes[3];
        }
        this.progressSave.updateRecord(1, scoreData);
        this.progressSave.updateRecord(2, GameRenderer.intToBytes(Player.comboScore));
    }

    private void saveGameFlags() {
        this.gameSave.updateRecord(1, GameConfig.tutorialFlags);
        this.gameSave.updateRecord(2, GameConfig.levelUnlockFlags);
        this.gameSave.updateRecord(3, GameConfig.difficultyFlags);
    }

    public static void saveOptions() {
        optionSave.updateRecord(1, GameRenderer.intToBytes(SoundManager.volumeLevel));
        optionSave.updateRecord(2, GameConfig.itemFlags);
        optionSave.updateRecord(3, GameConfig.bossDefeatFlags);
    }

    private void saveEndingFlags() {
        this.gameSave.updateRecord(1, GameConfig.endingFlags);
        this.gameSave.updateRecord(2, GameConfig.collectibleFlags);
    }

    private void resetAllProgress() {
        int i;
        for (i = 0; i < GameConfig.levelScores.length; ++i) {
            GameConfig.levelScores[i] = 0;
        }
        Player.comboScore = 0;
        this.saveScores();
        GameConfig.tutorialFlags[0] = 1;
        for (i = 1; i < GameConfig.tutorialFlags.length; ++i) {
            GameConfig.tutorialFlags[i] = 0;
        }
        GameConfig.levelUnlockFlags[0] = 1;
        for (i = 1; i < GameConfig.levelUnlockFlags.length; ++i) {
            if (GameConfig.levelUnlockFlags[i] == -1) {
                continue;
            }
            GameConfig.levelUnlockFlags[i] = 0;
        }
        GameConfig.difficultyFlags[0] = 0;
        this.saveGameFlags();
        for (i = 0; i < GameConfig.itemFlags.length; ++i) {
            GameConfig.itemFlags[i] = 0;
        }
        GameCanvas.saveOptions();
    }

    private static void updateAllProjectiles() {
        for (int i = 0; i < projectiles.length; ++i) {
            if (projectiles[i] == null) {
                continue;
            }
            int screenY = GameCanvas.worldToScreenYScale(GameCanvas.projectiles[i].worldY);
            int screenYAdjusted = screenY - scrollOffset;
            if (screenYAdjusted > GameConfig.screenHeight) {
                GameCanvas.projectiles[i] = null;
                continue;
            }
            if (screenYAdjusted < -(GameCanvas.projectiles[i].height + GameConfig.screenHeight)) {
                break;
            }
            projectiles[i].update();
        }
    }

    private static void drawAllProjectiles(Graphics graphics) {
        for (int i = 0; i < projectiles.length; ++i) {
            if (projectiles[i] == null) {
                continue;
            }
            int screenY = GameCanvas.worldToScreenYScale(GameCanvas.projectiles[i].worldY);
            int screenYAdjusted = screenY - scrollOffset;
            if (screenYAdjusted < -2 * GameCanvas.projectiles[i].height) {
                break;
            }
            projectiles[i].draw(graphics);
        }
    }

    private static void drawAllShadows(Graphics graphics) {
        for (int i = 0; i < projectiles.length; ++i) {
            if (projectiles[i] == null) {
                continue;
            }
            int screenY = GameCanvas.worldToScreenYScale(GameCanvas.projectiles[i].worldY);
            int screenYAdjusted = screenY - scrollOffset;
            if (screenYAdjusted < -GameCanvas.projectiles[i].height) {
                break;
            }
            projectiles[i].drawShadow(graphics);
        }
    }

    private void drawMenuBackground(Graphics graphics) {
        if (GameConfig.screenWidth == 128) {
            GameRenderer.fillScreen(graphics, 11332605);
        } else {
            GameRenderer.fillScreen(graphics, 6149375);
        }
        this.drawMenuDecor(graphics);
        graphics.setClip(0, 0, GameConfig.screenWidth, GameConfig.screenHeight);
        this.animator4.draw(graphics, 0, 0);
        this.animator4.tick();
    }

    private void drawMenuDecor(Graphics graphics) {
        int decorY = 91;
        if (GameConfig.screenWidth != 128 && GameConfig.screenWidth != 176 && GameConfig.screenWidth != 208) {
            if (GameConfig.screenWidth == 240 || GameConfig.screenWidth == 320) {
                this.loadMenuBgImages();
                decorY = 91;
            } else if (GameConfig.screenWidth == 360) {
                this.loadMenuBgImages();
                decorY = 191;
            }
        }
        GameRenderer.drawImageTopLeft(graphics, this.imgSettingsBg, -14, 14);
        if (this.imgHelpBg != null) {
            int scrollWidth = GameConfig.screenWidth + this.imgHelpBg.getWidth();
            GameRenderer.drawImageTopLeft(graphics, this.imgHelpBg, -this.imgHelpBg.getWidth() + (Integer.MAX_VALUE - frameCounter) % scrollWidth, decorY);
        }
    }

    private void loadMenuBgImages() {
        if (this.imgSettingsBg == null) {
            this.imgSettingsBg = GameRenderer.loadPng(GameConfig.resourcePath + "p9");
        }
        if (this.imgHelpBg == null) {
            this.imgHelpBg = GameRenderer.loadPng(GameConfig.resourcePath + "p10");
        }
    }

    private void drawLevelSelectScreen(Graphics graphics) {
        this.drawMenuBackground(graphics);
        int n2 = 0;
        int[] nArray = new int[4];
        int[] nArray2 = new int[4];
        int[] nArray3 = new int[2];
        if (GameConfig.screenWidth == 128) {
            this.drawDialogFrame(graphics, 120, GameConfig.screenHeight - 5);
            nArray3[0] = 5;
            nArray3[1] = 25;
            n2 = 10;
            nArray[0] = 30;
            nArray[1] = 55;
            nArray[2] = 75;
            nArray[3] = 95;
            nArray2[0] = 95;
            nArray2[1] = 55;
            nArray2[2] = 75;
            nArray2[3] = 95;
        } else if (GameConfig.screenWidth == 176) {
            this.drawDialogFrame(graphics, 160, 204);
            n2 = 25;
            nArray[0] = 40;
            nArray[1] = 90;
            nArray[2] = 115;
            nArray[3] = 154;
            nArray2[0] = 110;
            nArray2[1] = 90;
            nArray2[2] = 115;
            nArray2[3] = 154;
        } else if (GameConfig.screenWidth == 208) {
            this.drawDialogFrame(graphics, 180, 204);
            nArray3[0] = 5;
            nArray3[1] = 40;
            n2 = 37;
            nArray[0] = 51;
            nArray[1] = 90;
            nArray[2] = 115;
            nArray[3] = 154;
            nArray2[0] = 150;
            nArray2[1] = 90;
            nArray2[2] = 115;
            nArray2[3] = 154;
        } else if (GameConfig.screenWidth == 240) {
            this.drawDialogFrame(graphics, 220, 260);
            nArray3[0] = 40;
            nArray3[1] = 80;
            n2 = 36;
            nArray[0] = 50;
            nArray[1] = 135;
            nArray[2] = 165;
            nArray[3] = 217;
            nArray2[0] = 168;
            nArray2[1] = 138;
            nArray2[2] = 168;
            nArray2[3] = 220;
        } else if (GameConfig.screenWidth == 320) {
            this.drawDialogFrame(graphics, 260, 240);
            nArray3[0] = 12;
            nArray3[1] = 66;
            n2 = 63;
            nArray[0] = 100;
            nArray[1] = 113;
            nArray[2] = 143;
            nArray[3] = 173;
            nArray2[0] = 205;
            nArray2[1] = 116;
            nArray2[2] = 146;
            nArray2[3] = 176;
        } else if (GameConfig.screenWidth == 360) {
            this.drawDialogFrame(graphics, 320, 430);
            nArray3[0] = 119;
            nArray3[1] = 178;
            n2 = 56;
            nArray[0] = 110;
            nArray[1] = 272;
            nArray[2] = 322;
            nArray[3] = 390;
            nArray2[0] = 234;
            nArray2[1] = 275;
            nArray2[2] = 325;
            nArray2[3] = 393;
        }
        this.drawCenteredTitle(graphics, "分数", nArray3[0]);
        this.drawCenteredTitle(graphics, GameStrings.levelNames[this.levelPageIdx], nArray3[1]);
        GameRenderer.drawBitmapText(imgFontMain, GameStrings.charSetMain, graphics, "上篇", nArray[0] + this.slideOffset, nArray[1], 20, 20, 9, 0, 20, 0);
        GameRenderer.drawBitmapText(imgFontMain, GameStrings.charSetMain, graphics, "下篇", nArray[0] + this.slideOffset, nArray[2], 20, 20, 9, 0, 20, 0);
        nArray3 = new int[2];
        for (int i2 = 0; i2 < 2; ++i2) {
            nArray3[i2] = (GameConfig.levelScores[(this.levelPageIdx << 1) + i2] + "").length();
            GameRenderer.drawBitmapText(imgFontDigits, GameStrings.charSetDigits, graphics, "" + GameConfig.levelScores[(this.levelPageIdx << 1) + i2], nArray2[0] + this.slideOffset, nArray2[i2 + 1], 11, imgFontDigits.getHeight(), 11, 0, 17, 0);
        }
        GameRenderer.drawBitmapText(imgFontMain, GameStrings.charSetMain, graphics, "累计", nArray[0] + this.slideOffset, nArray[3], 20, 20, 9, 0, 20, 0);
        GameRenderer.drawBitmapText(imgFontDigits, GameStrings.charSetDigits, graphics, "" + Player.comboScore, nArray2[0] + this.slideOffset, nArray2[3], 11, imgFontDigits.getHeight(), 11, 0, 17, 0);
        graphics.setClip(0, 0, GameConfig.screenWidth, GameConfig.screenHeight);
        if (this.levelPageIdx > 0) {
            GameRenderer.drawArrow(graphics, n2 + this.slideOffset, GameConfig.screenHeight >> 1, 0, 2, 4);
        }
        if (this.levelPageIdx < GameConfig.levelScores.length / 2 - 1) {
            GameRenderer.drawArrow(graphics, GameConfig.screenWidth - n2 + this.slideOffset, GameConfig.screenHeight >> 1, 0, 3, 4);
        }
        GameRenderer.drawControls(graphics, 0);
    }

    private void drawCharSelectScreen(Graphics graphics) {
        this.drawMenuBackground(graphics);
        int n2 = 0;
        if (GameConfig.screenWidth == 240) {
            this.drawDialogFrame(graphics, 240, 280);
            n2 = 30;
        } else if (GameConfig.screenWidth == 320) {
            this.drawDialogFrame(graphics, 260, 240);
            n2 = 70;
        } else if (GameConfig.screenWidth == 360) {
            this.drawDialogFrame(graphics, 330, 550);
            n2 = 63;
        }
        this.drawCenteredTitle(graphics, "选择角色", n2);
        if (this.imgMenuItem != null) {
            int n3;
            int n4;
            n2 = this.imgMenuItem.getWidth();
            int n5 = this.imgMenuItem.getHeight() / 8;
            int n6 = 56;
            int n7 = 85;
            if (GameConfig.screenWidth == 360) {
                n6 = 84;
                n7 = 165;
            }
            for (n4 = 0; n4 < 4; ++n4) {
                n3 = (n4 + 4 * ((GameConfig.tutorialFlags[n4] + 1) % 2)) * n5;
                GameRenderer.drawImageRegion(graphics, this.imgMenuItem, n6 + this.slideOffset, n7 + n4 * (n5 + 8), 0, n3, n2, n5);
            }
            n4 = 35;
            n3 = 95;
            n2 = this.imgLevelSelectBg.getWidth();
            n6 = this.imgLevelSelectBg.getHeight() / 4;
            if (GameConfig.screenWidth == 360) {
                n4 = 54;
                n3 = 190;
            }
            GameRenderer.drawImageRegion(graphics, this.imgLevelSelectBg, n4 + this.slideOffset, n3 + this.hoveredMenuIdx * (n5 + 8), 0, frameCounter % 4 * n6, n2, n6);
        }
        GameRenderer.drawControls(graphics, 0);
    }

    private void drawZoneSelectScreen(Graphics graphics) {
        int n2;
        GameRenderer.fillScreen(graphics, 14736072);
        this.renderer8.draw(graphics, 0, 0);
        int n3 = 0;
        if (GameConfig.screenWidth == 128) {
            n3 = 18;
        } else if (GameConfig.screenWidth == 176 || GameConfig.screenWidth == 208) {
            n3 = 22;
        } else if (GameConfig.screenWidth == 240) {
            n3 = 32;
        } else if (GameConfig.screenWidth == 320) {
            n3 = 30;
        } else if (GameConfig.screenWidth == 360) {
            n3 = 48;
        }
        int n4 = 0;
        int n5 = 0;
        while (n5 < GameConfig.levelUnlockFlags.length && GameConfig.levelUnlockFlags[n5] != 0) {
            n4 = n5++;
        }
        n5 = 0;
        int n6 = 0;
        int n7 = 0;
        if (GameConfig.screenWidth == 176) {
            n5 = 20;
            n6 = 15;
            n7 = 10;
        }
        if (GameConfig.screenWidth == 208) {
            n5 = 38;
            n6 = 15;
            n7 = 10;
        } else if (GameConfig.screenWidth == 240) {
            n5 = 18;
            n6 = 29;
            n7 = 23;
        } else if (GameConfig.screenWidth == 320) {
            n5 = 53;
            n6 = 1;
            n7 = 0;
        } else if (GameConfig.screenWidth == 360) {
            n5 = 28;
            n6 = 123;
            n7 = 113;
        }
        int n8 = this.imgZone0.getWidth();
        int n9 = this.imgZone0.getHeight() / 8;
        for (n2 = 0; n2 <= n4 / 2; ++n2) {
            GameRenderer.drawImageRegion(graphics, this.imgZone0, n5, n6 + n2 * n3, 0, n2 * n9, n8, n9);
        }
        n2 = this.imgZone1.getWidth();
        n4 = this.imgZone1.getHeight() / 10;
        GameRenderer.drawImageRegion(graphics, this.imgZone1, n5 - 6, n7 + this.hoveredMenuIdx / 2 * n3, 0, frameCounter / 2 % 10 * n4, n2, n4);
        n4 = 0;
        n5 = 0;
        n6 = this.imgZone4.getWidth();
        n7 = this.imgZone4.getHeight() / 5;
        n8 = 0;
        if (GameConfig.screenWidth == 128) {
            if (GameConfig.screenHeight == 128) {
                n4 = 86;
                n5 = 14;
            } else {
                n4 = 85;
                n5 = 33;
            }
            n7 = this.imgZone4.getHeight();
        } else if (GameConfig.screenWidth == 176) {
            n4 = 143;
            n5 = 16;
        } else if (GameConfig.screenWidth == 208) {
            n4 = 161;
            n5 = 16;
        } else if (GameConfig.screenWidth == 240) {
            n4 = 198;
            n5 = 32;
        } else if (GameConfig.screenWidth == 320) {
            n4 = 232;
            n5 = 4;
        } else if (GameConfig.screenWidth == 360) {
            n4 = 297;
            n5 = 126;
        }
        n9 = 0;
        int lastIconRow = -1;
        for (n2 = 0; n2 < GameConfig.levelUnlockFlags.length; ++n2) {
            if (GameConfig.levelUnlockFlags[n2] == -1) {
                continue;
            }
            //原版只有 flag == 2(该关拿到 50 枚以上勋章)才画奖励图标, 于是"通关但勋章不够"的关卡
            //在右侧奖励栏里什么都没有(比如通关 3、4 关后看不到红叶子)。这里改成只要通关过(>=1)就画。
            if (GameConfig.levelUnlockFlags[n2] >= 1) {
                if (n2 == 0 || n2 == 1 || n2 == 2 || n2 == 3) {
                    n8 = 1;
                }
                if (n2 == 4 || n2 == 5 || n2 == 6 || n2 == 7 || n2 == 8 || n2 == 9) {
                    n8 = 0;
                }
                if (n2 == 10 || n2 == 11) {
                    n8 = 2;
                }
                if (n2 == 12 || n2 == 13) {
                    n8 = 3;
                }
                if (n2 == 14 || n2 == 15) {
                    n8 = 4;
                }
                if (GameConfig.screenWidth == 128) {
                    n8 = 0;
                }
                //原版把每个"奖励图标"拆成左右两半, 由相邻的两个关卡各画一半;
                //只要一组里只通关了一个, 就只会显示半个图标(看起来不是一张完整小图)。
                //改成: 同一行(row)只在第一次遇到已通关关卡时画一整张图标。
                int iconRow = n9 / 2;
                if (iconRow != lastIconRow) {
                    GameRenderer.drawImageRegion(graphics, this.imgZone4, n4, n5 + iconRow * n3, 0, n8 * n7, n6, n7);
                    lastIconRow = iconRow;
                }
            }
            ++n9;
        }
        int[] nArray = new int[2];
        n4 = 0;
        if (GameConfig.screenWidth == 128) {
            nArray[0] = 25;
            nArray[1] = 46;
            n4 = GameConfig.screenHeight == 128 ? 11 : 29;
        } else if (GameConfig.screenWidth == 176) {
            nArray[0] = 69;
            nArray[1] = 91;
            n4 = 14;
        } else if (GameConfig.screenWidth == 208) {
            nArray[0] = 87;
            nArray[1] = 109;
            n4 = 14;
        } else if (GameConfig.screenWidth == 240) {
            nArray[0] = 89;
            nArray[1] = 127;
            n4 = 31;
        } else if (GameConfig.screenWidth == 320) {
            nArray[0] = 125;
            nArray[1] = 163;
            n4 = 1;
        } else if (GameConfig.screenWidth == 360) {
            nArray[0] = 135;
            nArray[1] = 195;
            n4 = 123;
        }
        n5 = this.imgZone3.getWidth();
        n6 = this.imgZone3.getHeight() / 2;
        n7 = 0;
        for (n8 = 0; n8 < GameConfig.levelUnlockFlags.length; ++n8) {
            if (GameConfig.levelUnlockFlags[n8] == -1) {
                continue;
            }
            if (GameConfig.levelUnlockFlags[n8] == 0) {
                n9 = n7 / 2 % 2;
                GameRenderer.drawImageRegion(graphics, this.imgZone3, nArray[n7 % 2], n4 + n7 / 2 * n3, 0, n9 * n6, n5, n6);
            }
            ++n7;
        }
        int[] nArray2 = new int[]{0, 0};
        n9 = 0;
        n4 = this.imgZone2.getWidth();
        if (GameConfig.screenWidth == 128) {
            nArray2[0] = 28;
            nArray2[1] = 48;
            n9 = GameConfig.screenHeight == 128 ? 15 : 33;
        } else if (GameConfig.screenWidth == 176) {
            nArray2[0] = 74;
            nArray2[1] = 99;
            n9 = 18;
        } else if (GameConfig.screenWidth == 208) {
            nArray2[0] = 92;
            nArray2[1] = 117;
            n9 = 18;
        } else if (GameConfig.screenWidth == 240) {
            nArray2[0] = 99;
            nArray2[1] = 134;
            n9 = 32;
        } else if (GameConfig.screenWidth == 320) {
            nArray2[0] = 133;
            nArray2[1] = 168;
            n9 = 5;
        } else if (GameConfig.screenWidth == 360) {
            nArray2[0] = 149;
            nArray2[1] = 201;
            n9 = 125;
        }
        n5 = this.imgZone2.getHeight() / 4;
        GameRenderer.drawImageRegion(graphics, this.imgZone2, nArray2[this.hoveredMenuIdx % 2], n9 + this.hoveredMenuIdx / 2 * n3 - 5, 0, frameCounter / 2 % 4 * n5, n4, n5);
        if (GameConfig.screenWidth == 240 || GameConfig.screenWidth == 360) {
            if (this.hoveredMenuIdx / 2 != this.touchZoneCount) {
                this.scrollX = GameConfig.screenWidth;
            }
            this.touchZoneCount = (byte) (this.hoveredMenuIdx / 2);
            if (this.scrollX < -GameRenderer.defaultFont.stringWidth(GameStrings.levelDescriptions[this.hoveredMenuIdx / 2]) - 40) {
                this.scrollX = GameConfig.screenWidth;
            }
            this.scrollX -= 3;
            graphics.setColor(0);
            if (GameConfig.screenWidth == 240) {
                graphics.setClip(40, GameConfig.screenHeight - 50, GameConfig.screenWidth - 80, 50);
                graphics.drawString(GameStrings.levelDescriptions[this.hoveredMenuIdx / 2], this.scrollX, GameConfig.screenHeight - GameRenderer.defaultFont.getHeight() - 2, 20);
            } else if (GameConfig.screenWidth == 360) {
                graphics.setClip(0, 560, GameConfig.screenWidth, 50);
                graphics.drawString(GameStrings.levelDescriptions[this.hoveredMenuIdx / 2], this.scrollX, 565, 20);
            }
        }
        GameRenderer.drawControls(graphics, 0);
    }

    private void drawFireworks(Graphics graphics) {
        graphics.setClip(0, 0, GameConfig.screenWidth, GameConfig.screenHeight);
        int i;
        for (i = 0; i < this.renderers.length; ++i) {
            if (frameCounter % 20 == this.menuItemW[i]) {
                this.menuItemSelected[i] = 1;
            }
            if (this.menuItemSelected[i] == 1) {
                this.renderers[i].draw(graphics, this.menuItemX[i], this.menuItemY[i]);
                this.renderers[i].tick();
            }
            if (!this.renderers[i].isFinished()) {
                continue;
            }
            this.menuItemSelected[i] = 2;
        }
        //原版 l(): 只重置刚放完的那一簇烟花, 不是每帧重置全部(否则烟花会乱跳)
        for (i = 0; i < this.renderers.length; ++i) {
            if (this.menuItemSelected[i] != 2) {
                continue;
            }
            this.menuItemX[i] = GameRenderer.randomInt(10, GameConfig.screenWidth - 10);
            this.menuItemY[i] = GameRenderer.randomInt(10, GameConfig.screenHeight - 30);
            this.menuItemW[i] = GameRenderer.randomInt(0, 20);
            this.menuItemSelected[i] = 0;
            this.renderers[i].setDirection(0);
            //原版 a(false) = 播一次; 本工程 setNoLoop(true) 才是播一次
            this.renderers[i].setNoLoop(true);
        }
    }

    private void drawPauseMenu(Graphics graphics) {
        this.drawGameHud(graphics);
        int[] nArray = new int[2];
        if (GameConfig.screenWidth == 128) {
            this.drawDialogFrame(graphics, 120, GameConfig.screenHeight);
            nArray[0] = 7;
            nArray[1] = 26;
        } else if (GameConfig.screenWidth == 176) {
            this.drawDialogFrame(graphics, 160, 204);
            nArray[1] = 55;
        } else if (GameConfig.screenWidth == 208) {
            this.drawDialogFrame(graphics, 160, 204);
            nArray[0] = 5;
            nArray[1] = 58;
        } else if (GameConfig.screenWidth == 240) {
            this.drawDialogFrame(graphics, 220, 260);
            nArray[0] = 40;
            nArray[1] = 110;
        } else if (GameConfig.screenWidth == 320) {
            this.drawDialogFrame(graphics, 260, 240);
            nArray[0] = 13;
            nArray[1] = 62;
        } else if (GameConfig.screenWidth == 360) {
            this.drawDialogFrame(graphics, 320, 430);
            nArray[0] = 125;
            nArray[1] = 220;
        }
        this.drawCenteredTitle(graphics, "暂停", nArray[0]);
        int[] nArray2 = new int[]{0, 0, 0, 0, 0, 0, 0, 0};
        String[] stringArray = new String[GameConfig.pauseMenuItems.length];
        for (int i2 = 0; i2 < GameConfig.pauseMenuItems.length; ++i2) {
            stringArray[i2] = GameConfig.pauseMenuItems[i2];
        }
        switch (SoundManager.volumeLevel) {
            case 0: {
                stringArray[2] = GameConfig.pauseMenuItems[2] + " 关";
                break;
            }
            case 1: {
                stringArray[2] = GameConfig.pauseMenuItems[2] + " 小";
                break;
            }
            case 2: {
                stringArray[2] = GameConfig.pauseMenuItems[2] + " 中";
                break;
            }
            case 3: {
                stringArray[2] = GameConfig.pauseMenuItems[2] + " 大";
            }
        }
        stringArray[3] = GameConfig.bossDefeatFlags[0] == 1 ? GameConfig.settingsItems[1] + " 开" : GameConfig.settingsItems[1] + " 关";
        this.drawMenuItems(graphics, stringArray, nArray[1], nArray2);
        GameRenderer.drawControls(graphics, 0);
    }

    private void drawScoreScreen(Graphics graphics) {
        this.drawGameHud(graphics);
        int[] nArray = new int[3];
        int n2 = 0;
        int n3 = 0;
        int n4 = 0;
        int n5 = 0;
        if (GameConfig.screenWidth == 128) {
            this.drawDialogFrame(graphics, 128, GameConfig.screenHeight);
            nArray[0] = 5;
            nArray[1] = -50;
            nArray[2] = -50;
            n2 = 17;
            n3 = 115;
            n4 = 30;
            n5 = 18;
        } else if (GameConfig.screenWidth == 176) {
            this.drawDialogFrame(graphics, 160, 204);
            n5 = 21;
        } else if (GameConfig.screenWidth == 208) {
            this.drawDialogFrame(graphics, 180, 204);
            nArray[0] = 8;
            nArray[1] = 30;
            nArray[2] = 48;
            n2 = 38;
            n3 = 145;
            n4 = 92;
            n5 = 21;
        } else if (GameConfig.screenWidth == 240) {
            this.drawDialogFrame(graphics, 220, 260);
            nArray[0] = 40;
            nArray[1] = 76;
            nArray[2] = 98;
            n2 = 50;
            n3 = 196;
            n4 = 128;
            n5 = 28;
        } else if (GameConfig.screenWidth == 320) {
            this.drawDialogFrame(graphics, 260, 240);
            nArray[0] = 13;
            nArray[1] = 47;
            nArray[2] = 65;
            n2 = 67;
            n3 = 252;
            n4 = 90;
            n5 = 25;
        } else if (GameConfig.screenWidth == 360) {
            this.drawDialogFrame(graphics, 320, 430);
            nArray[0] = 122;
            nArray[1] = 191;
            nArray[2] = 233;
            n2 = 89;
            n3 = 280;
            n4 = 289;
            n5 = 32;
        }
        this.drawCenteredTitle(graphics, "分数统计", nArray[0]);
        GameRenderer.drawBitmapText(imgFontMain, GameStrings.charSetMain, graphics, GameStrings.levelNames[currentStage / 2], (GameConfig.screenWidth >> 1) + this.slideOffset, nArray[1], 20, 20, 9, 0, 17, 0);
        String string = "上篇";
        if (currentStage % 2 == 1) {
            string = "下篇";
        }
        GameRenderer.drawBitmapText(imgFontMain, GameStrings.charSetMain, graphics, string, (GameConfig.screenWidth >> 1) + this.slideOffset, nArray[2], 20, 20, 9, 0, 17, 0);
        GameRenderer.drawBitmapText(imgFontMain, GameStrings.charSetMain, graphics, "分数", n2 + this.slideOffset, n4, 20, 20, 9, 0, 20, 0);
        int n6 = ("" + Player.comboCount).length();
        GameRenderer.drawBitmapText(imgFontDigits, GameStrings.charSetDigits, graphics, "" + Player.comboCount, n3 - n6 * 11 + this.slideOffset, n4, 11, imgFontDigits.getHeight(), 11, 0, 20, 0);
        GameRenderer.drawImageRegion(graphics, imgEffects[7], n2 + this.slideOffset, n4 + n5, 0, 0, imgEffects[7].getWidth(), imgEffects[7].getHeight() / 4);
        GameRenderer.drawBitmapText(imgFontDigits, GameStrings.charSetDigits, graphics, "" + Player.stageMedals, n2 + imgEffects[7].getWidth() + 4 + this.slideOffset, n4 + n5 + 3, 11, imgFontDigits.getHeight(), 11, 0, 20, 0);
        n6 = ("" + Player.stageMedals).length() + 2;
        GameRenderer.drawBitmapText(imgFontDigits, GameStrings.charSetDigits, graphics, Player.stageMedals + "00", n3 - n6 * 11 + this.slideOffset, n4 + n5 + 3, 11, imgFontDigits.getHeight(), 11, 0, 20, 0);
        GameRenderer.drawBitmapText(imgFontMain, GameStrings.charSetMain, graphics, "时间", n2 + this.slideOffset, n4 + n5 * 2, 20, 20, 9, 0, 20, 0);
        n6 = (Player.comboMultiplier + "").length();
        GameRenderer.drawBitmapText(imgFontDigits, GameStrings.charSetDigits, graphics, "" + Player.comboMultiplier, n3 - n6 * 11 + this.slideOffset, n4 + n5 * 2, 11, imgFontDigits.getHeight(), 11, 0, 20, 0);
        if (Player.comboMultiplier == Player.totalScore && Player.stageMedals == Player.totalMedals) {
            GameRenderer.drawBitmapText(imgFontMain, GameStrings.charSetMain, graphics, "总分", n2 + this.slideOffset, n4 + n5 * 3, 20, 20, 9, 0, 20, 0);
            n6 = ("" + Player.displayScore).length();
            GameRenderer.drawBitmapText(imgFontDigits, GameStrings.charSetDigits, graphics, "" + Player.displayScore, n3 - n6 * 11 + this.slideOffset, n4 + n5 * 3, 11, imgFontDigits.getHeight(), 11, 0, 20, 0);
            GameRenderer.drawBitmapText(imgFontMain, GameStrings.charSetMain, graphics, "累计", n2 + this.slideOffset, n4 + n5 * 4, 20, 20, 9, 0, 20, 0);
            n6 = ("" + Player.comboScore).length();
            GameRenderer.drawBitmapText(imgFontDigits, GameStrings.charSetDigits, graphics, "" + Player.comboScore, n3 - n6 * 11 + this.slideOffset, n4 + n5 * 4, 11, imgFontDigits.getHeight(), 11, 0, 20, 0);
        }
        GameRenderer.drawControls(graphics, 0);
    }

    private void drawGameHud(Graphics graphics) {
        GameRenderer.fillScreen(bufferGraphics, 0xFFFFFF);
        this.drawStageBackground(bufferGraphics);
        if (currentStage == 5 && this.boss2DarkMage != null) {
            this.boss2DarkMage.drawWithHpBar(bufferGraphics);
        }
        TileMap.drawBackground(0, TileMap.scrollY);
        GameCanvas.drawAllProjectiles(bufferGraphics);
        Player.draw(bufferGraphics);
        GameCanvas.drawAllShadows(bufferGraphics);
        drawScrollBar(bufferGraphics);
        drawMedalCount(bufferGraphics);
        drawCharacterHud(bufferGraphics);
        drawStageTimer(bufferGraphics);
        drawComboCount(bufferGraphics);
        drawLevelNotification(bufferGraphics);
        if (imgBar1 != null) {
            if (Player.powerUpTimer > 0) {
                int barWidth = imgBar1.getWidth();
                GameRenderer.drawImageRegion(graphics, imgBar1, (GameConfig.screenWidth - barWidth) / 2, 10, 0, 0, barWidth, 14);
                if (Player.powerUpTimer < 32 && Player.powerUpTimer % 4 < 2) {
                    GameRenderer.drawImageRegion(graphics, imgBar1, (GameConfig.screenWidth - barWidth) / 2, 10, 0, 25, barWidth, 14);
                }
                GameRenderer.drawImageRegion(graphics, imgBar1, (GameConfig.screenWidth - barWidth) / 2, 15, 0, 15, barWidth * Player.powerUpTimer / 160, 5);
                GameRenderer.init(graphics, this.imgMenuBg, (GameConfig.screenWidth >> 2) + 1 + ((GameConfig.screenWidth >> 1) - 2) * Player.powerUpTimer / 160, 11);
                return;
            }
        } else if (Player.powerUpTimer > 0) {
            if (Player.powerUpTimer < 32 && Player.powerUpTimer % 4 >= 2) {
                drawParticles(graphics, "", 140);
                return;
            }
            drawParticles(graphics, "", 16711541);
        }
    }

    private static void drawMedalCount(Graphics graphics) {
        if (imgEffects[7] != null) {
            GameRenderer.drawImageRegion(graphics, imgEffects[7], 4, 2, 0, 0, imgEffects[7].getWidth(), imgEffects[7].getHeight() / 4);
        }
        int x = 0;
        int y = 0;
        if (GameConfig.screenWidth == 128) {
            x = 17;
        } else if (GameConfig.screenWidth == 176) {
            x = 32;
            y = 4;
        } else if (GameConfig.screenWidth == 208) {
            x = 32;
            y = 4;
        } else if (GameConfig.screenWidth == 240) {
            x = 32;
            y = 4;
        } else if (GameConfig.screenWidth == 320) {
            x = 32;
            y = 4;
        } else if (GameConfig.screenWidth == 360) {
            x = 48;
            y = 10;
        }
        GameRenderer.drawBitmapText(imgFontDigits, GameStrings.charSetDigits, graphics, "" + Player.totalMedals, x, y, 11, imgFontDigits.getHeight(), 11, 0, 20, 0);
    }

    private static void drawCharacterHud(Graphics graphics) {
        int n2;
        if (Player.characterIndex == 3) {
            if (imgTitleBg != null && imgEffects[7] != null) {
                GameRenderer.drawImageTopLeft(graphics, imgTitleBg, 2, imgEffects[7].getHeight() / 4 + 2);
            }
        } else {
            int[][] nArrayArray = new int[][]{{164, 0, 28, 23}, {148, 0, 28, 23}, {158, 0, 28, 24}, {0, 0, 0, 0}};
            if (GameConfig.screenWidth == 128) {
                nArrayArray[0][0] = 76;
                nArrayArray[0][1] = 0;
                nArrayArray[0][2] = 14;
                nArrayArray[0][3] = 12;
            } else if (GameConfig.screenWidth == 176 || GameConfig.screenWidth == 208) {
                nArrayArray[0][0] = 115;
                nArrayArray[0][1] = 0;
                nArrayArray[0][2] = 19;
                nArrayArray[0][3] = 16;
            } else if (GameConfig.screenWidth != 240 && GameConfig.screenWidth == 360) {
                nArrayArray[0][0] = 246;
                nArrayArray[0][1] = 0;
                nArrayArray[0][2] = 42;
                nArrayArray[0][3] = 34;
                nArrayArray[1][0] = 221;
                nArrayArray[1][1] = 0;
                nArrayArray[1][2] = 42;
                nArrayArray[1][3] = 33;
                nArrayArray[2][0] = 235;
                nArrayArray[2][1] = 0;
                nArrayArray[2][2] = 42;
                nArrayArray[2][3] = 35;
            }
            GameRenderer.drawImageRegion(graphics, Player.spriteImage, 2, imgEffects[7].getHeight() / 4 + 6, nArrayArray[Player.characterIndex][0], nArrayArray[Player.characterIndex][1], nArrayArray[Player.characterIndex][2], nArrayArray[Player.characterIndex][3]);
        }
        int lives = Player.lives - 1;
        if (lives < 0) {
            lives = 0;
        }
        int x = 0;
        int y = 0;
        if (GameConfig.screenWidth == 128) {
            x = 17;
            y = 14;
        } else if (GameConfig.screenWidth == 176) {
            x = 32;
            y = 24;
        } else if (GameConfig.screenWidth == 208) {
            x = 32;
            y = 20;
        } else if (GameConfig.screenWidth == 240) {
            x = 32;
            y = 29;
        } else if (GameConfig.screenWidth == 320) {
            x = 32;
            y = 29;
        } else if (GameConfig.screenWidth == 360) {
            x = 48;
            y = 47;
        }
        GameRenderer.drawBitmapText(imgFontDigits, GameStrings.charSetDigits, graphics, "" + lives, x, y, 11, imgFontDigits.getHeight(), 11, 0, 20, 0);
    }

    private static void drawStageTimer(Graphics graphics) {
        String timeStr = "" + Player.currentStageScore % 60;
        if (timeStr.length() == 1) {
            timeStr = "0" + timeStr;
        }
        timeStr = Player.currentStageScore / 60 + ":" + timeStr;
        int len = timeStr.length();
        GameRenderer.drawBitmapText(imgFontDigits, GameStrings.charSetDigits, graphics, timeStr, GameConfig.screenWidth - len * 11, 2, 11, imgFontDigits.getHeight(), 11, 0, 20, 0);
    }

    private static void drawComboCount(Graphics graphics) {
        String comboStr = "" + Player.comboCount;
        int len = comboStr.length();
        GameRenderer.drawBitmapText(imgFontDigits, GameStrings.charSetDigits, graphics, comboStr, GameConfig.screenWidth - len * 11, 22, 11, imgFontDigits.getHeight(), 11, 0, 20, 0);
    }

    private static void drawScrollBar(Graphics graphics) {
        if (imgFontDigitsX != null && imgBar2 != null) {
            int trackH = imgFontDigitsX.getHeight();
            int scrollX = GameConfig.screenWidth - 13;
            int scrollY = (GameConfig.screenHeight - trackH) / 2;
            int indicatorH = trackH * (TileMap.totalTilesPerRow - GameConfig.screenHeight - TileMap.scrollY) / (TileMap.totalTilesPerRow - GameConfig.screenHeight);
            GameRenderer.drawImageRegion(graphics, imgFontDigitsX, scrollX, scrollY, 0, 0, 12, trackH);
            GameRenderer.drawImageRegion(graphics, imgFontDigitsX, scrollX + 4, scrollY, 13, 0, 4, trackH);
            GameRenderer.drawImageRegion(graphics, imgFontDigitsX, scrollX, scrollY, 0, 0, 12, trackH - indicatorH);
            GameRenderer.drawImageTopLeft(graphics, imgBar2, scrollX - imgBar2.getWidth(), scrollY + trackH - indicatorH - imgBar2.getHeight() / 2 - 3);
            return;
        }
        int trackX = GameConfig.screenWidth - 8;
        int trackTop = GameConfig.screenHeight >> 2;
        int trackH = GameConfig.screenHeight >> 1;
        graphics.setClip(trackX, trackTop, 4, trackH + 1);
        graphics.setColor(0xFF0000);
        graphics.fillRect(trackX + 1, trackTop, 2, trackH);
        int indicatorH = trackH * (TileMap.totalTilesPerRow - GameConfig.screenHeight - TileMap.scrollY) / (TileMap.totalTilesPerRow - GameConfig.screenHeight);
        graphics.setColor(0xFFFF00);
        graphics.fillRect(trackX + 1, trackTop + trackH - indicatorH, 2, indicatorH);
        graphics.setColor(0);
        graphics.drawRect(trackX, trackTop, 3, trackH);
        graphics.setClip(0, 0, 240, 320);
        GameRenderer.drawArrow(graphics, GameConfig.screenWidth - 14, trackTop + trackH - indicatorH, 0, 3, 6);
        GameRenderer.drawArrow(graphics, GameConfig.screenWidth - 15, trackTop + trackH - indicatorH, 0xFF6633, 3, 4);
    }

    private void drawStageBackground(Graphics graphics) {
        int bgOffsetY = (420 - GameConfig.screenHeight) * (TileMap.totalTilesPerRow - GameConfig.screenHeight - TileMap.scrollY) / (TileMap.totalTilesPerRow - GameConfig.screenHeight);
        if (bgOffsetY > 420 - GameConfig.screenHeight) {
            bgOffsetY = 420 - GameConfig.screenHeight;
        }
        switch (currentStage) {
            case 0:
            case 1: {
                GameRenderer.drawImageTopLeft(graphics, this.imgViewBg, GameConfig.screenWidth - this.imgViewBg.getWidth(), GameConfig.screenHeight - 420 + bgOffsetY);
                break;
            }
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
            case 8:
            case 9:
            case 10:
            case 11:
            case 12:
            case 13:
            case 14:
            case 15: {
                GameRenderer.drawImageTopLeft(graphics, this.imgViewBg, 0, GameConfig.screenHeight - 420 + bgOffsetY);
                break;
            }
            case 7: {
                GameRenderer.drawImageTopLeft(graphics, this.imgViewBg, 0, GameConfig.screenHeight - 420 + bgOffsetY);
                GameRenderer.drawImageTopLeft(graphics, this.imgViewBg, this.imgViewBg.getWidth(), GameConfig.screenHeight - 420 + bgOffsetY);
                GameRenderer.drawImageTopLeft(graphics, this.imgViewBg, 2 * this.imgViewBg.getWidth(), GameConfig.screenHeight - 420 + bgOffsetY);
                break;
            }
            default: {
                GameRenderer.drawImageTopLeft(graphics, this.imgViewBg, GameConfig.screenWidth - this.imgViewBg.getWidth(), GameConfig.screenHeight - 420 + bgOffsetY);
            }
        }
        switch (currentStage) {
            case 2:
            case 3: {
                GameRenderer.drawParticles(graphics, 2, this.imgLeaves);
                return;
            }
            case 6:
            case 7: {
                int i;
                int baseY = GameConfig.screenHeight - 420 + bgOffsetY;
                for (i = 0; i < this.rainX.length; ++i) {
                    if (GameRenderer.randomInt(0, 99) != 0) {
                        continue;
                    }
                    this.rainActive[i] = true;
                }
                for (i = 0; i < this.rainX.length; ++i) {
                    if (this.rainActive[i]) {
                        if (frameCounter % 3 == 0) {
                            int idx = i;
                            this.rainFrame[idx] = this.rainFrame[idx] + 1;
                        }
                        if (this.rainFrame[i] > 2) {
                            this.rainFrame[i] = 0;
                            this.rainActive[i] = false;
                        }
                    }
                    GameRenderer.drawImageRegion(graphics, this.imgBoss, this.rainX[i], this.rainY[i] + baseY, this.rainFrame[i] * this.imgBoss.getWidth() / 3, 0, this.imgBoss.getWidth() / 3, this.imgBoss.getHeight());
                }
                return;
            }
            case 10:
            case 11: {
                if (this.imgTitleLogo != null) {
                    if (this.titleScrollDir == 1) {
                        ++this.titleScrollX;
                        if (this.titleScrollX >= 0) {
                            this.titleScrollDir = 0;
                        }
                    } else {
                        --this.titleScrollX;
                        if (this.titleScrollX <= GameConfig.screenWidth - this.imgTitleLogo.getWidth()) {
                            this.titleScrollDir = 1;
                        }
                    }
                    GameRenderer.drawImageTopLeft(graphics, this.imgTitleLogo, this.titleScrollX, GameConfig.screenHeight - 420 + bgOffsetY);
                }
                if (this.imgSubTitle == null) {
                    break;
                }
                GameRenderer.drawImageTopLeft(graphics, this.imgSubTitle, GameConfig.screenWidth - this.imgSubTitle.getWidth(), GameConfig.screenHeight - 420 + bgOffsetY);
            }
        }
    }

    private static void drawLevelNotification(Graphics graphics) {
        if (Player.selectedLevel >= 0) {
            if (Player.selectedLevel % 4 < 2) {
                GameRenderer.drawBitmapText(imgFontExtra, GameStrings.charSetExtra, graphics, levelFileNames[0] + levelFileNames[1], GameConfig.screenWidth / 2, GameConfig.screenHeight / 10, 25, 25, 11, 0, 17, 0);
            }
        } else {
            GameCanvas.levelFileNames[0] = "";
            GameCanvas.levelFileNames[1] = "";
        }
        --Player.selectedLevel;
    }

    private void drawPowerUpBar(Graphics graphics, int bgColor, int fgColor) {
        graphics.setClip(GameConfig.screenWidth >> 2, 10, GameConfig.screenWidth >> 1, 8);
        graphics.setColor(bgColor);
        graphics.fillRect(GameConfig.screenWidth >> 2, 10, GameConfig.screenWidth >> 1, 8);
        graphics.setColor(fgColor);
        graphics.fillRect((GameConfig.screenWidth >> 2) + 2, 12, ((GameConfig.screenWidth >> 1) - 2) * Player.powerUpTimer / 160, 4);
        GameRenderer.init(graphics, this.imgMenuBg, (GameConfig.screenWidth >> 2) + 1 + ((GameConfig.screenWidth >> 1) - 2) * Player.powerUpTimer / 160, 7);
    }

    private void drawSmsProgress(Graphics graphics) {
        this.drawMenuBackground(graphics);
        if (GameConfig.screenWidth == 128) {
            this.drawDialogFrame(graphics, 120, GameConfig.screenHeight - 5);
        } else if (GameConfig.screenWidth == 176) {
            this.drawDialogFrame(graphics, 160, 204);
        } else if (GameConfig.screenWidth == 208) {
            this.drawDialogFrame(graphics, 160, 204);
        } else if (GameConfig.screenWidth == 240) {
            this.drawDialogFrame(graphics, 220, 260);
        } else if (GameConfig.screenWidth == 320) {
            this.drawDialogFrame(graphics, 260, 240);
        } else if (GameConfig.screenWidth == 360) {
            this.drawDialogFrame(graphics, 320, 430);
        }
        GameRenderer.drawTextWithShadow(graphics, "正在获取积分", this.slideOffset + GameConfig.screenWidth / 2, GameConfig.screenHeight / 2, 0, 0xFEFEFE, 17);
    }

    private void drawRankScreen(Graphics graphics) {
        this.drawMenuBackground(graphics);
        if (GameConfig.screenWidth == 128) {
            this.drawDialogFrame(graphics, 120, GameConfig.screenHeight - 5);
        } else if (GameConfig.screenWidth == 176) {
            this.drawDialogFrame(graphics, 160, 204);
        } else if (GameConfig.screenWidth == 208) {
            this.drawDialogFrame(graphics, 160, 204);
        } else if (GameConfig.screenWidth == 240) {
            this.drawDialogFrame(graphics, 230, 300);
        } else if (GameConfig.screenWidth == 320) {
            this.drawDialogFrame(graphics, 260, 240);
            graphics.setClip(0, 0, GameConfig.screenWidth, GameConfig.screenHeight);
            graphics.setColor(15394766);
            graphics.fillRect(42, 15, 236, 218);
        } else if (GameConfig.screenWidth == 360) {
            this.drawDialogFrame(graphics, 320, 430);
        }
        GameRenderer.drawBitmapText(imgFontMain, GameStrings.charSetMain, graphics, "QQ社区", 0, GameConfig.screenHeight - 20, 20, 20, 9, 0, 20, 1);
        GameRenderer.drawControls(graphics, 0);
    }

    private void drawSmsFailed(Graphics graphics) {
        this.drawMenuBackground(graphics);
        if (GameConfig.screenWidth == 128) {
            this.drawDialogFrame(graphics, 120, GameConfig.screenHeight - 5);
        } else if (GameConfig.screenWidth == 176) {
            this.drawDialogFrame(graphics, 160, 204);
        } else if (GameConfig.screenWidth == 208) {
            this.drawDialogFrame(graphics, 160, 204);
        } else if (GameConfig.screenWidth == 240) {
            this.drawDialogFrame(graphics, 220, 260);
        } else if (GameConfig.screenWidth == 320) {
            this.drawDialogFrame(graphics, 260, 240);
        } else if (GameConfig.screenWidth == 360) {
            this.drawDialogFrame(graphics, 320, 430);
        }
        GameRenderer.drawTextWithShadow(graphics, "获取QQ积分失败", this.slideOffset + GameConfig.screenWidth / 2, GameConfig.screenHeight / 2, 0, 0xFEFEFE, 17);
        GameRenderer.drawControls(graphics, 0);
    }

    private void drawCenteredTitle(Graphics graphics, String title, int y) {
        GameRenderer.drawBitmapText(imgFontMain, GameStrings.charSetMain, graphics, title, this.slideOffset + GameConfig.screenWidth / 2, y, 20, 20, 9, 0, 17, 0);
    }

    private void drawMenuItems(Graphics graphics, String[] items, int startY, int[] highlights) {
        int i;
        this.menuStartY = startY;
        this.menuItemHeight = 26;
        this.menuItemCount = items.length;
        if (GameConfig.screenWidth == 360) {
            this.menuItemHeight = 41;
        }
        for (i = 0; i < this.menuItemCount; ++i) {
            GameRenderer.drawBitmapText(imgFontMain, GameStrings.charSetMain, graphics, items[i], this.slideOffset + GameConfig.screenWidth / 2, startY + i * this.menuItemHeight, 20, 20, 9, 2, 17, highlights[i]);
        }
        if (this.isTransitioning) {
            i = items[this.hoveredMenuIdx].length() * 20;
            int arrowX = GameConfig.screenWidth / 2 - i / 2 - this.imgLevelSelectBg.getWidth() - 15;
            if (arrowX < 18) {
                arrowX = 18;
            }
            startY = startY + 0 + this.hoveredMenuIdx * this.menuItemHeight;
            if (GameConfig.screenWidth == 128) {
                GameRenderer.drawImageTopLeft(graphics, this.imgLevelSelectBg, arrowX, startY);
                return;
            }
            int imgW = this.imgLevelSelectBg.getWidth();
            i = this.imgLevelSelectBg.getHeight() / 4;
            GameRenderer.drawImageRegion(graphics, this.imgLevelSelectBg, arrowX, startY, 0, frameCounter % 4 * i, imgW, i);
        }
    }

    private void drawDialogFrame(Graphics graphics, int frameW, int frameH) {
        int frameX = (GameConfig.screenWidth - frameW) / 2 + this.slideOffset;
        int frameY = (GameConfig.screenHeight - frameH) / 2;
        int innerH = frameH - GameConfig.spriteFrames[0][3] - GameConfig.spriteFrames[2][3];
        int innerW = frameW - 2 * GameConfig.spriteFrames[0][2];
        graphics.setColor(15783565);
        graphics.setClip(frameX + GameConfig.spriteFrames[6][2] - 1, frameY + GameConfig.spriteFrames[4][3] - 1, innerW + 2, innerH + 2);
        graphics.fillRect(frameX + GameConfig.spriteFrames[6][2] - 1, frameY + GameConfig.spriteFrames[4][3] - 1, innerW + 2, innerH + 2);
        if (this.imgGround != null) {
            --this.cloudScrollX;
            if (this.cloudScrollX < 20 - this.imgGround.getWidth()) {
                this.cloudScrollX = GameConfig.screenWidth;
            }
            graphics.setClip(20 + this.slideOffset, frameY + frameH - GameConfig.spriteFrames[5][3] - this.imgCloud.getHeight() - this.imgGround.getHeight(), GameConfig.screenWidth - 40 + this.slideOffset, this.imgGround.getHeight());
            graphics.drawImage(this.imgGround, this.cloudScrollX + this.slideOffset, frameY + frameH - GameConfig.spriteFrames[5][3] - this.imgCloud.getHeight() - this.imgGround.getHeight(), 20);
        }
        if (this.imgCloud != null) {
            GameRenderer.init(graphics, this.imgCloud, GameConfig.screenWidth / 2 + this.slideOffset, frameY + frameH - GameConfig.spriteFrames[5][3] - this.imgCloud.getHeight());
        }
        if (this.imgVictoryBg == null) {
            graphics.setColor(15783565);
            graphics.setClip(0, 0, GameConfig.screenWidth, GameConfig.screenHeight);
            graphics.fillRect(frameX, frameY, frameW, frameH);
            graphics.setColor(10323004);
            graphics.drawRect(frameX, frameY, frameW, frameH);
        } else {
            int remainder;
            GameRenderer.drawImageRegion(graphics, this.imgVictoryBg, frameX, frameY, GameConfig.spriteFrames[0][0], GameConfig.spriteFrames[0][1], GameConfig.spriteFrames[0][2], GameConfig.spriteFrames[0][3]);
            GameRenderer.drawImageRegion(graphics, this.imgVictoryBg, frameX + frameW - GameConfig.spriteFrames[1][2], frameY, GameConfig.spriteFrames[1][0], GameConfig.spriteFrames[1][1], GameConfig.spriteFrames[1][2], GameConfig.spriteFrames[1][3]);
            GameRenderer.drawImageRegion(graphics, this.imgVictoryBg, frameX, frameY + frameH - GameConfig.spriteFrames[2][3], GameConfig.spriteFrames[2][0], GameConfig.spriteFrames[2][1], GameConfig.spriteFrames[2][2], GameConfig.spriteFrames[2][3]);
            GameRenderer.drawImageRegion(graphics, this.imgVictoryBg, frameX + frameW - GameConfig.spriteFrames[3][2], frameY + frameH - GameConfig.spriteFrames[3][3], GameConfig.spriteFrames[3][0], GameConfig.spriteFrames[3][1], GameConfig.spriteFrames[3][2], GameConfig.spriteFrames[3][3]);
            int tileCount = innerW / GameConfig.spriteFrames[4][2];
            for (remainder = 0; remainder < tileCount; ++remainder) {
                GameRenderer.drawImageRegion(graphics, this.imgVictoryBg, frameX + GameConfig.spriteFrames[0][2] + remainder * GameConfig.spriteFrames[4][2], frameY, GameConfig.spriteFrames[4][0], GameConfig.spriteFrames[4][1], GameConfig.spriteFrames[4][2], GameConfig.spriteFrames[4][3]);
                GameRenderer.drawImageRegion(graphics, this.imgVictoryBg, frameX + GameConfig.spriteFrames[2][2] + remainder * GameConfig.spriteFrames[5][2], frameY + frameH - GameConfig.spriteFrames[5][3], GameConfig.spriteFrames[5][0], GameConfig.spriteFrames[5][1], GameConfig.spriteFrames[5][2], GameConfig.spriteFrames[5][3]);
            }
            remainder = innerW % GameConfig.spriteFrames[4][2];
            if (remainder > 0) {
                GameRenderer.drawImageRegion(graphics, this.imgVictoryBg, frameX + GameConfig.spriteFrames[0][2] + tileCount * GameConfig.spriteFrames[4][2], frameY, GameConfig.spriteFrames[4][0], GameConfig.spriteFrames[4][1], remainder, GameConfig.spriteFrames[4][3]);
                GameRenderer.drawImageRegion(graphics, this.imgVictoryBg, frameX + GameConfig.spriteFrames[2][2] + tileCount * GameConfig.spriteFrames[5][2], frameY + frameH - GameConfig.spriteFrames[5][3], GameConfig.spriteFrames[5][0], GameConfig.spriteFrames[5][1], remainder, GameConfig.spriteFrames[5][3]);
            }
            for (innerW = 0; innerW < innerH / GameConfig.spriteFrames[6][3]; ++innerW) {
                GameRenderer.drawImageRegion(graphics, this.imgVictoryBg, frameX, frameY + GameConfig.spriteFrames[0][3] + innerW * GameConfig.spriteFrames[6][3], GameConfig.spriteFrames[6][0], GameConfig.spriteFrames[6][1], GameConfig.spriteFrames[6][2], GameConfig.spriteFrames[6][3]);
                GameRenderer.drawImageRegion(graphics, this.imgVictoryBg, frameX + frameW - GameConfig.spriteFrames[7][2], frameY + GameConfig.spriteFrames[0][3] + innerW * GameConfig.spriteFrames[7][3], GameConfig.spriteFrames[7][0], GameConfig.spriteFrames[7][1], GameConfig.spriteFrames[7][2], GameConfig.spriteFrames[7][3]);
            }
            innerW = innerH % GameConfig.spriteFrames[6][3];
            if (innerW > 0) {
                GameRenderer.drawImageRegion(graphics, this.imgVictoryBg, frameX, frameY + GameConfig.spriteFrames[0][3] + innerH / GameConfig.spriteFrames[6][3] * GameConfig.spriteFrames[6][3], GameConfig.spriteFrames[6][0], GameConfig.spriteFrames[6][1], GameConfig.spriteFrames[6][2], innerW);
                GameRenderer.drawImageRegion(graphics, this.imgVictoryBg, frameX + frameW - GameConfig.spriteFrames[7][2], frameY + GameConfig.spriteFrames[0][3] + innerH / GameConfig.spriteFrames[7][3] * GameConfig.spriteFrames[7][3], GameConfig.spriteFrames[7][0], GameConfig.spriteFrames[7][1], GameConfig.spriteFrames[7][2], innerW);
            }
        }
        GameRenderer.drawImageTopLeft(graphics, this.imgStoryBg, frameX, frameY);
        GameRenderer.drawImageTopLeft(graphics, this.imgRankBg, frameX + frameW - this.imgRankBg.getWidth(), frameY);
        GameRenderer.drawImageTopLeft(graphics, this.imgPlayer, frameX + frameW - this.imgPlayer.getWidth(), frameY + frameH - this.imgPlayer.getHeight());
    }

    private void drawScrollableHelp(Graphics graphics, String helpText) {
        if (GameConfig.screenWidth == 128) {
            this.drawDialogFrame(graphics, 120, GameConfig.screenHeight - 5);
            if (GameConfig.screenHeight == 128) {
                GameRenderer.drawScrollableText(graphics, helpText, 10 + this.slideOffset, 15, 102, 89, 0);
                return;
            }
            if (GameConfig.screenHeight == 149) {
                GameRenderer.drawScrollableText(graphics, helpText, 10 + this.slideOffset, 15, 102, 89, 0);
                return;
            }
            GameRenderer.drawScrollableText(graphics, helpText, 10 + this.slideOffset, 28, 102, 98, 0);
            return;
        }
        if (GameConfig.screenWidth == 176) {
            this.drawDialogFrame(graphics, 160, 204);
            GameRenderer.drawScrollableText(graphics, helpText, 32 + this.slideOffset, 44, 115, 130, 0);
            return;
        }
        if (GameConfig.screenWidth == 208) {
            this.drawDialogFrame(graphics, 160, 204);
            GameRenderer.drawScrollableText(graphics, helpText, 42 + this.slideOffset, 54, 128, 105, 0);
            return;
        }
        if (GameConfig.screenWidth == 240) {
            this.drawDialogFrame(graphics, 220, 260);
            GameRenderer.drawScrollableText(graphics, helpText, 42 + this.slideOffset, 74, 158, 185, 0);
            return;
        }
        if (GameConfig.screenWidth == 320) {
            this.drawDialogFrame(graphics, 260, 240);
            GameRenderer.drawScrollableText(graphics, helpText, 62 + this.slideOffset, 40, 198, 160, 0);
            return;
        }
        if (GameConfig.screenWidth == 360) {
            this.drawDialogFrame(graphics, 320, 430);
            GameRenderer.drawScrollableText(graphics, helpText, 76 + this.slideOffset, 178, 212, 320, 0);
        }
    }

    private void drawTouchControls(Graphics graphics, int flags) {
        if (this.menuDirection == 0) {
            return;
        }
        Image[] btnImgs = new Image[6];
        btnImgs[0] = this.imgButtons[0];
        btnImgs[1] = this.imgButtons[0];
        btnImgs[2] = this.imgButtons[2];
        btnImgs[3] = this.imgButtons[4];
        btnImgs[4] = this.imgButtons[6];
        btnImgs[5] = this.imgButtons[6];
        graphics.setClip(0, 0, GameConfig.screenWidth, GameConfig.screenHeight);
        if (((byte) flags & 1) != 0) {
            btnImgs[0] = this.imgButtons[1];
        }
        if (((byte) flags & 2) != 0) {
            btnImgs[1] = this.imgButtons[1];
        }
        if (((byte) flags & 4) != 0) {
            btnImgs[2] = this.imgButtons[3];
        }
        if (((byte) flags & 8) != 0) {
            btnImgs[3] = this.imgButtons[5];
        }
        if (((byte) flags & 0x10) != 0) {
            btnImgs[4] = this.imgButtons[7];
        }
        if (((byte) flags & 0x20) != 0) {
            btnImgs[5] = this.imgButtons[7];
        }
        graphics.drawImage(btnImgs[0], (GameConfig.screenWidth >> 1) - 82, GameConfig.screenHeight, 40);
        graphics.drawRegion(btnImgs[1], 0, 0, btnImgs[1].getWidth(), btnImgs[1].getHeight(), 2, (GameConfig.screenWidth >> 1) + 82, GameConfig.screenHeight, 36);
        graphics.drawImage(btnImgs[2], GameConfig.screenWidth >> 1, GameConfig.screenHeight, 33);
        graphics.drawImage(btnImgs[3], GameConfig.screenWidth >> 1, 0, 17);
        graphics.drawImage(btnImgs[4], (GameConfig.screenWidth >> 1) - 82, GameConfig.screenHeight - 90, 40);
        graphics.drawRegion(btnImgs[5], 0, 0, btnImgs[1].getWidth(), btnImgs[1].getHeight(), 2, (GameConfig.screenWidth >> 1) + 82, GameConfig.screenHeight - 90, 36);
    }

    public static int worldToScreenY(int worldPos) {
        return worldPos - scrollOffset;
    }

    public static int worldToScreenX(int worldPos) {
        return worldPos * GameConfig.screenWidth >> 7;
    }

    public static int worldToScreenYScale(int worldPos) {
        return worldPos * GameConfig.screenHeight >> 7;
    }

    static {
        debugText = "";
        isGameRunning = false;
        stateTimer = 0;
        frameCounter = 0;
        stateFrame = 0;
        isPaused = false;
        currentStage = 0;
        projectiles = new Projectile[300];
        levelFileNames = new String[]{"", ""};
        imgEffects = new Image[19];
    }
}