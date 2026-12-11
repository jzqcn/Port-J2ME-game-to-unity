package com.nokia.mid.ui;

import javax.microedition.lcdui.Image;

/**
 * Nokia DirectGraphics API stub.
 * Provides pixel-level drawing operations beyond standard MIDP Graphics.
 * 
 * Implementation delegates to AWT BufferedImage operations.
 */
public interface DirectGraphics {

    // Flip constants
    public static final int FLIP_HORIZONTAL = 8192;
    public static final int FLIP_VERTICAL = 4;
    public static final int ROTATE_90 = 5;
    public static final int ROTATE_180 = 6;
    public static final int ROTATE_270 = 7;

    // Pixel format constants
    public static final int TYPE_BYTE_1_GRAY = 1;
    public static final int TYPE_BYTE_1_GRAY_VERTICAL = -1;
    public static final int TYPE_BYTE_2_GRAY = 2;
    public static final int TYPE_BYTE_4_GRAY = 4;
    public static final int TYPE_BYTE_8_GRAY = 8;
    public static final int TYPE_INT_8888_ARGB = 8888;
    public static final int TYPE_INT_888_RGB = 888;
    public static final int TYPE_USHORT_4444_ARGB = 4444;
    public static final int TYPE_USHORT_444_RGB = 444;
    public static final int TYPE_USHORT_565_RGB = 565;

    void drawImage(Image img, int x, int y, int anchor, int manipulation);

    void drawPixels(int[] pixels, boolean transparency, int offset, int scanlength,
            int x, int y, int width, int height, int manipulation, int format);

    void drawPixels(byte[] pixels, boolean transparency, int offset, int scanlength,
            int x, int y, int width, int height, int manipulation, int format);

    void drawPixels(short[] pixels, boolean transparency, int offset, int scanlength,
            int x, int y, int width, int height, int manipulation, int format);

    void getPixels(int[] pixels, int offset, int scanlength,
            int x, int y, int width, int height, int format);

    void getPixels(byte[] pixels, int offset, int scanlength,
            int x, int y, int width, int height, int format);

    void getPixels(short[] pixels, int offset, int scanlength,
            int x, int y, int width, int height, int format);

    void setARGBColor(int argb);

    void fillTriangle(int x1, int y1, int x2, int y2, int x3, int y3, int argb);

    void fillPolygon(int[] xPoints, int xOffset, int[] yPoints, int yOffset, int nPoints, int argb);
}