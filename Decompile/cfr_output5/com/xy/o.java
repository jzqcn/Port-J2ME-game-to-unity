/*
 * Decompiled with CFR 0.152.
 */
package com.xy;

import com.xy.ac;
import com.xy.i;
import com.xy.q;
import com.xy.x;
import javax.microedition.lcdui.Graphics;
import javax.microedition.lcdui.Image;

public final class o
extends i {
    private static int e = 0;
    private static int f = 0;
    private byte b;
    private int g;
    private boolean c;
    private int h;
    private int[][] var_int_arr_arr_a = new int[3][3];
    private Image[] var_javax_microedition_lcdui_Image_arr_a;

    public o(int n2) {
        super(80);
        if (ac.var_int_a != 128) {
            if (ac.var_int_a == 176) {
                e = 104;
                f = 84;
            } else if (ac.var_int_a == 208) {
                e = 103;
                f = 84;
            } else if (ac.var_int_a == 240) {
                e = 104;
                f = 86;
            } else if (ac.var_int_a == 320) {
                e = 103;
                f = 80;
            } else if (ac.var_int_a == 360) {
                e = 103;
                f = 83;
            }
        }
        this.c((byte)0);
        this.b = 0;
        this.g = 0;
        this.c = true;
        for (n2 = 0; n2 < 3; ++n2) {
            this.var_int_arr_arr_a[n2][0] = -1;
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
            this.var_javax_microedition_lcdui_Image_arr_a[0] = com.xy.a.javax_microedition_lcdui_Image_a(ac.var_java_lang_String_a + "boss3");
            this.var_int_arr_arr_a = (int[][])new b();
            this.var_int_arr_arr_a.a(ac.var_java_lang_String_a + "boss3.dat", nArray, nArray2);
            for (int i2 = 0; i2 <= 0; ++i2) {
                this.var_int_arr_arr_a.a(0, this.var_javax_microedition_lcdui_Image_arr_a[0]);
            }
            this.var_int_arr_arr_a = (int[][])new a((b)this.var_int_arr_arr_a);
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
                this.a(e, f);
                this.a(0, false);
                return;
            }
            case 1: {
                this.c = true;
                this.b = 0;
                this.g = 0;
                return;
            }
            case 2: {
                this.h = 0;
            }
        }
    }

    public final void b(byte by) {
        block15: {
            switch (by) {
                case 0: {
                    if (!this.var_int_arr_arr_a.boolean_a()) break;
                    this.c((byte)1);
                    break;
                }
                case 1: {
                    o o2 = this;
                    if (o2.var_int_arr_arr_a != false || !o2.c) break;
                    o2.c = false;
                    if (o2.g > 0) {
                        o2.g = 0;
                        o2.b = (byte)(o2.b ^ 1);
                    }
                    ++o2.g;
                    if (o2.b == 0) {
                        o2.var_int_arr_arr_a.b(1);
                        o2.var_int_arr_arr_a.a(false);
                        break;
                    }
                    o2.var_int_arr_arr_a.b(2);
                    o2.var_int_arr_arr_a.a(false);
                    break;
                }
                case 2: {
                    if (this.h >= 32) {
                        x.var_boolean_d = true;
                    }
                    ++this.h;
                }
            }
            int n2 = this.int_a();
            by = (byte)n2;
            if (n2 == 0) {
                if (o.boolean_b()) {
                    q.d();
                    int n3 = q.var_short_b;
                    o o3 = this;
                    if (o3.var_int_arr_arr_a == false) {
                        o3.var_int_arr_arr_a = (int[][])false;
                        o3.var_int_arr_arr_a = (int[][])true;
                        o3.var_int_arr_arr_a = o3.var_int_arr_arr_a - n3;
                        if (o3.var_int_arr_arr_a <= 0) {
                            o3.var_int_arr_arr_a = (int[][])false;
                            o3.c();
                        } else {
                            o3.void_b();
                        }
                    }
                    int n4 = q.var_int_d;
                    n3 = q.var_int_c;
                    o3 = this;
                    for (int i2 = 0; i2 < 3; ++i2) {
                        if (o3.var_int_arr_arr_a[i2][0] != -1) continue;
                        o3.var_int_arr_arr_a[i2][0] = 0;
                        o3.var_int_arr_arr_a[i2][1] = n3;
                        o3.var_int_arr_arr_a[i2][2] = n4;
                        break block15;
                    }
                    return;
                }
                this.i();
                return;
            }
            if (by == 2 || by == 1) {
                o.j();
            }
        }
    }

    public final void void_b() {
        this.var_int_arr_arr_a.b(3);
        this.var_int_arr_arr_a.a(true);
        this.c = true;
        this.g = 0;
        this.b = (byte)(this.b ^ 1);
    }

    public final void d() {
        this.c((byte)2);
        this.var_int_arr_arr_a.b(3);
        this.var_int_arr_arr_a.a(true);
    }

    public final void c(Graphics graphics) {
        if (this.var_int_arr_arr_a != null) {
            this.var_int_arr_arr_a.a(graphics, this.d + x.var_int_a, this.e + x.var_int_b);
            this.var_int_arr_arr_a.void_a();
            if (this.var_int_arr_arr_a.boolean_a()) {
                this.c = true;
            }
        }
        for (int i2 = 0; i2 < 3; ++i2) {
            if (this.var_int_arr_arr_a[i2][0] == -1) continue;
            int n2 = x.var_javax_microedition_lcdui_Image_d.getWidth();
            int n3 = x.var_javax_microedition_lcdui_Image_d.getHeight() / 4;
            if (ac.var_int_a == 128 || ac.var_int_a == 176) {
                n3 = x.var_javax_microedition_lcdui_Image_d.getHeight() / 2;
            }
            com.xy.a.a(graphics, x.var_javax_microedition_lcdui_Image_d, x.b(this.var_int_arr_arr_a[i2][1]) - n2 / 2, x.int_a(x.c(this.var_int_arr_arr_a[i2][2])) - n3 / 2, 0, this.var_int_arr_arr_a[i2][0] * n3, n2, n3);
            int[] nArray = this.var_int_arr_arr_a[i2];
            nArray[0] = nArray[0] + 1;
            if (this.var_int_arr_arr_a[i2][0] != 3) continue;
            this.var_int_arr_arr_a[i2][0] = -1;
        }
    }

    public final void e() {
        super.e();
        for (int i2 = 0; i2 <= 0; ++i2) {
            this.var_javax_microedition_lcdui_Image_arr_a[0] = null;
        }
    }
}

