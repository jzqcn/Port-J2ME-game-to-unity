package com.xy;

import java.util.Random;
import java.util.Vector;
import javax.microedition.lcdui.Font;
import javax.microedition.lcdui.Graphics;
import javax.microedition.lcdui.Image;

public final class GameRenderer {
    private static Particle[] particles;
    private static int activeParticleIndex;
    private static int visibleParticleCount;
    private static int maxParticles;
    private static Random random;
    public static final Font defaultFont;
    private static byte scrollOffset;
    private static byte visibleLineCount;
    private static byte totalLineCount;
    private static boolean needsReflow;
    private static String[] reflowedLines;
    private static int leftControlIdx;
    private static int rightControlIdx;

    public GameRenderer(SpriteData sd) {

    }

    public GameRenderer() {

    }



    //绘制放射状三角特效(明暗交替
    public static void drawRadialEffect(Graphics graphics, int x, int y, int x1, int y1) {
        int i;
        x1 = GameConfig.screenWidth / 5;
        y1 = GameConfig.screenHeight / 5;
        if (GameCanvas.frameCounter % 4 < 2) {
            GameRenderer.fillScreen(graphics, 16417601);
            graphics.setColor(16567140);
            for (i = 0; i <= 2; ++i) {
                graphics.fillTriangle(x, y, (i << 1) * x1, 0, ((i << 1) + 1) * x1, 0);
            }
            for (i = 0; i <= 2; ++i) {
                graphics.fillTriangle(x, y, 0, ((i << 1) + 1) * y1, 0, ((i << 1) + 2) * y1);
            }
            for (i = 0; i <= 2; ++i) {
                graphics.fillTriangle(x, y, (i << 1) * x1, GameConfig.screenHeight, ((i << 1) + 1) * x1, GameConfig.screenHeight);
            }
            for (i = 0; i <= 2; ++i) {
                graphics.fillTriangle(x, y, GameConfig.screenWidth, ((i << 1) + 1) * y1, GameConfig.screenWidth, ((i << 1) + 2) * y1);
            }
            return;
        }
        GameRenderer.fillScreen(graphics, 16567140);
        graphics.setColor(16417601);
        for (i = 0; i <= 2; ++i) {
            graphics.fillTriangle(x, y, (i << 1) * x1, 0, ((i << 1) + 1) * x1, 0);
        }
        for (i = 0; i <= 2; ++i) {
            graphics.fillTriangle(x, y, 0, ((i << 1) + 1) * y1, 0, ((i << 1) + 2) * y1);
        }
        for (i = 0; i <= 2; ++i) {
            graphics.fillTriangle(x, y, (i << 1) * x1, GameConfig.screenHeight, ((i << 1) + 1) * x1, GameConfig.screenHeight);
        }
        for (i = 0; i <= 2; ++i) {
            graphics.fillTriangle(x, y, GameConfig.screenWidth, ((i << 1) + 1) * y1, GameConfig.screenWidth, ((i << 1) + 2) * y1);
        }
    }

    public static void initParticles() {
        particles = null;
        particles = new Particle[maxParticles];
        for (int i = 0; i < maxParticles; i++) {
            GameRenderer.particles[i] = new Particle();
        }
        visibleParticleCount = maxParticles / 5;
    }

    public static void drawParticles(Graphics graphics, int unused, Image[] imageArray) {
        if (particles == null) {
            initParticles();
        }
        if (activeParticleIndex < maxParticles - 1) {
            ++activeParticleIndex;
        }
        visibleParticleCount = (activeParticleIndex / 10 + 1) * maxParticles / 5;
        for (int i = 0; i < visibleParticleCount; ++i) {
            if (!GameRenderer.particles[i].active) {
                GameRenderer.particles[i].x = GameRenderer.randomInt(0, GameConfig.screenWidth);
                GameRenderer.particles[i].y = 0;
                GameRenderer.particles[i].type = GameRenderer.randomInt(1, 5);
                GameRenderer.particles[i].vx = GameRenderer.randomInt(-5, -3);
                GameRenderer.particles[i].vy = GameRenderer.randomInt(3, 7);
                GameRenderer.particles[i].alpha = GameRenderer.randomInt(190, 240);
                GameRenderer.particles[i].active = true;
                continue;
            }
            GameRenderer.particles[i].x += GameRenderer.particles[i].vx;
            if (GameRenderer.particles[i].x < 0) {
                GameRenderer.particles[i].x = GameConfig.screenWidth;
            }
            GameRenderer.particles[i].y += GameRenderer.particles[i].vy;
            if (GameRenderer.particles[i].y <= GameConfig.screenHeight) continue;
            GameRenderer.particles[i].active = false;
        }
        graphics.setClip(0, 0, GameConfig.screenWidth, GameConfig.screenHeight);
        for (int i = 0; i < visibleParticleCount; ++i) {
            int imgIdx = (imageArray != null && imageArray.length > 0)
                ? GameRenderer.randomInt(0, imageArray.length - 1) : 0;
            if (imageArray != null && imageArray.length > 0) {
                graphics.drawImage(imageArray[imgIdx], GameRenderer.particles[i].x, GameRenderer.particles[i].y, 0);
            }
        }
    }

    public static int randomInt(int min, int max) {
        return random.nextInt(max - min + 1) + min;
    }

    public static int[] calcVelocity(int fromX, int fromY, int toX, int toY, int speed) {
        int vy;
        int vx;
        if (Math.abs(fromX - toX) > Math.abs(fromY - toY)) {
            vx = toX < fromX ? -9 : 9;
            vy = toY < fromY ? -(Math.abs(fromY - toY) * 9 / Math.abs(fromX - toX)) : Math.abs(fromY - toY) * 9 / Math.abs(fromX - toX);
        } else if (Math.abs(fromX - toX) < Math.abs(fromY - toY)) {
            vy = toY < fromY ? -9 : 9;
            vx = toX < fromX ? -(Math.abs(fromX - toX) * 9 / Math.abs(fromY - toY)) : Math.abs(fromX - toX) * 9 / Math.abs(fromY - toY);
        } else {
            vy = toY < fromY ? -9 : 9;
            vx = toX < fromX ? -9 : 9;
        }
        return new int[]{vx * speed / 2, vy * speed / 2};
    }

    public static int getFontHeight() {
        return defaultFont.getHeight();
    }

    public static int resetScroll() {
        scrollOffset = 0;
        needsReflow = true;
        return 0;
    }

    public static boolean isScrollAtEnd() {
        return scrollOffset >= totalLineCount - visibleLineCount;
    }

    // Scroll text view up (decrease offset)
    public static int scrollUp() {
        if (scrollOffset > 0) {
            scrollOffset = (byte)(scrollOffset - 1);
        }
        return scrollOffset;
    }

    // Scroll text view down / advance frame counter
    public static int scrollDown() {
        if (scrollOffset < totalLineCount - visibleLineCount || totalLineCount == 0) {
            scrollOffset = (byte)(scrollOffset + 1);
        }
        return scrollOffset;
    }

    public static void drawScrollableText(Graphics graphics, String string, int x, int y, int ox, int oy, int color) {
        graphics.setClip(0, 0, GameConfig.screenWidth, GameConfig.screenHeight);
        if (needsReflow) {
            needsReflow = false;
            reflowedLines = GameRenderer.reflowText(string, ox);
            totalLineCount = (byte)reflowedLines.length;
        }
        if (reflowedLines == null) {
            return;
        }
        int offset = scrollOffset;
        int fontHeight = GameRenderer.getFontHeight();
        visibleLineCount = (byte)(oy / fontHeight);
        if (offset + visibleLineCount > reflowedLines.length) {
            offset = reflowedLines.length - visibleLineCount;
        }
        if (offset < 0) {
            offset = 0;
        }
        for (int i = 0; i < visibleLineCount && offset + i < reflowedLines.length; ++i) {
            graphics.setColor(color);
            graphics.setFont(defaultFont);
            graphics.drawString(reflowedLines[offset + i], x + ox / 2, y + i * fontHeight + (fontHeight >> 1), 17);
        }
        if (GameCanvas.frameCounter % 8 < 4) {
            if (scrollOffset > 0) {
                GameRenderer.drawArrow(graphics, x + ox / 2, y + 5, 0, 0, 4);
            }
            if (scrollOffset < totalLineCount - visibleLineCount) {
                GameRenderer.drawArrow(graphics, x + ox / 2, y + oy + 5, 0, 1, 4);
            }
        }
    }

    public static void drawArrow(Graphics graphics, int x, int y, int color, int state, int length) {
        graphics.setColor(color);
        int i = 0;
        switch (state) {
            case 0: {
                for (i = 0; i <= length; ++i) {
                    graphics.drawLine(x - i, y - (length - i), x + i, y - (length - i));
                }
                return;
            }
            case 1: {
                for (i = 0; i <= length; ++i) {
                    graphics.drawLine(x + (length - i), y + i, x - (length - i), y + i);
                }
                return;
            }
            case 2: {
                for (i = 0; i <= length; ++i) {
                    graphics.drawLine(x - (length - i), y - i, x - (length - i), y + i);
                }
                return;
            }
            case 3: {
                for (i = 0; i <= length; ++i) {
                    graphics.drawLine(x - i, y - i, x - i, y + i);
                }
                break;
            }
        }
    }

    public static String[] reflowText(String text, int maxWidth) {
        Vector lines = new Vector();
        int pos = 0;
        while (pos < text.length()) {
            if (text.charAt(pos) == '\n') {
                lines.addElement("");
                pos++;
                continue;
            }

            int lineLen = 1;
            while (pos + lineLen < text.length()) {
                if (text.charAt(pos + lineLen) == '\n') {
                    lines.addElement(text.substring(pos, pos + lineLen));
                    pos += lineLen + 1;
                    lineLen = -1;
                    break;
                }
                if (defaultFont.charsWidth(text.toCharArray(), pos, lineLen + 1) > maxWidth) {
                    lines.addElement(text.substring(pos, pos + lineLen));
                    pos += lineLen;
                    lineLen = -1;
                    break;
                }
                lineLen++;
            }

            if (lineLen != -1) {
                lines.addElement(text.substring(pos));
                break;
            }
        }

        String[] result = new String[lines.size()];
        for (int i = 0; i < result.length; i++) {
            result[i] = (String) lines.elementAt(i);
        }
        return result;
    }

    public static void setControlIndices(int left, int right) {
        leftControlIdx = left;
        rightControlIdx = right;
    }

    public static void drawControls(Graphics graphics, int color) {
        graphics.setClip(0, 0, GameConfig.screenWidth, GameConfig.screenHeight);
        graphics.setColor(color);
        int imgWidth = GameCanvas.imgSoftKey.getWidth();
        int imgHeight = GameCanvas.imgSoftKey.getHeight() / 4;
        if (leftControlIdx != -1) {
            GameRenderer.drawImageRegion(graphics, GameCanvas.imgSoftKey, 0, GameConfig.screenHeight - imgHeight, 0, leftControlIdx * imgHeight, imgWidth, imgHeight);
        }
        if (rightControlIdx != -1) {
            GameRenderer.drawImageRegion(graphics, GameCanvas.imgSoftKey, GameConfig.screenWidth - imgWidth, GameConfig.screenHeight - imgHeight, 0, rightControlIdx * imgHeight, imgWidth, imgHeight);
        }
    }

    public static void drawImageTopLeft(Graphics graphics, Image image, int x, int y) {
        if (image != null) {
            graphics.setClip(x, y, image.getWidth(), image.getHeight());
            graphics.drawImage(image, x, y, 20);
        }
    }

    public static void drawImageCenterX(Graphics graphics, Image image, int x, int y) {
        if (image != null) {
            graphics.setClip(x - image.getWidth() / 2, y, image.getWidth(), image.getHeight());
            graphics.drawImage(image, x, y, 17);
        }
    }
    
    public static void drawImageCenterBottom(Graphics graphics, Image image, int x, int y) {
        if (image != null) {
            graphics.setClip(x - image.getWidth() / 2, y - image.getHeight(), image.getWidth(), image.getHeight());
            graphics.drawImage(image, x, y, 17);
        }
    }
    //左上锚点绘制图片区域
    public static void drawImageRegion(Graphics graphics, Image image, int x, int y, int ox, int oy, int width, int height) {
        if (image != null) {
            graphics.setClip(x, y, width, height);
            graphics.drawImage(image, x - ox, y - oy, 20);
        }
    }

    public static void drawImageRegionCenterX(Graphics graphics, Image image, int x, int y, int ox, int oy, int width, int height) {
        if (image != null) {
            graphics.setClip(x - width / 2, y - height, width, height);
            graphics.drawImage(image, x - width / 2 - ox, y - height - oy, 20);
        }
    }

    public static void drawTextWithShadow(Graphics graphics, String string, int x, int y, int strColor, int bgColor, int anchor) {
        graphics.setClip(0, 0, GameConfig.screenWidth, GameConfig.screenHeight);
        graphics.setFont(defaultFont);
        if (bgColor != -1) {
            graphics.setColor(bgColor);
            graphics.drawString(string, x + 1, y, anchor);
            graphics.drawString(string, x - 1, y, anchor);
            graphics.drawString(string, x, y + 1, anchor);
            graphics.drawString(string, x, y - 1, anchor);
            graphics.drawString(string, x, y + 2, anchor);
        }
        graphics.setColor(strColor);
        graphics.drawString(string, x, y, anchor);
    }

    public static void drawBitmapText(Image image, String charSet, Graphics graphics, String text, int x, int y, int charWidth, int charHeight, int cols, int spacing, int anchor, int breakOnMatch) {
        if (cols == 0 || image == null) return;
        int textLen = text.length();
        for (int i = 0; i < textLen; ++i) {
            int drawX;
            int charIndex = -1;
            String ch = text.substring(i, i + 1);
            for (int j = 0; j < charSet.length(); ++j) {
                String cs = charSet.substring(j, j + 1);
                if (!ch.equals(cs)) continue;
                charIndex = j;
                if (breakOnMatch == 0) break;
            }
            drawX = x - (charWidth + spacing) * textLen / 2 + i * (charWidth + spacing);
            int drawXLeft = x + i * (charWidth + spacing);
            if (charIndex == -1) {
                GameRenderer.drawTextWithShadow(graphics, ch, drawX, y, 0xFFFFFF, 0, anchor);
                continue;
            }
            if (anchor == 17) {
                GameRenderer.drawImageRegion(graphics, image, drawX, y, charWidth * (charIndex % cols), charHeight * (charIndex / cols), charWidth, charHeight);
            }
            if (anchor != 20) continue;
            GameRenderer.drawImageRegion(graphics, image, drawXLeft, y, charWidth * (charIndex % cols), charHeight * (charIndex / cols), charWidth, charHeight);
        }
    }

    public static void fillScreen(Graphics graphics, int color) {
        graphics.setClip(0, 0, GameConfig.screenWidth, GameConfig.screenHeight);
        graphics.setColor(color);
        graphics.fillRect(0, 0, GameConfig.screenWidth, GameConfig.screenHeight);
    }

    public static Image loadPng(String path) {
        try {
            return Image.createImage(path + ".png");
        } catch (Exception e) {
            System.out.println("GameRenderer loadPng  null --------------- " + path + ".png");
            e.printStackTrace();
            return null;
        }
    }

    public static int bytesToInt(byte[] bytes) {
        int result = 0;
        for (int i = 0; i < 4; i++) {
            result = (result << 8) | (bytes[i] & 0xFF);
        }
        return result;
    }

    public static byte[] intToBytes(int value) {
        byte[] bytes = new byte[4];
        for (int i = bytes.length - 1; i >= 0; i--) {
            bytes[i] = (byte) (value & 0xFF);
            value >>= 8;
        }
        return bytes;
    }

    public static void openUrl(String url) {
       
    }

    public static void vibrate() {
        GameConfig.bossDefeatFlags[0] = 0;
    }

    public static void drawHpBar(Graphics g) {
    }

    public static void onHit(int damage) {
    }

    public static void reset(boolean flag) {
    }

    public static void init(Graphics g, Image img, int x, int y) {
        //原版 com.xy.a.a(Graphics, Image, int, int) = 左上角对齐画图(之前是空桩, 导致道具条图标/云朵等画不出来)
        drawImageTopLeft(g, img, x, y);
    }

    static {
        maxParticles = 10;
        random = new Random();
        defaultFont = Font.getFont(0, 0, 8);
    }
}