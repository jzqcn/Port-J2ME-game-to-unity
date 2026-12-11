/*
 * Decompiled with CFR 0.152.
 */
package com.xy;

import com.xy.ac;
import com.xy.i;
import com.xy.q;
import com.xy.x;
import com.xy.z;
import javax.microedition.lcdui.Graphics;
import javax.microedition.lcdui.Image;

public final class p
extends i {
    private static int e = 0;
    private static int f = 0;
    private int g;
    private int h;
    private b var_b_b;
    private a var_a_b;
    private Image[] var_javax_microedition_lcdui_Image_arr_a;
    private int[] var_int_arr_a = new int[]{0, 3, 0, 3, 1, 2, 1, 2};
    private int i = 0;

    public p(int n2) {
        super(80);
        if (ac.var_int_a != 128) {
            if (ac.var_int_a == 176) {
                e = 64;
                f = 80;
            } else if (ac.var_int_a == 208) {
                e = 64;
                f = 82;
            } else if (ac.var_int_a == 240) {
                e = 64;
                f = 82;
            } else if (ac.var_int_a == 320) {
                e = 64;
                f = 110;
            } else if (ac.var_int_a == 360) {
                e = 64;
                f = 65;
            }
        }
        this.c((byte)0);
        this.f();
    }

    public final void f() {
        this.var_javax_microedition_lcdui_Image_arr_a = null;
        this.var_javax_microedition_lcdui_Image_arr_a = new Image[1];
        try {
            int[] nArray = new int[]{0};
            int[] nArray2 = new int[]{};
            this.var_javax_microedition_lcdui_Image_arr_a[0] = null;
            this.var_javax_microedition_lcdui_Image_arr_a[0] = com.xy.a.javax_microedition_lcdui_Image_a(ac.var_java_lang_String_a + "boss2");
            this.var_javax_microedition_lcdui_Image_arr_a = new b();
            this.var_javax_microedition_lcdui_Image_arr_a.a(ac.var_java_lang_String_a + "boss2_0.dat", nArray, nArray2);
            for (int i2 = 0; i2 <= 0; ++i2) {
                this.var_javax_microedition_lcdui_Image_arr_a.a(0, this.var_javax_microedition_lcdui_Image_arr_a[0]);
            }
            this.var_javax_microedition_lcdui_Image_arr_a = new a((b)this.var_javax_microedition_lcdui_Image_arr_a);
            this.a(0, true);
            int[] nArray3 = new int[]{0};
            nArray2 = new int[]{};
            this.var_b_b = new b();
            this.var_b_b.a(ac.var_java_lang_String_a + "boss2_1.dat", nArray3, nArray2);
            for (int i3 = 0; i3 <= 0; ++i3) {
                this.var_b_b.a(0, this.var_javax_microedition_lcdui_Image_arr_a[0]);
            }
            this.var_a_b = new a(this.var_b_b);
            this.var_a_b.b(0);
            this.var_a_b.a(true);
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
                this.a(e, f);
                return;
            }
            case 1: {
                this.a(1, true);
                return;
            }
            case 2: {
                this.i = 1;
                this.a(2, true);
                return;
            }
            case 3: {
                this.var_javax_microedition_lcdui_Image_arr_a.b(6);
                this.var_javax_microedition_lcdui_Image_arr_a.a(true);
                this.g = 0;
            }
        }
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public final void b(byte by) {
        block14: {
            switch (by) {
                case 0: {
                    if (x.var_byte_a != 18) break;
                    this.c((byte)1);
                    break;
                }
                case 1: {
                    if (this.f < 20) break;
                    this.c((byte)2);
                    break;
                }
                case 2: {
                    if (this.var_javax_microedition_lcdui_Image_arr_a != false) break;
                    this.h = (this.h + 11) % 1440;
                    break;
                }
                case 3: {
                    if (this.g >= 32) {
                        x.var_boolean_d = true;
                    }
                    ++this.g;
                }
            }
            if (by != 2) return;
            int n2 = this.int_a();
            by = (byte)n2;
            if (n2 == 0) {
                if (p.boolean_b()) {
                    p.h();
                    short s2 = q.var_short_b;
                    p p2 = this;
                    if (p2.var_javax_microedition_lcdui_Image_arr_a != false) return;
                    p2.var_javax_microedition_lcdui_Image_arr_a = (Image[])false;
                    p2.var_javax_microedition_lcdui_Image_arr_a = (Image[])true;
                    p2.var_javax_microedition_lcdui_Image_arr_a -= s2;
                    if (p2.var_javax_microedition_lcdui_Image_arr_a <= 0) {
                        p2.var_javax_microedition_lcdui_Image_arr_a = (Image[])false;
                        p2.c();
                        return;
                    }
                    p2.void_b();
                    return;
                }
                this.i();
                return;
            }
            p p3 = this;
            if (p3.var_javax_microedition_lcdui_Image_arr_a != 2) return;
            int n3 = 0;
            while (n3 < 2) {
                short[][] sArray = p3.var_b_b.a(0, p3.var_a_b.d(), n3, 0, 0, 0, 0, 0);
                if (sArray != null && sArray.length != 0) {
                    for (int i2 = 0; i2 < sArray.length; ++i2) {
                        if (q.var_int_f <= p3.d + sArray[i2][0] || q.var_int_f >= p3.d + sArray[i2][0] + sArray[i2][2] || q.var_int_g <= p3.e + sArray[i2][1] || q.var_int_g - q.var_int_b >= p3.e + sArray[i2][1] + sArray[i2][3]) {
                            continue;
                        }
                        break block14;
                    }
                }
                ++n3;
            }
            return;
        }
        boolean bl = true;
        if (!bl) return;
        p.j();
    }

    public final void void_b() {
        this.var_javax_microedition_lcdui_Image_arr_a.b(6);
        this.var_javax_microedition_lcdui_Image_arr_a.a(true);
    }

    public final void d() {
        this.c((byte)3);
        this.var_javax_microedition_lcdui_Image_arr_a.b(6);
        this.var_javax_microedition_lcdui_Image_arr_a.a(true);
    }

    public final void c(Graphics graphics) {
        if (this.var_javax_microedition_lcdui_Image_arr_a != null) {
            this.var_javax_microedition_lcdui_Image_arr_a.a(graphics, (int)(this.var_b_b + x.var_int_a), this.c - z.var_int_c + x.var_int_b);
            this.var_javax_microedition_lcdui_Image_arr_a.void_a();
        }
    }

    public final void e(Graphics graphics) {
        if (this.var_javax_microedition_lcdui_Image_arr_a != 2) {
            return;
        }
        graphics.setClip(0, 0, ac.var_int_a, ac.var_int_b);
        this.var_a_b.a(graphics, (int)this.var_b_b, this.c);
        if (this.var_javax_microedition_lcdui_Image_arr_a == false) {
            this.var_a_b.void_a();
        }
        if (this.var_a_b.c() == 8) {
            p p2 = this;
            p2.var_javax_microedition_lcdui_Image_arr_a.b(2 + p2.var_int_arr_a[p2.i]);
            p2.var_javax_microedition_lcdui_Image_arr_a.a(true);
            p2.var_a_b.b(p2.var_int_arr_a[p2.i]);
            p2.var_a_b.a(false);
            p2.i = p2.i < p2.var_int_arr_a.length - 1 ? ++p2.i : 0;
        }
        if (x.var_byte_a == 18) {
            this.d(graphics);
        }
    }

    public final void e() {
        super.e();
        for (int i2 = 0; i2 <= 0; ++i2) {
            this.var_javax_microedition_lcdui_Image_arr_a[0] = null;
        }
    }
}

