/*
 * Decompiled with CFR 0.152.
 */
package com.xy;

import com.xy.x;
import java.io.DataInputStream;
import javax.microedition.lcdui.Image;

public final class z {
    private static boolean var_boolean_a;
    private static byte var_byte_a;
    private static byte var_byte_b;
    private static int d;
    private static int e;
    public static int var_int_a;
    public static int var_int_b;
    public static int var_int_c;
    public static Image var_javax_microedition_lcdui_Image_a;
    private static int f;
    private static short[] var_short_arr_a;
    private static short[] var_short_arr_b;
    private static byte[] var_byte_arr_a;
    private static byte[] var_byte_arr_b;
    private static Image var_javax_microedition_lcdui_Image_b;
    private static int g;
    private static int h;
    private static int i;
    private static int j;
    private static Image var_javax_microedition_lcdui_Image_c;

    public static void a(Image image) {
        System.gc();
        var_javax_microedition_lcdui_Image_a = image;
    }

    public static void a(int n2, int n3) {
        try {
            var_javax_microedition_lcdui_Image_b = Image.createImage(var_byte_a, var_byte_a);
            var_javax_microedition_lcdui_Image_b.getGraphics();
            i = n2;
            j = n3;
            g = i + 2 * var_byte_a;
            h = j + 2 * var_byte_a;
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
        var_byte_b = 0;
        var_byte_a = 0;
        var_short_arr_a = null;
        var_byte_arr_a = null;
        var_short_arr_b = null;
        var_byte_arr_b = null;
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
            var_byte_b = ((DataInputStream)object).readByte();
            var_byte_a = ((DataInputStream)object).readByte();
            n2 = e * d;
            var_int_a = var_byte_b * e;
            var_short_arr_a = new short[n2];
            var_byte_arr_a = new byte[n2];
            for (n3 = 0; n3 < n2; ++n3) {
                z.var_short_arr_a[n3] = ((DataInputStream)object).readShort();
            }
            ((DataInputStream)object).read(var_byte_arr_a);
            var_short_arr_b = new short[n2];
            var_byte_arr_b = new byte[n2];
            for (n3 = 0; n3 < n2; ++n3) {
                z.var_short_arr_b[n3] = ((DataInputStream)object).readShort();
            }
            ((DataInputStream)object).read(var_byte_arr_b);
            f = var_javax_microedition_lcdui_Image_a.getWidth() / var_byte_a;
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
        if (var_byte_a == 0) {
            return;
        }
        int n4 = n2 / var_byte_a;
        int n5 = n4 + i / var_byte_a + 1;
        int n6 = n3 / var_byte_b;
        int n7 = n6 + j / var_byte_b + 1;
        n3 = n6 * var_byte_b - n3;
        while (n6 <= n7) {
            int n8 = n4 * var_byte_a - n2;
            for (int i2 = n4; i2 <= n5 && i2 < d && n6 < e; ++i2) {
                if (i2 < 0) continue;
                int n9 = var_short_arr_b[n6 * d + i2];
                if (n9 >= 0) {
                    x.var_javax_microedition_lcdui_Graphics_a.setClip(n8, n3, var_byte_a, var_byte_b);
                    x.var_javax_microedition_lcdui_Graphics_a.clipRect(n8, n3, var_byte_a, var_byte_b);
                    int n10 = var_byte_arr_b[n6 * d + i2];
                    int n11 = n9 / f * var_byte_b;
                    n9 = n9 % f * var_byte_a;
                    if ((n10 & 0xF0) == 0) {
                        x.var_javax_microedition_lcdui_Graphics_a.drawImage(var_javax_microedition_lcdui_Image_a, n8 - n9, n3 - n11, 20);
                    } else {
                        int n12 = 0;
                        switch (n10 & 0xF0) {
                            case 16: {
                                n12 = 3;
                                n11 = var_javax_microedition_lcdui_Image_a.getHeight() - n11 - var_byte_b;
                                n9 = var_javax_microedition_lcdui_Image_a.getWidth() - n9 - var_byte_a;
                                break;
                            }
                            case 32: {
                                n12 = 1;
                                n11 = var_javax_microedition_lcdui_Image_a.getHeight() - n11 - var_byte_b;
                                break;
                            }
                            case 64: {
                                n12 = 2;
                                n9 = var_javax_microedition_lcdui_Image_a.getWidth() - n9 - var_byte_a;
                            }
                        }
                        int n13 = n8 - n9;
                        n9 = 20;
                        int n14 = n3 - n11;
                        int n15 = n13;
                        n11 = var_javax_microedition_lcdui_Image_a.getHeight();
                        n10 = var_javax_microedition_lcdui_Image_a.getWidth();
                        n9 = 0;
                        n9 = 0;
                        Image image = var_javax_microedition_lcdui_Image_a;
                        x.var_javax_microedition_lcdui_Graphics_a.drawRegion(image, 0, 0, n10, n11, n12, n15, n14, 20);
                    }
                }
                n8 += var_byte_a;
            }
            n3 += var_byte_b;
            ++n6;
        }
    }

    static {
        var_boolean_a = false;
        var_javax_microedition_lcdui_Image_a = null;
        var_short_arr_a = null;
        var_short_arr_b = null;
        var_byte_arr_a = null;
        var_byte_arr_b = null;
        var_javax_microedition_lcdui_Image_b = null;
        g = 0;
        h = 0;
        i = 0;
        j = 0;
        var_javax_microedition_lcdui_Image_c = null;
        int[] nArray = new int[]{0, -34};
    }
}

