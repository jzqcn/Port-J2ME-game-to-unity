package com.xy;

import javax.microedition.lcdui.Graphics;

public final class TextTyper {
    private int tickCounter;
    private int posX;
    private int posY;
    private int fontSize;
    private int lineHeight = GameRenderer.getFontHeight();
    //typeSpeed 默认给 2: draw() 里会做 tickCounter % typeSpeed, 若为 0 会抛 ArithmeticException
    private int typeSpeed = 2;
    private String[] pages;
    private String currentText;
    public int pageIndex;
    private int charIndex;

    public TextTyper(String[] pages, int x, int y, int fontSize) {
        this.posX = x;
        this.posY = y;
        this.fontSize = fontSize;
        this.pages = pages;
    }

    public final void setLineHeight(int height) {
        this.lineHeight = height > 0 ? height : 22;
    }

    public final void setTypeSpeed(int speed) {
        this.typeSpeed = speed > 0 ? speed : 2;
    }

    public final void draw(Graphics graphics) {
        ++this.tickCounter;
        graphics.setClip(0, 0, GameConfig.screenWidth, GameConfig.screenHeight);
        if (this.tickCounter % this.typeSpeed == 0) {
            ++this.charIndex;
        }
        if (this.charIndex > this.pages[this.pageIndex].length()) {
            this.charIndex = this.pages[this.pageIndex].length();
        }
        this.currentText = this.pages[this.pageIndex].substring(0, this.charIndex);
        String[] lines = GameRenderer.reflowText(this.currentText, this.fontSize);
        for (int i = 0; i < lines.length; ++i) {
            GameRenderer.drawTextWithShadow(graphics, lines[i], this.posX, this.posY + i * this.lineHeight, 7364673, 0xFFFFFF, 20);
        }
    }

    public final boolean advancePage() {
        if (this.charIndex < this.pages[this.pageIndex].length()) {
            this.charIndex = this.pages[this.pageIndex].length();
        } else if (this.pageIndex < this.pages.length - 1) {
            this.charIndex = 0;
            ++this.pageIndex;
        } else {
            return true;
        }
        return false;
    }
}