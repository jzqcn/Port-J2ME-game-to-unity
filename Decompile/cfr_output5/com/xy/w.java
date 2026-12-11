/*
 * Decompiled with CFR 0.152.
 */
package com.xy;

import com.xy.ac;
import com.xy.d;
import com.xy.i;
import com.xy.q;
import com.xy.x;
import javax.microedition.lcdui.Graphics;
import javax.microedition.lcdui.Image;

public final class w
extends i {
    private d[] var_com_xy_d_arr_a;
    private byte b;
    public Image var_javax_microedition_lcdui_Image_a;
    private Image[] var_javax_microedition_lcdui_Image_arr_a;

    public w(int n2) {
        super(80);
        this.c((byte)0);
        this.b = 0;
        this.var_com_xy_d_arr_a = new d[8];
        for (n2 = 0; n2 < 8; ++n2) {
            this.var_com_xy_d_arr_a[n2] = null;
        }
        this.f();
    }

    public final void f() {
        this.var_javax_microedition_lcdui_Image_arr_a = null;
        this.var_javax_microedition_lcdui_Image_arr_a = new Image[1];
        try {
            int[] nArray = new int[]{0};
            int[] nArray2 = new int[]{};
            this.var_javax_microedition_lcdui_Image_arr_a[0] = null;
            this.var_javax_microedition_lcdui_Image_arr_a[0] = com.xy.a.javax_microedition_lcdui_Image_a(ac.var_java_lang_String_a + "boss5");
            this.var_com_xy_d_arr_a = new b();
            this.var_com_xy_d_arr_a.a(ac.var_java_lang_String_a + "boss5.dat", nArray, nArray2);
            for (int i2 = 0; i2 <= 0; ++i2) {
                this.var_com_xy_d_arr_a.a(0, this.var_javax_microedition_lcdui_Image_arr_a[0]);
            }
            this.var_com_xy_d_arr_a = new a((b)this.var_com_xy_d_arr_a);
            this.a(0, true);
            this.var_javax_microedition_lcdui_Image_a = com.xy.a.javax_microedition_lcdui_Image_a(ac.var_java_lang_String_a + "heart");
            return;
        }
        catch (Exception exception) {
            Exception exception2 = exception;
            exception.printStackTrace();
            return;
        }
    }

    public final void a(byte by) {
        switch (by) {
            case 0: {
                this.b = 0;
                this.a(64, -10);
                this.void_a(1024);
                this.b(64, 32);
                return;
            }
            case 1: {
                return;
            }
            case 2: {
                return;
            }
            case 3: {
                this.b = 0;
                this.b(96, 64);
                return;
            }
            case 4: {
                this.b(this.c >> 10, -10);
            }
        }
    }

    /*
     * Enabled aggressive block sorting
     */
    public final void b(byte by) {
        switch (by) {
            case 0: {
                if (!this.boolean_a()) break;
                this.c((byte)1);
                break;
            }
            case 1: {
                if (this.f < 16) break;
                this.c((byte)3);
                this.k();
                this.a(1, true);
                break;
            }
            case 2: {
                if (this.f < 48) break;
                this.c((byte)3);
                this.k();
                this.a(1, true);
                break;
            }
            case 3: {
                if (!this.boolean_a()) break;
                if (this.b == 0) {
                    this.b(64, 96);
                } else if (this.b == 1) {
                    this.b(32, 64);
                } else if (this.b == 2) {
                    this.b(64, 32);
                    this.k();
                } else {
                    this.c((byte)2);
                    this.a(0, true);
                }
                this.b = (byte)(this.b + 1);
                break;
            }
            case 4: {
                if (this.boolean_a()) {
                    x.var_boolean_d = true;
                }
                for (by = 0; by < 8; by = (byte)(by + 1)) {
                    this.var_com_xy_d_arr_a[by] = null;
                }
                break;
            }
        }
        for (by = 0; by < 8; by = (byte)(by + 1)) {
            if (this.var_com_xy_d_arr_a[by] == null) continue;
            this.var_com_xy_d_arr_a[by].g();
        }
        int n2 = this.int_a();
        by = (byte)n2;
        if (n2 == 0) {
            if (!w.boolean_b()) {
                this.i();
                return;
            }
            w.h();
            short s2 = q.var_short_b;
            w w2 = this;
            if (w2.var_com_xy_d_arr_a != false) return;
            w2.var_com_xy_d_arr_a = (d[])false;
            w2.var_com_xy_d_arr_a = (d[])true;
            w2.var_com_xy_d_arr_a -= s2;
            if (w2.var_com_xy_d_arr_a <= 0) {
                w2.var_com_xy_d_arr_a = (d[])false;
                w2.c();
                return;
            }
            w2.void_b();
            return;
        }
        int n3 = 0;
        while (n3 < 8) {
            if (this.var_com_xy_d_arr_a[n3] != null) {
                int n4 = this.var_com_xy_d_arr_a[n3].int_a();
                by = (byte)n4;
                if (n4 == 0) {
                    w.j();
                    return;
                }
            }
            ++n3;
        }
    }

    public final void void_b() {
        this.var_com_xy_d_arr_a.b(2);
        this.var_com_xy_d_arr_a.a(true);
    }

    public final void d() {
        this.c((byte)4);
        this.var_com_xy_d_arr_a.b(2);
        this.var_com_xy_d_arr_a.a(true);
    }

    public final void c(Graphics graphics) {
        if (this.var_com_xy_d_arr_a != null) {
            this.var_com_xy_d_arr_a.a(graphics, this.d + x.var_int_a, this.e + x.var_int_b);
            this.var_com_xy_d_arr_a.void_a();
        }
        for (int i2 = 0; i2 < 8; ++i2) {
            if (this.var_com_xy_d_arr_a[i2] == null) continue;
            this.var_com_xy_d_arr_a[i2].a(graphics);
        }
    }

    private void k() {
        for (int i2 = 0; i2 < 3; ++i2) {
            int n2;
            for (n2 = 0; n2 < 8 && this.var_com_xy_d_arr_a[n2] != null; ++n2) {
            }
            if (n2 >= 8) {
                return;
            }
            this.var_com_xy_d_arr_a[n2] = new d(this.c >> 10, this.d >> 10, this);
        }
    }

    public final void a(d d2) {
        for (int i2 = 0; i2 < 8; ++i2) {
            if (this.var_com_xy_d_arr_a[i2] != d2) continue;
            this.var_com_xy_d_arr_a[i2] = null;
            return;
        }
    }

    public final void e() {
        System.out.println("release boss  5 ");
        super.e();
        for (int i2 = 0; i2 <= 0; ++i2) {
            this.var_javax_microedition_lcdui_Image_arr_a[0] = null;
        }
    }
}

