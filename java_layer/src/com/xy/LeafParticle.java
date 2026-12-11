package com.xy;

import javax.microedition.lcdui.Graphics;

public final class LeafParticle {
    private int frameIndex;
    private int x;
    private int y;
    private int halfWidth;
    private int dropHeight;
    private int speed;
    private int quadA;
    private int quadB;
    private int quadC;
    private int direction;
    private int scale = 100;
    private int[] pos = new int[2];

    public LeafParticle(int posx, int posy) {
        //原版 com.xy.g: 横向宽度和下落高度是两次独立随机(5~60), 之前把 dropHeight 直接等于 halfWidth
        int halfWidth = GameRenderer.randomInt(5, 60);
        int dropHeight = GameRenderer.randomInt(5, 60);
        int speed = GameRenderer.randomInt(6, 12);

        this.pos[0] = posx;
        this.x = posx;
        this.y = posy;
        this.halfWidth = halfWidth;
        this.dropHeight = dropHeight;
        this.speed = speed;

        int midX = this.x + this.halfWidth / 2;
        int topY = this.y - this.dropHeight;
        int rightX = this.x + this.halfWidth;
        int startY = this.y;
        //原版抛物线: 用 posy(y) 参与系数计算(起点 y 与终点 y 相同, 首项为 0),
        //之前误写成用 posx 计算, 叶子会被抛到屏幕外/只剩一小块
        this.quadB = ((startY - startY) * (this.x * this.x - midX * midX) - (startY - topY) * (this.x * this.x - rightX * rightX)) * this.scale
                / ((this.x - rightX) * (this.x * this.x - midX * midX) - (this.x - midX) * (this.x * this.x - rightX * rightX));
        this.quadA = ((startY - topY) * this.scale - this.quadB * (this.x - midX)) / (this.x * this.x - midX * midX);
        this.quadC = startY * this.scale - this.quadA * this.x * this.x - this.quadB * this.x;
        this.direction = GameRenderer.randomInt(0, 1);
        this.frameIndex = GameRenderer.randomInt(0, 3);
    }

    public final void update() {
        this.pos[1] = (this.quadA * this.x * this.x + this.quadB * this.x + this.quadC) / this.scale;
        this.x += this.speed;
        this.pos[0] = this.direction == 0 ? this.pos[0] - this.speed : this.pos[0] + this.speed;
    }

    public final void draw(Graphics graphics) {
        //imgBossSprite 在换关/回菜单时会被卸载, 为空时直接跳过, 避免 NPE 打断整帧绘制
        if (GameCanvas.imgBossSprite == null) {
            return;
        }
        int spriteWidth = GameCanvas.imgBossSprite.getWidth();
        int spriteHeight = GameCanvas.imgBossSprite.getHeight() / 3;
        GameRenderer.drawImageRegion(graphics, GameCanvas.imgBossSprite, this.pos[0], this.pos[1], 0, (GameCanvas.frameCounter + this.frameIndex) % 3 * spriteHeight, spriteWidth, spriteHeight);
    }

    public final int[] getPosition() {
        return this.pos;
    }
}