/*
 * Decompiled with CFR 0.152.
 */
package com.xy;

import com.xy.GameCanvas;
import java.io.DataInputStream;
import javax.microedition.lcdui.Image;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public final class TileMap {
    private static boolean a = false;
    private static byte a;
    private static byte b;
    private static int d;
    private static int e;
    public static int a;
    public static int b;
    public static int c;
    public static Image a;
    private static int f;
    private static short[] a;
    private static short[] b;
    private static byte[] a;
    private static byte[] b;
    private static Image b;
    private static int g;
    private static int h;
    private static int i;
    private static int j;
    private static Image c;

    public static void a(Image image) {
        System.gc();
        a = image;
    }

    public static void a(int n2, int n3) {
        try {
            b = Image.createImage(a, a);
            b.getGraphics();
            i = n2;
            j = n3;
            g = i + 2 * a;
            h = j + 2 * a;
            return;
        }
        catch (Exception exception) {
            Exception exception2 = exception;
            exception.printStackTrace();
            return;
        }
    }

    static void a() {
        d = 0;
        e = 0;
        b = 0;
        a = 0;
        a = null;
        a = null;
        b = null;
        b = null;
        f = 0;
        System.gc();
    }

    static boolean a(String object, boolean n2) {
        boolean bl;
        try {
            int n3;
            object = new DataInputStream(object.getClass().getResourceAsStream((String)object));
            ((DataInputStream)object).readByte();
            e = ((DataInputStream)object).readShort();
            d = ((DataInputStream)object).readShort();
            b = ((DataInputStream)object).readByte();
            a = ((DataInputStream)object).readByte();
            n2 = e * d;
            a = b * e;
            a = new short[n2];
            a = new byte[n2];
            for (n3 = 0; n3 < n2; ++n3) {
                TileMap.a[n3] = ((DataInputStream)object).readShort();
            }
            ((DataInputStream)object).read(a);
            b = new short[n2];
            b = new byte[n2];
            for (n3 = 0; n3 < n2; ++n3) {
                TileMap.b[n3] = ((DataInputStream)object).readShort();
            }
            ((DataInputStream)object).read(b);
            f = a.getWidth() / a;
            ((DataInputStream)object).close();
            bl = true;
            System.gc();
        }
        catch (Exception exception) {
            bl = false;
            exception.printStackTrace();
        }
        return bl;
    }

    public static void b(int n2, int n3) {
        if (a == 0) {
            return;
        }
        int n4 = n2 / a;
        int n5 = n4 + i / a + 1;
        int n6 = n3 / b;
        int n7 = n6 + j / b + 1;
        n3 = n6 * b - n3;
        while (n6 <= n7) {
            int n8 = n4 * a - n2;
            for (int i2 = n4; i2 <= n5 && i2 < d && n6 < e; ++i2) {
                if (i2 < 0) continue;
                int n9 = b[n6 * d + i2];
                if (n9 >= 0) {
                    GameCanvas.a.setClip(n8, n3, a, b);
                    GameCanvas.a.clipRect(n8, n3, a, b);
                    int n10 = b[n6 * d + i2];
                    int n11 = n9 / f * b;
                    n9 = n9 % f * a;
                    if ((n10 & 0xF0) == 0) {
                        GameCanvas.a.drawImage(a, n8 - n9, n3 - n11, 20);
                    } else {
                        int n12 = 0;
                        switch (n10 & 0xF0) {
                            case 16: {
                                n12 = 3;
                                n11 = a.getHeight() - n11 - b;
                                n9 = a.getWidth() - n9 - a;
                                break;
                            }
                            case 32: {
                                n12 = 1;
                                n11 = a.getHeight() - n11 - b;
                                break;
                            }
                            case 64: {
                                n12 = 2;
                                n9 = a.getWidth() - n9 - a;
                            }
                        }
                        int n13 = n8 - n9;
                        n9 = 20;
                        int n14 = n3 - n11;
                        int n15 = n13;
                        n11 = a.getHeight();
                        n10 = a.getWidth();
                        n9 = 0;
                        n9 = 0;
                        Image image = a;
                        GameCanvas.a.drawRegion(image, 0, 0, n10, n11, n12, n15, n14, 20);
                    }
                }
                n8 += a;
            }
            n3 += b;
            ++n6;
        }
    }

    static {
        a = null;
        a = null;
        b = null;
        a = null;
        b = null;
        b = null;
        g = 0;
        h = 0;
        i = 0;
        j = 0;
        c = null;
        int[] nArray = new int[]{0, -34};
    }
}

