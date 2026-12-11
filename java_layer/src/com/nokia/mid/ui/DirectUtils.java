package com.nokia.mid.ui;

import javax.microedition.lcdui.Graphics;
import javax.microedition.lcdui.Image;

/**
 * Nokia DirectUtils API stub.
 * Factory methods for creating mutable images with alpha support.
 */
public class DirectUtils {

    public static Image createImage(int width, int height, int color) {
        // Delegate to standard Image creation, then fill with color
        Image img = Image.createImage(width, height);
        Graphics g = img.getGraphics();
        g.setColor(color);
        g.fillRect(0, 0, width, height);
        return img;
    }

    public static DirectGraphics getDirectGraphics(Graphics g) {
        // Return a DirectGraphics implementation wrapping the Graphics object
        return new NokiaDirectGraphicsImpl(g);
    }
}
