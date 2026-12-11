/*
 * Decompiled with CFR 0.152.
 */
package com.xy;

import com.xy.ac;
import com.xy.i;
import com.xy.j;
import com.xy.q;
import com.xy.x;
import javax.microedition.lcdui.Graphics;
import javax.microedition.lcdui.Image;

public class r
extends i {
    private byte b;
    private static final short[] var_short_arr_a;
    public Image var_javax_microedition_lcdui_Image_a;
    private int e;
    private int f;
    private j[] var_com_xy_j_arr_a;
    private Image[] var_javax_microedition_lcdui_Image_arr_a;

    public r(int n2) {
        super(n2);
        this.c((byte)0);
        this.var_com_xy_j_arr_a = new j[16];
        for (n2 = 0; n2 < 16; ++n2) {
            this.var_com_xy_j_arr_a[n2] = null;
        }
        this.b = 0;
        this.f();
    }

    public void f() {
        this.var_javax_microedition_lcdui_Image_arr_a = null;
        this.var_javax_microedition_lcdui_Image_arr_a = ac.var_int_a == 128 ? new Image[1] : new Image[3];
        try {
            int[] nArray = new int[]{0};
            int[] nArray2 = new int[]{};
            this.var_javax_microedition_lcdui_Image_arr_a[0] = null;
            this.var_javax_microedition_lcdui_Image_arr_a[0] = com.xy.a.javax_microedition_lcdui_Image_a(ac.var_java_lang_String_a + "boss1");
            if (ac.var_int_a != 128) {
                this.var_javax_microedition_lcdui_Image_arr_a[1] = null;
                this.var_javax_microedition_lcdui_Image_arr_a[1] = com.xy.a.javax_microedition_lcdui_Image_a(ac.var_java_lang_String_a + "lightning");
                this.var_javax_microedition_lcdui_Image_arr_a[2] = null;
                this.var_javax_microedition_lcdui_Image_arr_a[2] = com.xy.a.javax_microedition_lcdui_Image_a(ac.var_java_lang_String_a + "light2");
            }
            this.var_short_arr_a = (short[])new b();
            this.var_short_arr_a.a(ac.var_java_lang_String_a + "boss1.dat", nArray, nArray2);
            for (int i2 = 0; i2 < this.var_javax_microedition_lcdui_Image_arr_a.length; ++i2) {
                this.var_short_arr_a.a(i2, this.var_javax_microedition_lcdui_Image_arr_a[i2]);
            }
            this.var_short_arr_a = (short[])new a((b)this.var_short_arr_a);
            this.a(0, true);
            this.var_javax_microedition_lcdui_Image_a = com.xy.a.javax_microedition_lcdui_Image_a(ac.var_java_lang_String_a + "lightningball");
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
                this.a(150, 32);
                this.void_a(4096);
                this.b(var_short_arr_a[2 * this.b], var_short_arr_a[2 * this.b + 1]);
                return;
            }
            case 1: {
                this.e = 0;
                this.f = com.xy.a.int_a(3, 6);
                if (this.var_short_arr_a != false) {
                    this.b = 1;
                    this.b = 1;
                    return;
                }
                this.a(1, true);
                return;
            }
            case 2: {
                this.a(0, true);
                this.b = (byte)((this.b + 1) % 4);
                this.b(var_short_arr_a[2 * this.b], var_short_arr_a[2 * this.b + 1]);
                return;
            }
            case 3: {
                this.b(this.c >> 10, -10);
            }
        }
    }

    public void b(byte by) {
        int n2;
        switch (by) {
            case 0: {
                if (!this.boolean_a()) break;
                this.void_a(1024);
                this.c((byte)1);
                break;
            }
            case 1: {
                if (this.f >= 32) {
                    if (this.var_short_arr_a != false) break;
                    this.c((byte)2);
                    break;
                }
                r r2 = this;
                if (r2.var_short_arr_a != false || r2.f <= 0) break;
                if (r2.e == 0) {
                    int n3;
                    r r3 = r2;
                    for (n3 = 0; n3 < 16 && r3.var_com_xy_j_arr_a[n3] != null; ++n3) {
                    }
                    if (n3 < 16) {
                        r3.var_com_xy_j_arr_a[n3] = new j(r3.c >> 10, (r3.d >> 10) - 10, r3.b, r3);
                    }
                    --r2.f;
                }
                r2.e = (r2.e + 1) % 6;
                break;
            }
            case 2: {
                if (!this.boolean_a()) break;
                this.c((byte)1);
                break;
            }
            case 3: {
                if (!this.boolean_a()) break;
                x.var_boolean_d = true;
            }
        }
        for (n2 = 0; n2 < 16; ++n2) {
            if (this.var_com_xy_j_arr_a[n2] == null) continue;
            this.var_com_xy_j_arr_a[n2].g();
        }
        if (by == 1 || by == 2) {
            n2 = this.int_a();
            if (n2 == 0) {
                if (r.boolean_b()) {
                    r.h();
                    this.b(q.var_short_b);
                    return;
                }
                this.i();
                return;
            }
            for (by = 0; by < 16; by = (byte)(by + 1)) {
                if (this.var_com_xy_j_arr_a[by] == null || (n2 = this.var_com_xy_j_arr_a[by].int_a()) != 0) continue;
                r.j();
                return;
            }
        }
    }

    public void c(Graphics graphics) {
        if (this.var_short_arr_a != null) {
            this.var_short_arr_a.a(graphics, this.d + x.var_int_a, this.e + x.var_int_b);
            this.var_short_arr_a.void_a();
        }
        for (int i2 = 0; i2 < 16; ++i2) {
            if (this.var_com_xy_j_arr_a[i2] == null) continue;
            this.var_com_xy_j_arr_a[i2].a(graphics);
        }
    }

    public final void void_b() {
        this.var_short_arr_a.b(2);
        this.var_short_arr_a.a(true);
    }

    public final void d() {
        this.c((byte)3);
        this.var_short_arr_a.b(2);
        this.var_short_arr_a.a(true);
    }

    public final void a(j j2) {
        for (int i2 = 0; i2 < 16; ++i2) {
            if (this.var_com_xy_j_arr_a[i2] != j2) continue;
            this.var_com_xy_j_arr_a[i2] = null;
            return;
        }
    }

    public void b(int n2) {
        if (this.var_short_arr_a != false) {
            return;
        }
        this.var_short_arr_a = (short[])false;
        this.var_short_arr_a = (short[])true;
        this.var_short_arr_a = this.var_short_arr_a - n2;
        if (this.var_short_arr_a <= 0) {
            this.var_short_arr_a = (short[])false;
            this.c();
            return;
        }
        this.void_b();
    }

    public void e() {
        System.out.println("release boss  2 ");
        super.e();
        if (this.var_javax_microedition_lcdui_Image_arr_a != null) {
            for (int i2 = 0; i2 < this.var_javax_microedition_lcdui_Image_arr_a.length; ++i2) {
                this.var_javax_microedition_lcdui_Image_arr_a[i2] = null;
            }
        }
    }

    static {
        var_short_arr_a = new short[]{32, 32, 32, 96, 96, 96, 96, 32};
    }
}

