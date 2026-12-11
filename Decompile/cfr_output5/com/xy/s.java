/*
 * Decompiled with CFR 0.152.
 */
package com.xy;

import com.xy.ac;
import com.xy.c;
import com.xy.q;
import com.xy.x;
import javax.microedition.lcdui.Graphics;
import javax.microedition.lcdui.Image;

public final class s {
    private int var_int_a = 80;
    private int var_int_b = 80;
    private int var_int_c;
    private short var_short_a;
    private short var_short_b;
    private short var_short_c;
    private short var_short_d;
    private short var_short_e;
    private short f;
    private byte var_byte_a;
    private int var_int_d;
    private static byte var_byte_b;
    private byte var_byte_c;
    public b var_b_a;
    public a var_a_a;
    private int[] var_int_arr_a = new int[]{0};
    private int[] var_int_arr_b = new int[0];
    private c[] var_com_xy_c_arr_a = new c[4];
    private int var_int_e = 80;
    Image[] var_javax_microedition_lcdui_Image_arr_a;

    public s(int n2) {
        var_byte_b = 0;
        this.var_short_a = (short)64;
        this.var_short_b = (short)-10;
        this.var_byte_a = (byte)com.xy.a.int_a(0, 1);
        Object object = this;
        try {
            ((s)object).var_javax_microedition_lcdui_Image_arr_a = null;
            ((s)object).var_javax_microedition_lcdui_Image_arr_a = new Image[1];
            ((s)object).var_javax_microedition_lcdui_Image_arr_a[0] = null;
            ((s)object).var_javax_microedition_lcdui_Image_arr_a[0] = com.xy.a.javax_microedition_lcdui_Image_a(ac.var_java_lang_String_a + "boss0");
            ((s)object).var_b_a = new b();
            ((s)object).var_b_a.a(ac.var_java_lang_String_a + "boss0.dat", ((s)object).var_int_arr_a, ((s)object).var_int_arr_b);
            ((s)object).var_b_a.a(0, ((s)object).var_javax_microedition_lcdui_Image_arr_a[0]);
            ((s)object).var_a_a = new a(((s)object).var_b_a);
            ((s)object).var_a_a.b(0);
            ((s)object).var_a_a.a(true);
            ((s)object).var_byte_a = 0;
            return;
        }
        catch (Exception exception) {
            object = exception;
            exception.printStackTrace();
            return;
        }
    }

    public final void a() {
        int n2;
        s s2;
        var_byte_b = this.var_byte_c;
        switch (var_byte_b) {
            case 0: {
                this.var_short_b = (short)(this.var_short_b + 2);
                if (this.var_short_b <= 32) break;
                this.var_byte_c = 1;
                break;
            }
            case 1: {
                s2 = this;
                n2 = 0;
                short[] sArray = s2.var_b_a.a(0, s2.var_a_a.d(), 0, 0, 0, 0, 0, 0, 0);
                if (sArray != null && q.var_int_f > s2.var_short_e + sArray[0] && q.var_int_f < s2.var_short_e + sArray[0] + sArray[2] && q.var_int_g > s2.f + sArray[1] && q.var_int_g - q.var_int_b < s2.f + sArray[1] + sArray[3]) {
                    n2 = 1;
                }
                if (n2 != 0) {
                    if (q.var_short_h == 5 || q.var_short_h == 6) {
                        q.c();
                        this.var_int_a -= q.var_short_b;
                        this.var_int_c = 0;
                        this.var_a_a.b(1);
                        this.var_a_a.a(true);
                        this.var_byte_c = (byte)2;
                    } else if (q.var_short_h == 10) {
                        q.var_int_h = 0;
                        q.var_short_g = (short)11;
                        q.var_short_h = (short)11;
                    }
                }
                this.b();
                break;
            }
            case 2: {
                ++this.var_int_c;
                if (this.var_int_c > 20) {
                    this.var_a_a.b(0);
                    this.var_a_a.a(true);
                    this.var_byte_c = 1;
                }
                if (this.var_int_a > 0) {
                    this.b();
                    break;
                }
                this.var_int_d = 0;
                q.m += 10000;
                this.var_byte_c = (byte)3;
                x.var_boolean_b = true;
                break;
            }
            case 3: {
                ++this.var_int_d;
                q.var_boolean_a = true;
                for (int i2 = 0; i2 < this.var_com_xy_c_arr_a.length; ++i2) {
                    this.var_com_xy_c_arr_a[i2] = null;
                }
                if (this.var_int_d <= 20) break;
                this.var_short_b = (short)(this.var_short_b - 1);
                if (this.var_short_b >= -10) break;
                x.var_boolean_d = true;
            }
        }
        s2 = this;
        ++s2.var_int_e;
        if (s2.var_int_e > 80) {
            for (n2 = 0; n2 < s2.var_com_xy_c_arr_a.length; ++n2) {
                if (s2.var_com_xy_c_arr_a[n2] != null) continue;
                int n3 = com.xy.a.int_a(50, 80);
                int[] nArray = new int[]{-30, -50, 128, 148};
                int[] nArray2 = new int[]{108, 118, 10, 20};
                int n4 = com.xy.a.int_a(0, 3);
                s2.var_com_xy_c_arr_a[n2] = new c(nArray[n4], n3, 10, nArray2[n4], x.var_javax_microedition_lcdui_Image_arr_a[10]);
            }
            s2.var_int_e = 0;
        }
        for (n2 = 0; n2 < s2.var_com_xy_c_arr_a.length; ++n2) {
            if (s2.var_com_xy_c_arr_a[n2] == null) continue;
            s2.var_com_xy_c_arr_a[n2].a();
        }
        for (n2 = 0; n2 < s2.var_com_xy_c_arr_a.length; ++n2) {
            int n5;
            int n6;
            if (s2.var_com_xy_c_arr_a[n2] == null || (n6 = x.int_a(n5 = x.c(s2.var_com_xy_c_arr_a[n2].var_short_b))) <= ac.var_int_b) continue;
            s2.var_com_xy_c_arr_a[n2] = null;
        }
        this.var_short_c = (short)x.b(this.var_short_a);
        this.var_short_d = (short)x.c(this.var_short_b);
        this.var_short_e = this.var_short_c;
        this.f = (short)x.int_a(this.var_short_d);
    }

    private void b() {
        if (this.var_byte_a == 0) {
            this.var_short_a = (short)(this.var_short_a - 2);
            if (this.var_short_a < 25) {
                this.var_byte_a = 1;
                return;
            }
        } else {
            this.var_short_a = (short)(this.var_short_a + 2);
            if (this.var_short_a > 102) {
                this.var_byte_a = 0;
            }
        }
    }

    /*
     * Enabled aggressive block sorting
     */
    public final void a(Graphics graphics) {
        int n2;
        this.var_short_c = (short)x.b(this.var_short_a);
        this.var_short_d = (short)x.c(this.var_short_b);
        this.var_short_e = this.var_short_c;
        this.f = (short)x.int_a(this.var_short_d);
        graphics.setClip(0, 0, ac.var_int_a, ac.var_int_b);
        this.var_a_a.a(graphics, this.var_short_c + x.var_int_a, this.var_short_d + x.var_int_b);
        this.var_a_a.void_a();
        Graphics graphics2 = graphics;
        s s2 = this;
        for (n2 = 0; n2 < s2.var_com_xy_c_arr_a.length; ++n2) {
            if (s2.var_com_xy_c_arr_a[n2] == null) continue;
            s2.var_com_xy_c_arr_a[n2].a(graphics2);
            s2.var_com_xy_c_arr_a[n2].b(graphics2);
        }
        if (var_byte_b == 2 && this.var_int_c % 2 != 0) {
            graphics2 = graphics;
            s2 = this;
            if (x.var_javax_microedition_lcdui_Image_m != null && x.var_javax_microedition_lcdui_Image_n != null) {
                n2 = x.var_javax_microedition_lcdui_Image_m.getWidth();
                com.xy.a.a(graphics2, x.var_javax_microedition_lcdui_Image_n, (ac.var_int_a - n2) / 2 - x.var_javax_microedition_lcdui_Image_n.getWidth() + 4, ac.var_int_b - 20);
                com.xy.a.a(graphics2, x.var_javax_microedition_lcdui_Image_m, (ac.var_int_a - n2) / 2, ac.var_int_b - 20, 0, 25, n2, 14);
                com.xy.a.a(graphics2, x.var_javax_microedition_lcdui_Image_m, (ac.var_int_a - n2) / 2, ac.var_int_b - 15, 0, 20, n2 * s2.var_int_a / s2.var_int_b, 5);
                return;
            }
            graphics2.setClip(ac.var_int_a >> 2, ac.var_int_b - 11, ac.var_int_a >> 1, 8);
            graphics2.setColor(0xFFFF9C);
            graphics2.fillRect(ac.var_int_a >> 2, ac.var_int_b - 11, ac.var_int_a >> 1, 8);
            graphics2.setColor(65535);
            graphics2.fillRect((ac.var_int_a >> 2) + 2, ac.var_int_b - 9, ((ac.var_int_a >> 1) - 4) * s2.var_int_a / s2.var_int_b, 4);
            return;
        }
        this.b(graphics);
    }

    private void b(Graphics graphics) {
        if (x.var_javax_microedition_lcdui_Image_m != null && x.var_javax_microedition_lcdui_Image_n != null) {
            int n2 = x.var_javax_microedition_lcdui_Image_m.getWidth();
            com.xy.a.a(graphics, x.var_javax_microedition_lcdui_Image_n, (ac.var_int_a - n2) / 2 - x.var_javax_microedition_lcdui_Image_n.getWidth() + 4, ac.var_int_b - 20);
            com.xy.a.a(graphics, x.var_javax_microedition_lcdui_Image_m, (ac.var_int_a - n2) / 2, ac.var_int_b - 20, 0, 0, n2, 14);
            com.xy.a.a(graphics, x.var_javax_microedition_lcdui_Image_m, (ac.var_int_a - n2) / 2, ac.var_int_b - 15, 0, 20, n2 * this.var_int_a / this.var_int_b, 5);
            return;
        }
        graphics.setClip(ac.var_int_a >> 2, ac.var_int_b - 11, ac.var_int_a >> 1, 8);
        graphics.setColor(100);
        graphics.fillRect(ac.var_int_a >> 2, ac.var_int_b - 11, ac.var_int_a >> 1, 8);
        graphics.setColor(0xFF0000);
        graphics.fillRect((ac.var_int_a >> 2) + 2, ac.var_int_b - 9, ((ac.var_int_a >> 1) - 4) * this.var_int_a / this.var_int_b, 4);
    }
}

