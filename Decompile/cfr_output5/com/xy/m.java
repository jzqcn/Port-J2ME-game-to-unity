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

public final class m
extends i {
    private byte b;
    private int e;
    private int f;
    private int g;
    private static final int[] var_int_arr_a;
    private c[] var_com_xy_c_arr_a;
    private Image[] var_javax_microedition_lcdui_Image_arr_a;

    public m(int n2) {
        super(80);
        this.c((byte)0);
        this.b = 0;
        this.g = 0;
        this.var_com_xy_c_arr_a = new c[3];
        for (n2 = 0; n2 < 3; ++n2) {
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
            this.var_javax_microedition_lcdui_Image_arr_a[0] = com.xy.a.javax_microedition_lcdui_Image_a(ac.var_java_lang_String_a + "boss4");
            this.var_int_arr_a = (int[])new b();
            this.var_int_arr_a.a(ac.var_java_lang_String_a + "boss4.dat", nArray, nArray2);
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
                this.b(32, 48);
                this.b = 0;
                return;
            }
            case 1: {
                return;
            }
            case 2: {
                this.e = com.xy.a.int_a(32, 80);
                this.f = 16;
                this.b = 0;
                this.b(96, 48);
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
        int n4;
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
                if (this.boolean_a()) {
                    if (this.b == 0) {
                        this.b(32, 48);
                        this.b = 1;
                    } else {
                        this.b(96, 48);
                        this.b = 0;
                    }
                }
                if (this.e > 0) {
                    --this.e;
                    break;
                }
                if (this.f > 0) {
                    if (this.f == 16 && this.var_int_arr_a == false) {
                        this.a(1, true);
                    }
                    --this.f;
                    break;
                }
                if (this.var_int_arr_a == false) {
                    this.a(0, true);
                }
                this.e = com.xy.a.int_a(32, 80);
                this.f = 16;
                break;
            }
            case 3: {
                if (this.boolean_a()) {
                    x.var_boolean_d = true;
                }
                for (n4 = 0; n4 < 3; ++n4) {
                    this.var_com_xy_c_arr_a[n4] = null;
                }
                break;
            }
        }
        if (by != 3 && this.g == 0) {
            m m2 = this;
            for (n3 = 0; n3 < 3; ++n3) {
                if (m2.var_com_xy_c_arr_a[n3] != null) continue;
                m2.var_com_xy_c_arr_a[n3] = new c(var_int_arr_a[n3 * 2], var_int_arr_a[n3 * 2 + 1], 14, var_int_arr_a[n3 * 2], x.var_javax_microedition_lcdui_Image_arr_a[14]);
            }
        }
        this.g = (this.g + 1) % 160;
        if ((by == 1 || by == 2) && (n4 = this.int_a()) == 0) {
            if (m.boolean_b()) {
                m.h();
                n3 = q.var_short_b;
                m m3 = this;
                if (m3.var_int_arr_a == false) {
                    m3.var_int_arr_a = (int[])false;
                    m3.var_int_arr_a = (int[])true;
                    m3.var_int_arr_a = m3.var_int_arr_a - n3;
                    if (m3.var_int_arr_a <= 0) {
                        m3.var_int_arr_a = (int[])false;
                        m3.c();
                    } else {
                        m3.void_b();
                    }
                }
            } else {
                this.i();
            }
        }
        for (n2 = 0; n2 < 3; ++n2) {
            if (this.var_com_xy_c_arr_a[n2] == null) continue;
            this.var_com_xy_c_arr_a[n2].a();
        }
        for (n2 = 0; n2 < 3; ++n2) {
            if (this.var_com_xy_c_arr_a[n2] == null || !m.a(this.var_com_xy_c_arr_a[n2])) continue;
            this.var_com_xy_c_arr_a[n2] = null;
        }
    }

    public final void void_b() {
        this.var_int_arr_a.b(2);
        this.var_int_arr_a.a(true);
    }

    public final void d() {
        this.c((byte)3);
        this.var_int_arr_a.b(2);
        this.var_int_arr_a.a(true);
    }

    public final void c(Graphics graphics) {
        if (this.var_int_arr_a != null) {
            this.var_int_arr_a.a(graphics, this.d + x.var_int_a, this.e + x.var_int_b);
            this.var_int_arr_a.void_a();
        }
        for (int i2 = 0; i2 < 3; ++i2) {
            if (this.var_com_xy_c_arr_a[i2] == null) continue;
            this.var_com_xy_c_arr_a[i2].a(graphics);
            this.var_com_xy_c_arr_a[i2].b(graphics);
        }
    }

    public final void e() {
        System.out.println("release boss  4 ");
        super.e();
        for (int i2 = 0; i2 <= 0; ++i2) {
            this.var_javax_microedition_lcdui_Image_arr_a[0] = null;
        }
    }

    static {
        var_int_arr_a = new int[]{24, 74, 56, 74, 88, 74};
    }
}

