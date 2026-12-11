/*
 * Decompiled with CFR 0.152.
 */
package com.xy;

import com.xy.ac;
import com.xy.c;
import com.xy.i;
import com.xy.q;
import com.xy.x;
import javax.microedition.lcdui.Graphics;
import javax.microedition.lcdui.Image;

public final class v
extends i {
    private byte b;
    private int e;
    private static final int[] var_int_arr_a;
    private c[] var_com_xy_c_arr_a;
    private Image[] var_javax_microedition_lcdui_Image_arr_a;

    public v(int n2) {
        super(80);
        this.c((byte)0);
        this.b = 0;
        this.e = 0;
        this.var_com_xy_c_arr_a = new c[2];
        for (n2 = 0; n2 < 2; ++n2) {
            this.var_com_xy_c_arr_a[n2] = null;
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
            this.var_javax_microedition_lcdui_Image_arr_a[0] = com.xy.a.javax_microedition_lcdui_Image_a(ac.var_java_lang_String_a + "boss6");
            this.var_int_arr_a = (int[])new b();
            this.var_int_arr_a.a(ac.var_java_lang_String_a + "boss6.dat", nArray, nArray2);
            for (int i2 = 0; i2 <= 0; ++i2) {
                this.var_int_arr_a.a(0, this.var_javax_microedition_lcdui_Image_arr_a[0]);
            }
            this.var_int_arr_a = (int[])new a((b)this.var_int_arr_a);
            this.a(0, true);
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
                this.a(32, -10);
                this.void_a(1024);
                this.b(32, 32);
                this.b = 0;
                return;
            }
            case 1: {
                return;
            }
            case 2: {
                this.b = 0;
                this.b(96, 32);
                return;
            }
            case 3: {
                this.b(this.c >> 10, -10);
            }
        }
    }

    public final void b(byte by) {
        int n2;
        int n3;
        switch (by) {
            case 0: {
                if (!this.boolean_a()) break;
                this.c((byte)1);
                break;
            }
            case 1: {
                if (this.f < 16) break;
                this.c((byte)2);
                break;
            }
            case 2: {
                if (!this.boolean_a()) break;
                if (this.b == 0) {
                    this.b(32, 32);
                    this.b = 1;
                    break;
                }
                this.b(96, 32);
                this.b = 0;
                break;
            }
            case 3: {
                if (this.boolean_a()) {
                    x.var_boolean_d = true;
                }
                for (n3 = 0; n3 < 2; ++n3) {
                    this.var_com_xy_c_arr_a[n3] = null;
                }
                break;
            }
        }
        if (by != 3 && this.e == 0) {
            v v2 = this;
            for (n2 = 0; n2 < 2; ++n2) {
                if (v2.var_com_xy_c_arr_a[n2] != null) continue;
                v2.var_com_xy_c_arr_a[n2] = new c(var_int_arr_a[n2 * 2], var_int_arr_a[n2 * 2 + 1], 16, var_int_arr_a[n2 * 2], x.var_javax_microedition_lcdui_Image_arr_a[16]);
            }
        }
        this.e = (this.e + 1) % 80;
        if ((by == 1 || by == 2) && (n3 = this.int_a()) == 0) {
            if (v.boolean_b()) {
                v.h();
                n2 = q.var_short_b;
                v v3 = this;
                if (v3.var_int_arr_a == false) {
                    v3.var_int_arr_a = (int[])false;
                    v3.var_int_arr_a = (int[])true;
                    v3.var_int_arr_a = v3.var_int_arr_a - n2;
                    if (v3.var_int_arr_a <= 0) {
                        v3.var_int_arr_a = (int[])false;
                        v3.c();
                    } else {
                        v3.void_b();
                    }
                }
            } else {
                this.i();
            }
        }
        int[][] nArray = x.int_arr_arr_a();
        for (by = 0; by < 2; by = (byte)(by + 1)) {
            if (this.var_com_xy_c_arr_a[by] == null) continue;
            this.var_com_xy_c_arr_a[by].a();
            if (this.var_com_xy_c_arr_a[by].var_byte_b != 0) continue;
            this.var_com_xy_c_arr_a[by].var_short_a = (short)nArray[by][0];
            this.var_com_xy_c_arr_a[by].var_short_b = (short)nArray[by][1];
        }
        for (by = 0; by < 2; by = (byte)(by + 1)) {
            if (this.var_com_xy_c_arr_a[by] == null || !v.a(this.var_com_xy_c_arr_a[by])) continue;
            this.var_com_xy_c_arr_a[by] = null;
        }
    }

    public final void void_b() {
        this.var_int_arr_a.b(1);
        this.var_int_arr_a.a(true);
    }

    public final void d() {
        this.c((byte)3);
        this.var_int_arr_a.b(1);
        this.var_int_arr_a.a(true);
    }

    public final void c(Graphics graphics) {
        for (int i2 = 0; i2 < 2; ++i2) {
            if (this.var_com_xy_c_arr_a[i2] == null) continue;
            this.var_com_xy_c_arr_a[i2].a(graphics);
            this.var_com_xy_c_arr_a[i2].b(graphics);
        }
        if (this.var_int_arr_a != null) {
            graphics.setClip(0, 0, ac.var_int_a, ac.var_int_b);
            this.var_int_arr_a.a(graphics, this.d + x.var_int_a, this.e + x.var_int_b);
            this.var_int_arr_a.void_a();
        }
    }

    public final void e() {
        System.out.println("release boss  6 ");
        super.e();
        for (int i2 = 0; i2 <= 0; ++i2) {
            this.var_javax_microedition_lcdui_Image_arr_a[0] = null;
        }
    }

    static {
        var_int_arr_a = new int[]{24, 40, 96, 64, 64, 80};
    }
}

