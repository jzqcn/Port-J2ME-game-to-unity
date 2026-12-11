package com.nokia.mid.ui;

import javax.microedition.lcdui.Graphics;
import javax.microedition.lcdui.Image;

/**
 * AWT-based implementation of Nokia DirectGraphics interface.
 * Wraps a javax.microedition.lcdui.Graphics and delegates pixel operations
 * to AWT BufferedImage.
 */
public class NokiaDirectGraphicsImpl implements DirectGraphics {

    private Graphics graphics;

    public NokiaDirectGraphicsImpl(Graphics g) {
        this.graphics = g;
    }

    @Override
    public void drawImage(Image img, int x, int y, int anchor, int manipulation) {
        if (manipulation == 0) {
            graphics.drawImage(img, x, y, anchor);
            return;
        }
        // For manipulations (flip/rotate), use Image.createImage with transform
        Image transformed = Image.createImage(img, 0, 0,
                img.getWidth(), img.getHeight(), manipulation);
        graphics.drawImage(transformed, x, y, anchor);
    }

    @Override
    public void drawPixels(int[] pixels, boolean transparency, int offset, int scanlength,
            int x, int y, int width, int height, int manipulation, int format) {
        // Use drawRGB on the standard Graphics for TYPE_INT_8888_ARGB
        if (format == TYPE_INT_8888_ARGB && manipulation == 0) {
            graphics.drawRGB(pixels, offset, scanlength, x, y, width, height, transparency);
            return;
        }
        // For other formats/manipulations, create a temporary Image
        if (format == TYPE_INT_8888_ARGB) {
            Image img = Image.createRGBImage(pixels, width, height, transparency);
            if (manipulation != 0) {
                img = Image.createImage(img, 0, 0, width, height, manipulation);
            }
            graphics.drawImage(img, x, y, 0);
        }
    }

    @Override
    public void drawPixels(byte[] pixels, boolean transparency, int offset, int scanlength,
            int x, int y, int width, int height, int manipulation, int format) {
        // Stub - convert byte pixels to int pixels based on format
        int[] intPixels = convertBytePixels(pixels, offset, scanlength, width, height, format);
        drawPixels(intPixels, transparency, 0, width, x, y, width, height, manipulation, TYPE_INT_8888_ARGB);
    }

    @Override
    public void drawPixels(short[] pixels, boolean transparency, int offset, int scanlength,
            int x, int y, int width, int height, int manipulation, int format) {
        // Stub - convert short pixels to int pixels based on format
        int[] intPixels = convertShortPixels(pixels, offset, scanlength, width, height, format);
        drawPixels(intPixels, transparency, 0, width, x, y, width, height, manipulation, TYPE_INT_8888_ARGB);
    }

    @Override
    public void getPixels(int[] pixels, int offset, int scanlength,
            int x, int y, int width, int height, int format) {
        // Stub - would need access to the underlying BufferedImage
    }

    @Override
    public void getPixels(byte[] pixels, int offset, int scanlength,
            int x, int y, int width, int height, int format) {
        // Stub
    }

    @Override
    public void getPixels(short[] pixels, int offset, int scanlength,
            int x, int y, int width, int height, int format) {
        // Stub
    }

    @Override
    public void setARGBColor(int argb) {
        int alpha = (argb >> 24) & 0xFF;
        int rgb = argb & 0x00FFFFFF;
        graphics.setColor(rgb);
    }

    @Override
    public void fillTriangle(int x1, int y1, int x2, int y2, int x3, int y3, int argb) {
        setARGBColor(argb);
        graphics.fillTriangle(x1, y1, x2, y2, x3, y3);
    }

    @Override
    public void fillPolygon(int[] xPoints, int xOffset, int[] yPoints, int yOffset, int nPoints, int argb) {
        setARGBColor(argb);
        int[] xp = new int[nPoints];
        int[] yp = new int[nPoints];
        for (int i = 0; i < nPoints; i++) {
            xp[i] = xPoints[xOffset + i];
            yp[i] = yPoints[yOffset + i];
        }
        for (int i = 1; i < nPoints - 1; i++) {
            graphics.fillTriangle(xp[0], yp[0], xp[i], yp[i], xp[i + 1], yp[i + 1]);
        }
    }

    private int[] convertBytePixels(byte[] pixels, int offset, int scanlength,
            int width, int height, int format) {
        int[] result = new int[width * height];
        for (int row = 0; row < height; row++) {
            for (int col = 0; col < width; col++) {
                int idx = offset + row * scanlength + col;
                int gray = pixels[idx] & 0xFF;
                result[row * width + col] = (0xFF << 24) | (gray << 16) | (gray << 8) | gray;
            }
        }
        return result;
    }

    private int[] convertShortPixels(short[] pixels, int offset, int scanlength,
            int width, int height, int format) {
        int[] result = new int[width * height];
        for (int row = 0; row < height; row++) {
            for (int col = 0; col < width; col++) {
                int idx = offset + row * scanlength + col;
                int rgb565 = pixels[idx] & 0xFFFF;
                int r = ((rgb565 >> 11) & 0x1F) << 3;
                int g = ((rgb565 >> 5) & 0x3F) << 2;
                int b = (rgb565 & 0x1F) << 3;
                result[row * width + col] = (0xFF << 24) | (r << 16) | (g << 8) | b;
            }
        }
        return result;
    }
}