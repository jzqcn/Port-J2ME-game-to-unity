package com.xy;

import javax.microedition.lcdui.Graphics;
import javax.microedition.lcdui.Image;

/**
 * 第三关 BOSS(青蛙/黑大帅第二形态).
 *
 * 原版逻辑(按 com/xy/p.class 字节码还原):
 *  - 身体精灵 boss2_0.dat 由基类 Boss.renderer/tileMap 承载, 一直画在背景之前;
 *  - 舌头精灵 boss2_1.dat 由本类第二个 animator 承载, 只在动作 2 时画在背景之后(前景),
 *    舌头动画播放到第 8 帧就切换一组"吐舌头"朝向, 循环往复;
 *  - 动作流转: 0(待机) -> 1(准备, 20 帧) -> 2(吐舌头攻击, 直到被打死).
 */
public final class Boss2Frog
extends Boss {
    private static int instanceCount = 0;
    private static int defeatCount = 0;
    //定义动作3(战败)时的帧计数
    private int teleportX;
    //动作2中不断累加的角度计数(原版中只累加未使用, 保留以保持行为一致)
    private int teleportY;
    //boss2_0.dat 的动画(与基类 renderer 是同一个对象)
    private SpriteAnimator animFrames;
    //boss2_1.dat 的舌头数据与动画(第二个 animator)
    private SpriteData tongueData;
    private SpriteAnimator tongueAnim;
    private Image[] images;
    private int[] teleportPattern = new int[]{0, 3, 0, 3, 1, 2, 1, 2};
    private int patternIndex = 0;

    public Boss2Frog(int unused) {
        //测试用: 血量 1, 被打一次即击败(原版是 80)
        super(40);
        if (GameConfig.screenWidth != 128) {
            if (GameConfig.screenWidth == 176) {
                instanceCount = 64;
                defeatCount = 80;
            } else if (GameConfig.screenWidth == 208) {
                instanceCount = 64;
                defeatCount = 82;
            } else if (GameConfig.screenWidth == 240) {
                instanceCount = 64;
                defeatCount = 82;
            } else if (GameConfig.screenWidth == 320) {
                instanceCount = 64;
                defeatCount = 110;
            } else if (GameConfig.screenWidth == 360) {
                instanceCount = 64;
                defeatCount = 65;
            }
        }
        this.setAction((byte)0);
        this.onUpdate();
    }

    public final void onUpdate() {
        try {
            int[] actionIds = new int[]{0};
            int[] imageIds = new int[]{};
            this.images = new Image[1];
            this.images[0] = GameRenderer.loadPng(GameConfig.resourcePath + "boss2");

            //身体: boss2_0.dat, 交给基类的 tileMap/renderer
            SpriteData bodyData = new SpriteData();
            if (!bodyData.load(GameConfig.resourcePath + "boss2_0.dat", actionIds, imageIds)) {
                return;
            }
            bodyData.setImage(0, this.images[0]);
            this.tileMap = bodyData;
            this.renderer = new SpriteAnimator(bodyData);
            this.animFrames = this.renderer;
            //注意: 本工程 SpriteAnimator 的 setNoLoop 语义与原版 a(boolean) 相反
            //(这里 false = 循环播放, true = 播一次停在最后一帧), 下面所有标志位都已按此换算
            this.setAction(0, false);

            //舌头: boss2_1.dat, 单独一个 animator
            int[] actionIds2 = new int[]{0};
            int[] imageIds2 = new int[]{};
            SpriteData tongueData = new SpriteData();
            if (!tongueData.load(GameConfig.resourcePath + "boss2_1.dat", actionIds2, imageIds2)) {
                return;
            }
            tongueData.setImage(0, this.images[0]);
            this.tongueData = tongueData;
            this.tongueAnim = new SpriteAnimator(tongueData);
            this.tongueAnim.setDirection(0);
            this.tongueAnim.setNoLoop(false);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public final void reset(byte action) {
        switch (action) {
            case 0: {
                this.setPosition(instanceCount, defeatCount);
                return;
            }
            case 1: {
                this.setAction(1, false);
                return;
            }
            case 2: {
                this.patternIndex = 1;
                this.setAction(2, false);
                return;
            }
            case 3: {
                if (this.animFrames != null) {
                    this.animFrames.setDirection(6);
                    this.animFrames.setNoLoop(false);
                }
                this.teleportX = 0;
            }
        }
    }

    public final void onHit(byte action) {
        switch (action) {
            case 0: {
                //进入战斗后开始准备动作
                if (GameCanvas.gameState != 18) break;
                this.setAction((byte)1);
                break;
            }
            case 1: {
                //准备 20 帧后进入吐舌头攻击(原版比较的是基类 actionTick, 之前误写成 currentHp < 20)
                if (this.actionTick < 20) break;
                this.setAction((byte)2);
                break;
            }
            case 2: {
                if (this.isFlashing) break;
                this.teleportY = (this.teleportY + 11) % 1440;
                break;
            }
            case 3: {
                //战败退场: 滚动 32 帧后推进剧情
                if (this.teleportX >= 32) {
                    GameCanvas.isScrolling = true;
                }
                ++this.teleportX;
            }
        }
        if (action != 2) return;
        int collisionResult = this.checkCollision();
        if (collisionResult == 0) {
            if (Boss2Frog.isPlayerAttacking()) {
                Boss2Frog.hurtPlayer();
                short damage = Player.maxHp;
                if (this.isFlashing) return;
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
            this.checkPlayerStomp();
            return;
        }
        if (this.currentAction != 2) return;
        //舌头命中玩家 -> 击退玩家
        for (int group = 0; group < 2; ++group) {
            short[][] rects = this.tongueData.getCollisionRects8(0, this.tongueAnim.getFrameCount(), group, 0, 0, 0, 0, 0);
            if (rects == null || rects.length == 0) continue;
            for (int j = 0; j < rects.length; ++j) {
                if (Player.screenX <= this.drawX + rects[j][0] || Player.screenX >= this.drawX + rects[j][0] + rects[j][2] || Player.screenY <= this.drawY + rects[j][1] || Player.screenY - Player.height >= this.drawY + rects[j][1] + rects[j][3]) {
                    continue;
                }
                Boss2Frog.knockbackPlayer();
                return;
            }
        }
    }

    public final void onDefeat() {
        if (this.animFrames != null) {
            this.animFrames.setDirection(6);
            this.animFrames.setNoLoop(false);
        }
    }

    public final void onDefeatEnd() {
        this.setAction((byte)3);
        if (this.animFrames != null) {
            this.animFrames.setDirection(6);
            this.animFrames.setNoLoop(false);
        }
    }

    /** 身体画在背景之前(原版顺序), 因此 Y 用地图卷动值补偿 */
    public final void drawBoss(Graphics graphics) {
        if (this.renderer != null) {
            this.renderer.draw(graphics, this.screenX + GameCanvas.touchX, this.screenY - TileMap.scrollY + GameCanvas.touchY);
            this.renderer.tick();
        }
    }

    /** 舌头画在背景之后(前景层), 并驱动吐舌头的朝向切换 */
    public final void drawTeleportEffect(Graphics graphics) {
        if (this.currentAction != 2 || this.tongueAnim == null) {
            return;
        }
        graphics.setClip(0, 0, GameConfig.screenWidth, GameConfig.screenHeight);
        this.tongueAnim.draw(graphics, this.screenX, this.screenY);
        if (!this.isFlashing) {
            this.tongueAnim.tick();
        }
        if (this.tongueAnim.getFrame() == 8) {
            this.renderer.setDirection(2 + this.teleportPattern[this.patternIndex]);
            this.renderer.setNoLoop(false);
            this.tongueAnim.setDirection(this.teleportPattern[this.patternIndex]);
            this.tongueAnim.setNoLoop(true);
            this.patternIndex = this.patternIndex < this.teleportPattern.length - 1 ? this.patternIndex + 1 : 0;
        }
        if (GameCanvas.gameState == 18) {
            this.drawHpBar(graphics);
        }
    }

    public final void advanceStory() {
        super.advanceStory();
        this.tongueData = null;
        this.tongueAnim = null;
        if (this.images != null) {
            for (int i = 0; i < this.images.length; ++i) {
                this.images[i] = null;
            }
        }
    }
}
