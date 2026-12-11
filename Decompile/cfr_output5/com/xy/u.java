/*
 * Decompiled with CFR 0.152.
 */
package com.xy;

import com.xy.ac;
import com.xy.c;
import com.xy.r;
import com.xy.x;
import javax.microedition.lcdui.Graphics;
import javax.microedition.lcdui.Image;

public final class u
extends r {
    private int e = 0;
    private static final int[] var_int_arr_a;
    private c[] var_com_xy_c_arr_a = new c[2];
    private Image[] var_javax_microedition_lcdui_Image_arr_a;

    public u(int n2) {
        super(80);
        for (n2 = 0; n2 < 2; ++n2) {
            this.var_com_xy_c_arr_a[n2] = null;
        }
        this.f();
    }

    public final void f() {
        try {
            if (ac.var_int_a == 128) {
                this.var_javax_microedition_lcdui_Image_arr_a = null;
                this.var_javax_microedition_lcdui_Image_arr_a = new Image[1];
                this.var_javax_microedition_lcdui_Image_arr_a[0] = null;
                this.var_javax_microedition_lcdui_Image_arr_a[0] = com.xy.a.javax_microedition_lcdui_Image_a(ac.var_java_lang_String_a + "boss7");
            } else {
                this.var_javax_microedition_lcdui_Image_arr_a = null;
                this.var_javax_microedition_lcdui_Image_arr_a = new Image[2];
                this.var_javax_microedition_lcdui_Image_arr_a[0] = null;
                this.var_javax_microedition_lcdui_Image_arr_a[0] = com.xy.a.javax_microedition_lcdui_Image_a(ac.var_java_lang_String_a + "boss7");
                this.var_javax_microedition_lcdui_Image_arr_a[1] = null;
                this.var_javax_microedition_lcdui_Image_arr_a[1] = com.xy.a.javax_microedition_lcdui_Image_a(ac.var_java_lang_String_a + "lightning");
            }
            int[] nArray = new int[]{0};
            int[] nArray2 = new int[]{};
            this.var_int_arr_a = (int[])new b();
            this.var_int_arr_a.a(ac.var_java_lang_String_a + "boss7.dat", nArray, nArray2);
            for (int i2 = 0; i2 < this.var_javax_microedition_lcdui_Image_arr_a.length; ++i2) {
                this.var_int_arr_a.a(i2, this.var_javax_microedition_lcdui_Image_arr_a[i2]);
            }
            this.var_int_arr_a = (int[])new a((b)this.var_int_arr_a);
            this.a(0, true);
            this.var_int_arr_a = (int[])com.xy.a.javax_microedition_lcdui_Image_a(ac.var_java_lang_String_a + "lightningball");
            return;
        }
        catch (Exception exception) {
            Exception exception2 = exception;
            exception.printStackTrace();
            return;
        }
    }

    public final void b(byte by) {
        int n2;
        super.b(by);
        if (by == 3) {
            for (by = 0; by < 2; by = (byte)(by + 1)) {
                this.var_com_xy_c_arr_a[by] = null;
            }
        } else if (this.e == 0) {
            u u2 = this;
            for (int i2 = 0; i2 < 2; ++i2) {
                if (u2.var_com_xy_c_arr_a[i2] != null) continue;
                if (x.var_javax_microedition_lcdui_Image_arr_a[11] == null) {
                    x.var_javax_microedition_lcdui_Image_arr_a[11] = ac.var_int_a == 128 ? com.xy.a.javax_microedition_lcdui_Image_a(ac.var_java_lang_String_a + "e0") : com.xy.a.javax_microedition_lcdui_Image_a(ac.var_java_lang_String_a + "e1");
                }
                u2.var_com_xy_c_arr_a[i2] = new c(var_int_arr_a[i2 * 3], var_int_arr_a[i2 * 3 + 1], 11, var_int_arr_a[i2 * 3 + 2], x.var_javax_microedition_lcdui_Image_arr_a[11]);
            }
        }
        this.e = (this.e + 1) % 160;
        for (n2 = 0; n2 < 2; ++n2) {
            if (this.var_com_xy_c_arr_a[n2] == null) continue;
            this.var_com_xy_c_arr_a[n2].a();
        }
        for (n2 = 0; n2 < 2; ++n2) {
            if (this.var_com_xy_c_arr_a[n2] == null || !u.a(this.var_com_xy_c_arr_a[n2])) continue;
            this.var_com_xy_c_arr_a[n2] = null;
        }
    }

    public final void c(Graphics graphics) {
        super.c(graphics);
        for (int i2 = 0; i2 < 2; ++i2) {
            if (this.var_com_xy_c_arr_a[i2] == null) continue;
            this.var_com_xy_c_arr_a[i2].a(graphics);
            this.var_com_xy_c_arr_a[i2].b(graphics);
        }
    }

    public final void b(int n2) {
        if (this.var_int_arr_a != false) {
            return;
        }
        this.var_int_arr_a = (int[])false;
        this.var_int_arr_a = (int[])true;
        this.var_int_arr_a = this.var_int_arr_a - n2;
        if (this.var_int_arr_a <= 0) {
            this.var_int_arr_a = (int[])false;
            this.c();
            return;
        }
        this.void_b();
    }

    public final void e() {
        super.e();
        for (int i2 = 0; i2 < this.var_javax_microedition_lcdui_Image_arr_a.length; ++i2) {
            this.var_javax_microedition_lcdui_Image_arr_a[i2] = null;
        }
    }

    static {
        var_int_arr_a = new int[]{-30, 40, ac.var_int_a * 54 / 100, 168, 80, ac.var_int_a * 19 / 100};
    }
}

