/*
 * Decompiled with CFR 0.152.
 */
package com.xy;

import com.nokia.mid.ui.DeviceControl;
import com.xy.Main;
import com.xy.GameConfig;
import com.xy.Particle;
import com.xy.GameCanvas;
import java.util.Hashtable;
import java.util.Random;
import java.util.Vector;
import javax.microedition.lcdui.Font;
import javax.microedition.lcdui.Graphics;
import javax.microedition.lcdui.Image;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public final class GameRenderer {
    private static Particle[] a;
    private static int a;
    private static int b;
    private static int c;
    private static Random a;
    public static final Font a;
    private static byte a;
    private static byte b;
    private static byte c;
    private static boolean a;
    private static String[] a;
    private static int d;
    private static int e;

    public static void a(Graphics graphics, int n2, int n3, int n4, int n5) {
        int n6;
        n4 = GameConfig.a / 5;
        n5 = GameConfig.b / 5;
        if (GameCanvas.c % 4 < 2) {
            int n7;
            com.xy.SpriteAnimator.b(graphics, 16417601);
            graphics.setColor(16567140);
            for (n7 = 0; n7 <= 2; ++n7) {
                graphics.fillTriangle(n2, n3, (n7 << 1) * n4, 0, ((n7 << 1) + 1) * n4, 0);
            }
            for (n7 = 0; n7 <= 2; ++n7) {
                graphics.fillTriangle(n2, n3, 0, ((n7 << 1) + 1) * n5, 0, ((n7 << 1) + 2) * n5);
            }
            for (n7 = 0; n7 <= 2; ++n7) {
                graphics.fillTriangle(n2, n3, (n7 << 1) * n4, GameConfig.b, ((n7 << 1) + 1) * n4, GameConfig.b);
            }
            for (n7 = 0; n7 <= 2; ++n7) {
                graphics.fillTriangle(n2, n3, GameConfig.a, ((n7 << 1) + 1) * n5, GameConfig.a, ((n7 << 1) + 2) * n5);
            }
            return;
        }
        com.xy.SpriteAnimator.b(graphics, 16567140);
        graphics.setColor(16417601);
        for (n6 = 0; n6 <= 2; ++n6) {
            graphics.fillTriangle(n2, n3, (n6 << 1) * n4, 0, ((n6 << 1) + 1) * n4, 0);
        }
        for (n6 = 0; n6 <= 2; ++n6) {
            graphics.fillTriangle(n2, n3, 0, ((n6 << 1) + 1) * n5, 0, ((n6 << 1) + 2) * n5);
        }
        for (n6 = 0; n6 <= 2; ++n6) {
            graphics.fillTriangle(n2, n3, (n6 << 1) * n4, GameConfig.b, ((n6 << 1) + 1) * n4, GameConfig.b);
        }
        for (n6 = 0; n6 <= 2; ++n6) {
            graphics.fillTriangle(n2, n3, GameConfig.a, ((n6 << 1) + 1) * n5, GameConfig.a, ((n6 << 1) + 2) * n5);
        }
    }

    public static void a() {
        a = null;
        a = new Particle[c];
        for (int i2 = 0; i2 < c; ++i2) {
            com.xy.SpriteAnimator.GameRenderer[i2] = new Particle();
        }
        b = c / 5;
    }

    public static void a(Graphics graphics, int n2, Image[] imageArray) {
        if (a < c - 1) {
            ++a;
        }
        b = (a / 10 + 1) * c / 5;
        for (n2 = 0; n2 < b; ++n2) {
            if (!com.xy.SpriteAnimator.GameRenderer[n2].a) {
                com.xy.SpriteAnimator.GameRenderer[n2].b = com.xy.SpriteAnimator.a(0, GameConfig.a);
                com.xy.SpriteAnimator.GameRenderer[n2].c = 0;
                com.xy.SpriteAnimator.GameRenderer[n2].f = com.xy.SpriteAnimator.a(1, 5);
                com.xy.SpriteAnimator.GameRenderer[n2].d = com.xy.SpriteAnimator.a(-3, -5);
                com.xy.SpriteAnimator.GameRenderer[n2].e = com.xy.SpriteAnimator.a(3, 7);
                com.xy.SpriteAnimator.GameRenderer[n2].a = com.xy.SpriteAnimator.a(190, 240);
                com.xy.SpriteAnimator.GameRenderer[n2].a = true;
                continue;
            }
            com.xy.SpriteAnimator.GameRenderer[n2].b += com.xy.SpriteAnimator.GameRenderer[n2].d;
            if (com.xy.SpriteAnimator.GameRenderer[n2].b < 0) {
                com.xy.SpriteAnimator.GameRenderer[n2].b = GameConfig.a;
            }
            com.xy.SpriteAnimator.GameRenderer[n2].c += com.xy.SpriteAnimator.GameRenderer[n2].e;
            if (com.xy.SpriteAnimator.GameRenderer[n2].c <= GameConfig.b) continue;
            com.xy.SpriteAnimator.GameRenderer[n2].a = false;
        }
        graphics.setClip(0, 0, GameConfig.a, GameConfig.b);
        for (n2 = 0; n2 < b; ++n2) {
            int n3 = com.xy.SpriteAnimator.a(0, imageArray.length - 1);
            graphics.drawImage(imageArray[n3], com.xy.SpriteAnimator.GameRenderer[n2].b, com.xy.SpriteAnimator.GameRenderer[n2].c, 0);
        }
    }

    public static int a(int n2, int n3) {
        int n4 = Math.abs(a.nextInt());
        n4 = n4 % (n3 - n2 + 1) + n2;
        return n4;
    }

    public static int[] a(int n2, int n3, int n4, int n5, int n6) {
        int n7;
        int n8;
        if (Math.abs(n2 - n4) > Math.abs(n3 - n5)) {
            n8 = n4 < n2 ? -9 : 9;
            n7 = n5 < n3 ? -(Math.abs(n3 - n5) * 9 / Math.abs(n2 - n4)) : Math.abs(n3 - n5) * 9 / Math.abs(n2 - n4);
        } else if (Math.abs(n2 - n4) < Math.abs(n3 - n5)) {
            n7 = n5 < n3 ? -9 : 9;
            n8 = n4 < n2 ? -(Math.abs(n2 - n4) * 9 / Math.abs(n3 - n5)) : Math.abs(n2 - n4) * 9 / Math.abs(n3 - n5);
        } else {
            n7 = n5 < n3 ? -9 : 9;
            n8 = n4 < n2 ? -9 : 9;
        }
        int[] nArray = new int[]{n8 * n6 / 2, n7 * n6 / 2};
        return nArray;
    }

    public static int a() {
        int n2 = a.getHeight();
        return n2;
    }

    public static void b() {
        a = 0;
        a = true;
    }

    public static boolean a() {
        return a >= c - b;
    }

    public static void c() {
        if (a > 0) {
            a = (byte)(a - 1);
        }
    }

    public static void d() {
        if (a < c - b) {
            a = (byte)(a + 1);
        }
    }

    public static void a(Graphics graphics, String string, int n2, int n3, int n4, int n5, int n6) {
        graphics.setClip(0, 0, GameConfig.a, GameConfig.b);
        if (a) {
            a = false;
            a = com.xy.SpriteAnimator.a(string, n4);
            c = (byte)a.length;
        }
        if (a == null) {
            return;
        }
        int n7 = a;
        int n8 = com.xy.SpriteAnimator.a();
        b = (byte)(n5 / n8);
        if (n7 + b > a.length) {
            n7 = a.length - b;
        }
        if (n7 < 0) {
            n7 = 0;
        }
        for (int i2 = 0; i2 < b && n7 + i2 < a.length; ++i2) {
            graphics.setColor(n6);
            graphics.setFont(a);
            graphics.drawString(a[n7 + i2], n2 + n4 / 2, n3 + i2 * n8 + (n8 >> 1), 17);
        }
        if (GameCanvas.c % 8 < 4) {
            if (a > 0) {
                com.xy.SpriteAnimator.a(graphics, n2 + n4 / 2, n3 + 5, 0, 0, 4);
            }
            if (a < c - b) {
                com.xy.SpriteAnimator.a(graphics, n2 + n4 / 2, n3 + n5 + 5, 0, 1, 4);
            }
        }
    }

    public static void a(Graphics graphics, int n2, int n3, int n4, int n5, int n6) {
        graphics.setColor(n4);
        switch (n5) {
            case 0: {
                for (n4 = 0; n4 <= n6; ++n4) {
                    graphics.drawLine(n2 - n4, n3 - (n6 - n4), n2 + n4, n3 - (n6 - n4));
                }
                return;
            }
            case 1: {
                for (n4 = 0; n4 <= n6; ++n4) {
                    graphics.drawLine(n2 + (n6 - n4), n3 + n4, n2 - (n6 - n4), n3 + n4);
                }
                return;
            }
            case 2: {
                for (n4 = 0; n4 <= n6; ++n4) {
                    graphics.drawLine(n2 - (n6 - n4), n3 - n4, n2 - (n6 - n4), n3 + n4);
                }
                return;
            }
            case 3: {
                for (n4 = 0; n4 <= n6; ++n4) {
                    graphics.drawLine(n2 - n4, n3 - n4, n2 - n4, n3 + n4);
                }
                break;
            }
        }
    }

    public static String[] a(String stringArray, int n2) {
        int n3;
        Vector vector = new Vector();
        int n4 = 0;
        int n5 = stringArray.length();
        while (n4 < n5) {
            if (stringArray.charAt(n4) == '\n') {
                vector.addElement("");
                ++n4;
                continue;
            }
            boolean bl = false;
            n3 = 1;
            while (n4 + n3 < n5) {
                if (stringArray.charAt(n4 + n3) == '\n') {
                    vector.addElement(stringArray.substring(n4, n4 + n3));
                    n4 += n3 + 1;
                    bl = true;
                    break;
                }
                if (a.charsWidth(stringArray.toCharArray(), n4, n3 + 1) > n2) {
                    vector.addElement(stringArray.substring(n4, n4 + n3));
                    n4 += n3;
                    bl = true;
                    break;
                }
                ++n3;
            }
            if (bl) continue;
            vector.addElement(stringArray.substring(n4));
            break;
        }
        n3 = vector.size();
        stringArray = new String[n3];
        for (n2 = 0; n2 < n3; ++n2) {
            stringArray[n2] = (String)vector.elementAt(n2);
        }
        return stringArray;
    }

    public static void a(int n2, int n3) {
        d = n2;
        e = n3;
    }

    public static void a(Graphics graphics, int n2) {
        graphics.setClip(0, 0, GameConfig.a, GameConfig.b);
        graphics.setColor(n2);
        n2 = GameCanvas.l.getWidth();
        int n3 = GameCanvas.l.getHeight() / 4;
        if (d != -1) {
            com.xy.SpriteAnimator.a(graphics, GameCanvas.l, 0, GameConfig.b - n3, 0, d * n3, n2, n3);
        }
        if (e != -1) {
            com.xy.SpriteAnimator.a(graphics, GameCanvas.l, GameConfig.a - n2, GameConfig.b - n3, 0, e * n3, n2, n3);
        }
    }

    public static void a(Graphics graphics, Image image, int n2, int n3) {
        if (image != null) {
            graphics.setClip(n2, n3, image.getWidth(), image.getHeight());
            graphics.drawImage(image, n2, n3, 20);
        }
    }

    public static void b(Graphics graphics, Image image, int n2, int n3) {
        if (image != null) {
            graphics.setClip(n2 - image.getWidth() / 2, n3, image.getWidth(), image.getHeight());
            graphics.drawImage(image, n2, n3, 17);
        }
    }

    public static void c(Graphics graphics, Image image, int n2, int n3) {
        if (image != null) {
            graphics.setClip(n2 - image.getWidth() / 2, n3 - image.getHeight(), image.getWidth(), image.getHeight());
            graphics.drawImage(image, n2, n3, 17);
        }
    }

    public static void a(Graphics graphics, Image image, int n2, int n3, int n4, int n5, int n6, int n7) {
        if (image != null) {
            graphics.setClip(n2, n3, n6, n7);
            graphics.drawImage(image, n2 - n4, n3 - n5, 20);
        }
    }

    public static void b(Graphics graphics, Image image, int n2, int n3, int n4, int n5, int n6, int n7) {
        if (image != null) {
            graphics.setClip(n2 - n6 / 2, n3 - n7, n6, n7);
            graphics.drawImage(image, n2 - n6 / 2 - n4, n3 - n7 - n5, 20);
        }
    }

    public static void b(Graphics graphics, String string, int n2, int n3, int n4, int n5, int n6) {
        graphics.setClip(0, 0, GameConfig.a, GameConfig.b);
        graphics.setFont(a);
        if (n5 != -1) {
            graphics.setColor(n5);
            graphics.drawString(string, n2 + 1, n3, n6);
            graphics.drawString(string, n2 - 1, n3, n6);
            graphics.drawString(string, n2, n3 + 1, n6);
            graphics.drawString(string, n2, n3 - 1, n6);
            graphics.drawString(string, n2, n3 + 2, n6);
        }
        graphics.setColor(n4);
        graphics.drawString(string, n2, n3, n6);
    }

    public static void a(Image image, String string, Graphics graphics, String string2, int n2, int n3, int n4, int n5, int n6, int n7, int n8, int n9) {
        int n10 = string2.length();
        for (int i2 = 0; i2 < n10; ++i2) {
            int n11;
            int n12 = -1;
            String string3 = string2.substring(i2, i2 + 1);
            for (n11 = 0; n11 < string.length(); ++n11) {
                String string4 = string.substring(n11, n11 + 1);
                if (!string3.equals(string4)) continue;
                n12 = n11;
                if (n9 == 0) break;
            }
            n11 = n2 - (n4 + n7) * n10 / 2 + i2 * (n4 + n7);
            int n13 = n2 + i2 * (n4 + n7);
            if (n12 == -1) {
                com.xy.SpriteAnimator.b(graphics, string3, n11, n3, 0xFFFFFF, 0, n8);
                continue;
            }
            if (n8 == 17) {
                com.xy.SpriteAnimator.a(graphics, image, n11, n3, n4 * (n12 % n6), n5 * (n12 / n6), n4, n5);
            }
            if (n8 != 20) continue;
            com.xy.SpriteAnimator.a(graphics, image, n13, n3, n4 * (n12 % n6), n5 * (n12 / n6), n4, n5);
        }
    }

    public static void b(Graphics graphics, int n2) {
        graphics.setClip(0, 0, GameConfig.a, GameConfig.b);
        graphics.setColor(n2);
        graphics.fillRect(0, 0, GameConfig.a, GameConfig.b);
    }

    public static Image a(String string) {
        try {
            return Image.createImage(string + ".png");
        }
        catch (Exception exception) {
            System.out.println("null --------------- " + string + ".png");
            exception.printStackTrace();
            return null;
        }
    }

    public static int a(byte[] byArray) {
        int n2 = 0;
        for (int i2 = 0; i2 < 3; ++i2) {
            n2 = byArray[i2] >= 0 ? (n2 += byArray[i2]) : n2 + 256 + byArray[i2];
            n2 <<= 8;
        }
        n2 = byArray[3] >= 0 ? (n2 += byArray[3]) : n2 + 256 + byArray[3];
        return n2;
    }

    public static byte[] a(int n2) {
        byte[] byArray = new byte[4];
        for (int i2 = byArray.length - 1; i2 >= 0; --i2) {
            byArray[i2] = new Integer(n2 & 0xFF).byteValue();
            n2 >>= 8;
        }
        return byArray;
    }

    public static void a(String string) {
        try {
            Main.instance.platformRequest(string);
            return;
        }
        catch (Exception exception) {
            System.err.println(exception);
            return;
        }
    }

    public static void e() {
        if (GameConfig.h[0] == 0) {
            return;
        }
        DeviceControl.startVibra(1, 400L);
    }

    static {
        c = 10;
        a = new Random();
        a = Font.getFont(0, 0, 8);
        new Hashtable();
    }
}

