/*
 * Decompiled with CFR 0.152.
 */
package com.xy;

import com.nokia.mid.ui.DeviceControl;
import com.xy.Main;
import com.xy.ac;
import com.xy.f;
import com.xy.x;
import java.util.Hashtable;
import java.util.Random;
import java.util.Vector;
import javax.microedition.lcdui.Font;
import javax.microedition.lcdui.Graphics;
import javax.microedition.lcdui.Image;

public final class a {
    private static f[] var_com_xy_f_arr_a;
    private static int var_int_a;
    private static int var_int_b;
    private static int var_int_c;
    private static Random var_java_util_Random_a;
    public static final Font var_javax_microedition_lcdui_Font_a;
    private static byte var_byte_a;
    private static byte var_byte_b;
    private static byte var_byte_c;
    private static boolean var_boolean_a;
    private static String[] var_java_lang_String_arr_a;
    private static int d;
    private static int e;

    public static void a(Graphics graphics, int n2, int n3, int n4, int n5) {
        int n6;
        n4 = ac.var_int_a / 5;
        n5 = ac.var_int_b / 5;
        if (x.var_int_c % 4 < 2) {
            int n7;
            com.xy.a.b(graphics, 16417601);
            graphics.setColor(16567140);
            for (n7 = 0; n7 <= 2; ++n7) {
                graphics.fillTriangle(n2, n3, (n7 << 1) * n4, 0, ((n7 << 1) + 1) * n4, 0);
            }
            for (n7 = 0; n7 <= 2; ++n7) {
                graphics.fillTriangle(n2, n3, 0, ((n7 << 1) + 1) * n5, 0, ((n7 << 1) + 2) * n5);
            }
            for (n7 = 0; n7 <= 2; ++n7) {
                graphics.fillTriangle(n2, n3, (n7 << 1) * n4, ac.var_int_b, ((n7 << 1) + 1) * n4, ac.var_int_b);
            }
            for (n7 = 0; n7 <= 2; ++n7) {
                graphics.fillTriangle(n2, n3, ac.var_int_a, ((n7 << 1) + 1) * n5, ac.var_int_a, ((n7 << 1) + 2) * n5);
            }
            return;
        }
        com.xy.a.b(graphics, 16567140);
        graphics.setColor(16417601);
        for (n6 = 0; n6 <= 2; ++n6) {
            graphics.fillTriangle(n2, n3, (n6 << 1) * n4, 0, ((n6 << 1) + 1) * n4, 0);
        }
        for (n6 = 0; n6 <= 2; ++n6) {
            graphics.fillTriangle(n2, n3, 0, ((n6 << 1) + 1) * n5, 0, ((n6 << 1) + 2) * n5);
        }
        for (n6 = 0; n6 <= 2; ++n6) {
            graphics.fillTriangle(n2, n3, (n6 << 1) * n4, ac.var_int_b, ((n6 << 1) + 1) * n4, ac.var_int_b);
        }
        for (n6 = 0; n6 <= 2; ++n6) {
            graphics.fillTriangle(n2, n3, ac.var_int_a, ((n6 << 1) + 1) * n5, ac.var_int_a, ((n6 << 1) + 2) * n5);
        }
    }

    public static void void_a() {
        var_com_xy_f_arr_a = null;
        var_com_xy_f_arr_a = new f[var_int_c];
        for (int i2 = 0; i2 < var_int_c; ++i2) {
            com.xy.a.var_com_xy_f_arr_a[i2] = new f();
        }
        var_int_b = var_int_c / 5;
    }

    public static void a(Graphics graphics, int n2, Image[] imageArray) {
        if (var_int_a < var_int_c - 1) {
            ++var_int_a;
        }
        var_int_b = (var_int_a / 10 + 1) * var_int_c / 5;
        for (n2 = 0; n2 < var_int_b; ++n2) {
            if (!com.xy.a.var_com_xy_f_arr_a[n2].var_boolean_a) {
                com.xy.a.var_com_xy_f_arr_a[n2].b = com.xy.a.int_a(0, ac.var_int_a);
                com.xy.a.var_com_xy_f_arr_a[n2].c = 0;
                com.xy.a.var_com_xy_f_arr_a[n2].f = com.xy.a.int_a(1, 5);
                com.xy.a.var_com_xy_f_arr_a[n2].d = com.xy.a.int_a(-3, -5);
                com.xy.a.var_com_xy_f_arr_a[n2].e = com.xy.a.int_a(3, 7);
                com.xy.a.var_com_xy_f_arr_a[n2].var_int_a = com.xy.a.int_a(190, 240);
                com.xy.a.var_com_xy_f_arr_a[n2].var_boolean_a = true;
                continue;
            }
            com.xy.a.var_com_xy_f_arr_a[n2].b += com.xy.a.var_com_xy_f_arr_a[n2].d;
            if (com.xy.a.var_com_xy_f_arr_a[n2].b < 0) {
                com.xy.a.var_com_xy_f_arr_a[n2].b = ac.var_int_a;
            }
            com.xy.a.var_com_xy_f_arr_a[n2].c += com.xy.a.var_com_xy_f_arr_a[n2].e;
            if (com.xy.a.var_com_xy_f_arr_a[n2].c <= ac.var_int_b) continue;
            com.xy.a.var_com_xy_f_arr_a[n2].var_boolean_a = false;
        }
        graphics.setClip(0, 0, ac.var_int_a, ac.var_int_b);
        for (n2 = 0; n2 < var_int_b; ++n2) {
            int n3 = com.xy.a.int_a(0, imageArray.length - 1);
            graphics.drawImage(imageArray[n3], com.xy.a.var_com_xy_f_arr_a[n2].b, com.xy.a.var_com_xy_f_arr_a[n2].c, 0);
        }
    }

    public static int int_a(int n2, int n3) {
        int n4 = Math.abs(var_java_util_Random_a.nextInt());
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

    public static int int_a() {
        int n2 = var_javax_microedition_lcdui_Font_a.getHeight();
        return n2;
    }

    public static void b() {
        var_byte_a = 0;
        var_boolean_a = true;
    }

    public static boolean boolean_a() {
        return var_byte_a >= var_byte_c - var_byte_b;
    }

    public static void c() {
        if (var_byte_a > 0) {
            var_byte_a = (byte)(var_byte_a - 1);
        }
    }

    public static void d() {
        if (var_byte_a < var_byte_c - var_byte_b) {
            var_byte_a = (byte)(var_byte_a + 1);
        }
    }

    public static void a(Graphics graphics, String string, int n2, int n3, int n4, int n5, int n6) {
        graphics.setClip(0, 0, ac.var_int_a, ac.var_int_b);
        if (var_boolean_a) {
            var_boolean_a = false;
            var_java_lang_String_arr_a = com.xy.a.a(string, n4);
            var_byte_c = (byte)var_java_lang_String_arr_a.length;
        }
        if (var_java_lang_String_arr_a == null) {
            return;
        }
        int n7 = var_byte_a;
        int n8 = com.xy.a.int_a();
        var_byte_b = (byte)(n5 / n8);
        if (n7 + var_byte_b > var_java_lang_String_arr_a.length) {
            n7 = var_java_lang_String_arr_a.length - var_byte_b;
        }
        if (n7 < 0) {
            n7 = 0;
        }
        for (int i2 = 0; i2 < var_byte_b && n7 + i2 < var_java_lang_String_arr_a.length; ++i2) {
            graphics.setColor(n6);
            graphics.setFont(var_javax_microedition_lcdui_Font_a);
            graphics.drawString(var_java_lang_String_arr_a[n7 + i2], n2 + n4 / 2, n3 + i2 * n8 + (n8 >> 1), 17);
        }
        if (x.var_int_c % 8 < 4) {
            if (var_byte_a > 0) {
                com.xy.a.a(graphics, n2 + n4 / 2, n3 + 5, 0, 0, 4);
            }
            if (var_byte_a < var_byte_c - var_byte_b) {
                com.xy.a.a(graphics, n2 + n4 / 2, n3 + n5 + 5, 0, 1, 4);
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
                if (var_javax_microedition_lcdui_Font_a.charsWidth(stringArray.toCharArray(), n4, n3 + 1) > n2) {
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

    public static void void_a(int n2, int n3) {
        d = n2;
        e = n3;
    }

    public static void a(Graphics graphics, int n2) {
        graphics.setClip(0, 0, ac.var_int_a, ac.var_int_b);
        graphics.setColor(n2);
        n2 = x.var_javax_microedition_lcdui_Image_l.getWidth();
        int n3 = x.var_javax_microedition_lcdui_Image_l.getHeight() / 4;
        if (d != -1) {
            com.xy.a.a(graphics, x.var_javax_microedition_lcdui_Image_l, 0, ac.var_int_b - n3, 0, d * n3, n2, n3);
        }
        if (e != -1) {
            com.xy.a.a(graphics, x.var_javax_microedition_lcdui_Image_l, ac.var_int_a - n2, ac.var_int_b - n3, 0, e * n3, n2, n3);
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
        graphics.setClip(0, 0, ac.var_int_a, ac.var_int_b);
        graphics.setFont(var_javax_microedition_lcdui_Font_a);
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
                com.xy.a.b(graphics, string3, n11, n3, 0xFFFFFF, 0, n8);
                continue;
            }
            if (n8 == 17) {
                com.xy.a.a(graphics, image, n11, n3, n4 * (n12 % n6), n5 * (n12 / n6), n4, n5);
            }
            if (n8 != 20) continue;
            com.xy.a.a(graphics, image, n13, n3, n4 * (n12 % n6), n5 * (n12 / n6), n4, n5);
        }
    }

    public static void b(Graphics graphics, int n2) {
        graphics.setClip(0, 0, ac.var_int_a, ac.var_int_b);
        graphics.setColor(n2);
        graphics.fillRect(0, 0, ac.var_int_a, ac.var_int_b);
    }

    public static Image javax_microedition_lcdui_Image_a(String string) {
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

    public static void void_a(String string) {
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
        if (ac.h[0] == 0) {
            return;
        }
        DeviceControl.startVibra(1, 400L);
    }

    static {
        var_int_c = 10;
        var_java_util_Random_a = new Random();
        var_javax_microedition_lcdui_Font_a = Font.getFont(0, 0, 8);
        new Hashtable();
    }
}

