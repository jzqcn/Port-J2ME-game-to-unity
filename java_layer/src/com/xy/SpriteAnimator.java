package com.xy;
import javax.microedition.lcdui.Graphics;
import javax.microedition.lcdui.Image;

public final class SpriteAnimator {
    private SpriteData spriteData;
    private int[] state = new int[12];
    private Image[] images;
    /*
    state[0]	动作 (action) — 如站立、行走、攻击等
    state[1]	朝向 (direction) — 如上、下、左、右
    state[2]	当前帧 (frame)
    state[4]	帧内计时器 (tickCounter)
    state[5]	绘制标志
    state[6]	是否暂停
    state[7]	是否播放完毕
    state[8]	是否循环播放
    state[9]	隐藏标志
     */

    public SpriteAnimator(SpriteData data) {
        this.spriteData = data;
        this.images = data.images;
    }

    public final void setAction(int actionId) {
        this.state[0] = actionId;
        this.setDirection(0);
    }

    public final int getAction() {
        return this.state[0];
    }

    public final void setDirection(int value) {
        this.state[1] = value;
        this.resetFrame(0);
    }

    public final int getDirection() {
        return this.state[1];
    }

    public final void resetFrame(int value) {
        this.state[2] = value;
        this.state[4] = 0;
        this.state[7] = 0;
        this.state[6] = 0;
        this.state[9] = 0;
        this.setNoLoop(false);
    }

    public final int getFrame() {
        return this.state[2];
    }

    public final int getFrameCount() {
        int action = this.state[0];
        int direction = this.state[1];
        int frame = this.state[2];
        Object[] sequences = (Object[]) this.spriteData.spriteData[action][1];
        Object[][] frames = (Object[][]) sequences[direction];
        byte[] frameData = (byte[]) frames[frame][0];
        return frameData[0] & 0xFF;
    }

    public final boolean isFinished() {
        return this.state[7] != 0;
    }

    public final void setNoLoop(boolean flag) {
        this.state[8] = (!flag ? 1 : 0);
    }

    public final void setPaused(boolean flag) {
        this.state[6] = (flag ? 1 : 0);
    }

    public final void tick() {
        int action = this.state[0];
        int direction = this.state[1];
        int frame = this.state[2];
        int tickCounter = this.state[4];
        int isPaused = this.state[6];
        int isFinished = this.state[7];
        int isLooping = this.state[8];

        // 越界保护: action 可能被设成一个该 .dat 里不存在的动作(原版这里也有这个判断, 移植时被注释掉了),
        // 否则会抛 ArrayIndexOutOfBoundsException 把游戏线程直接打死(表现为卡住)
        if (this.spriteData == null || this.spriteData.spriteData == null
                || action >= this.spriteData.spriteData.length
                || this.spriteData.spriteData[action] == null) {
            return;
        }
        Object[] sequences = (Object[]) this.spriteData.spriteData[action][1];
        if (sequences == null || direction >= sequences.length) {
            return;
        }
        Object[][] frames = (Object[][]) sequences[direction];
        if (frames == null || frame >= frames.length) {
            return;
        }
        if (isPaused != 0 || isFinished != 0) {
            return;
        }

        int frameDelay = ((byte[]) frames[frame][0])[1] & 0xFF;
        if (tickCounter >= frameDelay) {
            this.state[4] = 0;
            if (frame >= frames.length - 1) {
                this.state[2] = 0;
                if (isLooping == 1) {
                    return;
                }
                this.state[2] = frames.length - 1;
                this.state[4] = ((byte[]) frames[frames.length - 1][0])[1] & 0xFF;
                this.state[7] = 1;
                return;
            }
            this.state[2] = frame + 1;
            return;
        }
        this.state[4] = tickCounter + 1;
    }

    public final void draw(Graphics graphics, int n2, int n3) {
        if (this.state[9] == 0) {
            this.spriteData.draw(graphics, n2, n3, this.images,this.state[0],this.state[1],this.state[2],this.state[5]);
        }
    }

    //兼容旧的反编译命名(原版 a.b(I) / a.a(Z)); 真正的语义:
    //onHit(n) = setDirection(n); reset(true) = 循环, reset(false) = 播一次
    //(原版 a(true) 是循环, 本工程 setNoLoop 的布尔值与原版相反, 所以这里取反)
    public final void onHit(int n) {
        this.setDirection(n);
    }

    public final void reset(boolean loop) {
        this.setNoLoop(!loop);
    }

    public final boolean isScrollAtEnd() {
        return GameRenderer.isScrollAtEnd();
    }

    public final void drawParticles(Graphics graphics, int unused, Image[] imageArray) {
        GameRenderer.drawParticles(graphics, unused, imageArray);
    }

    public final void initParticles() {
        GameRenderer.initParticles();
    }
}