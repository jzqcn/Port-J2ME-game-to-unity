package com.xy;

import javax.microedition.lcdui.Graphics;
import javax.microedition.lcdui.Image;

public final class TitleScreen {
    private int tickCounter = 0;
    private int phaseDuration;
    private int phase;
    private Image logoImage1;
    private Image logoImage2;
    public static SpriteData tileMap;
    public static SpriteAnimator renderer;
    private static Image[] menuImages;
    private GameCanvas gameCanvas;

    public TitleScreen(GameCanvas canvas) {
        this.gameCanvas = canvas;
        this.phase = 10;
        this.phaseDuration = 35;
    }

    public final void update() {
        // 原版由 GameCanvas 每帧驱动 SpriteAnimator.tick()，移植版把这一句漏掉了，
        // 结果 gj.dat 的厂商 logo 动画永远停在第 0 帧。这里补上。
        // (phase 0/1/2 是 128 宽低分辨率版的静态 z1/z0 logo 流程，此时 renderer 还没创建)
        if (renderer != null) {
            renderer.tick();
        }
        switch (this.phase) {
            case 0: {
                ++this.tickCounter;
                if (this.logoImage1 == null) {
                    this.logoImage1 = GameRenderer.loadPng(GameConfig.resourcePath + "z1");
                }
                if (this.tickCounter != this.phaseDuration) break;
                this.tickCounter = 0;
                this.phase = 1;
                return;
            }
            case 1: {
                ++this.tickCounter;
                this.logoImage1 = null;
                if (this.logoImage2 == null) {
                    this.logoImage2 = GameRenderer.loadPng(GameConfig.resourcePath + "z0");
                }
                if (this.tickCounter != this.phaseDuration) break;
                this.tickCounter = 0;
                this.phase = 2;
                return;
            }
            case 2: {
                this.logoImage2 = null;
                if (InputManager.keyStates[4] == 1 || InputManager.keyStates[6] == 1) {
                    if (SoundManager.volumeLevel == 0) {
                        SoundManager.volumeLevel = 2;
                    }
                    GameCanvas.changeState((byte)2, true);
                }
                if (InputManager.keyStates[5] != 1) break;
                SoundManager.volumeLevel = 0;
                GameCanvas.changeState((byte)2, true);
                System.out.println("update case 2");
                return;
            }
            case 10: {
                ++this.tickCounter;
                if (this.tickCounter == 1) {
                    TitleScreen.loadResources();
                }
                if (this.tickCounter != this.phaseDuration) break;
                this.tickCounter = 0;
                // gj.dat 只有 1 个 action(索引 0)。原版这里是 a.c(1) = resetFrame(1)，
                // 移植时误写成 setAction(1)，会让 tick()/draw() 里的 action 越界直接 return，
                // 后面的版权动画一帧都画不出来。
                renderer.resetFrame(1);
                this.phase = 11;
                System.out.println("case 10");
                return;
            }
            case 11: {
                if (InputManager.keyStates[4] == 1 || InputManager.keyStates[6] == 1) {
                    renderer.setDirection(1);
                    renderer.setNoLoop(true);
                    if (SoundManager.volumeLevel == 0) {
                        SoundManager.volumeLevel = 2;
                    }
                    System.out.println("case 1111");
                    this.tickCounter = 0;
                    this.phase = 12;
                    this.gameCanvas.soundManager.playSound(GameConfig.soundIds[15], 1);
                    return;
                }
                if (InputManager.keyStates[5] == 1) {
                    renderer.setDirection(1);
                    renderer.setNoLoop(true);
                    SoundManager.volumeLevel = 0;
                    this.tickCounter = 0;
                    this.phase = 12;
                    System.out.println("case 11");
                    return;
                }
                if (++this.tickCounter >= 150) {
                    this.tickCounter = 0;
                    // 超时也要切到 direction 1 的 25 帧版权动画, 否则 phase 12 等不到 isFinished。
                    renderer.setDirection(1);
                    renderer.setNoLoop(true);
                    this.phase = 12;
                    System.out.println("case 11 timeout");
                }
                return;
            }
            case 12: {
                // 原版是等动画播完(noLoop -> isFinished)再进加载流程；
                // direction 1 有 25 帧、累计 50+ tick，原来固定等 30 帧会把版权动画拦腰截断。
                if (renderer != null && !renderer.isFinished() && this.tickCounter < 240) {
                    ++this.tickCounter;
                    break;
                }
                this.tickCounter = 0;
                System.out.println("case 12 done");
                GameCanvas.changeState((byte)2, true);
                return;
            }
        }
    }

    private static void loadResources() {
        tileMap = new SpriteData();
        tileMap.load(GameConfig.resourcePath + "g/gj.dat", null, new int[]{});
        menuImages = GameConfig.screenWidth == 128 ? new Image[7] : new Image[12];
        for (int i = 0; i < menuImages.length; ++i) {
            menuImages[i] = GameRenderer.loadPng(GameConfig.resourcePath + "g/" + i);
            tileMap.setImage(i, menuImages[i]);
        }
        renderer = new SpriteAnimator(tileMap);
        renderer.setDirection(0);
        renderer.setNoLoop(false);
    }

    public final void draw(Graphics graphics) {
        switch (this.phase) {
            case 0: {
                GameRenderer.fillScreen(graphics, 0xFFFFFF);
                if (this.logoImage1 == null) break;
                graphics.drawImage(this.logoImage1, GameConfig.screenWidth / 2, GameConfig.screenHeight / 2, 3);
                return;
            }
            case 1: {
                GameRenderer.fillScreen(graphics, 0xFFFFFF);
                if (this.logoImage2 == null) break;
                graphics.drawImage(this.logoImage2, GameConfig.screenWidth / 2, GameConfig.screenHeight / 2, 3);
                return;
            }
            case 2: {
                GameRenderer.fillScreen(graphics, 0xFFFFFF);
                graphics.setColor(0);
                graphics.drawString("是", 1, GameConfig.screenHeight - 1, 36);
                graphics.drawString("否", GameConfig.screenWidth - 1, GameConfig.screenHeight - 1, 40);
                graphics.drawString("开启声音？", GameConfig.screenWidth /2, (GameConfig.screenHeight /2) + 20, 17);
                int boxY = GameConfig.screenHeight;
                int boxX = GameConfig.screenWidth;
                boxX = (boxX / 2) - 32;
                boxY = (boxY / 2) - 48;
                graphics.setColor(0x505050);
                graphics.fillRoundRect(boxX - 1, boxY - 1, 66, 66, 16, 16);
                graphics.setColor(0xFFFFFF);
                graphics.fillRoundRect(boxX, boxY, 64, 64, 16, 16);
                graphics.setColor(22708);
                graphics.fillRoundRect(boxX + 2, boxY + 2, 60, 60, 16, 16);
                graphics.setColor(0x505050);
                graphics.fillArc(boxX + 12, (boxY += 2) + 36, 16, 16, 0, 360);
                graphics.fillArc(boxX + 36, boxY + 32, 16, 16, 0, 360);
                graphics.drawLine(boxX + 12 + 8, boxY + 36 + 8, boxX + 12 + 16, boxY + 36 + 8);
                graphics.drawLine(boxX + 36 + 8, boxY + 32 + 8, boxX + 36 + 16, boxY + 32 + 8);
                graphics.fillRect(boxX + 24, boxY + 12, 4, 34);
                graphics.fillRect(boxX + 24, boxY + 12, 24, 4);
                graphics.fillRect(boxX + 48, boxY + 12, 4, 26);
                graphics.setColor(0xFFFFFF);
                graphics.fillArc((boxX -= 2) + 12, (boxY -= 2) + 36, 16, 16, 0, 360);
                graphics.fillArc(boxX + 36, boxY + 32, 16, 16, 0, 360);
                graphics.fillRect(boxX + 24, boxY + 12, 4, 34);
                graphics.fillRect(boxX + 24, boxY + 12, 24, 4);
                graphics.fillRect(boxX + 48, boxY + 12, 4, 26);
                System.out.println("draw case 2");
                return;
            }
            case 10: {
                GameRenderer.fillScreen(graphics, 0);
                // 原版是 renderer.draw(graphics, 0, 0)，不是粒子效果。
                // 移植时把混淆后的 SpriteAnimator.a(Graphics,int,int) 错认成
                // GameRenderer.a(Graphics,int,Image[])，于是把 g/0..11.png 当落叶随机撒：
                // 粒子 vx=-5..-3、vy=3..7 恒向左下，看起来就是"整屏从右上往左下滚动"。
                if (renderer != null) {
                    renderer.draw(graphics, 0, 0);
                }
                return;
            }
            case 11: {
                GameRenderer.fillScreen(graphics, 0);
                if (renderer != null) {
                    renderer.draw(graphics, 0, 0);
                }
                if (GameCanvas.frameCounter % 20 <= 10) {
                    GameRenderer.drawTextWithShadow(graphics, "按确认键继续", GameConfig.screenWidth / 2, GameConfig.screenHeight - 40, 0xFFFFFF, 0, 33);
                }
                return;
            }
            case 12: {
                GameRenderer.fillScreen(graphics, 0);
                if (renderer != null) {
                    renderer.draw(graphics, 0, 0);
                }
                return;
            }
        }
    }
}
