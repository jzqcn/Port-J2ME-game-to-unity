/*
 * Decompiled with CFR 0.152.
 */
package com.xy;

import com.xy.Main;
import com.xy.aa;
import com.xy.ac;
import com.xy.c;
import com.xy.e;
import com.xy.h;
import com.xy.k;
import com.xy.m;
import com.xy.n;
import com.xy.o;
import com.xy.p;
import com.xy.q;
import com.xy.r;
import com.xy.s;
import com.xy.u;
import com.xy.v;
import com.xy.w;
import com.xy.y;
import com.xy.z;
import java.io.DataInputStream;
import java.io.IOException;
import javax.microedition.lcdui.Canvas;
import javax.microedition.lcdui.Displayable;
import javax.microedition.lcdui.Graphics;
import javax.microedition.lcdui.Image;

public final class x
extends Canvas
implements Runnable {
    public static String var_java_lang_String_a;
    private static x var_com_xy_x_a;
    public static boolean var_boolean_a;
    private static c var_com_xy_c_b;
    public static c var_com_xy_c_a;
    private int var_int_e;
    private int var_int_f;
    private int var_int_g;
    private int var_int_h;
    private Image[] var_javax_microedition_lcdui_Image_arr_b = new Image[8];
    private int var_int_i = 1;
    private int var_int_j;
    public static int var_int_a;
    public static int var_int_b;
    private int var_int_k;
    private static boolean var_boolean_e;
    private k var_com_xy_k_a;
    private k var_com_xy_k_b;
    private static k var_com_xy_k_c;
    private b var_b_a;
    private static a var_a_b;
    private boolean var_boolean_f;
    private b var_b_b;
    private static a var_a_c;
    private b var_b_c;
    public static a var_a_a;
    private b var_b_d;
    private a var_a_d;
    private b var_b_e;
    private a var_a_e;
    private boolean var_boolean_g;
    private b var_b_f;
    private a var_a_f;
    private b var_b_g;
    private a var_a_g;
    private b var_b_h;
    private a var_a_h;
    private Image var_javax_microedition_lcdui_Image_o;
    private Image var_javax_microedition_lcdui_Image_p;
    private Image var_javax_microedition_lcdui_Image_q;
    private Image var_javax_microedition_lcdui_Image_r;
    private Image var_javax_microedition_lcdui_Image_s;
    private b[] var_b_arr_a = new b[5];
    private a[] var_a_arr_a = new a[5];
    private int[] var_int_arr_a = new int[5];
    private int[] var_int_arr_b = new int[5];
    private int[] var_int_arr_c = new int[5];
    private int[] var_int_arr_d = new int[5];
    private boolean var_boolean_h = true;
    public static boolean var_boolean_b;
    private static int var_int_l;
    public static int var_int_c;
    private static int var_int_m;
    public h var_com_xy_h_a = new h();
    private int var_int_n;
    private boolean var_boolean_i = false;
    private int var_int_o;
    private byte var_byte_e;
    private byte var_byte_f;
    private byte var_byte_g;
    private Thread var_java_lang_Thread_a;
    public static boolean var_boolean_c;
    private boolean var_boolean_j = false;
    public static byte var_byte_a;
    public static byte var_byte_b;
    private static byte var_byte_h;
    public static byte var_byte_c;
    private byte var_byte_i;
    public static byte var_byte_d;
    private com.xy.b var_com_xy_b_a;
    private byte var_byte_j;
    private int var_int_p;
    private aa var_com_xy_aa_a;
    public static c[] var_com_xy_c_arr_a;
    public static int var_int_d;
    public static boolean var_boolean_d;
    private int var_int_q;
    public static String[] var_java_lang_String_arr_a;
    private static short var_short_a;
    private s var_com_xy_s_a;
    private r var_com_xy_r_a;
    private p var_com_xy_p_a;
    private o var_com_xy_o_a;
    private m var_com_xy_m_a;
    private w var_com_xy_w_a;
    private v var_com_xy_v_a;
    private u var_com_xy_u_a;
    private int[] var_int_arr_e = new int[10];
    private int[] var_int_arr_f = new int[10];
    private int[] var_int_arr_g = new int[10];
    private boolean[] var_boolean_arr_a = new boolean[10];
    private int var_int_r;
    private int var_int_s;
    private int var_int_t = 1;
    public static Graphics var_javax_microedition_lcdui_Graphics_a;
    private Image var_javax_microedition_lcdui_Image_t;
    private Image u;
    public static Image var_javax_microedition_lcdui_Image_a;
    private Image v;
    private static Image w;
    public static Image var_javax_microedition_lcdui_Image_b;
    private Image x;
    private Image y;
    private Image z;
    private Image A;
    private Image B;
    private Image C;
    private Image D;
    private Image E;
    private Image F;
    private Image G;
    private Image H;
    private Image I;
    private Image J;
    private Image[] var_javax_microedition_lcdui_Image_arr_c = new Image[3];
    private Image K;
    private Image L;
    public static Image var_javax_microedition_lcdui_Image_c;
    public static Image var_javax_microedition_lcdui_Image_d;
    public static Image var_javax_microedition_lcdui_Image_e;
    public static Image var_javax_microedition_lcdui_Image_f;
    public static Image var_javax_microedition_lcdui_Image_g;
    public static Image var_javax_microedition_lcdui_Image_h;
    private Image M;
    private Image N;
    private Image O;
    private Image P;
    public static Image[] var_javax_microedition_lcdui_Image_arr_a;
    public static Image var_javax_microedition_lcdui_Image_i;
    public static Image var_javax_microedition_lcdui_Image_j;
    private static Image Q;
    private static Image R;
    private static Image S;
    public static Image var_javax_microedition_lcdui_Image_k;
    public static Image var_javax_microedition_lcdui_Image_l;
    private static Image T;
    public static Image var_javax_microedition_lcdui_Image_m;
    private static Image U;
    public static Image var_javax_microedition_lcdui_Image_n;

    public x() {
        var_com_xy_x_a = this;
        this.setFullScreenMode(true);
        var_byte_a = 0;
        this.c();
        this.d();
        var_com_xy_k_c = new k("xyyoption");
        int n2 = var_com_xy_k_c.int_a();
        if (n2 == 0) {
            com.xy.h.var_int_a = 2;
            var_com_xy_k_c.a(com.xy.a.a(com.xy.h.var_int_a));
            var_com_xy_k_c.a(ac.var_byte_arr_g);
            var_com_xy_k_c.a(ac.h);
        } else {
            byte[] byArray = var_com_xy_k_c.a(1);
            com.xy.h.var_int_a = com.xy.a.a(byArray);
            byArray = var_com_xy_k_c.a(2);
            ac.var_byte_arr_g[0] = byArray[0];
            ac.var_byte_arr_g[1] = byArray[1];
            ac.var_byte_arr_g[2] = byArray[2];
            ac.var_byte_arr_g[3] = byArray[3];
            ac.var_byte_arr_g[4] = byArray[4];
            ac.h = var_com_xy_k_c.a(3);
        }
        System.out.println("Integer.MAX_VALUE = 2147483647");
    }

    private void c() {
        this.var_com_xy_k_a = new k("xyyscore");
        int n2 = this.var_com_xy_k_a.int_a();
        if (n2 == 0) {
            byte[] byArray = new byte[64];
            int n3 = 0;
            for (int i2 = 0; i2 < ac.var_int_arr_b.length; ++i2) {
                byte[] byArray2 = com.xy.a.a(ac.var_int_arr_b[i2]);
                byArray[n3++] = byArray2[0];
                byArray[n3++] = byArray2[1];
                byArray[n3++] = byArray2[2];
                byArray[n3++] = byArray2[3];
            }
            this.var_com_xy_k_a.a(byArray);
            this.var_com_xy_k_a.a(com.xy.a.a(0));
            return;
        }
        byte[] byArray = this.var_com_xy_k_a.a(1);
        int n4 = 0;
        for (int i3 = 0; i3 < ac.var_int_arr_b.length; ++i3) {
            int n5;
            byte[] byArray3 = new byte[4];
            byte[] byArray4 = byArray3;
            byArray3[0] = byArray[n4++];
            byArray4[1] = byArray[n4++];
            byArray4[2] = byArray[n4++];
            byArray4[3] = byArray[n4++];
            ac.var_int_arr_b[i3] = n5 = com.xy.a.a(byArray4);
        }
        com.xy.q.n = com.xy.a.a(this.var_com_xy_k_a.a(2));
    }

    private void d() {
        int n2;
        this.var_com_xy_k_b = new k("xyygame");
        int n3 = this.var_com_xy_k_b.int_a();
        if (n3 == 0) {
            this.var_com_xy_k_b.a(ac.var_byte_arr_f);
            this.var_com_xy_k_b.a(ac.var_byte_arr_d);
            this.var_com_xy_k_b.a(ac.var_byte_arr_e);
            return;
        }
        byte[] byArray = this.var_com_xy_k_b.a(1);
        byte[] byArray2 = this.var_com_xy_k_b.a(2);
        byte[] byArray3 = this.var_com_xy_k_b.a(3);
        for (n2 = 0; n2 < byArray.length; ++n2) {
            ac.var_byte_arr_f[n2] = byArray[n2];
        }
        for (n2 = 0; n2 < byArray2.length; ++n2) {
            ac.var_byte_arr_d[n2] = byArray2[n2];
        }
        ac.var_byte_arr_e[0] = byArray3[0];
    }

    public final void void_a() {
        this.var_java_lang_Thread_a = new Thread(this);
        this.var_java_lang_Thread_a.start();
    }

    protected final void keyPressed(int n2) {
        com.xy.e.a(n2);
    }

    protected final void keyReleased(int n2) {
        com.xy.e.b(n2);
    }

    protected final void pointerPressed(int n2, int n3) {
        x x2;
        int n4;
        if (var_byte_a != 14 && var_byte_a != 18 && var_byte_a != 15) {
            if (n2 < 100 && n3 > 580) {
                n4 = -6;
                x2 = this;
                com.xy.e.a(n4);
            }
            if (n2 > ac.var_int_a - 100 && n3 > 580) {
                n4 = -7;
                x2 = this;
                com.xy.e.a(n4);
            }
        }
        switch (var_byte_a) {
            case 8: 
            case 12: 
            case 13: 
            case 17: 
            case 19: 
            case 20: 
            case 21: 
            case 35: 
            case 36: 
            case 37: 
            case 38: 
            case 40: 
            case 41: 
            case 42: 
            case 43: 
            case 44: 
            case 45: 
            case 46: {
                if (n3 > 580) break;
                n4 = -5;
                x2 = this;
                com.xy.e.a(n4);
                break;
            }
            case 9: 
            case 16: 
            case 25: 
            case 26: 
            case 27: 
            case 31: 
            case 32: 
            case 33: 
            case 34: {
                for (n2 = 0; n2 < this.var_int_g; ++n2) {
                    if (n3 <= this.var_int_f + n2 * this.var_int_e || n3 >= this.var_int_f + (n2 + 1) * this.var_int_e) continue;
                    this.var_byte_f = (byte)n2;
                    if (this.var_byte_e != this.var_byte_f) continue;
                    n4 = -5;
                    x2 = this;
                    com.xy.e.a(n4);
                }
                break;
            }
            case 28: 
            case 29: 
            case 30: 
            case 50: 
            case 51: {
                if (n3 < ac.var_int_b / 2) {
                    n4 = -3;
                    x2 = this;
                    com.xy.e.a(n4);
                    break;
                }
                n4 = -4;
                x2 = this;
                com.xy.e.a(n4);
                break;
            }
            case 23: {
                if (n2 < ac.var_int_a / 2) {
                    n4 = -2;
                    x2 = this;
                    com.xy.e.a(n4);
                    break;
                }
                n4 = -1;
                x2 = this;
                com.xy.e.a(n4);
                break;
            }
            case 10: {
                if (n3 > 160 && n3 < 245) {
                    if (ac.var_byte_arr_f[0] != 1) break;
                    this.var_byte_f = 0;
                    if (this.var_byte_e != this.var_byte_f) break;
                    n4 = -5;
                    x2 = this;
                    com.xy.e.a(n4);
                    break;
                }
                if (n3 < 330) {
                    if (ac.var_byte_arr_f[1] != 1) break;
                    this.var_byte_f = 1;
                    if (this.var_byte_e != this.var_byte_f) break;
                    n4 = -5;
                    x2 = this;
                    com.xy.e.a(n4);
                    break;
                }
                if (n3 < 415) {
                    if (ac.var_byte_arr_f[2] != 1) break;
                    this.var_byte_f = (byte)2;
                    if (this.var_byte_e != this.var_byte_f) break;
                    n4 = -5;
                    x2 = this;
                    com.xy.e.a(n4);
                    break;
                }
                if (n3 >= 500 || ac.var_byte_arr_f[3] != 1) break;
                this.var_byte_f = (byte)3;
                if (this.var_byte_e != this.var_byte_f) break;
                n4 = -5;
                x2 = this;
                com.xy.e.a(n4);
                break;
            }
            case 11: {
                if (n2 > 134 && n2 < 200) {
                    for (n2 = 0; n2 < 8; ++n2) {
                        if (n3 <= 121 + n2 * 48 || n3 >= 121 + (n2 + 1) * 48 || ac.var_byte_arr_d[n2 << 1] == 0) continue;
                        this.var_byte_f = (byte)(n2 << 1);
                        if (this.var_byte_e != this.var_byte_f) continue;
                        n4 = -5;
                        x2 = this;
                        com.xy.e.a(n4);
                    }
                } else {
                    if (n2 >= 266) break;
                    for (n2 = 0; n2 < 8; ++n2) {
                        if (n3 <= 121 + n2 * 48 || n3 >= 121 + (n2 + 1) * 48 || ac.var_byte_arr_d[(n2 << 1) + 1] == 0) continue;
                        this.var_byte_f = (byte)((n2 << 1) + 1);
                        if (this.var_byte_e != this.var_byte_f) continue;
                        n4 = -5;
                        x2 = this;
                        com.xy.e.a(n4);
                    }
                }
                break;
            }
            case 14: 
            case 15: 
            case 18: {
                if (ac.var_boolean_a && n2 > 290) {
                    if (n3 < 75) {
                        n4 = 42;
                        x2 = this;
                        com.xy.e.a(n4);
                    } else if (n3 < 150) {
                        n4 = 35;
                        x2 = this;
                        com.xy.e.a(n4);
                    } else if (n3 < 225) {
                        n4 = 48;
                        x2 = this;
                        com.xy.e.a(n4);
                    }
                }
                if (n3 > 580 && n2 > 0 && n2 < 110) {
                    n4 = -2;
                    x2 = this;
                    com.xy.e.a(n4);
                    this.var_int_h |= 1;
                    break;
                }
                if (n3 > 555 && n2 > 140 && n2 < 240) {
                    n4 = -5;
                    x2 = this;
                    com.xy.e.a(n4);
                    this.var_int_h |= 4;
                    break;
                }
                if (n3 > 580 && n2 > 220) {
                    n4 = -1;
                    x2 = this;
                    com.xy.e.a(n4);
                    this.var_int_h |= 2;
                    break;
                }
                if (n3 > 0 && n3 < 60 && n2 > 120 && n2 < 240) {
                    n4 = -7;
                    x2 = this;
                    com.xy.e.a(n4);
                    this.var_int_h |= 8;
                    break;
                }
                if (n3 > 410 && n3 < 580 && n2 > 0 && n2 < 110) {
                    n4 = 49;
                    x2 = this;
                    com.xy.e.a(n4);
                    this.var_int_h |= 0x10;
                    break;
                }
                if (n3 <= 410 || n3 >= 580 || n2 <= 220) break;
                n4 = 51;
                x2 = this;
                com.xy.e.a(n4);
                this.var_int_h |= 0x20;
            }
        }
        this.var_byte_e = this.var_byte_f;
    }

    protected final void pointerReleased(int n2, int n3) {
        switch (var_byte_a) {
            case 14: 
            case 18: {
                this.f();
            }
        }
    }

    public final void showNotify() {
        System.out.println("-= showNotify =-");
        if (var_boolean_c && var_byte_a != 0 && var_byte_a != 39) {
            var_byte_c = (byte)38;
            var_byte_a = (byte)38;
        }
        var_boolean_c = false;
    }

    public final void hideNotify() {
        System.out.println("-= hideNotify =-");
        var_boolean_c = true;
        com.xy.h.b();
        if (var_byte_c != 38) {
            var_byte_b = var_byte_a;
        }
        com.xy.e.b();
    }

    private void e() {
        if (Runtime.getRuntime().freeMemory() < 30000L) {
            System.gc();
        }
        ++var_int_c;
        block0 : switch (var_byte_a) {
            case 79: {
                return;
            }
            case 0: {
                x x2 = this;
                if (x2.var_com_xy_aa_a == null) {
                    x2.var_com_xy_aa_a = new aa(x2);
                    x2.var_com_xy_h_a.a();
                }
                if (x2.var_com_xy_aa_a != null) {
                    x2.var_com_xy_aa_a.a();
                }
                return;
            }
            case 2: {
                x x3;
                x x4 = x3 = this;
                x3.F = com.xy.a.javax_microedition_lcdui_Image_a(ac.var_java_lang_String_a + "p15");
                if (ac.var_int_a != 128) {
                    x4.y = com.xy.a.javax_microedition_lcdui_Image_a(ac.var_java_lang_String_a + "p8");
                    x4.E = com.xy.a.javax_microedition_lcdui_Image_a(ac.var_java_lang_String_a + "p14");
                }
                x4.G = com.xy.a.javax_microedition_lcdui_Image_a(ac.var_java_lang_String_a + "p16");
                x4.H = com.xy.a.javax_microedition_lcdui_Image_a(ac.var_java_lang_String_a + "p17");
                x4.I = com.xy.a.javax_microedition_lcdui_Image_a(ac.var_java_lang_String_a + "p18");
                x x5 = x4;
                x4.var_b_b = new b();
                int[] nArray = new int[]{};
                x5.var_b_b.a(ac.var_java_lang_String_a + "failed.dat", null, nArray);
                Image[] imageArray = new Image[1];
                Image[] imageArray2 = imageArray;
                imageArray[0] = com.xy.a.javax_microedition_lcdui_Image_a(ac.var_java_lang_String_a + "failed");
                x5.var_b_b.a(0, imageArray2[0]);
                var_a_c = new a(x5.var_b_b);
                var_a_c.a(false);
                if (ac.var_int_a != 128 && ac.var_int_a != 176 && ac.var_int_a != 208 && (ac.var_int_a == 240 || ac.var_int_a == 360)) {
                    T = com.xy.a.javax_microedition_lcdui_Image_a(ac.var_java_lang_String_a + "bar0");
                    var_javax_microedition_lcdui_Image_m = com.xy.a.javax_microedition_lcdui_Image_a(ac.var_java_lang_String_a + "bar1");
                    U = com.xy.a.javax_microedition_lcdui_Image_a(ac.var_java_lang_String_a + "bar2");
                    var_javax_microedition_lcdui_Image_n = com.xy.a.javax_microedition_lcdui_Image_a(ac.var_java_lang_String_a + "bar3");
                    x4.K = com.xy.a.javax_microedition_lcdui_Image_a(ac.var_java_lang_String_a + "p22");
                    x4.L = com.xy.a.javax_microedition_lcdui_Image_a(ac.var_java_lang_String_a + "p23");
                }
                Q = com.xy.a.javax_microedition_lcdui_Image_a(ac.var_java_lang_String_a + "bmf1");
                R = com.xy.a.javax_microedition_lcdui_Image_a(ac.var_java_lang_String_a + "bmf2");
                S = com.xy.a.javax_microedition_lcdui_Image_a(ac.var_java_lang_String_a + "bmf3");
                var_javax_microedition_lcdui_Image_k = com.xy.a.javax_microedition_lcdui_Image_a(ac.var_java_lang_String_a + "bmf4");
                var_javax_microedition_lcdui_Image_l = com.xy.a.javax_microedition_lcdui_Image_a(ac.var_java_lang_String_a + "softkey");
                x3.g();
                x3.var_a_d.b(0);
                x3.var_a_d.a(false);
                com.xy.x.a((byte)6, true);
                return;
            }
            case 6: {
                x x6 = this;
                if (++var_int_m == 1) {
                    if (aa.var_b_a != null) {
                        aa.var_b_a.a();
                        aa.var_b_a = null;
                    }
                    aa.var_a_a = null;
                }
                com.xy.a.void_a(-1, 2);
                if (com.xy.e.var_byte_arr_a[5] == 1) {
                    com.xy.x.a((byte)8, true);
                    break;
                }
                if (x6.var_a_d.c() == 28) {
                    x6.var_a_d.b(true);
                    com.xy.x.a((byte)8, true);
                }
                x6.var_com_xy_h_a.a(ac.var_int_arr_a[13], -1);
                return;
            }
            case 8: {
                x x7 = this;
                if (++var_int_m == 1) {
                    if (aa.var_b_a != null) {
                        aa.var_b_a.a();
                        aa.var_b_a = null;
                    }
                    aa.var_a_a = null;
                    if (x7.var_a_d == null) {
                        x7.g();
                    }
                    x7.var_a_d.a(0);
                    x7.var_a_d.b(1);
                    x7.var_a_d.c(0);
                    x7.var_a_d.b(false);
                    x7.var_a_d.a(true);
                    if (ac.var_int_a != 128 && x7.y == null) {
                        x7.y = com.xy.a.javax_microedition_lcdui_Image_a(ac.var_java_lang_String_a + "p8");
                    }
                }
                if (com.xy.e.var_byte_arr_a[4] == 1 || com.xy.e.var_byte_arr_a[6] == 1) {
                    com.xy.x.a((byte)9, true);
                }
                x7.var_com_xy_h_a.a(ac.var_int_arr_a[13], -1);
                return;
            }
            case 9: {
                x x8 = this;
                x8.var_com_xy_h_a.a(ac.var_int_arr_a[13], -1);
                x8.R();
                if (++var_int_m == 1) {
                    var_short_a = 0;
                    x8.var_javax_microedition_lcdui_Image_t = null;
                    x8.u = null;
                    x8.y = null;
                    x8.o();
                    com.xy.q.void_a();
                    if (x8.var_a_d == null) {
                        x8.g();
                    }
                    x8.var_a_d.a(2);
                    x8.var_a_d.a(false);
                    x8.var_a_d.c(12);
                    x8.var_byte_e = x8.var_byte_f = 0;
                    System.gc();
                    break;
                }
                com.xy.x.r();
                com.xy.a.void_a(0, -1);
                if (x8.var_boolean_i) {
                    x8.void_a(ac.var_java_lang_String_arr_b.length);
                    if (com.xy.e.var_byte_arr_a[4] == 1 || com.xy.e.var_byte_arr_a[6] == 1) {
                        switch (x8.var_byte_f) {
                            case 0: {
                                com.xy.x.a((byte)10, true);
                                break block0;
                            }
                            case 1: {
                                com.xy.x.a((byte)34, true);
                                break block0;
                            }
                            case 2: {
                                com.xy.x.a((byte)23, true);
                                break block0;
                            }
                            case 3: {
                                com.xy.x.a((byte)25, true);
                                break block0;
                            }
                            case 4: {
                                x8.var_byte_i = 0;
                                com.xy.x.a((byte)27, true);
                                break block0;
                            }
                            case 5: {
                                com.xy.x.a((byte)30, true);
                                break block0;
                            }
                            case 6: {
                                com.xy.x.a((byte)33, true);
                            }
                        }
                    }
                }
                return;
            }
            case 22: {
                x x9 = this;
                if (++var_int_m == 1) {
                    x9.var_byte_e = x9.var_byte_f = 0;
                }
                com.xy.a.void_a(0, 3);
                x9.R();
                if (x9.var_boolean_i) {
                    x9.void_a(2);
                    if (com.xy.e.var_byte_arr_a[4] == 1 || com.xy.e.var_byte_arr_a[6] == 1) {
                        switch (x9.var_byte_f) {
                            case 0: {
                                com.xy.x.a((byte)24, true);
                                break;
                            }
                            case 1: {
                                com.xy.x.a((byte)23, true);
                            }
                        }
                    }
                    if (com.xy.e.var_byte_arr_a[5] == 1) {
                        com.xy.x.a((byte)9, true);
                    }
                }
                x9.var_com_xy_h_a.a(ac.var_int_arr_a[13], -1);
                return;
            }
            case 23: {
                this.s();
                return;
            }
            case 25: {
                x x10 = this;
                if (++var_int_m == 1) {
                    x10.var_byte_e = x10.var_byte_f = 0;
                }
                com.xy.a.void_a(0, 3);
                x10.R();
                if (x10.var_boolean_i) {
                    x10.void_a(ac.var_java_lang_String_arr_c.length);
                    if (com.xy.e.var_byte_arr_a[4] == 1 || com.xy.e.var_byte_arr_a[6] == 1) {
                        switch (x10.var_byte_f) {
                            case 0: {
                                if (++com.xy.h.var_int_a > 3) {
                                    com.xy.h.var_int_a = 0;
                                }
                                com.xy.x.b();
                                break;
                            }
                            case 1: {
                                ac.h[0] = (byte)((ac.h[0] + 1) % 2);
                                com.xy.x.b();
                                break;
                            }
                            case 2: {
                                com.xy.x.a((byte)26, true);
                            }
                        }
                    }
                    if (com.xy.e.var_byte_arr_a[5] == 1) {
                        com.xy.x.a((byte)9, true);
                    }
                }
                com.xy.h.b();
                return;
            }
            case 26: {
                x x11 = this;
                if (++var_int_m == 1) {
                    x11.var_byte_e = x11.var_byte_f = 1;
                }
                com.xy.a.void_a(0, 3);
                x11.R();
                if (x11.var_boolean_i) {
                    x11.void_a(2);
                    if (com.xy.e.var_byte_arr_a[4] == 1 || com.xy.e.var_byte_arr_a[6] == 1) {
                        switch (x11.var_byte_f) {
                            case 0: {
                                com.xy.x.a((byte)25, true);
                                x11.W();
                                break;
                            }
                            case 1: {
                                com.xy.x.a((byte)25, true);
                            }
                        }
                    }
                    if (com.xy.e.var_byte_arr_a[5] == 1) {
                        com.xy.x.a((byte)25, true);
                    }
                }
                x11.var_com_xy_h_a.a(ac.var_int_arr_a[13], -1);
                return;
            }
            case 27: {
                x x12 = this;
                if (++var_int_m == 1) {
                    x12.var_byte_e = x12.var_byte_f = 0;
                }
                com.xy.a.void_a(0, 3);
                x12.R();
                if (x12.var_boolean_i) {
                    x12.void_a(2);
                    if (com.xy.e.var_byte_arr_a[4] == 1 || com.xy.e.var_byte_arr_a[6] == 1) {
                        switch (x12.var_byte_f) {
                            case 0: {
                                com.xy.x.a((byte)28, true);
                                break;
                            }
                            case 1: {
                                com.xy.x.a((byte)29, true);
                            }
                        }
                    }
                    if (com.xy.e.var_byte_arr_a[5] == 1) {
                        switch (x12.var_byte_i) {
                            case 0: {
                                com.xy.x.a((byte)9, true);
                                break;
                            }
                            case 1: {
                                com.xy.x.a((byte)16, true);
                            }
                        }
                    }
                }
                if (x12.var_byte_i == 0) {
                    x12.var_com_xy_h_a.a(ac.var_int_arr_a[13], -1);
                }
                return;
            }
            case 28: {
                x x13 = this;
                if (++var_int_m == 1) {
                    x13.var_byte_e = x13.var_byte_f = 0;
                    com.xy.a.b();
                }
                com.xy.a.void_a(-1, 3);
                x13.R();
                if (x13.var_boolean_i) {
                    if (com.xy.e.var_byte_arr_a[5] == 1) {
                        com.xy.x.a((byte)27, true);
                    }
                    if (com.xy.e.var_byte_arr_a[0] == 1) {
                        com.xy.a.c();
                    }
                    if (com.xy.e.var_byte_arr_a[1] == 1) {
                        com.xy.a.d();
                    }
                }
                if (x13.var_byte_i == 0) {
                    x13.var_com_xy_h_a.a(ac.var_int_arr_a[13], -1);
                }
                return;
            }
            case 29: {
                x x14 = this;
                if (++var_int_m == 1) {
                    x14.var_byte_e = x14.var_byte_f = 0;
                    com.xy.a.b();
                }
                com.xy.a.void_a(-1, 3);
                x14.R();
                if (x14.var_boolean_i) {
                    if (com.xy.e.var_byte_arr_a[5] == 1) {
                        com.xy.x.a((byte)27, true);
                    }
                    if (com.xy.e.var_byte_arr_a[0] == 1) {
                        com.xy.a.c();
                    }
                    if (com.xy.e.var_byte_arr_a[1] == 1) {
                        com.xy.a.d();
                    }
                }
                if (x14.var_byte_i == 0) {
                    x14.var_com_xy_h_a.a(ac.var_int_arr_a[13], -1);
                }
                return;
            }
            case 30: {
                x x15 = this;
                if (++var_int_m == 1) {
                    x15.var_byte_e = x15.var_byte_f = 0;
                    com.xy.a.b();
                }
                com.xy.a.void_a(-1, 3);
                x15.R();
                if (x15.var_boolean_i) {
                    if (com.xy.e.var_byte_arr_a[5] == 1) {
                        com.xy.x.a((byte)9, true);
                    }
                    if (com.xy.e.var_byte_arr_a[0] == 1) {
                        com.xy.a.c();
                    }
                    if (com.xy.e.var_byte_arr_a[1] == 1) {
                        com.xy.a.d();
                    }
                }
                x15.var_com_xy_h_a.a(ac.var_int_arr_a[13], -1);
                return;
            }
            case 33: {
                x x16 = this;
                if (++var_int_m == 1) {
                    if (ac.var_int_a == 128) {
                        if (x16.u == null) {
                            x16.u = com.xy.a.javax_microedition_lcdui_Image_a(ac.var_java_lang_String_a + "g/3");
                        }
                    } else if (x16.u == null) {
                        x16.u = com.xy.a.javax_microedition_lcdui_Image_a(ac.var_java_lang_String_a + "g/7");
                    }
                    com.xy.h.b();
                    break;
                }
                if (com.xy.e.var_byte_arr_a[6] == 1) {
                    com.xy.x.a((byte)39, true);
                }
                if (com.xy.e.var_byte_arr_a[5] == 1) {
                    com.xy.x.a((byte)9, true);
                }
                return;
            }
            case 39: {
                x x17 = this;
                if (++var_int_m == 1) {
                    if (x17.var_javax_microedition_lcdui_Image_t == null) {
                        x17.var_javax_microedition_lcdui_Image_t = com.xy.a.javax_microedition_lcdui_Image_a(ac.var_java_lang_String_a + "g/last");
                        break;
                    }
                } else {
                    if (com.xy.e.var_byte_arr_a[6] == 1) {
                        x17.var_boolean_j = true;
                        var_boolean_a = true;
                    }
                    if (com.xy.e.var_byte_arr_a[5] == 1) {
                        x17.var_boolean_j = true;
                        var_boolean_a = false;
                    }
                }
                return;
            }
            case 34: {
                x x18 = this;
                if (++var_int_m == 1) {
                    x18.var_byte_e = x18.var_byte_f = 1;
                }
                com.xy.a.void_a(0, 3);
                x18.R();
                if (x18.var_boolean_i) {
                    x18.void_a(2);
                    if (com.xy.e.var_byte_arr_a[4] == 1 || com.xy.e.var_byte_arr_a[6] == 1) {
                        switch (x18.var_byte_f) {
                            case 0: {
                                x18.var_boolean_j = true;
                                var_boolean_a = true;
                                break;
                            }
                            case 1: {
                                com.xy.x.a((byte)9, true);
                            }
                        }
                    }
                    if (com.xy.e.var_byte_arr_a[5] == 1) {
                        com.xy.x.a((byte)9, true);
                    }
                }
                com.xy.h.b();
                return;
            }
            case 38: {
                x x19 = this;
                com.xy.a.void_a(0, -1);
                if (++var_int_m == 1) {
                    com.xy.h.b();
                } else if (com.xy.e.var_byte_arr_a[4] == 1 || com.xy.e.var_byte_arr_a[6] == 1) {
                    com.xy.x.a(var_byte_b, false);
                }
                com.xy.h.b();
                return;
            }
            case 10: {
                this.t();
                return;
            }
            case 11: {
                this.u();
                return;
            }
            case 12: {
                x x20 = this;
                if (++var_int_m == 1) {
                    x20.var_boolean_g = true;
                    if (x20.var_a_e == null) {
                        x20.h();
                    }
                    x20.var_com_xy_b_a = null;
                    if (ac.var_int_a == 128) {
                        x20.var_com_xy_b_a = new com.xy.b(com.xy.y.var_java_lang_String_arr_arr_a[var_byte_d / 2], 20, 25, 90);
                    } else if (ac.var_int_a == 176) {
                        x20.var_com_xy_b_a = new com.xy.b(com.xy.y.var_java_lang_String_arr_arr_a[var_byte_d / 2], 34, 65, 112);
                    } else if (ac.var_int_a == 208) {
                        x20.var_com_xy_b_a = new com.xy.b(com.xy.y.var_java_lang_String_arr_arr_a[var_byte_d / 2], 44, 80, 132);
                    } else if (ac.var_int_a == 240) {
                        x20.var_com_xy_b_a = new com.xy.b(com.xy.y.var_java_lang_String_arr_arr_a[var_byte_d / 2], 54, 108, 132);
                    } else if (ac.var_int_a == 320) {
                        x20.var_com_xy_b_a = new com.xy.b(com.xy.y.var_java_lang_String_arr_arr_a[var_byte_d / 2], 54, 84, 204);
                    } else if (ac.var_int_a == 360) {
                        x20.var_com_xy_b_a = new com.xy.b(com.xy.y.var_java_lang_String_arr_arr_a[var_byte_d / 2], 66, 216, 218);
                    }
                    x20.var_com_xy_b_a.a(22);
                    x20.var_com_xy_b_a.b(2);
                    x20.n();
                    if (x20.B == null) {
                        x20.B = com.xy.a.javax_microedition_lcdui_Image_a(ac.var_java_lang_String_a + "p11");
                    }
                    if (x20.D == null) {
                        x20.D = com.xy.a.javax_microedition_lcdui_Image_a(ac.var_java_lang_String_a + "p13");
                    }
                    if (x20.C == null && ac.var_int_a != 128) {
                        x20.C = com.xy.a.javax_microedition_lcdui_Image_a(ac.var_java_lang_String_a + "p12");
                    }
                    x20.var_int_o = -360;
                    com.xy.a.b();
                } else {
                    com.xy.a.void_a(0, 2);
                    ++x20.var_int_o;
                    if (x20.var_int_o > 170) {
                        x20.var_int_o = -550;
                    }
                    if (com.xy.e.var_byte_arr_a[5] == 1) {
                        var_boolean_e = false;
                        com.xy.x.a((byte)13, true);
                    }
                    if (com.xy.e.var_byte_arr_a[4] == 1 || com.xy.e.var_byte_arr_a[6] == 1) {
                        if (x20.var_com_xy_b_a.a()) {
                            var_boolean_e = false;
                            com.xy.x.a((byte)13, true);
                        } else if (x20.var_boolean_g && x20.var_com_xy_b_a.var_int_a == 2) {
                            x20.var_boolean_g = false;
                            if (x20.var_a_e != null) {
                                x20.var_a_e.a(1);
                                x20.var_a_e.b(0);
                            }
                        }
                    }
                }
                x20.var_com_xy_h_a.a(ac.var_int_arr_a[14], -1);
                return;
            }
            case 13: {
                x x21 = this;
                com.xy.a.void_a(0, -1);
                if (++var_int_m == 1) {
                    x21.n();
                    if (x21.var_b_e != null) {
                        x21.var_b_e.a();
                        x21.var_b_e = null;
                    }
                    x21.var_a_e = null;
                    x21.B = null;
                    x21.C = null;
                    x21.D = null;
                    x21.w();
                    byte by = var_byte_d;
                    x x22 = x21;
                    x21.var_int_q = 0;
                    var_boolean_d = false;
                    x22.var_boolean_h = true;
                    var_boolean_b = false;
                    var_int_l = 0;
                    var_byte_d = by;
                    x x23 = x22;
                    if (x23.x == null) {
                        x23.x = com.xy.a.javax_microedition_lcdui_Image_a(ac.var_java_lang_String_a + "p6");
                    }
                    if (x23.M == null) {
                        x23.M = com.xy.a.javax_microedition_lcdui_Image_a(ac.var_java_lang_String_a + "p31");
                    }
                    if (var_javax_microedition_lcdui_Image_c == null && ac.var_int_a != 128) {
                        var_javax_microedition_lcdui_Image_c = com.xy.a.javax_microedition_lcdui_Image_a(ac.var_java_lang_String_a + "p25");
                    }
                    if (var_javax_microedition_lcdui_Image_d == null) {
                        var_javax_microedition_lcdui_Image_d = com.xy.a.javax_microedition_lcdui_Image_a(ac.var_java_lang_String_a + "p26");
                    }
                    if (var_javax_microedition_lcdui_Image_e == null && ac.var_int_a != 128 && ac.var_int_a != 176) {
                        var_javax_microedition_lcdui_Image_e = com.xy.a.javax_microedition_lcdui_Image_a(ac.var_java_lang_String_a + "p27");
                    }
                    if (var_javax_microedition_lcdui_Image_f == null && ac.var_int_a != 128) {
                        var_javax_microedition_lcdui_Image_f = com.xy.a.javax_microedition_lcdui_Image_a(ac.var_java_lang_String_a + "p28");
                    }
                    if (var_javax_microedition_lcdui_Image_g == null && ac.var_int_a != 128) {
                        var_javax_microedition_lcdui_Image_g = com.xy.a.javax_microedition_lcdui_Image_a(ac.var_java_lang_String_a + "p29");
                    }
                    if (var_javax_microedition_lcdui_Image_a == null) {
                        var_javax_microedition_lcdui_Image_a = com.xy.a.javax_microedition_lcdui_Image_a(ac.var_java_lang_String_a + "e4_1");
                    }
                    if (w == null) {
                        w = com.xy.a.javax_microedition_lcdui_Image_a(ac.var_java_lang_String_a + "p4");
                    }
                    if (var_javax_microedition_lcdui_Image_b == null) {
                        var_javax_microedition_lcdui_Image_b = com.xy.a.javax_microedition_lcdui_Image_a(ac.var_java_lang_String_a + "p5");
                    }
                    if (var_javax_microedition_lcdui_Image_h == null) {
                        var_javax_microedition_lcdui_Image_h = com.xy.a.javax_microedition_lcdui_Image_a(ac.var_java_lang_String_a + "p30");
                    }
                    if (x23.var_javax_microedition_lcdui_Image_arr_b[0] == null) {
                        x23.var_javax_microedition_lcdui_Image_arr_b[0] = com.xy.a.javax_microedition_lcdui_Image_a(ac.var_java_lang_String_a + "leftkey_0");
                    }
                    if (x23.var_javax_microedition_lcdui_Image_arr_b[1] == null) {
                        x23.var_javax_microedition_lcdui_Image_arr_b[1] = com.xy.a.javax_microedition_lcdui_Image_a(ac.var_java_lang_String_a + "leftkey_1");
                    }
                    if (x23.var_javax_microedition_lcdui_Image_arr_b[2] == null) {
                        x23.var_javax_microedition_lcdui_Image_arr_b[2] = com.xy.a.javax_microedition_lcdui_Image_a(ac.var_java_lang_String_a + "ok_key_0");
                    }
                    if (x23.var_javax_microedition_lcdui_Image_arr_b[3] == null) {
                        x23.var_javax_microedition_lcdui_Image_arr_b[3] = com.xy.a.javax_microedition_lcdui_Image_a(ac.var_java_lang_String_a + "ok_key_1");
                    }
                    if (x23.var_javax_microedition_lcdui_Image_arr_b[4] == null) {
                        x23.var_javax_microedition_lcdui_Image_arr_b[4] = com.xy.a.javax_microedition_lcdui_Image_a(ac.var_java_lang_String_a + "pause_0");
                    }
                    if (x23.var_javax_microedition_lcdui_Image_arr_b[5] == null) {
                        x23.var_javax_microedition_lcdui_Image_arr_b[5] = com.xy.a.javax_microedition_lcdui_Image_a(ac.var_java_lang_String_a + "pause_1");
                    }
                    if (x23.var_javax_microedition_lcdui_Image_arr_b[6] == null) {
                        x23.var_javax_microedition_lcdui_Image_arr_b[6] = com.xy.a.javax_microedition_lcdui_Image_a(ac.var_java_lang_String_a + "leftkey_2");
                    }
                    if (x23.var_javax_microedition_lcdui_Image_arr_b[7] == null) {
                        x23.var_javax_microedition_lcdui_Image_arr_b[7] = com.xy.a.javax_microedition_lcdui_Image_a(ac.var_java_lang_String_a + "leftkey_3");
                    }
                    switch (var_byte_d) {
                        case 0: 
                        case 1: {
                            if (com.xy.z.var_javax_microedition_lcdui_Image_a == null) {
                                com.xy.z.a();
                                com.xy.z.a(com.xy.a.javax_microedition_lcdui_Image_a(ac.var_java_lang_String_a + "stage_0"));
                                com.xy.z.a(ac.var_java_lang_String_a + "stage_0.bin", true);
                                com.xy.z.a(ac.var_int_a, ac.var_int_b);
                            }
                            com.xy.z.var_int_a = 2880 * ac.var_int_b / 320;
                            break;
                        }
                        case 2: 
                        case 3: {
                            com.xy.z.a();
                            com.xy.z.var_int_a = 2880 * ac.var_int_b / 320;
                            break;
                        }
                        case 4: {
                            if (com.xy.z.var_javax_microedition_lcdui_Image_a == null) {
                                com.xy.z.a();
                                com.xy.z.a(com.xy.a.javax_microedition_lcdui_Image_a(ac.var_java_lang_String_a + "stage_" + var_byte_d / 2));
                                com.xy.z.a(ac.var_java_lang_String_a + "stage_2_0.bin", true);
                                com.xy.z.a(ac.var_int_a, ac.var_int_b);
                            }
                            com.xy.z.var_int_a = 2976 * ac.var_int_b / 320;
                            break;
                        }
                        case 5: {
                            if (com.xy.z.var_javax_microedition_lcdui_Image_a == null) {
                                com.xy.z.a();
                                com.xy.z.a(com.xy.a.javax_microedition_lcdui_Image_a(ac.var_java_lang_String_a + "stage_" + var_byte_d / 2));
                                com.xy.z.a(ac.var_java_lang_String_a + "stage_2_1.bin", true);
                                com.xy.z.a(ac.var_int_a, ac.var_int_b);
                            }
                            com.xy.z.var_int_a = 2976 * ac.var_int_b / 320;
                            break;
                        }
                        case 6: {
                            if (com.xy.z.var_javax_microedition_lcdui_Image_a == null) {
                                com.xy.z.a();
                                com.xy.z.a(com.xy.a.javax_microedition_lcdui_Image_a(ac.var_java_lang_String_a + "stage_" + var_byte_d / 2));
                                com.xy.z.a(ac.var_java_lang_String_a + "stage_3_0.bin", true);
                                com.xy.z.a(ac.var_int_a, ac.var_int_b);
                            }
                            com.xy.z.var_int_a = 2976 * ac.var_int_b / 320;
                            break;
                        }
                        case 7: {
                            if (com.xy.z.var_javax_microedition_lcdui_Image_a == null) {
                                com.xy.z.a();
                                com.xy.z.a(com.xy.a.javax_microedition_lcdui_Image_a(ac.var_java_lang_String_a + "stage_" + var_byte_d / 2));
                                com.xy.z.a(ac.var_java_lang_String_a + "stage_3_1.bin", true);
                                com.xy.z.a(ac.var_int_a, ac.var_int_b);
                            }
                            com.xy.z.var_int_a = 2976 * ac.var_int_b / 320;
                            break;
                        }
                        case 8: {
                            if (com.xy.z.var_javax_microedition_lcdui_Image_a == null) {
                                com.xy.z.a();
                                com.xy.z.a(com.xy.a.javax_microedition_lcdui_Image_a(ac.var_java_lang_String_a + "stage_" + var_byte_d / 2));
                                com.xy.z.a(ac.var_java_lang_String_a + "stage_4_0.bin", true);
                                com.xy.z.a(ac.var_int_a, ac.var_int_b);
                            }
                            com.xy.z.var_int_a = 3200 * ac.var_int_b / 320;
                            break;
                        }
                        case 9: {
                            if (com.xy.z.var_javax_microedition_lcdui_Image_a == null) {
                                com.xy.z.a();
                                com.xy.z.a(com.xy.a.javax_microedition_lcdui_Image_a(ac.var_java_lang_String_a + "stage_" + var_byte_d / 2));
                                com.xy.z.a(ac.var_java_lang_String_a + "stage_4_1.bin", true);
                                com.xy.z.a(ac.var_int_a, ac.var_int_b);
                            }
                            com.xy.z.var_int_a = 3200 * ac.var_int_b / 320;
                            break;
                        }
                        case 10: 
                        case 11: {
                            com.xy.z.a();
                            com.xy.z.var_int_a = 3520 * ac.var_int_b / 320;
                            break;
                        }
                        case 12: 
                        case 13: {
                            if (com.xy.z.var_javax_microedition_lcdui_Image_a == null) {
                                com.xy.z.a();
                                com.xy.z.a(com.xy.a.javax_microedition_lcdui_Image_a(ac.var_java_lang_String_a + "stage_6"));
                                com.xy.z.a(ac.var_java_lang_String_a + "stage_6.bin", true);
                                com.xy.z.a(ac.var_int_a, ac.var_int_b);
                            }
                            com.xy.z.var_int_a = 3680 * ac.var_int_b / 320;
                            break;
                        }
                        case 14: 
                        case 15: {
                            com.xy.z.a();
                            com.xy.z.var_int_a = 3840 * ac.var_int_b / 320;
                            com.xy.z.var_int_a = 3840 * ac.var_int_b / 320;
                            break;
                        }
                        default: {
                            com.xy.z.var_int_a = 4000 * ac.var_int_b / 320;
                        }
                    }
                    System.out.println("Maps.mapHeight = " + com.xy.z.var_int_a);
                    x23 = x22;
                    x22.J = null;
                    x23.O = null;
                    x23.P = null;
                    if (x23.N == null) {
                        x23.N = com.xy.a.javax_microedition_lcdui_Image_a(ac.var_java_lang_String_a + "view_" + var_byte_d / 2);
                    }
                    switch (var_byte_d) {
                        case 2: 
                        case 3: {
                            x23.var_javax_microedition_lcdui_Image_arr_c[0] = com.xy.a.javax_microedition_lcdui_Image_a(ac.var_java_lang_String_a + "leaf0");
                            x23.var_javax_microedition_lcdui_Image_arr_c[1] = com.xy.a.javax_microedition_lcdui_Image_a(ac.var_java_lang_String_a + "leaf1");
                            x23.var_javax_microedition_lcdui_Image_arr_c[2] = com.xy.a.javax_microedition_lcdui_Image_a(ac.var_java_lang_String_a + "leaf2");
                            com.xy.a.void_a();
                            break;
                        }
                        case 6: 
                        case 7: {
                            x23.J = com.xy.a.javax_microedition_lcdui_Image_a(ac.var_java_lang_String_a + "p19");
                            break;
                        }
                        case 10: {
                            x23.O = com.xy.a.javax_microedition_lcdui_Image_a(ac.var_java_lang_String_a + "view_5_0");
                            break;
                        }
                        case 11: {
                            x23.O = com.xy.a.javax_microedition_lcdui_Image_a(ac.var_java_lang_String_a + "view_5_0");
                            x23.P = com.xy.a.javax_microedition_lcdui_Image_a(ac.var_java_lang_String_a + "view_5_1");
                        }
                    }
                    x22.k();
                    x22.p();
                    x22.q();
                    com.xy.z.var_int_b = 0;
                    c c2 = com.xy.x.com_xy_c_a(com.xy.q.var_short_f);
                    if (c2 != null) {
                        int n2 = c2.var_short_a + (c2.var_short_d << 7) / ac.var_int_a / 2;
                        int n3 = 1;
                        if (n2 > 64) {
                            n3 = 0;
                        }
                        if (var_boolean_e) {
                            com.xy.q.b((byte)0, n3, n2, c2.var_short_b + 2);
                        } else {
                            com.xy.q.a((byte)0, n3, n2, c2.var_short_b + 2);
                        }
                        com.xy.q.b();
                    }
                    switch (com.xy.q.var_short_f) {
                        case -1: {
                            var_int_d = 2 * com.xy.z.var_int_a - ac.var_int_b;
                            break;
                        }
                        case -3: 
                        case -2: {
                            var_int_d = com.xy.x.c(c2.var_short_b) - ac.var_int_b * 9 / 10;
                            break;
                        }
                        case -4: {
                            var_int_d = 0;
                        }
                    }
                    if (var_int_d < 0) {
                        var_int_d = 0;
                    }
                    com.xy.x.S();
                    System.gc();
                    if (var_byte_d == 5) {
                        x21.var_com_xy_p_a = new p(80);
                    }
                    x21.var_com_xy_h_a.a(ac.var_int_arr_a[12], 1);
                } else {
                    com.xy.q.b();
                    if (com.xy.e.var_byte_arr_a[4] == 1 || com.xy.e.var_byte_arr_a[6] == 1) {
                        com.xy.x.a((byte)14, true);
                    }
                }
                com.xy.x.S();
                return;
            }
            case 14: {
                x x24 = this;
                com.xy.a.void_a(-1, 1);
                var_byte_h = (byte)14;
                if (++var_int_m == 1) {
                    var_com_xy_c_b = null;
                    var_com_xy_c_a = null;
                    var_com_xy_c_b = com.xy.x.com_xy_c_a(-4);
                    var_com_xy_c_a = com.xy.x.com_xy_c_a(-5);
                    com.xy.q.var_short_g = 1;
                    com.xy.q.p = com.xy.q.q;
                } else {
                    if (com.xy.e.var_byte_arr_a[5] == 1) {
                        com.xy.x.a((byte)16, true);
                    }
                    if (var_byte_d == 0 && com.xy.q.var_short_f == -1 && var_int_m == 2 && ac.var_byte_arr_g[0] == 0) {
                        ac.var_byte_arr_g[0] = 1;
                        com.xy.x.b();
                        com.xy.x.a((byte)40, true);
                    }
                    if (var_int_c % 16 == 0) {
                        --com.xy.q.p;
                    }
                    if (com.xy.q.p <= 0) {
                        com.xy.x.a((byte)19, true);
                        com.xy.q.p = 0;
                        com.xy.q.var_int_h = 0;
                        com.xy.q.var_short_g = (short)12;
                    }
                    if (ac.var_boolean_a) {
                        if (com.xy.e.var_byte_arr_a[7] == 1) {
                            com.xy.x.a((byte)17, true);
                        }
                        if (com.xy.e.var_byte_arr_a[12] == 1) {
                            com.xy.q.var_short_d = (short)(com.xy.q.var_short_d + 100);
                        }
                        if (com.xy.e.var_byte_arr_a[13] == 1) {
                            com.xy.q.var_short_e = (short)(com.xy.q.var_short_e + 1);
                        }
                    }
                    if (var_byte_d == 5 && x24.var_com_xy_p_a != null) {
                        x24.var_com_xy_p_a.void_a();
                    }
                    com.xy.q.b();
                    com.xy.x.X();
                    if (var_com_xy_c_a != null && com.xy.q.var_int_d < com.xy.x.var_com_xy_c_a.var_short_b && var_byte_a != 18) {
                        com.xy.x.a((byte)15, true);
                    }
                    if (var_com_xy_c_b != null && com.xy.q.var_int_d < com.xy.x.var_com_xy_c_b.var_short_b && var_com_xy_c_a != null && com.xy.q.var_int_d > com.xy.x.var_com_xy_c_a.var_short_b && com.xy.q.var_boolean_c) {
                        com.xy.q.var_boolean_c = false;
                        com.xy.q.var_short_g = (short)13;
                    }
                }
                com.xy.x.S();
                x24.v();
                return;
            }
            case 15: {
                x x25 = this;
                if (++var_int_m == 1) {
                    System.gc();
                } else {
                    if (var_byte_d % 2 == 0) {
                        com.xy.q.var_boolean_a = true;
                        if (var_int_m > 32) {
                            com.xy.x.a((byte)17, true);
                        }
                    } else {
                        if ((var_int_d -= 3) < 0) {
                            var_int_d = 0;
                        }
                        if (var_int_m == 22) {
                            x x26 = x25;
                            var_javax_microedition_lcdui_Image_c = null;
                            x26.x = null;
                            var_javax_microedition_lcdui_Image_f = null;
                            com.xy.x.var_javax_microedition_lcdui_Image_arr_a[4] = null;
                            com.xy.x.var_javax_microedition_lcdui_Image_arr_a[5] = null;
                            com.xy.x.var_javax_microedition_lcdui_Image_arr_a[6] = null;
                            com.xy.x.var_javax_microedition_lcdui_Image_arr_a[8] = null;
                            com.xy.x.var_javax_microedition_lcdui_Image_arr_a[9] = null;
                            com.xy.x.var_javax_microedition_lcdui_Image_arr_a[11] = null;
                            com.xy.x.var_javax_microedition_lcdui_Image_arr_a[12] = null;
                            com.xy.x.var_javax_microedition_lcdui_Image_arr_a[13] = null;
                            com.xy.x.var_javax_microedition_lcdui_Image_arr_a[15] = null;
                            System.gc();
                        }
                        if (var_int_m == 23) {
                            switch (var_byte_d) {
                                case 1: {
                                    x25.var_com_xy_s_a = new s(80);
                                    break;
                                }
                                case 3: {
                                    x25.var_com_xy_r_a = new r(80);
                                    break;
                                }
                                case 5: {
                                    break;
                                }
                                case 7: {
                                    x25.var_com_xy_o_a = new o(80);
                                    break;
                                }
                                case 9: {
                                    x25.var_com_xy_m_a = new m(80);
                                    break;
                                }
                                case 11: {
                                    x25.var_com_xy_w_a = new w(80);
                                    break;
                                }
                                case 13: {
                                    x25.var_com_xy_v_a = new v(80);
                                    break;
                                }
                                case 15: {
                                    x25.var_com_xy_u_a = new u(80);
                                }
                            }
                            com.xy.x.a((byte)18, true);
                        }
                    }
                    com.xy.q.b();
                    com.xy.x.X();
                }
                com.xy.x.S();
                if (var_byte_d % 2 == 0) {
                    x25.var_com_xy_h_a.a(ac.var_int_arr_a[11], 1);
                    break;
                }
                x25.var_com_xy_h_a.a(ac.var_int_arr_a[8], 1);
                return;
            }
            case 40: {
                x x27 = this;
                if (++var_int_m == 1) {
                    com.xy.a.b();
                }
                com.xy.a.void_a(0, -1);
                x27.R();
                if (x27.var_boolean_i) {
                    if (com.xy.e.var_byte_arr_a[4] == 1 || com.xy.e.var_byte_arr_a[6] == 1) {
                        com.xy.x.a((byte)14, false);
                    }
                    if (com.xy.e.var_byte_arr_a[0] == 1) {
                        com.xy.a.c();
                    }
                    if (com.xy.e.var_byte_arr_a[1] == 1) {
                        com.xy.a.d();
                    }
                }
                return;
            }
            case 41: {
                x x28 = this;
                if (++var_int_m == 1) {
                    com.xy.a.b();
                }
                com.xy.a.void_a(0, -1);
                x28.R();
                if (x28.var_boolean_i) {
                    if (com.xy.e.var_byte_arr_a[4] == 1 || com.xy.e.var_byte_arr_a[6] == 1) {
                        com.xy.x.a((byte)14, false);
                    }
                    if (com.xy.e.var_byte_arr_a[0] == 1) {
                        com.xy.a.c();
                    }
                    if (com.xy.e.var_byte_arr_a[1] == 1) {
                        com.xy.a.d();
                    }
                }
                return;
            }
            case 42: {
                x x29 = this;
                if (++var_int_m == 1) {
                    com.xy.a.b();
                }
                com.xy.a.void_a(0, -1);
                x29.R();
                if (x29.var_boolean_i) {
                    if (com.xy.e.var_byte_arr_a[4] == 1 || com.xy.e.var_byte_arr_a[6] == 1) {
                        com.xy.x.a((byte)14, false);
                    }
                    if (com.xy.e.var_byte_arr_a[0] == 1) {
                        com.xy.a.c();
                    }
                    if (com.xy.e.var_byte_arr_a[1] == 1) {
                        com.xy.a.d();
                    }
                }
                return;
            }
            case 43: {
                x x30 = this;
                if (++var_int_m == 1) {
                    com.xy.a.b();
                    x30.i();
                }
                if (x30.var_a_f.c() == 10) {
                    com.xy.x.a((byte)14, false);
                }
                return;
            }
            case 44: {
                x x31 = this;
                if (++var_int_m == 1) {
                    com.xy.a.b();
                }
                com.xy.a.void_a(0, -1);
                x31.R();
                if (x31.var_boolean_i) {
                    if (com.xy.e.var_byte_arr_a[4] == 1 || com.xy.e.var_byte_arr_a[6] == 1) {
                        com.xy.x.a((byte)14, false);
                    }
                    if (com.xy.e.var_byte_arr_a[0] == 1) {
                        com.xy.a.c();
                    }
                    if (com.xy.e.var_byte_arr_a[1] == 1) {
                        com.xy.a.d();
                    }
                }
                return;
            }
            case 45: {
                x x32 = this;
                x32.R();
                if (++var_int_m == 1) {
                    com.xy.a.b();
                    break;
                }
                if (com.xy.e.var_byte_arr_a[4] == 1 || com.xy.e.var_byte_arr_a[6] == 1) {
                    x32.O();
                }
                if (com.xy.e.var_byte_arr_a[0] == 1) {
                    com.xy.a.c();
                }
                if (com.xy.e.var_byte_arr_a[1] == 1) {
                    com.xy.a.d();
                }
                return;
            }
            case 46: {
                x x33 = this;
                com.xy.a.void_a(0, -1);
                x33.R();
                if (++var_int_m == 1) {
                    com.xy.a.b();
                    break;
                }
                if (x33.var_boolean_i && (com.xy.e.var_byte_arr_a[4] == 1 || com.xy.e.var_byte_arr_a[6] == 1)) {
                    com.xy.x.a((byte)11, true);
                }
                return;
            }
            case 47: {
                x x34 = this;
                com.xy.a.void_a(0, -1);
                x34.var_int_n = 0;
                if (++var_int_m == 1) {
                    com.xy.a.b();
                } else if (x34.getHeight() > x34.getWidth()) {
                    com.xy.x.a(var_byte_b, false);
                }
                com.xy.h.b();
                return;
            }
            case 50: {
                x x35 = this;
                x35.R();
                com.xy.a.void_a(-1, 3);
                if (++var_int_m == 1) {
                    com.xy.a.b();
                    ac.j[0] = (byte)(ac.j[0] + 1);
                    x35.V();
                    break;
                }
                if (x35.var_boolean_i) {
                    if (com.xy.e.var_byte_arr_a[0] == 1) {
                        com.xy.a.c();
                    }
                    if (com.xy.e.var_byte_arr_a[1] == 1) {
                        com.xy.a.d();
                    }
                    if (com.xy.a.boolean_a()) {
                        com.xy.a.void_a(0, 3);
                        if (com.xy.e.var_byte_arr_a[6] == 1) {
                            com.xy.x.a((byte)53, true);
                        }
                    }
                    if (com.xy.e.var_byte_arr_a[5] == 1) {
                        com.xy.x.a((byte)8, true);
                    }
                }
                return;
            }
            case 51: {
                x x36 = this;
                x36.R();
                com.xy.a.void_a(-1, 3);
                if (++var_int_m == 1) {
                    com.xy.a.b();
                    if (var_byte_b != 53) {
                        ac.j[0] = (byte)(ac.j[0] + 1);
                    }
                    x36.V();
                    break;
                }
                if (x36.var_boolean_i) {
                    if (com.xy.e.var_byte_arr_a[0] == 1) {
                        com.xy.a.c();
                    }
                    if (com.xy.e.var_byte_arr_a[1] == 1) {
                        com.xy.a.d();
                    }
                    if (com.xy.a.boolean_a()) {
                        com.xy.a.void_a(0, 3);
                        if (com.xy.e.var_byte_arr_a[6] == 1) {
                            com.xy.x.a((byte)54, true);
                        }
                    }
                    if (com.xy.e.var_byte_arr_a[5] == 1) {
                        com.xy.x.a((byte)8, true);
                    }
                }
                return;
            }
            case 52: {
                this.x();
                return;
            }
            case 53: {
                this.y();
                return;
            }
            case 54: {
                this.z();
                return;
            }
            case 55: {
                this.A();
                return;
            }
            case 56: {
                this.B();
                return;
            }
            case 57: {
                this.C();
                return;
            }
            case 58: {
                this.D();
                return;
            }
            case 16: {
                this.E();
                return;
            }
            case 31: {
                this.F();
                return;
            }
            case 17: {
                this.G();
                return;
            }
            case 18: {
                this.H();
                return;
            }
            case 19: {
                this.I();
                return;
            }
            case 20: {
                this.J();
                return;
            }
            case 32: {
                this.K();
                return;
            }
            case 21: {
                this.L();
                return;
            }
            case 35: {
                this.N();
                return;
            }
            case 36: {
                this.P();
                return;
            }
            case 37: {
                this.Q();
                return;
            }
            case 24: {
                ++var_int_m;
            }
        }
    }

    protected final void paint(Graphics object) {
        var_javax_microedition_lcdui_Graphics_a = object;
        switch (var_byte_a) {
            case 79: {
                object = var_javax_microedition_lcdui_Graphics_a;
                com.xy.a.b((Graphics)object, 1161469);
                ((Graphics)object).setColor(0);
                ((Graphics)object).drawString("= " + var_java_lang_String_a, 0, 40, 20);
                return;
            }
            case 0: {
                Graphics graphics = var_javax_microedition_lcdui_Graphics_a;
                object = this;
                if (((x)object).var_com_xy_aa_a != null) {
                    ((x)object).var_com_xy_aa_a.a(graphics);
                }
                return;
            }
            case 2: {
                object = var_javax_microedition_lcdui_Graphics_a;
                com.xy.a.b((Graphics)object, 0xFFFFFF);
                com.xy.a.b((Graphics)object, "\u52a0\u8f7d\u4e2d...", ac.var_int_a >> 1, (ac.var_int_b >> 1) - 10, 0, -1, 33);
                return;
            }
            case 6: {
                Graphics graphics = var_javax_microedition_lcdui_Graphics_a;
                object = this;
                com.xy.a.b(graphics, 6149375);
                if (((x)object).var_a_d.c() >= 8) {
                    super.d(graphics);
                }
                graphics.setClip(0, 0, ac.var_int_a, ac.var_int_b);
                if (((x)object).var_a_d != null) {
                    ((x)object).var_a_d.a(graphics, 0, 0);
                    ((x)object).var_a_d.void_a();
                }
                com.xy.a.a(graphics, 0);
                return;
            }
            case 8: {
                Graphics graphics = var_javax_microedition_lcdui_Graphics_a;
                object = this;
                ((x)object).c(graphics);
                if (var_int_c % 15 <= 7) {
                    if (ac.var_int_a == 128) {
                        com.xy.a.b(graphics, "\u6309\u786e\u5b9a\u952e\u7ee7\u7eed", ac.var_int_a / 2, ac.var_int_b - 10, 0xFFFFFF, -1, 33);
                        com.xy.a.b(graphics, "\u6309\u786e\u5b9a\u952e\u7ee7\u7eed", ac.var_int_a / 2, ac.var_int_b - 11, 0, -1, 33);
                        break;
                    }
                    if (ac.var_int_b == 320) {
                        com.xy.a.b(graphics, ((x)object).y, ac.var_int_a >> 1, 280);
                        break;
                    }
                    com.xy.a.b(graphics, ((x)object).y, ac.var_int_a >> 1, ac.var_int_b * 75 / 100);
                }
                return;
            }
            case 9: {
                Graphics graphics = var_javax_microedition_lcdui_Graphics_a;
                object = this;
                ((x)object).c(graphics);
                int[] nArray = new int[2];
                if (ac.var_int_a == 128) {
                    super.b(graphics, 120, ac.var_int_b - 5);
                    nArray[0] = -50;
                    nArray[1] = 15;
                } else if (ac.var_int_a == 176) {
                    super.b(graphics, 160, 204);
                    if (ac.var_java_lang_String_arr_b.length == 6) {
                        nArray[1] = nArray[1] + 20;
                    }
                } else if (ac.var_int_a == 208) {
                    super.b(graphics, 180, 204);
                    nArray[0] = 5;
                    nArray[1] = 35;
                } else if (ac.var_int_a == 240) {
                    super.b(graphics, 230, 260);
                    nArray[0] = 40;
                    nArray[1] = 80;
                } else if (ac.var_int_a == 320) {
                    super.b(graphics, 260, 240);
                    nArray[0] = 11;
                    nArray[1] = 51;
                } else if (ac.var_int_a == 360) {
                    super.b(graphics, 320, 430);
                    nArray[0] = 119;
                    nArray[1] = 190;
                }
                super.a(graphics, "\u4e3b\u83dc\u5355", nArray[0]);
                int[] nArray2 = new int[]{0, 1, 0, 0, 0, 0, 0, 0, 0};
                super.a(graphics, ac.var_java_lang_String_arr_b, nArray[1], nArray2);
                com.xy.a.a(graphics, 0);
                return;
            }
            case 22: {
                Graphics graphics = var_javax_microedition_lcdui_Graphics_a;
                object = this;
                ((x)object).c(graphics);
                int[] nArray = new int[2];
                if (ac.var_int_a == 128) {
                    super.b(graphics, 120, ac.var_int_b - 5);
                    nArray[0] = 11;
                    nArray[1] = 90;
                } else if (ac.var_int_a == 176) {
                    super.b(graphics, 160, 204);
                    nArray[0] = 11;
                    nArray[1] = 90;
                } else if (ac.var_int_a == 208) {
                    super.b(graphics, 180, 180);
                    nArray[0] = 11;
                    nArray[1] = 90;
                } else if (ac.var_int_a == 240) {
                    super.b(graphics, 220, 260);
                    nArray[0] = 40;
                    nArray[1] = 136;
                } else if (ac.var_int_a == 320) {
                    super.b(graphics, 260, 240);
                    nArray[0] = 40;
                    nArray[1] = 136;
                } else if (ac.var_int_a == 360) {
                    super.b(graphics, 320, 430);
                    nArray[0] = 124;
                    nArray[1] = 265;
                }
                super.a(graphics, "\u6392\u884c\u699c", nArray[0]);
                String[] stringArray = new String[]{"QQ\u6392\u884c\u699c", "\u6392\u884c\u699c"};
                int[] nArray3 = new int[]{0, 0, 0};
                super.a(graphics, stringArray, nArray[1], nArray3);
                com.xy.a.a(graphics, 0);
                return;
            }
            case 23: {
                this.e(var_javax_microedition_lcdui_Graphics_a);
                return;
            }
            case 25: {
                Graphics graphics = var_javax_microedition_lcdui_Graphics_a;
                object = this;
                ((x)object).c(graphics);
                int[] nArray = new int[2];
                if (ac.var_int_a == 128) {
                    super.b(graphics, 120, 120);
                    nArray[0] = 25;
                    nArray[1] = 50;
                } else if (ac.var_int_a == 176) {
                    super.b(graphics, 160, 140);
                } else if (ac.var_int_a == 208) {
                    super.b(graphics, 180, 180);
                    nArray[0] = 16;
                    nArray[1] = 90;
                } else if (ac.var_int_a == 240) {
                    super.b(graphics, 220, 180);
                    nArray[0] = 80;
                    nArray[1] = 136;
                } else if (ac.var_int_a == 320) {
                    super.b(graphics, 260, 180);
                    nArray[0] = 42;
                    nArray[1] = 108;
                } else if (ac.var_int_a == 360) {
                    super.b(graphics, 320, 430);
                    nArray[0] = 119;
                    nArray[1] = 280;
                }
                super.a(graphics, "\u8bbe\u7f6e", nArray[0]);
                String[] stringArray = new String[ac.var_java_lang_String_arr_c.length];
                switch (com.xy.h.var_int_a) {
                    case 0: {
                        stringArray[0] = ac.var_java_lang_String_arr_d[2] + " \u5173";
                        break;
                    }
                    case 1: {
                        stringArray[0] = ac.var_java_lang_String_arr_d[2] + " \u5c0f";
                        break;
                    }
                    case 2: {
                        stringArray[0] = ac.var_java_lang_String_arr_d[2] + " \u4e2d";
                        break;
                    }
                    case 3: {
                        stringArray[0] = ac.var_java_lang_String_arr_d[2] + " \u5927";
                    }
                }
                stringArray[1] = ac.h[0] == 1 ? ac.var_java_lang_String_arr_c[1] + " \u5f00" : ac.var_java_lang_String_arr_c[1] + " \u5173";
                stringArray[2] = ac.var_java_lang_String_arr_c[2];
                int[] nArray4 = new int[]{0, 0, 0};
                super.a(graphics, stringArray, nArray[1], nArray4);
                com.xy.a.a(graphics, 0);
                return;
            }
            case 26: {
                Graphics graphics = var_javax_microedition_lcdui_Graphics_a;
                object = this;
                ((x)object).c(graphics);
                int[] nArray = new int[4];
                if (ac.var_int_a == 128) {
                    super.b(graphics, 120, 128);
                    if (ac.var_int_b == 128) {
                        nArray[0] = 5;
                        nArray[1] = 28;
                        nArray[2] = 48;
                        nArray[3] = 75;
                    } else {
                        nArray[0] = 25;
                        nArray[1] = 48;
                        nArray[2] = 68;
                        nArray[3] = 95;
                    }
                } else if (ac.var_int_a == 176) {
                    super.b(graphics, 160, 160);
                    nArray[1] = 65;
                    nArray[2] = 88;
                    nArray[3] = 123;
                } else if (ac.var_int_a == 208) {
                    super.b(graphics, 180, 180);
                    nArray[0] = 21;
                    nArray[1] = 69;
                    nArray[2] = 89;
                    nArray[3] = 125;
                } else if (ac.var_int_a == 240) {
                    super.b(graphics, 220, 160);
                    nArray[0] = 90;
                    nArray[1] = 121;
                    nArray[2] = 143;
                    nArray[3] = 176;
                } else if (ac.var_int_a == 320) {
                    super.b(graphics, 260, 200);
                    nArray[0] = 32;
                    nArray[1] = 70;
                    nArray[2] = 92;
                    nArray[3] = 133;
                } else if (ac.var_int_a == 360) {
                    super.b(graphics, 320, 430);
                    nArray[0] = 119;
                    nArray[1] = 175;
                    nArray[2] = 226;
                    nArray[3] = 338;
                }
                super.a(graphics, "\u91cd\u7f6e\u6e38\u620f", nArray[0]);
                super.a(graphics, "\u5220\u9664\u6240\u6709", nArray[1]);
                super.a(graphics, "\u6e38\u620f\u6570\u636e?", nArray[2]);
                String[] stringArray = new String[]{"\u662f", "\u5426"};
                int[] nArray5 = new int[]{0, 0, 0};
                super.a(graphics, stringArray, nArray[3], nArray5);
                com.xy.a.a(graphics, 0);
                return;
            }
            case 27: {
                Graphics graphics = var_javax_microedition_lcdui_Graphics_a;
                object = this;
                switch (((x)object).var_byte_i) {
                    case 0: {
                        super.c(graphics);
                        break;
                    }
                    case 1: {
                        super.k(graphics);
                    }
                }
                int[] nArray = new int[2];
                if (ac.var_int_a == 128) {
                    super.b(graphics, 120, 110);
                    nArray[0] = 25;
                    nArray[1] = 63;
                } else if (ac.var_int_a == 176) {
                    super.b(graphics, 160, 130);
                    nArray[1] = 88;
                } else if (ac.var_int_a == 208) {
                    super.b(graphics, 180, 180);
                    nArray[0] = 16;
                    nArray[1] = 88;
                } else if (ac.var_int_a == 240) {
                    super.b(graphics, 220, 160);
                    nArray[0] = 90;
                    nArray[1] = 144;
                } else if (ac.var_int_a == 320) {
                    super.b(graphics, 260, 160);
                    nArray[0] = 52;
                    nArray[1] = 114;
                } else if (ac.var_int_a == 360) {
                    super.b(graphics, 320, 430);
                    nArray[0] = 119;
                    nArray[1] = 290;
                }
                super.a(graphics, "\u5e2e\u52a9", nArray[0]);
                String[] stringArray = new String[]{"\u64cd\u4f5c\u8bf4\u660e", "\u89d2\u8272\u7279\u6280"};
                int[] nArray6 = new int[]{0, 0, 0};
                super.a(graphics, stringArray, nArray[1], nArray6);
                com.xy.a.a(graphics, 0);
                return;
            }
            case 28: {
                Graphics graphics = var_javax_microedition_lcdui_Graphics_a;
                object = this;
                switch (((x)object).var_byte_i) {
                    case 0: {
                        super.c(graphics);
                        break;
                    }
                    case 1: {
                        super.k(graphics);
                    }
                }
                int n2 = 0;
                if (ac.var_int_a == 128) {
                    n2 = 10;
                } else if (ac.var_int_a == 176) {
                    n2 = 9;
                } else if (ac.var_int_a == 208) {
                    n2 = 8;
                } else if (ac.var_int_a == 240) {
                    n2 = 40;
                } else if (ac.var_int_a == 320) {
                    n2 = 13;
                } else if (ac.var_int_a == 360) {
                    n2 = 119;
                }
                super.a(graphics, "\u64cd\u4f5c\u8bf4\u660e", n2);
                super.a(graphics, ac.var_java_lang_String_f);
                com.xy.a.a(graphics, 0);
                return;
            }
            case 29: {
                Graphics graphics = var_javax_microedition_lcdui_Graphics_a;
                object = this;
                switch (((x)object).var_byte_i) {
                    case 0: {
                        super.c(graphics);
                        break;
                    }
                    case 1: {
                        super.k(graphics);
                    }
                }
                int n3 = 0;
                if (ac.var_int_a == 128) {
                    n3 = 10;
                } else if (ac.var_int_a == 176) {
                    n3 = 9;
                } else if (ac.var_int_a == 208) {
                    n3 = 8;
                } else if (ac.var_int_a == 240) {
                    n3 = 40;
                } else if (ac.var_int_a == 320) {
                    n3 = 13;
                } else if (ac.var_int_a == 360) {
                    n3 = 119;
                }
                super.a(graphics, "\u89d2\u8272\u7279\u6280", n3);
                super.a(graphics, ac.var_java_lang_String_b);
                com.xy.a.a(graphics, 0);
                return;
            }
            case 30: {
                Graphics graphics = var_javax_microedition_lcdui_Graphics_a;
                object = this;
                ((x)object).c(graphics);
                int n4 = 0;
                if (ac.var_int_a == 128) {
                    n4 = 10;
                } else if (ac.var_int_a == 176) {
                    n4 = 9;
                } else if (ac.var_int_a == 208) {
                    n4 = 8;
                } else if (ac.var_int_a == 240) {
                    n4 = 40;
                } else if (ac.var_int_a == 320) {
                    n4 = 13;
                } else if (ac.var_int_a == 360) {
                    n4 = 119;
                }
                super.a(graphics, "\u5173\u4e8e", n4);
                super.a(graphics, com.xy.y.e);
                com.xy.a.a(graphics, 0);
                return;
            }
            case 33: {
                Graphics graphics = var_javax_microedition_lcdui_Graphics_a;
                object = this;
                com.xy.a.b(graphics, 0);
                com.xy.a.b(graphics, "\u786e\u8ba4\u9000\u51fa", ac.var_int_a / 2, ac.var_int_b / 2, 0xFFFFFF, -1, 17);
                if (((x)object).u != null) {
                    int n5 = ((x)object).u.getWidth();
                    int n6 = ((x)object).u.getHeight() / 4;
                    com.xy.a.a(graphics, ((x)object).u, 0, ac.var_int_b - n6, 0, 0, n5, n6);
                    com.xy.a.a(graphics, ((x)object).u, ac.var_int_a - n5, ac.var_int_b - n6, 0, n6, n5, n6);
                }
                return;
            }
            case 39: {
                Graphics graphics = var_javax_microedition_lcdui_Graphics_a;
                object = this;
                if (((x)object).var_javax_microedition_lcdui_Image_t != null) {
                    com.xy.a.a(graphics, ((x)object).var_javax_microedition_lcdui_Image_t, 0, 0);
                } else {
                    com.xy.a.b(graphics, 0);
                    com.xy.a.b(graphics, "\u66f4\u591a\u7cbe\u5f69\u6e38\u620f", ac.var_int_a / 2, ac.var_int_b / 2 - 35, 0xFFFFFF, -1, 17);
                    com.xy.a.b(graphics, "\u5c3d\u5728\u6e38\u620f\u9891\u9053", ac.var_int_a / 2, ac.var_int_b / 2 - 10, 0xFFFFFF, -1, 17);
                    com.xy.a.b(graphics, "wap.d.cn", ac.var_int_a / 2, ac.var_int_b / 2 + 15, 0xFFFFFF, -1, 17);
                }
                if (((x)object).u != null) {
                    int n7 = ((x)object).u.getWidth();
                    int n8 = ((x)object).u.getHeight() / 4;
                    com.xy.a.a(graphics, ((x)object).u, 0, ac.var_int_b - n8, 0, n8 * 2, n7, n8);
                    com.xy.a.a(graphics, ((x)object).u, ac.var_int_a - n7, ac.var_int_b - n8, 0, n8 * 3, n7, n8);
                }
                return;
            }
            case 34: {
                Graphics graphics = var_javax_microedition_lcdui_Graphics_a;
                object = this;
                ((x)object).c(graphics);
                int[] nArray = new int[2];
                if (ac.var_int_a == 128) {
                    super.b(graphics, 120, 128);
                    nArray[0] = 35;
                    nArray[1] = 80;
                } else if (ac.var_int_a == 176) {
                    super.b(graphics, 160, 160);
                    nArray[0] = 66;
                    nArray[1] = 119;
                } else if (ac.var_int_a == 208) {
                    super.b(graphics, 160, 160);
                    nArray[0] = 66;
                    nArray[1] = 119;
                } else if (ac.var_int_a == 240) {
                    super.b(graphics, 220, 160);
                    nArray[0] = 123;
                    nArray[1] = 180;
                } else if (ac.var_int_a == 320) {
                    super.b(graphics, 260, 160);
                    nArray[0] = 90;
                    nArray[1] = 125;
                } else if (ac.var_int_a == 360) {
                    super.b(graphics, 320, 430);
                    nArray[0] = 225;
                    nArray[1] = 318;
                }
                com.xy.a.b(graphics, "\u9000\u51fa\u6e38\u620f\u5e76", ac.var_int_a / 2 + ((x)object).var_int_n, nArray[0], 9136484, -1, 17);
                com.xy.a.b(graphics, "\u8bbf\u95ee\u7f51\u7edc?", ac.var_int_a / 2 + ((x)object).var_int_n, nArray[0] + com.xy.a.var_javax_microedition_lcdui_Font_a.getHeight(), 9136484, -1, 17);
                String[] stringArray = new String[]{"\u662f", "\u5426"};
                int[] nArray7 = new int[]{0, 0, 0};
                super.a(graphics, stringArray, nArray[1], nArray7);
                com.xy.a.a(graphics, 0);
                return;
            }
            case 38: {
                object = var_javax_microedition_lcdui_Graphics_a;
                com.xy.a.b((Graphics)object, 0);
                com.xy.a.a(Q, com.xy.y.var_java_lang_String_a, (Graphics)object, "\u6682\u505c", ac.var_int_a >> 1, (ac.var_int_b >> 1) - 25, 20, 20, 9, 0, 17, 0);
                com.xy.a.a(Q, com.xy.y.var_java_lang_String_a, (Graphics)object, "\u56de\u5230\u6e38\u620f", ac.var_int_a >> 1, (ac.var_int_b >> 1) + 15, 20, 20, 9, 0, 17, 0);
                com.xy.a.a((Graphics)object, 0xFFFFFF);
                return;
            }
            case 10: {
                this.f(var_javax_microedition_lcdui_Graphics_a);
                return;
            }
            case 11: {
                this.g(var_javax_microedition_lcdui_Graphics_a);
                return;
            }
            case 12: {
                Graphics graphics = var_javax_microedition_lcdui_Graphics_a;
                object = this;
                int[][] nArrayArray = new int[][]{{62, 150}, {223, 106}, {308, 137}, {423, 123}};
                if (ac.var_int_a == 360) {
                    nArrayArray[0][0] = 94;
                    nArrayArray[0][1] = 255;
                    nArrayArray[1][0] = 333;
                    nArrayArray[1][1] = 180;
                    nArrayArray[2][0] = 460;
                    nArrayArray[2][1] = 232;
                    nArrayArray[3][0] = 630;
                    nArrayArray[3][1] = 210;
                }
                com.xy.a.b(graphics, 15058605);
                com.xy.a.a(graphics, ((x)object).D, 0, 0);
                com.xy.a.a(graphics, ((x)object).B, ((x)object).var_int_o + nArrayArray[0][0], nArrayArray[0][1]);
                com.xy.a.a(graphics, ((x)object).B, ((x)object).var_int_o + nArrayArray[1][0], nArrayArray[1][1]);
                com.xy.a.a(graphics, ((x)object).B, ((x)object).var_int_o + nArrayArray[2][0], nArrayArray[2][1]);
                com.xy.a.a(graphics, ((x)object).B, ((x)object).var_int_o + nArrayArray[3][0], nArrayArray[3][1]);
                graphics.setClip(0, 0, ac.var_int_a, ac.var_int_b);
                ((x)object).var_a_e.a(graphics, 0, 0);
                ((x)object).var_a_e.void_a();
                ((x)object).var_com_xy_b_a.a(graphics);
                com.xy.a.a(graphics, ((x)object).C, 0, 0);
                com.xy.a.a(graphics, 0);
                return;
            }
            case 13: {
                Graphics graphics = var_javax_microedition_lcdui_Graphics_a;
                object = this;
                ((x)object).k(graphics);
                com.xy.a.a(R, com.xy.y.var_java_lang_String_b, graphics, com.xy.y.var_java_lang_String_arr_a[var_byte_d / 2], ac.var_int_a >> 1, (ac.var_int_b >> 1) - 44, 25, 25, 11, 0, 17, 0);
                if (var_byte_d % 2 == 0) {
                    com.xy.a.a(R, com.xy.y.var_java_lang_String_b, graphics, "\u4e0a\u7bc7", ac.var_int_a >> 1, ac.var_int_b >> 1, 25, 25, 11, 0, 17, 0);
                } else {
                    com.xy.a.a(R, com.xy.y.var_java_lang_String_b, graphics, "\u4e0b\u7bc7", ac.var_int_a >> 1, ac.var_int_b >> 1, 25, 25, 11, 0, 17, 0);
                }
                com.xy.a.a(graphics, 0);
                return;
            }
            case 14: {
                Graphics graphics = var_javax_microedition_lcdui_Graphics_a;
                object = this;
                ((x)object).k(graphics);
                super.a(graphics, ((x)object).var_int_h);
                return;
            }
            case 15: {
                Graphics graphics = var_javax_microedition_lcdui_Graphics_a;
                object = this;
                ((x)object).k(graphics);
                if (var_byte_d % 2 == 0) {
                    super.h(graphics);
                    break;
                }
                super.a(graphics, ((x)object).var_int_h);
                return;
            }
            case 40: {
                Graphics graphics = var_javax_microedition_lcdui_Graphics_a;
                object = this;
                ((x)object).k(graphics);
                int n9 = 40;
                if (ac.var_int_a == 128) {
                    n9 = 11;
                } else if (ac.var_int_a == 176) {
                    n9 = 6;
                } else if (ac.var_int_a == 208) {
                    n9 = 11;
                } else if (ac.var_int_a == 240) {
                    n9 = 40;
                } else if (ac.var_int_a == 320) {
                    n9 = 12;
                } else if (ac.var_int_a == 360) {
                    n9 = 123;
                }
                super.a(graphics, "\u64cd\u4f5c\u8bf4\u660e", n9);
                super.a(graphics, ac.var_java_lang_String_d);
                com.xy.a.a(graphics, 0);
                return;
            }
            case 41: {
                Graphics graphics = var_javax_microedition_lcdui_Graphics_a;
                object = this;
                ((x)object).k(graphics);
                int n10 = 0;
                if (ac.var_int_a == 128) {
                    n10 = 11;
                } else if (ac.var_int_a == 176) {
                    n10 = 9;
                } else if (ac.var_int_a == 208) {
                    n10 = 11;
                } else if (ac.var_int_a == 240) {
                    n10 = 40;
                } else if (ac.var_int_a == 320) {
                    n10 = 12;
                } else if (ac.var_int_a == 360) {
                    n10 = 123;
                }
                super.a(graphics, "\u64cd\u4f5c\u8bf4\u660e", n10);
                super.a(graphics, ac.var_java_lang_String_e);
                com.xy.a.a(graphics, 0);
                return;
            }
            case 42: {
                Graphics graphics = var_javax_microedition_lcdui_Graphics_a;
                object = this;
                ((x)object).k(graphics);
                int n11 = 40;
                if (ac.var_int_a == 128) {
                    n11 = 11;
                } else if (ac.var_int_a == 176) {
                    n11 = 9;
                } else if (ac.var_int_a == 208) {
                    n11 = 11;
                } else if (ac.var_int_a == 240) {
                    n11 = 40;
                } else if (ac.var_int_a == 320) {
                    n11 = 12;
                } else if (ac.var_int_a == 360) {
                    n11 = 123;
                }
                super.a(graphics, "\u7279\u6280\u8bf4\u660e", n11);
                super.a(graphics, ac.var_java_lang_String_b);
                com.xy.a.a(graphics, 0);
                return;
            }
            case 43: {
                Graphics graphics = var_javax_microedition_lcdui_Graphics_a;
                object = this;
                ((x)object).k(graphics);
                graphics.setClip(0, 0, ac.var_int_a, ac.var_int_b);
                if (ac.var_int_a == 240) {
                    com.xy.a.a(graphics, ((x)object).M, 0, 0);
                } else if (ac.var_int_a == 360) {
                    com.xy.a.a(graphics, ((x)object).M, 0, 0);
                    com.xy.a.a(graphics, ((x)object).M, 240, 0);
                    com.xy.a.a(graphics, ((x)object).M, 0, 320);
                    com.xy.a.a(graphics, ((x)object).M, 240, 320);
                }
                if (((x)object).var_a_f != null) {
                    if (((x)object).var_a_f.c() > 0) {
                        graphics.setClip(0, 0, ac.var_int_a, ac.var_int_b);
                        int n12 = 0;
                        int n13 = 0;
                        if (ac.var_int_a == 240) {
                            n12 = ac.var_int_b / 6 + 18;
                            n13 = 33;
                        } else if (ac.var_int_a == 360) {
                            n12 = 0 + (ac.var_int_b / 6 + 69);
                            n13 = 72;
                        }
                        if (var_int_c % 2 == 0) {
                            graphics.setColor(16711541);
                            graphics.fillRect(0, n12, ac.var_int_a, n13);
                            graphics.setColor(16765782);
                            graphics.fillRect(0, n12 + 11, ac.var_int_a, n13 / 3);
                        } else {
                            graphics.setColor(16765782);
                            graphics.fillRect(0, n12, ac.var_int_a, n13);
                            graphics.setColor(16711541);
                            graphics.fillRect(0, n12 + 11, ac.var_int_a, n13 / 3);
                        }
                    }
                    if (ac.var_int_a == 240) {
                        ((x)object).var_a_f.a(graphics, 0, 0);
                    } else if (ac.var_int_a == 360) {
                        ((x)object).var_a_f.a(graphics, 0, 104);
                    }
                    ((x)object).var_a_f.void_a();
                }
                return;
            }
            case 44: {
                Graphics graphics = var_javax_microedition_lcdui_Graphics_a;
                object = this;
                ((x)object).k(graphics);
                super.a(graphics, com.xy.y.f);
                com.xy.a.a(graphics, 0);
                return;
            }
            case 45: {
                Graphics graphics = var_javax_microedition_lcdui_Graphics_a;
                object = this;
                ((x)object).k(graphics);
                String string = com.xy.y.g;
                if (com.xy.q.var_short_d >= 50) {
                    string = com.xy.y.h;
                }
                super.a(graphics, string);
                com.xy.a.a(graphics, 0);
                return;
            }
            case 46: {
                Graphics graphics = var_javax_microedition_lcdui_Graphics_a;
                object = this;
                ((x)object).g(graphics);
                super.a(graphics, com.xy.y.i);
                com.xy.a.a(graphics, 0);
                return;
            }
            case 47: {
                Graphics graphics = var_javax_microedition_lcdui_Graphics_a;
                object = this;
                graphics.setClip(0, 0, ac.var_int_b, ac.var_int_b);
                graphics.setColor(0);
                graphics.fillRect(0, 0, ac.var_int_b, ac.var_int_b);
                com.xy.a.a(graphics, com.xy.y.j, ((Displayable)object).getWidth() / 4, 25, ((Displayable)object).getWidth() / 2, 150, 0xFFFFFF);
                return;
            }
            case 50: {
                Graphics graphics = var_javax_microedition_lcdui_Graphics_a;
                object = this;
                switch (((x)object).var_int_k) {
                    case 0: {
                        super.c(graphics);
                        break;
                    }
                    case 1: {
                        super.k(graphics);
                        break;
                    }
                    case 2: {
                        super.k(graphics);
                    }
                }
                String string = "";
                super.a(graphics, string);
                com.xy.a.a(graphics, 0);
                return;
            }
            case 51: {
                Graphics graphics = var_javax_microedition_lcdui_Graphics_a;
                object = this;
                switch (((x)object).var_int_k) {
                    case 0: {
                        super.c(graphics);
                        break;
                    }
                    case 1: {
                        super.k(graphics);
                        break;
                    }
                    case 2: {
                        super.k(graphics);
                    }
                }
                String string = "";
                super.a(graphics, string);
                com.xy.a.a(graphics, 0);
                return;
            }
            case 52: {
                Graphics graphics = var_javax_microedition_lcdui_Graphics_a;
                object = this;
                ((x)object).k(graphics);
                super.a(graphics, com.xy.y.n);
                com.xy.a.a(graphics, 0);
                return;
            }
            case 53: {
                Graphics graphics = var_javax_microedition_lcdui_Graphics_a;
                object = this;
                switch (((x)object).var_int_k) {
                    case 0: {
                        super.c(graphics);
                        break;
                    }
                    case 1: {
                        super.k(graphics);
                        break;
                    }
                    case 2: {
                        super.k(graphics);
                    }
                }
                super.a(graphics, com.xy.y.l);
                com.xy.a.a(graphics, 0);
                return;
            }
            case 54: {
                Graphics graphics = var_javax_microedition_lcdui_Graphics_a;
                object = this;
                switch (((x)object).var_int_k) {
                    case 0: {
                        super.c(graphics);
                        break;
                    }
                    case 1: {
                        super.k(graphics);
                        break;
                    }
                    case 2: {
                        super.k(graphics);
                    }
                }
                super.a(graphics, com.xy.y.l);
                com.xy.a.a(graphics, 0);
                return;
            }
            case 55: {
                Graphics graphics = var_javax_microedition_lcdui_Graphics_a;
                object = this;
                ((x)object).k(graphics);
                super.a(graphics, com.xy.y.l);
                com.xy.a.a(graphics, 0);
                return;
            }
            case 56: {
                Graphics graphics = var_javax_microedition_lcdui_Graphics_a;
                object = this;
                if (ac.j[0] >= 5) {
                    super.c(graphics);
                } else {
                    super.k(graphics);
                }
                super.a(graphics, com.xy.y.k);
                com.xy.a.a(graphics, 0);
                return;
            }
            case 57: {
                Graphics graphics = var_javax_microedition_lcdui_Graphics_a;
                object = this;
                ((x)object).k(graphics);
                super.a(graphics, com.xy.y.o);
                com.xy.a.a(graphics, 0);
                return;
            }
            case 58: {
                Graphics graphics = var_javax_microedition_lcdui_Graphics_a;
                object = this;
                switch (((x)object).var_int_k) {
                    case 0: {
                        super.c(graphics);
                        break;
                    }
                    case 1: {
                        super.k(graphics);
                        break;
                    }
                    case 2: {
                        super.k(graphics);
                    }
                }
                super.a(graphics, com.xy.y.m);
                com.xy.a.a(graphics, 0);
                return;
            }
            case 16: {
                this.i(var_javax_microedition_lcdui_Graphics_a);
                return;
            }
            case 31: {
                Graphics graphics = var_javax_microedition_lcdui_Graphics_a;
                object = this;
                ((x)object).k(graphics);
                int[] nArray = new int[3];
                if (ac.var_int_a == 128) {
                    super.b(graphics, 120, 128);
                    nArray[0] = 25;
                    nArray[1] = 45;
                    nArray[2] = 75;
                } else if (ac.var_int_a == 176) {
                    super.b(graphics, 160, 120);
                    nArray[1] = 76;
                    nArray[2] = 106;
                } else if (ac.var_int_a == 208) {
                    super.b(graphics, 180, 180);
                    nArray[0] = 50;
                    nArray[1] = 74;
                    nArray[2] = 105;
                } else if (ac.var_int_a == 240) {
                    super.b(graphics, 220, 160);
                    nArray[0] = 90;
                    nArray[1] = 121;
                    nArray[2] = 176;
                } else if (ac.var_int_a == 320) {
                    super.b(graphics, 260, 170);
                    nArray[0] = 47;
                    nArray[1] = 82;
                    nArray[2] = 117;
                } else if (ac.var_int_a == 360) {
                    super.b(graphics, 320, 430);
                    nArray[0] = 125;
                    nArray[1] = 213;
                    nArray[2] = 298;
                }
                super.a(graphics, "\u56de\u4e3b\u83dc\u5355", nArray[0]);
                super.a(graphics, "\u662f\u5426\u786e\u5b9a?", nArray[1]);
                String[] stringArray = new String[]{"\u662f", "\u5426"};
                int[] nArray8 = new int[]{0, 0, 0};
                super.a(graphics, stringArray, nArray[2], nArray8);
                com.xy.a.a(graphics, 0);
                return;
            }
            case 17: {
                Graphics graphics = var_javax_microedition_lcdui_Graphics_a;
                object = this;
                ((x)object).k(graphics);
                if (var_byte_d % 2 == 0) {
                    super.h(graphics);
                }
                int[] nArray = new int[4];
                if (ac.var_int_a == 128) {
                    nArray[0] = 35;
                    nArray[1] = 55;
                    nArray[2] = 85;
                    nArray[3] = 105;
                } else if (ac.var_int_a == 176) {
                    nArray[0] = 40;
                    nArray[1] = 80;
                    nArray[2] = 120;
                    nArray[3] = 160;
                } else if (ac.var_int_a == 208) {
                    nArray[0] = 40;
                    nArray[1] = 80;
                    nArray[2] = 120;
                    nArray[3] = 160;
                } else if (ac.var_int_a == 240) {
                    nArray[0] = 80;
                    nArray[1] = 125;
                    nArray[2] = 170;
                    nArray[3] = 215;
                } else if (ac.var_int_a == 320) {
                    nArray[0] = 56;
                    nArray[1] = 84;
                    nArray[2] = 135;
                    nArray[3] = 188;
                } else if (ac.var_int_a == 360) {
                    nArray[0] = 180;
                    nArray[1] = 225;
                    nArray[2] = 270;
                    nArray[3] = 315;
                }
                com.xy.a.a(R, com.xy.y.var_java_lang_String_b, graphics, com.xy.y.var_java_lang_String_arr_a[var_byte_d / 2], ac.var_int_a >> 1, nArray[0], 25, 25, 11, 0, 17, 0);
                if (var_byte_d % 2 == 0) {
                    com.xy.a.a(R, com.xy.y.var_java_lang_String_b, graphics, "\u4e0a\u7bc7", ac.var_int_a >> 1, nArray[1], 25, 25, 11, 0, 17, 0);
                } else {
                    com.xy.a.a(R, com.xy.y.var_java_lang_String_b, graphics, "\u4e0b\u7bc7", ac.var_int_a >> 1, nArray[1], 25, 25, 11, 0, 17, 0);
                }
                com.xy.a.a(R, com.xy.y.var_java_lang_String_b, graphics, "\u901a\u5173", ac.var_int_a >> 1, nArray[2], 25, 25, 11, 0, 17, 0);
                if (((x)object).var_int_p > 10 && com.xy.q.t > com.xy.q.var_int_arr_a[var_byte_d] && ((x)object).var_int_p % 6 < 3) {
                    com.xy.a.a(R, com.xy.y.var_java_lang_String_b, graphics, "\u65b0\u7eaa\u5f55", ac.var_int_a >> 1, nArray[3], 25, 25, 11, 0, 17, 0);
                }
                return;
            }
            case 18: {
                Graphics graphics = var_javax_microedition_lcdui_Graphics_a;
                object = this;
                com.xy.a.b(graphics, 0xFFFFFF);
                super.q(graphics);
                Graphics graphics2 = graphics;
                Object object2 = object;
                if (((x)object2).var_boolean_h) {
                    switch (var_byte_d) {
                        case 5: {
                            com.xy.a.a(graphics2, ac.var_int_a / 2, ac.var_int_b / 2, 16417601, 16567140);
                            break;
                        }
                        case 7: {
                            com.xy.a.a(graphics2, ac.var_int_a, ac.var_int_b / 2, 16417601, 16567140);
                            break;
                        }
                        case 11: {
                            com.xy.a.a(graphics2, ac.var_int_a / 2, 0, 16417601, 16567140);
                            break;
                        }
                        case 3: 
                        case 15: {
                            com.xy.a.a(graphics2, ac.var_int_a, 50, 16417601, 16567140);
                            break;
                        }
                        case 9: {
                            com.xy.a.a(graphics2, 60, 0, 16417601, 16567140);
                        }
                    }
                }
                if (var_boolean_b && (var_byte_d == 5 || var_byte_d == 7 || var_byte_d == 11 || var_byte_d == 3 || var_byte_d == 9 || var_byte_d == 15)) {
                    if (var_int_c % 4 < 2) {
                        com.xy.a.b(graphics2, 0);
                    } else {
                        com.xy.a.b(graphics2, 0xFF0000);
                    }
                }
                if (var_byte_d == 5) {
                    ((x)object).var_com_xy_p_a.b(graphics);
                }
                com.xy.z.b(0 + var_int_a, com.xy.z.var_int_c + var_int_b);
                graphics2 = graphics;
                object2 = object;
                if (((x)object2).var_boolean_h) {
                    switch (var_byte_d) {
                        case 1: {
                            com.xy.a.a(graphics2, ac.var_int_a / 2, 0, 16417601, 16567140);
                            break;
                        }
                        case 13: {
                            com.xy.a.a(graphics2, 60, 0, 16417601, 16567140);
                        }
                    }
                }
                if (var_boolean_b && (var_byte_d == 1 || var_byte_d == 13)) {
                    if (var_int_c % 4 < 2) {
                        com.xy.a.b(graphics2, 0);
                    } else {
                        com.xy.a.b(graphics2, 0xFF0000);
                    }
                }
                com.xy.x.a(graphics);
                switch (var_byte_d) {
                    case 1: {
                        ((x)object).var_com_xy_s_a.a(graphics);
                        break;
                    }
                    case 3: {
                        ((x)object).var_com_xy_r_a.b(graphics);
                        break;
                    }
                    case 5: {
                        ((x)object).var_com_xy_p_a.e(graphics);
                        break;
                    }
                    case 7: {
                        ((x)object).var_com_xy_o_a.b(graphics);
                        break;
                    }
                    case 9: {
                        ((x)object).var_com_xy_m_a.b(graphics);
                        break;
                    }
                    case 11: {
                        ((x)object).var_com_xy_w_a.b(graphics);
                        break;
                    }
                    case 13: {
                        ((x)object).var_com_xy_v_a.b(graphics);
                        break;
                    }
                    case 15: {
                        ((x)object).var_com_xy_u_a.b(graphics);
                    }
                }
                com.xy.q.a(graphics);
                com.xy.x.b(graphics);
                com.xy.x.p(graphics);
                com.xy.x.l(graphics);
                com.xy.x.m(graphics);
                com.xy.x.n(graphics);
                com.xy.x.o(graphics);
                com.xy.x.r(graphics);
                super.a(graphics, ((x)object).var_int_h);
                return;
            }
            case 19: {
                Graphics graphics = var_javax_microedition_lcdui_Graphics_a;
                object = this;
                ((x)object).k(graphics);
                com.xy.a.a(R, com.xy.y.var_java_lang_String_b, graphics, "\u65f6\u95f4\u5230!", (ac.var_int_a >> 1) + 10, ac.var_int_b >> 1, 25, 25, 11, 0, 17, 0);
                return;
            }
            case 20: {
                Graphics graphics = var_javax_microedition_lcdui_Graphics_a;
                object = this;
                ((x)object).k(graphics);
                if (com.xy.q.p <= 0) {
                    String string = "\u65f6\u95f4\u5230!";
                    com.xy.a.a(R, com.xy.y.var_java_lang_String_b, graphics, string, (ac.var_int_a >> 1) + 10, ac.var_int_b >> 1, 25, 25, 11, 0, 17, 0);
                } else {
                    graphics.setClip(0, 0, ac.var_int_a, ac.var_int_b);
                    var_a_c.a(graphics, 0, 0);
                    var_a_c.void_a();
                }
                com.xy.a.a(graphics, 0);
                return;
            }
            case 32: {
                Graphics graphics = var_javax_microedition_lcdui_Graphics_a;
                object = this;
                ((x)object).k(graphics);
                int[] nArray = new int[2];
                if (ac.var_int_a == 128) {
                    super.b(graphics, 120, 128);
                    nArray[0] = 34;
                    nArray[1] = 58;
                } else if (ac.var_int_a == 176) {
                    super.b(graphics, 160, 120);
                } else if (ac.var_int_a == 208) {
                    super.b(graphics, 180, 180);
                    nArray[0] = 51;
                    nArray[1] = 90;
                } else if (ac.var_int_a == 240) {
                    super.b(graphics, 220, 160);
                    nArray[0] = 90;
                    nArray[1] = 144;
                } else if (ac.var_int_a == 320) {
                    super.b(graphics, 260, 140);
                    nArray[0] = 63;
                    nArray[1] = 115;
                } else if (ac.var_int_a == 360) {
                    super.b(graphics, 320, 430);
                    nArray[0] = 125;
                    nArray[1] = 282;
                }
                super.a(graphics, "\u6e38\u620f\u7ed3\u675f", nArray[0]);
                String[] stringArray = new String[]{"\u91cd\u65b0\u6311\u6218", "\u56de\u4e3b\u83dc\u5355"};
                int[] nArray9 = new int[]{0, 0, 0};
                super.a(graphics, stringArray, nArray[1], nArray9);
                com.xy.a.a(graphics, 0);
                return;
            }
            case 21: {
                this.j(var_javax_microedition_lcdui_Graphics_a);
                return;
            }
            case 35: {
                Graphics graphics = var_javax_microedition_lcdui_Graphics_a;
                object = this;
                ((x)object).j(graphics);
                graphics.setClip(0, 0, ac.var_int_a, ac.var_int_b);
                int n14 = 0;
                if (ac.var_int_a == 240) {
                    n14 = 175;
                } else if (ac.var_int_a == 320) {
                    n14 = 175;
                } else if (ac.var_int_a == 360) {
                    n14 = 310;
                }
                ((x)object).var_a_g.a(graphics, ac.var_int_a >> 1, n14);
                ((x)object).var_a_g.void_a();
                return;
            }
            case 36: {
                Graphics graphics = var_javax_microedition_lcdui_Graphics_a;
                object = this;
                ((x)object).g(graphics);
                graphics.setClip(0, 0, ac.var_int_a, ac.var_int_b);
                int n15 = 0;
                if (ac.var_int_a == 240) {
                    n15 = 175;
                } else if (ac.var_int_a == 320) {
                    n15 = 175;
                } else if (ac.var_int_a == 360) {
                    n15 = 310;
                }
                ((x)object).var_a_g.a(graphics, ac.var_int_a >> 1, n15);
                ((x)object).var_a_g.void_a();
                return;
            }
            case 37: {
                Graphics graphics = var_javax_microedition_lcdui_Graphics_a;
                object = this;
                Graphics graphics3 = graphics;
                x x2 = object;
                int[][] nArrayArray = new int[][]{{62, 150}, {223, 106}, {308, 137}, {423, 123}};
                if (ac.var_int_a == 360) {
                    nArrayArray[0][0] = 94;
                    nArrayArray[0][1] = 255;
                    nArrayArray[1][0] = 333;
                    nArrayArray[1][1] = 180;
                    nArrayArray[2][0] = 460;
                    nArrayArray[2][1] = 232;
                    nArrayArray[3][0] = 630;
                    nArrayArray[3][1] = 210;
                }
                com.xy.a.b(graphics3, 15058605);
                com.xy.a.a(graphics3, x2.D, 0, 0);
                com.xy.a.a(graphics3, x2.B, x2.var_int_o + nArrayArray[0][0], nArrayArray[0][1]);
                com.xy.a.a(graphics3, x2.B, x2.var_int_o + nArrayArray[1][0], nArrayArray[1][1]);
                com.xy.a.a(graphics3, x2.B, x2.var_int_o + nArrayArray[2][0], nArrayArray[2][1]);
                com.xy.a.a(graphics3, x2.B, x2.var_int_o + nArrayArray[3][0], nArrayArray[3][1]);
                graphics3.setClip(0, 0, ac.var_int_a, ac.var_int_b);
                if (ac.var_int_a == 240 || ac.var_int_a == 360) {
                    var_a_b.a(graphics3, 0, 0);
                }
                var_a_b.void_a();
                x2.var_com_xy_b_a.a(graphics3);
                com.xy.a.a(graphics3, x2.C, 0, 0);
                com.xy.a.a(graphics, 0);
                return;
            }
            case 24: {
                this.s(var_javax_microedition_lcdui_Graphics_a);
                return;
            }
            case 80: {
                this.t(var_javax_microedition_lcdui_Graphics_a);
                return;
            }
            case 81: {
                this.u(var_javax_microedition_lcdui_Graphics_a);
            }
        }
    }

    public final void run() {
        Thread thread = Thread.currentThread();
        while (thread == this.var_java_lang_Thread_a && !this.var_boolean_j) {
            long l2 = System.currentTimeMillis();
            if (!var_boolean_c) {
                this.e();
                com.xy.e.a();
                this.repaint();
                this.serviceRepaints();
                if (var_byte_a != var_byte_c) {
                    var_byte_a = var_byte_c;
                }
            }
            System.currentTimeMillis();
            long l3 = System.currentTimeMillis() - l2;
            if (l3 < 60L) {
                try {
                    Thread.sleep(60L - l3);
                }
                catch (Exception exception) {}
                continue;
            }
            Thread.yield();
        }
        com.xy.h.b();
        Main.exitApp();
    }

    public static void a(byte by, boolean bl) {
        var_byte_b = var_byte_a;
        if (bl) {
            var_int_m = 0;
        }
        var_byte_c = by;
        var_com_xy_x_a.f();
    }

    private void f() {
        int n2 = -2;
        x x2 = this;
        com.xy.e.b(n2);
        this.var_int_h &= 0xFFFFFFFE;
        n2 = -5;
        x2 = this;
        com.xy.e.b(n2);
        this.var_int_h &= 0xFFFFFFFB;
        n2 = -1;
        x2 = this;
        com.xy.e.b(n2);
        this.var_int_h &= 0xFFFFFFFD;
        n2 = -7;
        x2 = this;
        com.xy.e.b(n2);
        this.var_int_h &= 0xFFFFFFF7;
        n2 = 49;
        x2 = this;
        com.xy.e.b(n2);
        this.var_int_h &= 0xFFFFFFEF;
        n2 = 51;
        x2 = this;
        com.xy.e.b(n2);
        this.var_int_h &= 0xFFFFFFDF;
    }

    private void g() {
        this.var_b_d = new b();
        Object[] objectArray = new int[]{};
        this.var_b_d.a(ac.var_java_lang_String_a + "open.dat", null, (int[])objectArray);
        objectArray = new Image[10];
        for (int i2 = 0; i2 < objectArray.length; ++i2) {
            objectArray[i2] = (int)com.xy.a.javax_microedition_lcdui_Image_a(ac.var_java_lang_String_a + "open" + i2);
            this.var_b_d.a(i2, (Image)objectArray[i2]);
        }
        this.var_a_d = new a(this.var_b_d);
    }

    private void h() {
        this.var_b_e = new b();
        Object[] objectArray = new int[]{};
        this.var_b_e.a(ac.var_java_lang_String_a + "story.dat", null, (int[])objectArray);
        objectArray = new Image[4];
        for (int i2 = 0; i2 < objectArray.length; ++i2) {
            objectArray[i2] = (int)com.xy.a.javax_microedition_lcdui_Image_a(ac.var_java_lang_String_a + "story_" + i2);
            this.var_b_e.a(i2, (Image)objectArray[i2]);
        }
        this.var_a_e = new a(this.var_b_e);
        this.var_a_e.a(0);
        this.var_a_e.b(0);
    }

    private void i() {
        this.var_b_f = new b();
        Object[] objectArray = new int[]{};
        this.var_b_f.a(ac.var_java_lang_String_a + "big.dat", null, (int[])objectArray);
        objectArray = new Image[4];
        for (int i2 = 0; i2 < objectArray.length; ++i2) {
            objectArray[i2] = (int)com.xy.a.javax_microedition_lcdui_Image_a(ac.var_java_lang_String_a + "big" + com.xy.q.var_short_a + "_" + i2);
            this.var_b_f.a(i2, (Image)objectArray[i2]);
        }
        this.var_a_f = new a(this.var_b_f);
        this.var_a_f.b(0);
    }

    private void j() {
        this.var_b_g = new b();
        Object[] objectArray = new int[]{};
        this.var_b_g.a(ac.var_java_lang_String_a + "unlock.dat", null, (int[])objectArray);
        objectArray = new Image[8];
        for (int i2 = 0; i2 < objectArray.length; ++i2) {
            objectArray[i2] = (int)com.xy.a.javax_microedition_lcdui_Image_a(ac.var_java_lang_String_a + "unlock_" + i2);
            this.var_b_g.a(i2, (Image)objectArray[i2]);
        }
        this.var_a_g = new a(this.var_b_g);
    }

    private void k() {
        this.l();
        for (int i2 = 0; i2 < this.var_b_arr_a.length; ++i2) {
            this.var_b_arr_a[i2] = new b();
            Object[] objectArray = new int[]{};
            this.var_b_arr_a[i2].a(ac.var_java_lang_String_a + "fireworks.dat", null, (int[])objectArray);
            objectArray = new Image[1];
            for (int i3 = 0; i3 < objectArray.length; ++i3) {
                objectArray[i3] = (int)com.xy.a.javax_microedition_lcdui_Image_a(ac.var_java_lang_String_a + "fireworks_" + com.xy.a.int_a(0, 2));
                this.var_b_arr_a[i2].a(i3, (Image)objectArray[i3]);
            }
            this.var_a_arr_a[i2] = new a(this.var_b_arr_a[i2]);
            this.var_a_arr_a[i2].b(0);
            this.var_a_arr_a[i2].a(false);
        }
    }

    private void l() {
        for (int i2 = 0; i2 < this.var_int_arr_a.length; ++i2) {
            if (this.var_int_arr_d[i2] != 2) continue;
            this.var_int_arr_a[i2] = com.xy.a.int_a(10, ac.var_int_a - 10);
            this.var_int_arr_b[i2] = com.xy.a.int_a(10, ac.var_int_b - 30);
            this.var_int_arr_c[i2] = com.xy.a.int_a(0, 20);
            this.var_int_arr_d[i2] = 0;
            if (this.var_a_arr_a[i2] == null) continue;
            this.var_a_arr_a[i2].b(0);
            this.var_a_arr_a[i2].a(false);
        }
    }

    private void m() {
        this.var_b_h = new b();
        Object[] objectArray = new int[]{};
        this.var_b_h.a(ac.var_java_lang_String_a + "zone.dat", null, (int[])objectArray);
        objectArray = new Image[1];
        for (int i2 = 0; i2 < objectArray.length; ++i2) {
            objectArray[i2] = (int)com.xy.a.javax_microedition_lcdui_Image_a(ac.var_java_lang_String_a + "zone");
            this.var_b_h.a(i2, (Image)objectArray[i2]);
        }
        this.var_a_h = new a(this.var_b_h);
        this.var_a_h.b(0);
        this.var_a_h.a(false);
        if (this.var_javax_microedition_lcdui_Image_o == null) {
            this.var_javax_microedition_lcdui_Image_o = com.xy.a.javax_microedition_lcdui_Image_a(ac.var_java_lang_String_a + "zone0");
        }
        if (this.var_javax_microedition_lcdui_Image_p == null) {
            this.var_javax_microedition_lcdui_Image_p = com.xy.a.javax_microedition_lcdui_Image_a(ac.var_java_lang_String_a + "zone1");
        }
        if (this.var_javax_microedition_lcdui_Image_q == null) {
            this.var_javax_microedition_lcdui_Image_q = com.xy.a.javax_microedition_lcdui_Image_a(ac.var_java_lang_String_a + "zone2");
        }
        if (this.var_javax_microedition_lcdui_Image_r == null) {
            this.var_javax_microedition_lcdui_Image_r = com.xy.a.javax_microedition_lcdui_Image_a(ac.var_java_lang_String_a + "zone3");
        }
        if (this.var_javax_microedition_lcdui_Image_s == null) {
            this.var_javax_microedition_lcdui_Image_s = com.xy.a.javax_microedition_lcdui_Image_a(ac.var_java_lang_String_a + "zone4");
        }
    }

    private void n() {
        this.var_javax_microedition_lcdui_Image_o = null;
        this.var_javax_microedition_lcdui_Image_p = null;
        this.var_javax_microedition_lcdui_Image_q = null;
        this.var_javax_microedition_lcdui_Image_r = null;
        this.var_javax_microedition_lcdui_Image_s = null;
        if (this.var_b_h != null) {
            this.var_b_h.a();
        }
        this.var_b_h = null;
        this.var_a_h = null;
    }

    private void o() {
        int n2;
        var_javax_microedition_lcdui_Image_d = null;
        var_javax_microedition_lcdui_Image_e = null;
        var_javax_microedition_lcdui_Image_f = null;
        var_javax_microedition_lcdui_Image_g = null;
        var_javax_microedition_lcdui_Image_h = null;
        com.xy.z.var_javax_microedition_lcdui_Image_a = null;
        for (n2 = 10; n2 < 17; ++n2) {
            com.xy.x.var_javax_microedition_lcdui_Image_arr_a[n2] = null;
        }
        com.xy.x.var_javax_microedition_lcdui_Image_arr_a[0] = null;
        com.xy.x.var_javax_microedition_lcdui_Image_arr_a[1] = null;
        com.xy.x.var_javax_microedition_lcdui_Image_arr_a[2] = null;
        com.xy.x.var_javax_microedition_lcdui_Image_arr_a[7] = null;
        var_javax_microedition_lcdui_Image_j = null;
        this.N = null;
        this.x = null;
        this.M = null;
        var_javax_microedition_lcdui_Image_i = null;
        var_javax_microedition_lcdui_Image_j = null;
        for (n2 = 0; n2 < var_javax_microedition_lcdui_Image_arr_a.length; ++n2) {
            com.xy.x.var_javax_microedition_lcdui_Image_arr_a[n2] = null;
        }
        for (n2 = 0; n2 < var_com_xy_c_arr_a.length; ++n2) {
            com.xy.x.var_com_xy_c_arr_a[n2] = null;
        }
    }

    private void p() {
        for (int i2 = 0; i2 < this.var_int_arr_e.length; ++i2) {
            this.var_int_arr_e[i2] = com.xy.a.int_a(0, ac.var_int_a);
            this.var_int_arr_f[i2] = com.xy.a.int_a(0, (ac.var_int_b << 2) / 5);
            this.var_int_arr_g[i2] = com.xy.a.int_a(0, 2);
        }
    }

    private void q() {
        Object object;
        if (var_javax_microedition_lcdui_Image_i == null) {
            var_javax_microedition_lcdui_Image_i = com.xy.a.javax_microedition_lcdui_Image_a(ac.var_java_lang_String_a + "7_1");
        }
        if (ac.var_int_a == 128) {
            if (var_javax_microedition_lcdui_Image_arr_a[0] == null) {
                com.xy.x.var_javax_microedition_lcdui_Image_arr_a[0] = com.xy.a.javax_microedition_lcdui_Image_a(ac.var_java_lang_String_a + "6_0");
            }
            if (var_javax_microedition_lcdui_Image_arr_a[1] == null) {
                com.xy.x.var_javax_microedition_lcdui_Image_arr_a[1] = com.xy.a.javax_microedition_lcdui_Image_a(ac.var_java_lang_String_a + "6_1");
            }
            if (var_javax_microedition_lcdui_Image_arr_a[2] == null) {
                com.xy.x.var_javax_microedition_lcdui_Image_arr_a[2] = com.xy.a.javax_microedition_lcdui_Image_a(ac.var_java_lang_String_a + "6_2");
            }
        } else {
            switch (var_byte_d) {
                case 0: 
                case 1: {
                    if (var_javax_microedition_lcdui_Image_arr_a[0] == null) {
                        com.xy.x.var_javax_microedition_lcdui_Image_arr_a[0] = com.xy.a.javax_microedition_lcdui_Image_a(ac.var_java_lang_String_a + "0_0");
                    }
                    if (var_javax_microedition_lcdui_Image_arr_a[1] == null) {
                        com.xy.x.var_javax_microedition_lcdui_Image_arr_a[1] = com.xy.a.javax_microedition_lcdui_Image_a(ac.var_java_lang_String_a + "0_1");
                    }
                    if (var_javax_microedition_lcdui_Image_arr_a[2] != null) break;
                    com.xy.x.var_javax_microedition_lcdui_Image_arr_a[2] = com.xy.a.javax_microedition_lcdui_Image_a(ac.var_java_lang_String_a + "0_2");
                    break;
                }
                case 2: 
                case 3: {
                    if (var_javax_microedition_lcdui_Image_arr_a[0] == null) {
                        com.xy.x.var_javax_microedition_lcdui_Image_arr_a[0] = com.xy.a.javax_microedition_lcdui_Image_a(ac.var_java_lang_String_a + "1_0");
                    }
                    if (var_javax_microedition_lcdui_Image_arr_a[1] == null) {
                        com.xy.x.var_javax_microedition_lcdui_Image_arr_a[1] = com.xy.a.javax_microedition_lcdui_Image_a(ac.var_java_lang_String_a + "1_1");
                    }
                    if (var_javax_microedition_lcdui_Image_arr_a[2] != null) break;
                    com.xy.x.var_javax_microedition_lcdui_Image_arr_a[2] = com.xy.a.javax_microedition_lcdui_Image_a(ac.var_java_lang_String_a + "1_2");
                    break;
                }
                case 4: 
                case 5: {
                    if (var_javax_microedition_lcdui_Image_arr_a[0] == null) {
                        com.xy.x.var_javax_microedition_lcdui_Image_arr_a[0] = com.xy.a.javax_microedition_lcdui_Image_a(ac.var_java_lang_String_a + "2_0");
                    }
                    if (var_javax_microedition_lcdui_Image_arr_a[1] == null) {
                        com.xy.x.var_javax_microedition_lcdui_Image_arr_a[1] = com.xy.a.javax_microedition_lcdui_Image_a(ac.var_java_lang_String_a + "2_1");
                    }
                    if (var_javax_microedition_lcdui_Image_arr_a[2] != null) break;
                    com.xy.x.var_javax_microedition_lcdui_Image_arr_a[2] = com.xy.a.javax_microedition_lcdui_Image_a(ac.var_java_lang_String_a + "2_2");
                    break;
                }
                case 6: 
                case 7: {
                    if (var_javax_microedition_lcdui_Image_arr_a[0] == null) {
                        com.xy.x.var_javax_microedition_lcdui_Image_arr_a[0] = com.xy.a.javax_microedition_lcdui_Image_a(ac.var_java_lang_String_a + "3_0");
                    }
                    if (var_javax_microedition_lcdui_Image_arr_a[1] == null) {
                        com.xy.x.var_javax_microedition_lcdui_Image_arr_a[1] = com.xy.a.javax_microedition_lcdui_Image_a(ac.var_java_lang_String_a + "3_1");
                    }
                    if (var_javax_microedition_lcdui_Image_arr_a[2] != null) break;
                    com.xy.x.var_javax_microedition_lcdui_Image_arr_a[2] = com.xy.a.javax_microedition_lcdui_Image_a(ac.var_java_lang_String_a + "3_2");
                    break;
                }
                case 8: 
                case 9: {
                    if (var_javax_microedition_lcdui_Image_arr_a[0] == null) {
                        com.xy.x.var_javax_microedition_lcdui_Image_arr_a[0] = com.xy.a.javax_microedition_lcdui_Image_a(ac.var_java_lang_String_a + "4_0");
                    }
                    if (var_javax_microedition_lcdui_Image_arr_a[1] == null) {
                        com.xy.x.var_javax_microedition_lcdui_Image_arr_a[1] = com.xy.a.javax_microedition_lcdui_Image_a(ac.var_java_lang_String_a + "4_1");
                    }
                    if (var_javax_microedition_lcdui_Image_arr_a[2] != null) break;
                    com.xy.x.var_javax_microedition_lcdui_Image_arr_a[2] = com.xy.a.javax_microedition_lcdui_Image_a(ac.var_java_lang_String_a + "4_2");
                    break;
                }
                case 10: 
                case 11: {
                    if (var_javax_microedition_lcdui_Image_arr_a[0] == null) {
                        com.xy.x.var_javax_microedition_lcdui_Image_arr_a[0] = com.xy.a.javax_microedition_lcdui_Image_a(ac.var_java_lang_String_a + "5_0");
                    }
                    if (var_javax_microedition_lcdui_Image_arr_a[1] == null) {
                        com.xy.x.var_javax_microedition_lcdui_Image_arr_a[1] = com.xy.a.javax_microedition_lcdui_Image_a(ac.var_java_lang_String_a + "5_1");
                    }
                    if (var_javax_microedition_lcdui_Image_arr_a[2] != null) break;
                    com.xy.x.var_javax_microedition_lcdui_Image_arr_a[2] = com.xy.a.javax_microedition_lcdui_Image_a(ac.var_java_lang_String_a + "5_2");
                    break;
                }
                case 12: 
                case 13: 
                case 14: 
                case 15: {
                    if (var_javax_microedition_lcdui_Image_arr_a[0] == null) {
                        com.xy.x.var_javax_microedition_lcdui_Image_arr_a[0] = com.xy.a.javax_microedition_lcdui_Image_a(ac.var_java_lang_String_a + "6_0");
                    }
                    if (var_javax_microedition_lcdui_Image_arr_a[1] == null) {
                        com.xy.x.var_javax_microedition_lcdui_Image_arr_a[1] = com.xy.a.javax_microedition_lcdui_Image_a(ac.var_java_lang_String_a + "6_1");
                    }
                    if (var_javax_microedition_lcdui_Image_arr_a[2] != null) break;
                    com.xy.x.var_javax_microedition_lcdui_Image_arr_a[2] = com.xy.a.javax_microedition_lcdui_Image_a(ac.var_java_lang_String_a + "6_2");
                }
            }
        }
        if (var_javax_microedition_lcdui_Image_arr_a[3] == null) {
            com.xy.x.var_javax_microedition_lcdui_Image_arr_a[3] = com.xy.a.javax_microedition_lcdui_Image_a(ac.var_java_lang_String_a + "3");
        }
        if (var_javax_microedition_lcdui_Image_arr_a[4] == null) {
            com.xy.x.var_javax_microedition_lcdui_Image_arr_a[4] = com.xy.a.javax_microedition_lcdui_Image_a(ac.var_java_lang_String_a + "4");
        }
        if (var_javax_microedition_lcdui_Image_arr_a[5] == null) {
            com.xy.x.var_javax_microedition_lcdui_Image_arr_a[5] = com.xy.a.javax_microedition_lcdui_Image_a(ac.var_java_lang_String_a + "5");
        }
        if (ac.var_int_a == 128 || ac.var_int_a == 176 || ac.var_int_a == 208) {
            if (var_javax_microedition_lcdui_Image_arr_a[6] == null) {
                com.xy.x.var_javax_microedition_lcdui_Image_arr_a[6] = com.xy.a.javax_microedition_lcdui_Image_a(ac.var_java_lang_String_a + "6");
            }
        } else if (ac.var_int_a == 240 || ac.var_int_a == 320 || ac.var_int_a == 360) {
            object = this;
            if (((x)object).var_b_c != null) {
                ((x)object).var_b_c.a();
                ((x)object).var_b_c = null;
            }
            ((x)object).var_b_c = new b();
            Object[] objectArray = new int[]{};
            ((x)object).var_b_c.a(ac.var_java_lang_String_a + "flag.dat", null, (int[])objectArray);
            Image[] imageArray = new Image[1];
            objectArray = imageArray;
            imageArray[0] = com.xy.a.javax_microedition_lcdui_Image_a(ac.var_java_lang_String_a + "6");
            ((x)object).var_b_c.a(0, (Image)objectArray[0]);
            var_a_a = new a(((x)object).var_b_c);
        }
        com.xy.x.var_javax_microedition_lcdui_Image_arr_a[7] = null;
        if (ac.var_int_a == 128) {
            com.xy.x.var_javax_microedition_lcdui_Image_arr_a[7] = com.xy.a.javax_microedition_lcdui_Image_a(ac.var_java_lang_String_a + "7a");
        } else {
            switch (var_byte_d) {
                case 0: 
                case 1: 
                case 2: 
                case 3: {
                    com.xy.x.var_javax_microedition_lcdui_Image_arr_a[7] = com.xy.a.javax_microedition_lcdui_Image_a(ac.var_java_lang_String_a + "7b");
                    break;
                }
                case 10: 
                case 11: {
                    com.xy.x.var_javax_microedition_lcdui_Image_arr_a[7] = com.xy.a.javax_microedition_lcdui_Image_a(ac.var_java_lang_String_a + "7c");
                    break;
                }
                case 12: 
                case 13: {
                    com.xy.x.var_javax_microedition_lcdui_Image_arr_a[7] = com.xy.a.javax_microedition_lcdui_Image_a(ac.var_java_lang_String_a + "7d");
                    break;
                }
                case 14: 
                case 15: {
                    com.xy.x.var_javax_microedition_lcdui_Image_arr_a[7] = com.xy.a.javax_microedition_lcdui_Image_a(ac.var_java_lang_String_a + "7e");
                    break;
                }
                default: {
                    com.xy.x.var_javax_microedition_lcdui_Image_arr_a[7] = com.xy.a.javax_microedition_lcdui_Image_a(ac.var_java_lang_String_a + "7a");
                }
            }
        }
        if (var_javax_microedition_lcdui_Image_arr_a[8] == null) {
            com.xy.x.var_javax_microedition_lcdui_Image_arr_a[8] = com.xy.a.javax_microedition_lcdui_Image_a(ac.var_java_lang_String_a + "8");
        }
        if (var_javax_microedition_lcdui_Image_arr_a[9] == null) {
            com.xy.x.var_javax_microedition_lcdui_Image_arr_a[9] = com.xy.a.javax_microedition_lcdui_Image_a(ac.var_java_lang_String_a + "9");
        }
        if (var_javax_microedition_lcdui_Image_j == null) {
            switch (var_byte_d) {
                case 0: 
                case 1: 
                case 2: 
                case 3: {
                    var_javax_microedition_lcdui_Image_j = com.xy.a.javax_microedition_lcdui_Image_a(ac.var_java_lang_String_a + "7bb");
                    break;
                }
                case 10: 
                case 11: {
                    var_javax_microedition_lcdui_Image_j = com.xy.a.javax_microedition_lcdui_Image_a(ac.var_java_lang_String_a + "7cc");
                    break;
                }
                case 12: 
                case 13: {
                    var_javax_microedition_lcdui_Image_j = com.xy.a.javax_microedition_lcdui_Image_a(ac.var_java_lang_String_a + "7dd");
                    break;
                }
                case 14: 
                case 15: {
                    var_javax_microedition_lcdui_Image_j = com.xy.a.javax_microedition_lcdui_Image_a(ac.var_java_lang_String_a + "7ee");
                    break;
                }
                default: {
                    var_javax_microedition_lcdui_Image_j = com.xy.a.javax_microedition_lcdui_Image_a(ac.var_java_lang_String_a + "7aa");
                }
            }
        }
        switch (var_byte_d) {
            case 0: 
            case 1: {
                com.xy.x.var_javax_microedition_lcdui_Image_arr_a[10] = null;
                com.xy.x.var_javax_microedition_lcdui_Image_arr_a[10] = com.xy.a.javax_microedition_lcdui_Image_a(ac.var_java_lang_String_a + "e0");
                break;
            }
            case 2: 
            case 3: {
                com.xy.x.var_javax_microedition_lcdui_Image_arr_a[11] = null;
                if (ac.var_int_a == 128) {
                    com.xy.x.var_javax_microedition_lcdui_Image_arr_a[11] = com.xy.a.javax_microedition_lcdui_Image_a(ac.var_java_lang_String_a + "e0");
                    break;
                }
                com.xy.x.var_javax_microedition_lcdui_Image_arr_a[11] = com.xy.a.javax_microedition_lcdui_Image_a(ac.var_java_lang_String_a + "e1");
                break;
            }
            case 4: 
            case 5: {
                com.xy.x.var_javax_microedition_lcdui_Image_arr_a[12] = null;
                com.xy.x.var_javax_microedition_lcdui_Image_arr_a[12] = com.xy.a.javax_microedition_lcdui_Image_a(ac.var_java_lang_String_a + "e2");
                break;
            }
            case 6: 
            case 7: {
                com.xy.x.var_javax_microedition_lcdui_Image_arr_a[13] = null;
                com.xy.x.var_javax_microedition_lcdui_Image_arr_a[13] = com.xy.a.javax_microedition_lcdui_Image_a(ac.var_java_lang_String_a + "e3");
                break;
            }
            case 8: 
            case 9: {
                com.xy.x.var_javax_microedition_lcdui_Image_arr_a[14] = null;
                com.xy.x.var_javax_microedition_lcdui_Image_arr_a[14] = com.xy.a.javax_microedition_lcdui_Image_a(ac.var_java_lang_String_a + "e4");
                break;
            }
            case 10: 
            case 11: {
                com.xy.x.var_javax_microedition_lcdui_Image_arr_a[15] = null;
                com.xy.x.var_javax_microedition_lcdui_Image_arr_a[15] = com.xy.a.javax_microedition_lcdui_Image_a(ac.var_java_lang_String_a + "e5");
                break;
            }
            case 12: 
            case 13: {
                com.xy.x.var_javax_microedition_lcdui_Image_arr_a[16] = null;
                com.xy.x.var_javax_microedition_lcdui_Image_arr_a[16] = com.xy.a.javax_microedition_lcdui_Image_a(ac.var_java_lang_String_a + "e6");
                break;
            }
            case 14: 
            case 15: {
                com.xy.x.var_javax_microedition_lcdui_Image_arr_a[11] = null;
                com.xy.x.var_javax_microedition_lcdui_Image_arr_a[11] = ac.var_int_a == 128 ? com.xy.a.javax_microedition_lcdui_Image_a(ac.var_java_lang_String_a + "e0") : com.xy.a.javax_microedition_lcdui_Image_a(ac.var_java_lang_String_a + "e1");
            }
        }
        com.xy.x.var_javax_microedition_lcdui_Image_arr_a[17] = null;
        if (var_javax_microedition_lcdui_Image_arr_a[17] == null && var_byte_d % 2 == 0 && ac.var_int_a != 128) {
            com.xy.x.var_javax_microedition_lcdui_Image_arr_a[17] = com.xy.a.javax_microedition_lcdui_Image_a(ac.var_java_lang_String_a + "flower");
        }
        if (var_javax_microedition_lcdui_Image_arr_a[18] == null) {
            com.xy.x.var_javax_microedition_lcdui_Image_arr_a[18] = com.xy.a.javax_microedition_lcdui_Image_a(ac.var_java_lang_String_a + "warn");
        }
        object = ac.var_java_lang_String_a + "enemy_" + var_byte_d + ".bin";
        object = new DataInputStream(object.getClass().getResourceAsStream((String)object));
        try {
            int n2;
            int n3 = ((DataInputStream)object).readInt();
            for (n2 = 0; n2 < var_com_xy_c_arr_a.length; ++n2) {
                com.xy.x.var_com_xy_c_arr_a[n2] = null;
            }
            for (n2 = 0; n2 < n3; ++n2) {
                c c2;
                short s2 = ((DataInputStream)object).readShort();
                short s3 = ((DataInputStream)object).readShort();
                byte by = ((DataInputStream)object).readByte();
                short s4 = ((DataInputStream)object).readShort();
                com.xy.x.var_com_xy_c_arr_a[n2] = c2 = new c(s2, s3, by, s4, var_javax_microedition_lcdui_Image_arr_a[by]);
            }
            ((DataInputStream)object).close();
            return;
        }
        catch (IOException iOException) {
            IOException iOException2 = iOException;
            iOException.printStackTrace();
            return;
        }
    }

    private static c com_xy_c_a(int n2) {
        for (int i2 = 0; i2 < var_com_xy_c_arr_a.length; ++i2) {
            if (var_com_xy_c_arr_a[i2] == null || com.xy.x.var_com_xy_c_arr_a[i2].var_short_c != n2) continue;
            return var_com_xy_c_arr_a[i2];
        }
        return null;
    }

    public static int[][] int_arr_arr_a() {
        int[][] nArray = new int[2][2];
        nArray[0][0] = -1;
        nArray[0][1] = -1;
        nArray[1][0] = -1;
        nArray[1][1] = -1;
        if (var_com_xy_c_a != null) {
            for (int i2 = 0; i2 < var_com_xy_c_arr_a.length; ++i2) {
                if (var_com_xy_c_arr_a[i2] == null || com.xy.x.var_com_xy_c_arr_a[i2].var_short_b >= com.xy.x.var_com_xy_c_a.var_short_b) continue;
                if (nArray[0][0] == -1 && nArray[0][1] == -1) {
                    nArray[0][0] = com.xy.x.var_com_xy_c_arr_a[i2].var_short_a + 4;
                    nArray[0][1] = com.xy.x.var_com_xy_c_arr_a[i2].var_short_b - (ac.var_short_arr_arr_b[16][1] << 7) / ac.var_int_b;
                    continue;
                }
                if (nArray[1][0] != -1 || nArray[1][1] != -1) continue;
                nArray[1][0] = com.xy.x.var_com_xy_c_arr_a[i2].var_short_a + 4;
                nArray[1][1] = com.xy.x.var_com_xy_c_arr_a[i2].var_short_b - (ac.var_short_arr_arr_b[16][1] << 7) / ac.var_int_b;
            }
            return nArray;
        }
        return null;
    }

    private static void r() {
        if (var_short_a == 0 && com.xy.e.var_byte_arr_a[8] == 1) {
            var_short_a = (short)(var_short_a | 1);
        }
        if (var_short_a == 1 && com.xy.e.var_byte_arr_a[9] == 1) {
            var_short_a = (short)(var_short_a | 2);
        }
        if (var_short_a == 3 && com.xy.e.var_byte_arr_a[3] == 1) {
            var_short_a = (short)(var_short_a | 4);
        }
        if (var_short_a == 7 && com.xy.e.var_byte_arr_a[0] == 1) {
            var_short_a = (short)(var_short_a | 8);
        }
        if (var_short_a == 15 && com.xy.e.var_byte_arr_a[8] == 1) {
            var_short_a = (short)(var_short_a | 0x10);
        }
        if (var_short_a == 31 && com.xy.e.var_byte_arr_a[3] == 1) {
            var_short_a = (short)(var_short_a | 0x20);
        }
        if (var_short_a == 63 && com.xy.e.var_byte_arr_a[0] == 1) {
            var_short_a = (short)(var_short_a | 0x40);
        }
        if (var_short_a == 127) {
            for (int i2 = 0; i2 < ac.var_byte_arr_d.length - 3; ++i2) {
                if (ac.var_byte_arr_d[i2] == -1) continue;
                ac.var_byte_arr_d[i2] = 2;
            }
            ac.var_boolean_a = true;
        }
        if (var_short_a == 127 && com.xy.e.var_byte_arr_a[7] == 1) {
            var_short_a = (short)(var_short_a | 0x80);
        }
        if (var_short_a == 255 && com.xy.e.var_byte_arr_a[9] == 1) {
            var_short_a = (short)(var_short_a | 0x100);
        }
        if (var_short_a == 511 && com.xy.e.var_byte_arr_a[11] == 1) {
            var_short_a = (short)(var_short_a | 0x200);
        }
        if (var_short_a == 1023 && com.xy.e.var_byte_arr_a[4] == 1) {
            var_short_a = (short)(var_short_a | 0x400);
        }
    }

    private void s() {
        if (++var_int_m == 1) {
            this.var_byte_j = 0;
        }
        com.xy.a.void_a(-1, 3);
        this.R();
        if (this.var_boolean_i) {
            int n2;
            if (com.xy.e.var_byte_arr_a[2] == 1) {
                for (n2 = this.var_byte_j; n2 > 0; --n2) {
                    if (ac.var_byte_arr_d[n2 - 1 << 1] == -1) continue;
                    this.var_byte_j = (byte)(n2 - 1);
                    break;
                }
            }
            if (com.xy.e.var_byte_arr_a[3] == 1) {
                for (n2 = this.var_byte_j; n2 < ac.var_int_arr_b.length / 2 - 1; ++n2) {
                    if (ac.var_byte_arr_d[n2 + 1 << 1] == -1) continue;
                    this.var_byte_j = (byte)(n2 + 1);
                    break;
                }
            }
            if (com.xy.e.var_byte_arr_a[5] == 1) {
                com.xy.x.a((byte)9, true);
            }
        }
        this.var_com_xy_h_a.a(ac.var_int_arr_a[13], -1);
    }

    private void t() {
        if (++var_int_m == 1) {
            this.var_byte_e = this.var_byte_f = 0;
            if (this.v == null) {
                this.v = com.xy.a.javax_microedition_lcdui_Image_a(ac.var_java_lang_String_a + "p3");
            }
            if (this.var_a_d == null) {
                this.g();
            }
            this.var_a_d.a(2);
            this.var_a_d.a(false);
            this.var_a_d.c(12);
        }
        com.xy.a.void_a(0, 3);
        this.R();
        if (this.var_boolean_i) {
            int n2;
            if (com.xy.e.var_byte_arr_a[0] == 1) {
                for (n2 = this.var_byte_f - 1; n2 >= 0; --n2) {
                    if (ac.var_byte_arr_f[n2] != 1) continue;
                    this.var_byte_e = this.var_byte_f = (byte)n2;
                    break;
                }
            }
            if (com.xy.e.var_byte_arr_a[1] == 1) {
                for (n2 = this.var_byte_f + 1; n2 < ac.var_byte_arr_f.length; ++n2) {
                    if (n2 >= ac.var_byte_arr_f.length || ac.var_byte_arr_f[n2] != 1) continue;
                    this.var_byte_e = this.var_byte_f = (byte)n2;
                    break;
                }
            }
            if (com.xy.e.var_byte_arr_a[4] == 1 || com.xy.e.var_byte_arr_a[6] == 1) {
                com.xy.q.var_javax_microedition_lcdui_Image_a = null;
                com.xy.q.var_javax_microedition_lcdui_Image_a = com.xy.a.javax_microedition_lcdui_Image_a(ac.var_java_lang_String_a + "c" + this.var_byte_f);
                com.xy.q.var_short_a = this.var_byte_f;
                var_byte_d = 0;
                com.xy.x.a((byte)11, true);
            }
            if (com.xy.e.var_byte_arr_a[5] == 1) {
                com.xy.x.a((byte)9, true);
            }
        }
        this.var_com_xy_h_a.a(ac.var_int_arr_a[13], -1);
    }

    private void u() {
        com.xy.a.void_a(0, 3);
        if (++var_int_m == 1) {
            this.v = null;
            if (this.var_b_g != null) {
                this.var_b_g.a();
                this.var_b_g = null;
            }
            this.var_a_g = null;
            if (this.var_b_a != null) {
                this.var_b_a.a();
                this.var_b_a = null;
            }
            var_a_b = null;
            this.o();
            com.xy.q.var_short_f = (short)-1;
            this.w();
            this.z = null;
            this.A = null;
            this.m();
            this.var_byte_e = this.var_byte_f = 0;
            if (var_byte_b == 21 || var_byte_b == 35 || var_byte_b == 36 || var_byte_b == 45 || var_byte_b == 56 || var_byte_b == 84 || var_byte_b == 85) {
                for (int i2 = var_byte_d + 1; i2 < ac.var_byte_arr_d.length; ++i2) {
                    if (ac.var_byte_arr_d[i2] == -1 || ac.var_byte_arr_d[i2] <= 0) continue;
                    this.var_byte_e = this.var_byte_f = (byte)i2;
                    break;
                }
            }
            System.gc();
        } else {
            int n2;
            if (com.xy.e.var_byte_arr_a[0] == 1) {
                for (n2 = this.var_byte_f - 2; n2 >= 0; n2 -= 2) {
                    if (this.var_byte_f - 2 < 0 || ac.var_byte_arr_d[n2] == -1 || ac.var_byte_arr_d[n2] <= 0) continue;
                    this.var_byte_e = this.var_byte_f = (byte)n2;
                    break;
                }
            }
            if (com.xy.e.var_byte_arr_a[1] == 1) {
                for (n2 = this.var_byte_f + 2; n2 < ac.var_byte_arr_d.length; n2 += 2) {
                    if (this.var_byte_f + 2 >= ac.var_byte_arr_d.length || ac.var_byte_arr_d[n2] == -1 || ac.var_byte_arr_d[n2] <= 0) continue;
                    this.var_byte_e = this.var_byte_f = (byte)n2;
                    break;
                }
            }
            if (com.xy.e.var_byte_arr_a[2] == 1) {
                for (n2 = this.var_byte_f - 1; n2 >= 0; --n2) {
                    if (this.var_byte_f - 1 < 0 || ac.var_byte_arr_d[n2] == -1 || ac.var_byte_arr_d[n2] <= 0) continue;
                    this.var_byte_e = this.var_byte_f = (byte)n2;
                    break;
                }
            }
            if (com.xy.e.var_byte_arr_a[3] == 1) {
                for (n2 = this.var_byte_f + 1; n2 < ac.var_byte_arr_d.length; ++n2) {
                    if (this.var_byte_f + 1 >= ac.var_byte_arr_d.length || ac.var_byte_arr_d[n2] == -1 || ac.var_byte_arr_d[n2] <= 0) continue;
                    this.var_byte_e = this.var_byte_f = (byte)n2;
                    break;
                }
            }
            if (com.xy.e.var_byte_arr_a[4] == 1 || com.xy.e.var_byte_arr_a[6] == 1) {
                var_byte_d = this.var_byte_f;
                if (com.xy.x.int_a() == 1 && var_byte_d == ac.var_byte_arr_d.length - 2) {
                    com.xy.x.a((byte)46, true);
                } else if (var_byte_d % 2 == 0) {
                    com.xy.x.a((byte)12, true);
                } else {
                    var_boolean_e = false;
                    com.xy.x.a((byte)13, true);
                }
            }
            if (com.xy.e.var_byte_arr_a[5] == 1) {
                com.xy.x.a((byte)10, true);
            }
        }
        this.var_com_xy_h_a.a(ac.var_int_arr_a[13], -1);
    }

    private void v() {
        if (com.xy.q.var_short_h == 12) {
            this.var_com_xy_h_a.a(ac.var_int_arr_a[21], 1);
            return;
        }
        if (com.xy.q.x > 0 && ac.var_int_arr_a[20] != -1) {
            this.var_com_xy_h_a.a(ac.var_int_arr_a[20], -1);
            return;
        }
        switch (var_byte_d) {
            case 0: 
            case 1: {
                this.var_com_xy_h_a.a(ac.var_int_arr_a[0], -1);
                return;
            }
            case 2: 
            case 3: {
                this.var_com_xy_h_a.a(ac.var_int_arr_a[1], -1);
                return;
            }
            case 4: 
            case 5: {
                this.var_com_xy_h_a.a(ac.var_int_arr_a[2], -1);
                return;
            }
            case 6: 
            case 7: {
                this.var_com_xy_h_a.a(ac.var_int_arr_a[3], -1);
                return;
            }
            case 8: 
            case 9: {
                this.var_com_xy_h_a.a(ac.var_int_arr_a[4], -1);
                return;
            }
            case 10: 
            case 11: {
                this.var_com_xy_h_a.a(ac.var_int_arr_a[5], -1);
                return;
            }
            case 12: 
            case 13: {
                this.var_com_xy_h_a.a(ac.var_int_arr_a[6], -1);
                return;
            }
            case 14: 
            case 15: {
                this.var_com_xy_h_a.a(ac.var_int_arr_a[7], -1);
            }
        }
    }

    private void w() {
        if (this.var_com_xy_s_a != null) {
            s s2 = this.var_com_xy_s_a;
            System.out.println("release boss  0 ");
            for (int i2 = 0; i2 < s2.var_javax_microedition_lcdui_Image_arr_a.length; ++i2) {
                s2.var_javax_microedition_lcdui_Image_arr_a[i2] = null;
            }
            s2.var_b_a.a();
            s2.var_b_a = null;
            s2.var_a_a = null;
            this.var_com_xy_s_a = null;
        }
        if (this.var_com_xy_r_a != null) {
            this.var_com_xy_r_a.e();
            this.var_com_xy_r_a = null;
        }
        if (this.var_com_xy_p_a != null) {
            this.var_com_xy_p_a.e();
            this.var_com_xy_p_a = null;
        }
        if (this.var_com_xy_o_a != null) {
            this.var_com_xy_o_a.e();
            this.var_com_xy_o_a = null;
        }
        if (this.var_com_xy_m_a != null) {
            this.var_com_xy_m_a.e();
            this.var_com_xy_m_a = null;
        }
        if (this.var_com_xy_w_a != null) {
            this.var_com_xy_w_a.e();
            this.var_com_xy_w_a = null;
        }
        if (this.var_com_xy_v_a != null) {
            this.var_com_xy_v_a.e();
            this.var_com_xy_v_a = null;
        }
        if (this.var_com_xy_u_a != null) {
            this.var_com_xy_u_a.e();
            this.var_com_xy_u_a = null;
        }
    }

    private void x() {
        this.R();
        if (++var_int_m == 1) {
            com.xy.a.b();
            return;
        }
        if (this.var_boolean_i) {
            if (com.xy.e.var_byte_arr_a[0] == 1) {
                com.xy.a.c();
            }
            if (com.xy.e.var_byte_arr_a[1] == 1) {
                com.xy.a.d();
            }
            if (com.xy.a.boolean_a()) {
                com.xy.a.void_a(0, 3);
                if (com.xy.e.var_byte_arr_a[6] == 1) {
                    com.xy.x.a((byte)55, true);
                }
            } else {
                com.xy.a.void_a(-1, 3);
            }
            if (com.xy.e.var_byte_arr_a[5] == 1) {
                com.xy.x.a((byte)32, true);
            }
        }
    }

    private void y() {
        com.xy.a.void_a(-1, -1);
        this.var_int_n = 0;
        if (++var_int_m == 1) {
            com.xy.a.b();
            com.xy.n.a("buy game 0", ac.var_java_lang_String_g);
            return;
        }
        if (var_int_m == 2) {
            com.xy.e.b();
            com.xy.n.void_a();
            return;
        }
        if (com.xy.n.int_a() == 0) {
            com.xy.x.a((byte)58, true);
            return;
        }
        if (com.xy.n.int_a() == 1) {
            ac.i[0] = 1;
            this.V();
        }
    }

    private void z() {
        com.xy.a.void_a(-1, -1);
        this.var_int_n = 0;
        if (++var_int_m == 1) {
            com.xy.a.b();
            com.xy.n.a("buy game 1", ac.var_java_lang_String_g);
            return;
        }
        if (var_int_m == 2) {
            com.xy.e.b();
            com.xy.n.void_a();
            return;
        }
        if (com.xy.n.int_a() == 0) {
            com.xy.x.a((byte)58, true);
            return;
        }
        if (com.xy.n.int_a() == 1) {
            com.xy.x.a((byte)56, true);
        }
    }

    private void A() {
        com.xy.a.void_a(-1, -1);
        this.var_int_n = 0;
        if (++var_int_m == 1) {
            com.xy.a.b();
            com.xy.n.a("revive", ac.var_java_lang_String_g);
            return;
        }
        if (var_int_m == 2) {
            com.xy.e.b();
            com.xy.n.void_a();
            return;
        }
        if (com.xy.n.int_a() == 0) {
            com.xy.x.a((byte)58, true);
            return;
        }
        if (com.xy.n.int_a() == 1) {
            com.xy.x.a((byte)57, true);
        }
    }

    private void B() {
        com.xy.a.void_a(0, -1);
        this.var_int_n = 0;
        if (++var_int_m == 1) {
            com.xy.a.b();
            ac.i[0] = 1;
            ac.i[1] = 1;
            this.V();
        }
    }

    private void C() {
        com.xy.a.void_a(0, -1);
        this.var_int_n = 0;
        if (++var_int_m == 1) {
            com.xy.a.b();
            return;
        }
        if (com.xy.e.var_byte_arr_a[6] == 1) {
            com.xy.q.var_short_f = (short)(com.xy.q.var_short_f - 1);
            if (var_byte_d % 2 == 0) {
                if (com.xy.q.var_short_f < -2) {
                    com.xy.q.var_short_f = (short)-2;
                }
            } else if (com.xy.q.var_short_f < -3) {
                com.xy.q.var_short_f = (short)-3;
            }
            var_boolean_e = true;
            com.xy.q.var_short_e = (short)3;
            com.xy.x.a((byte)13, true);
        }
    }

    private void D() {
        com.xy.a.void_a(0, -1);
        this.var_int_n = 0;
        if (++var_int_m == 1) {
            com.xy.a.b();
            return;
        }
        if (com.xy.e.var_byte_arr_a[6] == 1) {
            switch (this.var_int_k) {
                case 0: {
                    com.xy.x.a((byte)8, true);
                    return;
                }
                case 1: {
                    com.xy.x.a((byte)8, true);
                    return;
                }
                case 2: {
                    com.xy.x.a((byte)8, true);
                }
            }
        }
    }

    private void E() {
        if (++var_int_m == 1) {
            this.var_byte_e = this.var_byte_f = 0;
        }
        com.xy.a.void_a(0, 3);
        this.R();
        if (this.var_boolean_i) {
            this.void_a(ac.var_java_lang_String_arr_d.length);
            if (com.xy.e.var_byte_arr_a[4] == 1 || com.xy.e.var_byte_arr_a[6] == 1) {
                switch (this.var_byte_f) {
                    case 0: {
                        com.xy.x.a(var_byte_h, false);
                        break;
                    }
                    case 1: {
                        com.xy.q.void_a();
                        var_boolean_e = false;
                        com.xy.x.a((byte)13, true);
                        break;
                    }
                    case 2: {
                        if (++com.xy.h.var_int_a > 3) {
                            com.xy.h.var_int_a = 0;
                        }
                        com.xy.x.b();
                        break;
                    }
                    case 3: {
                        ac.h[0] = (byte)((ac.h[0] + 1) % 2);
                        com.xy.x.b();
                        break;
                    }
                    case 4: {
                        this.var_byte_i = 1;
                        com.xy.x.a((byte)27, true);
                        break;
                    }
                    case 5: {
                        com.xy.x.a((byte)31, true);
                    }
                }
            } else if (com.xy.e.var_byte_arr_a[5] == 1) {
                com.xy.x.a(var_byte_h, false);
            }
        }
        com.xy.h.b();
    }

    private void F() {
        if (++var_int_m == 1) {
            this.var_byte_e = this.var_byte_f = 1;
        }
        com.xy.a.void_a(0, 3);
        this.R();
        if (this.var_boolean_i) {
            this.void_a(2);
            if (com.xy.e.var_byte_arr_a[4] == 1 || com.xy.e.var_byte_arr_a[6] == 1) {
                switch (this.var_byte_f) {
                    case 0: {
                        com.xy.x.a((byte)9, true);
                        break;
                    }
                    case 1: {
                        com.xy.x.a((byte)16, true);
                    }
                }
            }
            if (com.xy.e.var_byte_arr_a[5] == 1) {
                com.xy.x.a((byte)16, true);
            }
        }
    }

    private void G() {
        x x2;
        if (++var_int_m == 1) {
            this.var_int_p = 0;
            com.xy.q.s = com.xy.q.r - (com.xy.q.q - com.xy.q.p) * 100;
            if (com.xy.q.s < 0) {
                com.xy.q.s = 0;
            }
            if ((com.xy.q.t = com.xy.q.m + com.xy.q.var_short_d * 100 + com.xy.q.s) > ac.var_int_arr_b[var_byte_d]) {
                ac.var_int_arr_b[com.xy.x.var_byte_d] = com.xy.q.t;
            }
            com.xy.q.n = 0;
            for (int i2 = 0; i2 < ac.var_int_arr_b.length; ++i2) {
                com.xy.q.n += ac.var_int_arr_b[i2];
            }
            this.T();
            if (com.xy.q.var_short_d >= 50) {
                ac.var_byte_arr_d[com.xy.x.var_byte_d] = 2;
            }
            x2 = this;
            int n2 = var_byte_d + 1;
            while (n2 < ac.var_byte_arr_d.length) {
                if (n2 >= ac.var_byte_arr_d.length) continue;
                if (ac.var_byte_arr_d[n2] == -1) {
                    ++n2;
                    continue;
                }
                if (ac.var_byte_arr_d[n2] != 0) break;
                ac.var_byte_arr_d[n2] = 1;
                break;
            }
            x2.U();
        } else {
            ++this.var_int_p;
            if (com.xy.e.var_byte_arr_a[4] == 1) {
                com.xy.x.a((byte)21, true);
            }
        }
        x2 = this;
        switch (com.xy.q.var_short_a) {
            case 0: {
                x2.var_com_xy_h_a.a(ac.var_int_arr_a[16], 1);
                return;
            }
            case 1: {
                x2.var_com_xy_h_a.a(ac.var_int_arr_a[17], 1);
                return;
            }
            case 2: {
                x2.var_com_xy_h_a.a(ac.var_int_arr_a[18], 1);
                return;
            }
            case 3: {
                x2.var_com_xy_h_a.a(ac.var_int_arr_a[19], 1);
            }
        }
    }

    private void H() {
        com.xy.a.void_a(-1, 1);
        var_byte_h = (byte)18;
        if (++var_int_m > 20) {
            this.var_boolean_h = false;
        }
        if (var_boolean_b) {
            if (++var_int_l > 24) {
                var_boolean_b = false;
            }
            var_int_a = com.xy.a.int_a(1, 3);
            var_int_b = com.xy.a.int_a(1, 3);
            if (com.xy.a.int_a(0, 1) == 0) {
                var_int_a = -var_int_a;
            }
            if (com.xy.a.int_a(0, 1) == 0) {
                var_int_b = -var_int_b;
            }
        } else {
            var_int_a = 0;
            var_int_b = 0;
        }
        if (var_int_m != 1) {
            if (var_boolean_d) {
                ++this.var_int_q;
            }
            if (this.var_int_q > 20) {
                com.xy.x.a((byte)17, true);
            }
            if (var_int_c % 16 == 0) {
                --com.xy.q.p;
            }
            if (com.xy.q.p <= 0) {
                com.xy.x.a((byte)19, true);
                com.xy.q.p = 0;
                com.xy.q.var_int_h = 0;
                com.xy.q.var_short_g = (short)12;
            }
            com.xy.q.b();
            com.xy.x.X();
            switch (var_byte_d) {
                case 1: {
                    this.var_com_xy_s_a.a();
                    break;
                }
                case 3: {
                    this.var_com_xy_r_a.void_a();
                    break;
                }
                case 5: {
                    this.var_com_xy_p_a.void_a();
                    break;
                }
                case 7: {
                    this.var_com_xy_o_a.void_a();
                    break;
                }
                case 9: {
                    this.var_com_xy_m_a.void_a();
                    break;
                }
                case 11: {
                    this.var_com_xy_w_a.void_a();
                    break;
                }
                case 13: {
                    this.var_com_xy_v_a.void_a();
                    break;
                }
                case 15: {
                    this.var_com_xy_u_a.void_a();
                }
            }
            if (com.xy.e.var_byte_arr_a[5] == 1) {
                com.xy.x.a((byte)16, true);
            }
        }
        com.xy.x.S();
        this.var_com_xy_h_a.a(ac.var_int_arr_a[9], -1);
    }

    private void I() {
        if (++var_int_m != 1) {
            com.xy.q.b();
            this.v();
        }
    }

    private void J() {
        if (++var_int_m == 1) {
            if (var_a_c != null) {
                var_a_c.b(0);
            }
        } else if (var_a_c.boolean_a() || com.xy.q.p <= 0 && (com.xy.e.var_byte_arr_a[4] == 1 || com.xy.e.var_byte_arr_a[6] == 1)) {
            if (com.xy.q.var_short_e > 0) {
                var_boolean_e = false;
                com.xy.x.a((byte)13, true);
            } else {
                this.var_int_k = 1;
                com.xy.x.a((byte)32, true);
            }
        }
        com.xy.a.void_a(0, -1);
    }

    private void K() {
        if (++var_int_m == 1) {
            this.var_byte_e = this.var_byte_f = 0;
        }
        com.xy.a.void_a(0, -1);
        this.R();
        if (this.var_boolean_i) {
            this.void_a(2);
            if (com.xy.e.var_byte_arr_a[4] == 1 || com.xy.e.var_byte_arr_a[6] == 1) {
                switch (this.var_byte_f) {
                    case 0: {
                        com.xy.q.void_a();
                        var_boolean_e = false;
                        com.xy.x.a((byte)13, true);
                        return;
                    }
                    case 1: {
                        com.xy.x.a((byte)9, true);
                    }
                }
            }
        }
    }

    private void L() {
        com.xy.a.void_a(0, -1);
        this.R();
        if (++var_int_m == 1) {
            com.xy.q.o = com.xy.q.r;
        }
        if (this.var_boolean_i) {
            if (com.xy.q.o > com.xy.q.s) {
                com.xy.q.o -= 100;
            }
            if (com.xy.q.var_short_c < com.xy.q.var_short_d) {
                com.xy.q.var_short_c = (short)(com.xy.q.var_short_c + 1);
            }
            if (com.xy.q.o == com.xy.q.s && com.xy.q.var_short_c == com.xy.q.var_short_d) {
                if (com.xy.e.var_byte_arr_a[4] == 1 || com.xy.e.var_byte_arr_a[6] == 1) {
                    if (var_byte_d == 0 && ac.var_byte_arr_g[4] == 0) {
                        ac.var_byte_arr_g[4] = 1;
                        com.xy.x.b();
                        com.xy.x.a((byte)45, true);
                        return;
                    }
                    if (var_byte_d == 1 && ac.var_byte_arr_f[1] == 0) {
                        com.xy.x.a((byte)35, true);
                        ac.var_byte_arr_f[1] = 1;
                        return;
                    }
                    if (var_byte_d == 7 && ac.var_byte_arr_f[2] == 0) {
                        com.xy.x.a((byte)35, true);
                        ac.var_byte_arr_f[2] = 1;
                        return;
                    }
                    if (var_byte_d == 13 && ac.var_byte_arr_f[3] == 0) {
                        com.xy.x.a((byte)35, true);
                        ac.var_byte_arr_f[3] = 1;
                        return;
                    }
                    this.M();
                    return;
                }
            } else if (com.xy.e.var_byte_arr_a[4] == 1 || com.xy.e.var_byte_arr_a[6] == 1) {
                com.xy.q.o = com.xy.q.s;
                com.xy.q.var_short_c = com.xy.q.var_short_d;
            }
        }
    }

    private void M() {
        x x2 = this;
        if (var_byte_d == 15) {
            com.xy.x.a((byte)37, true);
            return;
        }
        x2.O();
    }

    private void N() {
        com.xy.a.void_a(0, -1);
        if (++var_int_m == 1) {
            this.j();
            this.var_a_g.a(false);
            switch (var_byte_d) {
                case 1: {
                    ac.var_byte_arr_f[1] = 1;
                    this.var_a_g.a(1);
                    this.var_a_g.b(0);
                    break;
                }
                case 7: {
                    ac.var_byte_arr_f[2] = 1;
                    this.var_a_g.a(2);
                    this.var_a_g.b(0);
                    break;
                }
                case 13: {
                    ac.var_byte_arr_f[3] = 1;
                    this.var_a_g.a(3);
                    this.var_a_g.b(0);
                }
            }
            this.U();
            return;
        }
        if (this.var_a_g.boolean_a() && (com.xy.e.var_byte_arr_a[4] == 1 || com.xy.e.var_byte_arr_a[6] == 1)) {
            this.M();
        }
    }

    private void O() {
        if (ac.var_byte_arr_e[0] == 0) {
            System.out.println(" haveEnoughLeaf() " + com.xy.x.int_a());
            if (com.xy.x.int_a() == 2) {
                com.xy.x.a((byte)36, true);
                ac.var_byte_arr_e[0] = 1;
                return;
            }
            com.xy.x.a((byte)11, true);
            return;
        }
        com.xy.x.a((byte)11, true);
    }

    private static int int_a() {
        int n2;
        for (n2 = 0; n2 < ac.var_byte_arr_d.length - 2; ++n2) {
            if (ac.var_byte_arr_d[n2] != 0) continue;
            return 0;
        }
        for (n2 = 0; n2 < ac.var_byte_arr_d.length - 2; ++n2) {
            if (ac.var_byte_arr_d[n2] != 1) continue;
            return 1;
        }
        return 2;
    }

    private void P() {
        com.xy.a.void_a(0, -1);
        if (++var_int_m == 1) {
            this.C = null;
            this.D = null;
            if (this.var_b_g != null) {
                this.var_b_g.a();
            }
            this.var_a_g = null;
            this.m();
            this.j();
            this.var_a_g.a(4);
            this.var_a_g.b(0);
            this.var_a_g.a(false);
            this.U();
            return;
        }
        if (this.var_a_g != null && this.var_a_g.boolean_a() && (com.xy.e.var_byte_arr_a[4] == 1 || com.xy.e.var_byte_arr_a[6] == 1)) {
            com.xy.x.a((byte)11, true);
        }
    }

    private void Q() {
        if (++var_int_m == 1) {
            this.o();
            this.var_boolean_f = true;
            if (var_a_b == null) {
                x x2 = this;
                this.var_b_a = new b();
                Object[] objectArray = new int[]{};
                x2.var_b_a.a(ac.var_java_lang_String_a + "endstory.dat", null, (int[])objectArray);
                Image[] imageArray = new Image[10];
                objectArray = imageArray;
                imageArray[0] = com.xy.a.javax_microedition_lcdui_Image_a(ac.var_java_lang_String_a + "open8");
                objectArray[1] = (int)com.xy.a.javax_microedition_lcdui_Image_a(ac.var_java_lang_String_a + "e0");
                objectArray[2] = (int)com.xy.a.javax_microedition_lcdui_Image_a(ac.var_java_lang_String_a + "e1");
                objectArray[3] = (int)com.xy.a.javax_microedition_lcdui_Image_a(ac.var_java_lang_String_a + "e2");
                objectArray[4] = (int)com.xy.a.javax_microedition_lcdui_Image_a(ac.var_java_lang_String_a + "e3_1");
                objectArray[5] = (int)com.xy.a.javax_microedition_lcdui_Image_a(ac.var_java_lang_String_a + "e4");
                objectArray[6] = (int)com.xy.a.javax_microedition_lcdui_Image_a(ac.var_java_lang_String_a + "e5");
                objectArray[7] = (int)com.xy.a.javax_microedition_lcdui_Image_a(ac.var_java_lang_String_a + "e6");
                objectArray[8] = (int)com.xy.a.javax_microedition_lcdui_Image_a(ac.var_java_lang_String_a + "open9");
                objectArray[9] = (int)com.xy.a.javax_microedition_lcdui_Image_a(ac.var_java_lang_String_a + "story_1");
                for (int i2 = 0; i2 < objectArray.length; ++i2) {
                    x2.var_b_a.a(i2, (Image)objectArray[i2]);
                }
                var_a_b = new a(x2.var_b_a);
                var_a_b.b(0);
                var_a_b.a(false);
            }
            this.var_com_xy_b_a = null;
            if (ac.var_int_a == 128) {
                this.var_com_xy_b_a = new com.xy.b(com.xy.y.var_java_lang_String_arr_arr_a[com.xy.y.var_java_lang_String_arr_arr_a.length - 1], 20, 25, 90);
            } else if (ac.var_int_a == 176) {
                this.var_com_xy_b_a = new com.xy.b(com.xy.y.var_java_lang_String_arr_arr_a[com.xy.y.var_java_lang_String_arr_arr_a.length - 1], 34, 80, 112);
            } else if (ac.var_int_a == 208) {
                this.var_com_xy_b_a = new com.xy.b(com.xy.y.var_java_lang_String_arr_arr_a[com.xy.y.var_java_lang_String_arr_arr_a.length - 1], 44, 80, 132);
            } else if (ac.var_int_a == 240) {
                this.var_com_xy_b_a = new com.xy.b(com.xy.y.var_java_lang_String_arr_arr_a[com.xy.y.var_java_lang_String_arr_arr_a.length - 1], 54, 108, 132);
            } else if (ac.var_int_a == 320) {
                this.var_com_xy_b_a = new com.xy.b(com.xy.y.var_java_lang_String_arr_arr_a[com.xy.y.var_java_lang_String_arr_arr_a.length - 1], 54, 84, 204);
            } else if (ac.var_int_a == 360) {
                this.var_com_xy_b_a = new com.xy.b(com.xy.y.var_java_lang_String_arr_arr_a[com.xy.y.var_java_lang_String_arr_arr_a.length - 1], 66, 216, 218);
            }
            this.var_com_xy_b_a.a(22);
            this.var_com_xy_b_a.b(2);
            this.n();
            if (this.B == null) {
                this.B = com.xy.a.javax_microedition_lcdui_Image_a(ac.var_java_lang_String_a + "p11");
            }
            if (this.D == null) {
                this.D = com.xy.a.javax_microedition_lcdui_Image_a(ac.var_java_lang_String_a + "p13");
            }
            if (this.C == null && ac.var_int_a != 128) {
                this.C = com.xy.a.javax_microedition_lcdui_Image_a(ac.var_java_lang_String_a + "p12");
            }
            this.var_int_o = -360;
            com.xy.a.b();
        } else {
            com.xy.a.void_a(0, 2);
            ++this.var_int_o;
            if (this.var_int_o > 170) {
                this.var_int_o = -550;
            }
            if (com.xy.e.var_byte_arr_a[5] == 1) {
                this.O();
            }
            if (var_a_b != null && var_a_b.int_a() == 0 && var_a_b.b() == 0 && var_a_b.boolean_a()) {
                var_a_b.b(1);
                var_a_b.a(true);
            }
            if (com.xy.e.var_byte_arr_a[4] == 1 || com.xy.e.var_byte_arr_a[6] == 1) {
                if (this.var_com_xy_b_a.a()) {
                    this.O();
                } else if (this.var_boolean_f && this.var_com_xy_b_a.var_int_a == 3) {
                    this.var_boolean_f = false;
                    if (var_a_b != null) {
                        var_a_b.a(1);
                        var_a_b.b(0);
                        var_a_b.a(false);
                    }
                }
            }
        }
        if (ac.var_int_arr_a[10] == -1) {
            this.var_com_xy_h_a.a(ac.var_int_arr_a[13], -1);
            return;
        }
        this.var_com_xy_h_a.a(ac.var_int_arr_a[10], -1);
    }

    private void void_a(int n2) {
        if (com.xy.e.var_byte_arr_a[0] == 1) {
            if (this.var_byte_f > 0) {
                this.var_byte_f = (byte)(this.var_byte_f - 1);
                return;
            }
            this.var_byte_f = (byte)(n2 - 1);
            return;
        }
        if (com.xy.e.var_byte_arr_a[1] == 1) {
            if (this.var_byte_f < n2 - 1) {
                this.var_byte_f = (byte)(this.var_byte_f + 1);
                return;
            }
            this.var_byte_f = 0;
        }
    }

    private void R() {
        if (var_int_m == 1) {
            this.var_boolean_i = false;
            this.var_int_n = ac.var_int_a;
        }
        if (var_int_m > 1) {
            this.var_int_n -= this.var_int_n / 3;
            if (this.var_int_n <= 5) {
                this.var_int_n -= 3;
            }
            if (this.var_int_n <= 0) {
                this.var_boolean_i = true;
                this.var_int_n = 0;
            }
        }
    }

    private static void S() {
        if (com.xy.q.var_int_g < ac.var_int_b * 41 / 100 && var_int_d > com.xy.q.var_int_e - ac.var_int_b * 41 / 100 && (var_int_d = com.xy.q.var_int_e - ac.var_int_b * 41 / 100) < 0) {
            var_int_d = 0;
        }
        if ((com.xy.z.var_int_c = var_int_d - com.xy.z.var_int_a + ((com.xy.z.var_int_a << 1) - ac.var_int_b - var_int_d) / 2) < 0) {
            com.xy.z.var_int_c = 0;
        }
    }

    private void T() {
        byte[] byArray = new byte[64];
        int n2 = 0;
        for (int i2 = 0; i2 < ac.var_int_arr_b.length; ++i2) {
            byte[] byArray2 = com.xy.a.a(ac.var_int_arr_b[i2]);
            byArray[n2++] = byArray2[0];
            byArray[n2++] = byArray2[1];
            byArray[n2++] = byArray2[2];
            byArray[n2++] = byArray2[3];
        }
        this.var_com_xy_k_a.a(1, byArray);
        this.var_com_xy_k_a.a(2, com.xy.a.a(com.xy.q.n));
    }

    private void U() {
        this.var_com_xy_k_b.a(1, ac.var_byte_arr_f);
        this.var_com_xy_k_b.a(2, ac.var_byte_arr_d);
        this.var_com_xy_k_b.a(3, ac.var_byte_arr_e);
    }

    public static void b() {
        var_com_xy_k_c.a(1, com.xy.a.a(com.xy.h.var_int_a));
        var_com_xy_k_c.a(2, ac.var_byte_arr_g);
        var_com_xy_k_c.a(3, ac.h);
    }

    private void V() {
        ((k)null).a(1, ac.j);
        ((k)null).a(2, ac.i);
    }

    private void W() {
        int n2;
        for (n2 = 0; n2 < ac.var_int_arr_b.length; ++n2) {
            ac.var_int_arr_b[n2] = 0;
        }
        com.xy.q.n = 0;
        this.T();
        ac.var_byte_arr_f[0] = 1;
        for (n2 = 1; n2 < ac.var_byte_arr_f.length; ++n2) {
            ac.var_byte_arr_f[n2] = 0;
        }
        ac.var_byte_arr_d[0] = 1;
        for (n2 = 1; n2 < ac.var_byte_arr_d.length; ++n2) {
            if (ac.var_byte_arr_d[n2] == -1) continue;
            ac.var_byte_arr_d[n2] = 0;
        }
        ac.var_byte_arr_e[0] = 0;
        this.U();
        for (n2 = 0; n2 < ac.var_byte_arr_g.length; ++n2) {
            ac.var_byte_arr_g[n2] = 0;
        }
        com.xy.x.b();
    }

    private static void X() {
        for (int i2 = 0; i2 < var_com_xy_c_arr_a.length; ++i2) {
            if (var_com_xy_c_arr_a[i2] == null) continue;
            int n2 = com.xy.x.c(com.xy.x.var_com_xy_c_arr_a[i2].var_short_b);
            int n3 = n2;
            n3 = n2;
            n3 = n2 - var_int_d;
            if (n3 > ac.var_int_b) {
                com.xy.x.var_com_xy_c_arr_a[i2] = null;
                continue;
            }
            if (n3 < -(com.xy.x.var_com_xy_c_arr_a[i2].var_short_e + ac.var_int_b)) break;
            var_com_xy_c_arr_a[i2].a();
        }
    }

    private static void a(Graphics graphics) {
        for (int i2 = 0; i2 < var_com_xy_c_arr_a.length; ++i2) {
            if (var_com_xy_c_arr_a[i2] == null) continue;
            int n2 = com.xy.x.c(com.xy.x.var_com_xy_c_arr_a[i2].var_short_b);
            int n3 = n2;
            n3 = n2;
            n3 = n2 - var_int_d;
            if (n3 < -2 * com.xy.x.var_com_xy_c_arr_a[i2].var_short_e) break;
            var_com_xy_c_arr_a[i2].a(graphics);
        }
    }

    private static void b(Graphics graphics) {
        for (int i2 = 0; i2 < var_com_xy_c_arr_a.length; ++i2) {
            if (var_com_xy_c_arr_a[i2] == null) continue;
            int n2 = com.xy.x.c(com.xy.x.var_com_xy_c_arr_a[i2].var_short_b);
            int n3 = n2;
            n3 = n2;
            n3 = n2 - var_int_d;
            if (n3 < -com.xy.x.var_com_xy_c_arr_a[i2].var_short_e) break;
            var_com_xy_c_arr_a[i2].b(graphics);
        }
    }

    private void c(Graphics graphics) {
        if (ac.var_int_a == 128) {
            com.xy.a.b(graphics, 11332605);
        } else {
            com.xy.a.b(graphics, 6149375);
        }
        this.d(graphics);
        graphics.setClip(0, 0, ac.var_int_a, ac.var_int_b);
        this.var_a_d.a(graphics, 0, 0);
        this.var_a_d.void_a();
    }

    private void d(Graphics graphics) {
        int n2 = 91;
        if (ac.var_int_a != 128 && ac.var_int_a != 176 && ac.var_int_a != 208) {
            if (ac.var_int_a == 240 || ac.var_int_a == 320) {
                this.Y();
                n2 = 91;
            } else if (ac.var_int_a == 360) {
                this.Y();
                n2 = 191;
            }
        }
        com.xy.a.a(graphics, this.z, -14, 14);
        if (this.A != null) {
            int n3 = ac.var_int_a + this.A.getWidth();
            com.xy.a.a(graphics, this.A, -this.A.getWidth() + (Integer.MAX_VALUE - var_int_c) % n3, n2);
        }
    }

    private void Y() {
        if (this.z == null) {
            this.z = com.xy.a.javax_microedition_lcdui_Image_a(ac.var_java_lang_String_a + "p9");
        }
        if (this.A == null) {
            this.A = com.xy.a.javax_microedition_lcdui_Image_a(ac.var_java_lang_String_a + "p10");
        }
    }

    private void e(Graphics graphics) {
        this.c(graphics);
        int n2 = 0;
        int[] nArray = new int[4];
        int[] nArray2 = new int[4];
        int[] nArray3 = new int[2];
        if (ac.var_int_a == 128) {
            this.b(graphics, 120, ac.var_int_b - 5);
            nArray3[0] = 5;
            nArray3[1] = 25;
            n2 = 10;
            nArray[0] = 30;
            nArray[1] = 55;
            nArray[2] = 75;
            nArray[3] = 95;
            nArray2[0] = 95;
            nArray2[1] = 55;
            nArray2[2] = 75;
            nArray2[3] = 95;
        } else if (ac.var_int_a == 176) {
            this.b(graphics, 160, 204);
            n2 = 25;
            nArray[0] = 40;
            nArray[1] = 90;
            nArray[2] = 115;
            nArray[3] = 154;
            nArray2[0] = 110;
            nArray2[1] = 90;
            nArray2[2] = 115;
            nArray2[3] = 154;
        } else if (ac.var_int_a == 208) {
            this.b(graphics, 180, 204);
            nArray3[0] = 5;
            nArray3[1] = 40;
            n2 = 37;
            nArray[0] = 51;
            nArray[1] = 90;
            nArray[2] = 115;
            nArray[3] = 154;
            nArray2[0] = 150;
            nArray2[1] = 90;
            nArray2[2] = 115;
            nArray2[3] = 154;
        } else if (ac.var_int_a == 240) {
            this.b(graphics, 220, 260);
            nArray3[0] = 40;
            nArray3[1] = 80;
            n2 = 36;
            nArray[0] = 50;
            nArray[1] = 135;
            nArray[2] = 165;
            nArray[3] = 217;
            nArray2[0] = 168;
            nArray2[1] = 138;
            nArray2[2] = 168;
            nArray2[3] = 220;
        } else if (ac.var_int_a == 320) {
            this.b(graphics, 260, 240);
            nArray3[0] = 12;
            nArray3[1] = 66;
            n2 = 63;
            nArray[0] = 100;
            nArray[1] = 113;
            nArray[2] = 143;
            nArray[3] = 173;
            nArray2[0] = 205;
            nArray2[1] = 116;
            nArray2[2] = 146;
            nArray2[3] = 176;
        } else if (ac.var_int_a == 360) {
            this.b(graphics, 320, 430);
            nArray3[0] = 119;
            nArray3[1] = 178;
            n2 = 56;
            nArray[0] = 110;
            nArray[1] = 272;
            nArray[2] = 322;
            nArray[3] = 390;
            nArray2[0] = 234;
            nArray2[1] = 275;
            nArray2[2] = 325;
            nArray2[3] = 393;
        }
        this.a(graphics, "\u5206\u6570", nArray3[0]);
        this.a(graphics, com.xy.y.var_java_lang_String_arr_a[this.var_byte_j], nArray3[1]);
        com.xy.a.a(Q, com.xy.y.var_java_lang_String_a, graphics, "\u4e0a\u7bc7", nArray[0] + this.var_int_n, nArray[1], 20, 20, 9, 0, 20, 0);
        com.xy.a.a(Q, com.xy.y.var_java_lang_String_a, graphics, "\u4e0b\u7bc7", nArray[0] + this.var_int_n, nArray[2], 20, 20, 9, 0, 20, 0);
        nArray3 = new int[2];
        for (int i2 = 0; i2 < 2; ++i2) {
            nArray3[i2] = (ac.var_int_arr_b[(this.var_byte_j << 1) + i2] + "").length();
            com.xy.a.a(S, com.xy.y.c, graphics, "" + ac.var_int_arr_b[(this.var_byte_j << 1) + i2], nArray2[0] + this.var_int_n, nArray2[i2 + 1], 11, S.getHeight(), 11, 0, 17, 0);
        }
        com.xy.a.a(Q, com.xy.y.var_java_lang_String_a, graphics, "\u7d2f\u8ba1", nArray[0] + this.var_int_n, nArray[3], 20, 20, 9, 0, 20, 0);
        com.xy.a.a(S, com.xy.y.c, graphics, "" + com.xy.q.n, nArray2[0] + this.var_int_n, nArray2[3], 11, S.getHeight(), 11, 0, 17, 0);
        graphics.setClip(0, 0, ac.var_int_a, ac.var_int_b);
        if (this.var_byte_j > 0) {
            com.xy.a.a(graphics, n2 + this.var_int_n, ac.var_int_b >> 1, 0, 2, 4);
        }
        if (this.var_byte_j < ac.var_int_arr_b.length / 2 - 1) {
            com.xy.a.a(graphics, ac.var_int_a - n2 + this.var_int_n, ac.var_int_b >> 1, 0, 3, 4);
        }
        com.xy.a.a(graphics, 0);
    }

    private void f(Graphics graphics) {
        this.c(graphics);
        int n2 = 0;
        if (ac.var_int_a == 240) {
            this.b(graphics, 240, 280);
            n2 = 30;
        } else if (ac.var_int_a == 320) {
            this.b(graphics, 260, 240);
            n2 = 70;
        } else if (ac.var_int_a == 360) {
            this.b(graphics, 330, 550);
            n2 = 63;
        }
        this.a(graphics, "\u9009\u62e9\u89d2\u8272", n2);
        if (this.v != null) {
            int n3;
            int n4;
            n2 = this.v.getWidth();
            int n5 = this.v.getHeight() / 8;
            int n6 = 56;
            int n7 = 85;
            if (ac.var_int_a == 360) {
                n6 = 84;
                n7 = 165;
            }
            for (n4 = 0; n4 < 4; ++n4) {
                n3 = (n4 + 4 * ((ac.var_byte_arr_f[n4] + 1) % 2)) * n5;
                com.xy.a.a(graphics, this.v, n6 + this.var_int_n, n7 + n4 * (n5 + 8), 0, n3, n2, n5);
            }
            n4 = 35;
            n3 = 95;
            n2 = this.F.getWidth();
            n6 = this.F.getHeight() / 4;
            if (ac.var_int_a == 360) {
                n4 = 54;
                n3 = 190;
            }
            com.xy.a.a(graphics, this.F, n4 + this.var_int_n, n3 + this.var_byte_f * (n5 + 8), 0, var_int_c % 4 * n6, n2, n6);
        }
        com.xy.a.a(graphics, 0);
    }

    private void g(Graphics graphics) {
        int n2;
        com.xy.a.b(graphics, 14736072);
        this.var_a_h.a(graphics, 0, 0);
        int n3 = 0;
        if (ac.var_int_a == 128) {
            n3 = 18;
        } else if (ac.var_int_a == 176 || ac.var_int_a == 208) {
            n3 = 22;
        } else if (ac.var_int_a == 240) {
            n3 = 32;
        } else if (ac.var_int_a == 320) {
            n3 = 30;
        } else if (ac.var_int_a == 360) {
            n3 = 48;
        }
        int n4 = 0;
        int n5 = 0;
        while (n5 < ac.var_byte_arr_d.length && ac.var_byte_arr_d[n5] != 0) {
            n4 = n5++;
        }
        n5 = 0;
        int n6 = 0;
        int n7 = 0;
        if (ac.var_int_a == 176) {
            n5 = 20;
            n6 = 15;
            n7 = 10;
        }
        if (ac.var_int_a == 208) {
            n5 = 38;
            n6 = 15;
            n7 = 10;
        } else if (ac.var_int_a == 240) {
            n5 = 18;
            n6 = 29;
            n7 = 23;
        } else if (ac.var_int_a == 320) {
            n5 = 53;
            n6 = 1;
            n7 = 0;
        } else if (ac.var_int_a == 360) {
            n5 = 28;
            n6 = 123;
            n7 = 113;
        }
        int n8 = this.var_javax_microedition_lcdui_Image_o.getWidth();
        int n9 = this.var_javax_microedition_lcdui_Image_o.getHeight() / 8;
        for (n2 = 0; n2 <= n4 / 2; ++n2) {
            com.xy.a.a(graphics, this.var_javax_microedition_lcdui_Image_o, n5, n6 + n2 * n3, 0, n2 * n9, n8, n9);
        }
        n2 = this.var_javax_microedition_lcdui_Image_p.getWidth();
        n4 = this.var_javax_microedition_lcdui_Image_p.getHeight() / 10;
        com.xy.a.a(graphics, this.var_javax_microedition_lcdui_Image_p, n5 - 6, n7 + this.var_byte_f / 2 * n3, 0, var_int_c / 2 % 10 * n4, n2, n4);
        n4 = 0;
        n5 = 0;
        n6 = this.var_javax_microedition_lcdui_Image_s.getWidth();
        n7 = this.var_javax_microedition_lcdui_Image_s.getHeight() / 5;
        n8 = 0;
        if (ac.var_int_a == 128) {
            if (ac.var_int_b == 128) {
                n4 = 86;
                n5 = 14;
            } else {
                n4 = 85;
                n5 = 33;
            }
            n7 = this.var_javax_microedition_lcdui_Image_s.getHeight();
        } else if (ac.var_int_a == 176) {
            n4 = 143;
            n5 = 16;
        } else if (ac.var_int_a == 208) {
            n4 = 161;
            n5 = 16;
        } else if (ac.var_int_a == 240) {
            n4 = 198;
            n5 = 32;
        } else if (ac.var_int_a == 320) {
            n4 = 232;
            n5 = 4;
        } else if (ac.var_int_a == 360) {
            n4 = 297;
            n5 = 126;
        }
        n9 = 0;
        for (n2 = 0; n2 < ac.var_byte_arr_d.length; ++n2) {
            if (ac.var_byte_arr_d[n2] == -1) continue;
            if (ac.var_byte_arr_d[n2] == 2) {
                if (n2 == 0 || n2 == 1 || n2 == 2 || n2 == 3) {
                    n8 = 1;
                }
                if (n2 == 4 || n2 == 5 || n2 == 6 || n2 == 7 || n2 == 8 || n2 == 9) {
                    n8 = 0;
                }
                if (n2 == 10 || n2 == 11) {
                    n8 = 2;
                }
                if (n2 == 12 || n2 == 13) {
                    n8 = 3;
                }
                if (n2 == 14 || n2 == 15) {
                    n8 = 4;
                }
                if (ac.var_int_a == 128) {
                    n8 = 0;
                }
                if (n9 % 2 == 0) {
                    com.xy.a.a(graphics, this.var_javax_microedition_lcdui_Image_s, n4, n5 + n9 / 2 * n3, 0, n8 * n7, n6 / 2, n7);
                } else {
                    com.xy.a.a(graphics, this.var_javax_microedition_lcdui_Image_s, n4 + n6 / 2, n5 + n9 / 2 * n3, n6 / 2, n8 * n7, n6 / 2, n7);
                }
            }
            ++n9;
        }
        int[] nArray = new int[2];
        n4 = 0;
        if (ac.var_int_a == 128) {
            nArray[0] = 25;
            nArray[1] = 46;
            n4 = ac.var_int_b == 128 ? 11 : 29;
        } else if (ac.var_int_a == 176) {
            nArray[0] = 69;
            nArray[1] = 91;
            n4 = 14;
        } else if (ac.var_int_a == 208) {
            nArray[0] = 87;
            nArray[1] = 109;
            n4 = 14;
        } else if (ac.var_int_a == 240) {
            nArray[0] = 89;
            nArray[1] = 127;
            n4 = 31;
        } else if (ac.var_int_a == 320) {
            nArray[0] = 125;
            nArray[1] = 163;
            n4 = 1;
        } else if (ac.var_int_a == 360) {
            nArray[0] = 135;
            nArray[1] = 195;
            n4 = 123;
        }
        n5 = this.var_javax_microedition_lcdui_Image_r.getWidth();
        n6 = this.var_javax_microedition_lcdui_Image_r.getHeight() / 2;
        n7 = 0;
        for (n8 = 0; n8 < ac.var_byte_arr_d.length; ++n8) {
            if (ac.var_byte_arr_d[n8] == -1) continue;
            if (ac.var_byte_arr_d[n8] == 0) {
                n9 = n7 / 2 % 2;
                com.xy.a.a(graphics, this.var_javax_microedition_lcdui_Image_r, nArray[n7 % 2], n4 + n7 / 2 * n3, 0, n9 * n6, n5, n6);
            }
            ++n7;
        }
        int[] nArray2 = new int[]{0, 0};
        n9 = 0;
        n4 = this.var_javax_microedition_lcdui_Image_q.getWidth();
        if (ac.var_int_a == 128) {
            nArray2[0] = 28;
            nArray2[1] = 48;
            n9 = ac.var_int_b == 128 ? 15 : 33;
        } else if (ac.var_int_a == 176) {
            nArray2[0] = 74;
            nArray2[1] = 99;
            n9 = 18;
        } else if (ac.var_int_a == 208) {
            nArray2[0] = 92;
            nArray2[1] = 117;
            n9 = 18;
        } else if (ac.var_int_a == 240) {
            nArray2[0] = 99;
            nArray2[1] = 134;
            n9 = 32;
        } else if (ac.var_int_a == 320) {
            nArray2[0] = 133;
            nArray2[1] = 168;
            n9 = 5;
        } else if (ac.var_int_a == 360) {
            nArray2[0] = 149;
            nArray2[1] = 201;
            n9 = 125;
        }
        n5 = this.var_javax_microedition_lcdui_Image_q.getHeight() / 4;
        com.xy.a.a(graphics, this.var_javax_microedition_lcdui_Image_q, nArray2[this.var_byte_f % 2], n9 + this.var_byte_f / 2 * n3 - 5, 0, var_int_c / 2 % 4 * n5, n4, n5);
        if (ac.var_int_a == 240 || ac.var_int_a == 360) {
            if (this.var_byte_f / 2 != this.var_byte_g) {
                this.var_int_j = ac.var_int_a;
            }
            this.var_byte_g = (byte)(this.var_byte_f / 2);
            if (this.var_int_j < -com.xy.a.var_javax_microedition_lcdui_Font_a.stringWidth(com.xy.y.var_java_lang_String_arr_b[this.var_byte_f / 2]) - 40) {
                this.var_int_j = ac.var_int_a;
            }
            this.var_int_j -= 3;
            graphics.setColor(0);
            if (ac.var_int_a == 240) {
                graphics.setClip(40, ac.var_int_b - 50, ac.var_int_a - 80, 50);
                graphics.drawString(com.xy.y.var_java_lang_String_arr_b[this.var_byte_f / 2], this.var_int_j, ac.var_int_b - com.xy.a.var_javax_microedition_lcdui_Font_a.getHeight() - 2, 20);
            } else if (ac.var_int_a == 360) {
                graphics.setClip(0, 560, ac.var_int_a, 50);
                graphics.drawString(com.xy.y.var_java_lang_String_arr_b[this.var_byte_f / 2], this.var_int_j, 565, 20);
            }
        }
        com.xy.a.a(graphics, 0);
    }

    private void h(Graphics graphics) {
        graphics.setClip(0, 0, ac.var_int_a, ac.var_int_b);
        for (int i2 = 0; i2 < this.var_a_arr_a.length; ++i2) {
            if (var_int_c % 20 == this.var_int_arr_c[i2]) {
                this.var_int_arr_d[i2] = 1;
            }
            if (this.var_int_arr_d[i2] == 1) {
                this.var_a_arr_a[i2].a(graphics, this.var_int_arr_a[i2], this.var_int_arr_b[i2]);
                this.var_a_arr_a[i2].void_a();
            }
            if (!this.var_a_arr_a[i2].boolean_a()) continue;
            this.var_int_arr_d[i2] = 2;
        }
        this.l();
    }

    private void i(Graphics graphics) {
        this.k(graphics);
        int[] nArray = new int[2];
        if (ac.var_int_a == 128) {
            this.b(graphics, 120, ac.var_int_b);
            nArray[0] = 7;
            nArray[1] = 26;
        } else if (ac.var_int_a == 176) {
            this.b(graphics, 160, 204);
            nArray[1] = 55;
        } else if (ac.var_int_a == 208) {
            this.b(graphics, 160, 204);
            nArray[0] = 5;
            nArray[1] = 58;
        } else if (ac.var_int_a == 240) {
            this.b(graphics, 220, 260);
            nArray[0] = 40;
            nArray[1] = 110;
        } else if (ac.var_int_a == 320) {
            this.b(graphics, 260, 240);
            nArray[0] = 13;
            nArray[1] = 62;
        } else if (ac.var_int_a == 360) {
            this.b(graphics, 320, 430);
            nArray[0] = 125;
            nArray[1] = 220;
        }
        this.a(graphics, "\u6682\u505c", nArray[0]);
        int[] nArray2 = new int[]{0, 0, 0, 0, 0, 0, 0, 0};
        String[] stringArray = new String[ac.var_java_lang_String_arr_d.length];
        for (int i2 = 0; i2 < ac.var_java_lang_String_arr_d.length; ++i2) {
            stringArray[i2] = ac.var_java_lang_String_arr_d[i2];
        }
        switch (com.xy.h.var_int_a) {
            case 0: {
                stringArray[2] = ac.var_java_lang_String_arr_d[2] + " \u5173";
                break;
            }
            case 1: {
                stringArray[2] = ac.var_java_lang_String_arr_d[2] + " \u5c0f";
                break;
            }
            case 2: {
                stringArray[2] = ac.var_java_lang_String_arr_d[2] + " \u4e2d";
                break;
            }
            case 3: {
                stringArray[2] = ac.var_java_lang_String_arr_d[2] + " \u5927";
            }
        }
        stringArray[3] = ac.h[0] == 1 ? ac.var_java_lang_String_arr_c[1] + " \u5f00" : ac.var_java_lang_String_arr_c[1] + " \u5173";
        this.a(graphics, stringArray, nArray[1], nArray2);
        com.xy.a.a(graphics, 0);
    }

    private void j(Graphics graphics) {
        this.k(graphics);
        int[] nArray = new int[3];
        int n2 = 0;
        int n3 = 0;
        int n4 = 0;
        int n5 = 0;
        if (ac.var_int_a == 128) {
            this.b(graphics, 128, ac.var_int_b);
            nArray[0] = 5;
            nArray[1] = -50;
            nArray[2] = -50;
            n2 = 17;
            n3 = 115;
            n4 = 30;
            n5 = 18;
        } else if (ac.var_int_a == 176) {
            this.b(graphics, 160, 204);
            n5 = 21;
        } else if (ac.var_int_a == 208) {
            this.b(graphics, 180, 204);
            nArray[0] = 8;
            nArray[1] = 30;
            nArray[2] = 48;
            n2 = 38;
            n3 = 145;
            n4 = 92;
            n5 = 21;
        } else if (ac.var_int_a == 240) {
            this.b(graphics, 220, 260);
            nArray[0] = 40;
            nArray[1] = 76;
            nArray[2] = 98;
            n2 = 50;
            n3 = 196;
            n4 = 128;
            n5 = 28;
        } else if (ac.var_int_a == 320) {
            this.b(graphics, 260, 240);
            nArray[0] = 13;
            nArray[1] = 47;
            nArray[2] = 65;
            n2 = 67;
            n3 = 252;
            n4 = 90;
            n5 = 25;
        } else if (ac.var_int_a == 360) {
            this.b(graphics, 320, 430);
            nArray[0] = 122;
            nArray[1] = 191;
            nArray[2] = 233;
            n2 = 89;
            n3 = 280;
            n4 = 289;
            n5 = 32;
        }
        this.a(graphics, "\u5206\u6570\u7edf\u8ba1", nArray[0]);
        com.xy.a.a(Q, com.xy.y.var_java_lang_String_a, graphics, com.xy.y.var_java_lang_String_arr_a[var_byte_d / 2], (ac.var_int_a >> 1) + this.var_int_n, nArray[1], 20, 20, 9, 0, 17, 0);
        String string = "\u4e0a\u7bc7";
        if (var_byte_d % 2 == 1) {
            string = "\u4e0b\u7bc7";
        }
        com.xy.a.a(Q, com.xy.y.var_java_lang_String_a, graphics, string, (ac.var_int_a >> 1) + this.var_int_n, nArray[2], 20, 20, 9, 0, 17, 0);
        com.xy.a.a(Q, com.xy.y.var_java_lang_String_a, graphics, "\u5206\u6570", n2 + this.var_int_n, n4, 20, 20, 9, 0, 20, 0);
        int n6 = ("" + com.xy.q.m).length();
        com.xy.a.a(S, com.xy.y.c, graphics, "" + com.xy.q.m, n3 - n6 * 11 + this.var_int_n, n4, 11, S.getHeight(), 11, 0, 20, 0);
        com.xy.a.a(graphics, var_javax_microedition_lcdui_Image_arr_a[7], n2 + this.var_int_n, n4 + n5, 0, 0, var_javax_microedition_lcdui_Image_arr_a[7].getWidth(), var_javax_microedition_lcdui_Image_arr_a[7].getHeight() / 4);
        com.xy.a.a(S, com.xy.y.c, graphics, "" + com.xy.q.var_short_c, n2 + var_javax_microedition_lcdui_Image_arr_a[7].getWidth() + 4 + this.var_int_n, n4 + n5 + 3, 11, S.getHeight(), 11, 0, 20, 0);
        n6 = ("" + com.xy.q.var_short_c).length() + 2;
        com.xy.a.a(S, com.xy.y.c, graphics, com.xy.q.var_short_c + "00", n3 - n6 * 11 + this.var_int_n, n4 + n5 + 3, 11, S.getHeight(), 11, 0, 20, 0);
        com.xy.a.a(Q, com.xy.y.var_java_lang_String_a, graphics, "\u65f6\u95f4", n2 + this.var_int_n, n4 + n5 * 2, 20, 20, 9, 0, 20, 0);
        n6 = (com.xy.q.o + "").length();
        com.xy.a.a(S, com.xy.y.c, graphics, "" + com.xy.q.o, n3 - n6 * 11 + this.var_int_n, n4 + n5 * 2, 11, S.getHeight(), 11, 0, 20, 0);
        if (com.xy.q.o == com.xy.q.s && com.xy.q.var_short_c == com.xy.q.var_short_d) {
            com.xy.a.a(Q, com.xy.y.var_java_lang_String_a, graphics, "\u603b\u5206", n2 + this.var_int_n, n4 + n5 * 3, 20, 20, 9, 0, 20, 0);
            n6 = ("" + com.xy.q.t).length();
            com.xy.a.a(S, com.xy.y.c, graphics, "" + com.xy.q.t, n3 - n6 * 11 + this.var_int_n, n4 + n5 * 3, 11, S.getHeight(), 11, 0, 20, 0);
            com.xy.a.a(Q, com.xy.y.var_java_lang_String_a, graphics, "\u7d2f\u8ba1", n2 + this.var_int_n, n4 + n5 * 4, 20, 20, 9, 0, 20, 0);
            n6 = ("" + com.xy.q.n).length();
            com.xy.a.a(S, com.xy.y.c, graphics, "" + com.xy.q.n, n3 - n6 * 11 + this.var_int_n, n4 + n5 * 4, 11, S.getHeight(), 11, 0, 20, 0);
        }
        com.xy.a.a(graphics, 0);
    }

    private void k(Graphics object) {
        com.xy.a.b((Graphics)object, 0xFFFFFF);
        this.q((Graphics)object);
        if (var_byte_d == 5 && this.var_com_xy_p_a != null) {
            this.var_com_xy_p_a.b((Graphics)object);
        }
        com.xy.z.b(0, com.xy.z.var_int_c);
        com.xy.x.a((Graphics)object);
        com.xy.q.a((Graphics)object);
        com.xy.x.b((Graphics)object);
        com.xy.x.p((Graphics)object);
        com.xy.x.l((Graphics)object);
        com.xy.x.m((Graphics)object);
        com.xy.x.n((Graphics)object);
        com.xy.x.o((Graphics)object);
        com.xy.x.r((Graphics)object);
        Graphics graphics = object;
        object = this;
        if (var_javax_microedition_lcdui_Image_m != null) {
            if (com.xy.q.x > 0) {
                int n2 = var_javax_microedition_lcdui_Image_m.getWidth();
                com.xy.a.a(graphics, var_javax_microedition_lcdui_Image_m, (ac.var_int_a - n2) / 2, 10, 0, 0, n2, 14);
                if (com.xy.q.x < 32 && com.xy.q.x % 4 < 2) {
                    com.xy.a.a(graphics, var_javax_microedition_lcdui_Image_m, (ac.var_int_a - n2) / 2, 10, 0, 25, n2, 14);
                }
                com.xy.a.a(graphics, var_javax_microedition_lcdui_Image_m, (ac.var_int_a - n2) / 2, 15, 0, 15, n2 * com.xy.q.x / 160, 5);
                com.xy.a.b(graphics, ((x)object).x, (ac.var_int_a >> 2) + 1 + ((ac.var_int_a >> 1) - 2) * com.xy.q.x / 160, 11);
                return;
            }
        } else if (com.xy.q.x > 0) {
            if (com.xy.q.x < 32 && com.xy.q.x % 4 >= 2) {
                super.a(graphics, 0xFFAA00, 140);
                return;
            }
            super.a(graphics, 21759, 16711541);
        }
    }

    private static void l(Graphics graphics) {
        if (var_javax_microedition_lcdui_Image_arr_a[7] != null) {
            com.xy.a.a(graphics, var_javax_microedition_lcdui_Image_arr_a[7], 4, 2, 0, 0, var_javax_microedition_lcdui_Image_arr_a[7].getWidth(), var_javax_microedition_lcdui_Image_arr_a[7].getHeight() / 4);
        }
        int n2 = 0;
        int n3 = 0;
        if (ac.var_int_a == 128) {
            n2 = 17;
            n3 = 0;
        } else if (ac.var_int_a == 176) {
            n2 = 32;
            n3 = 4;
        } else if (ac.var_int_a == 208) {
            n2 = 32;
            n3 = 4;
        } else if (ac.var_int_a == 240) {
            n2 = 32;
            n3 = 4;
        } else if (ac.var_int_a == 320) {
            n2 = 32;
            n3 = 4;
        } else if (ac.var_int_a == 360) {
            n2 = 48;
            n3 = 10;
        }
        com.xy.a.a(S, com.xy.y.c, graphics, "" + com.xy.q.var_short_d, n2, n3, 11, S.getHeight(), 11, 0, 20, 0);
    }

    private static void m(Graphics graphics) {
        int n2;
        if (com.xy.q.var_short_a == 3) {
            if (w != null && var_javax_microedition_lcdui_Image_arr_a[7] != null) {
                com.xy.a.a(graphics, w, 2, var_javax_microedition_lcdui_Image_arr_a[7].getHeight() / 4 + 2);
            }
        } else {
            int[][] nArrayArray = new int[][]{{164, 0, 28, 23}, {148, 0, 28, 23}, {158, 0, 28, 24}, {0, 0, 0, 0}};
            if (ac.var_int_a == 128) {
                nArrayArray[0][0] = 76;
                nArrayArray[0][1] = 0;
                nArrayArray[0][2] = 14;
                nArrayArray[0][3] = 12;
            } else if (ac.var_int_a == 176 || ac.var_int_a == 208) {
                nArrayArray[0][0] = 115;
                nArrayArray[0][1] = 0;
                nArrayArray[0][2] = 19;
                nArrayArray[0][3] = 16;
            } else if (ac.var_int_a != 240 && ac.var_int_a == 360) {
                nArrayArray[0][0] = 246;
                nArrayArray[0][1] = 0;
                nArrayArray[0][2] = 42;
                nArrayArray[0][3] = 34;
                nArrayArray[1][0] = 221;
                nArrayArray[1][1] = 0;
                nArrayArray[1][2] = 42;
                nArrayArray[1][3] = 33;
                nArrayArray[2][0] = 235;
                nArrayArray[2][1] = 0;
                nArrayArray[2][2] = 42;
                nArrayArray[2][3] = 35;
            }
            com.xy.a.a(graphics, com.xy.q.var_javax_microedition_lcdui_Image_a, 2, var_javax_microedition_lcdui_Image_arr_a[7].getHeight() / 4 + 6, nArrayArray[com.xy.q.var_short_a][0], nArrayArray[com.xy.q.var_short_a][1], nArrayArray[com.xy.q.var_short_a][2], nArrayArray[com.xy.q.var_short_a][3]);
        }
        if ((n2 = com.xy.q.var_short_e - 1) < 0) {
            n2 = 0;
        }
        int n3 = 0;
        int n4 = 0;
        if (ac.var_int_a == 128) {
            n3 = 17;
            n4 = 14;
        } else if (ac.var_int_a == 176) {
            n3 = 32;
            n4 = 24;
        } else if (ac.var_int_a == 208) {
            n3 = 32;
            n4 = 20;
        } else if (ac.var_int_a == 240) {
            n3 = 32;
            n4 = 29;
        } else if (ac.var_int_a == 320) {
            n3 = 32;
            n4 = 29;
        } else if (ac.var_int_a == 360) {
            n3 = 48;
            n4 = 47;
        }
        com.xy.a.a(S, com.xy.y.c, graphics, "" + n2, n3, n4, 11, S.getHeight(), 11, 0, 20, 0);
    }

    private static void n(Graphics graphics) {
        String string = "" + com.xy.q.p % 60;
        if (string.length() == 1) {
            string = "0" + string;
        }
        string = com.xy.q.p / 60 + ":" + string;
        int n2 = string.length();
        com.xy.a.a(S, com.xy.y.c, graphics, string, ac.var_int_a - n2 * 11, 2, 11, S.getHeight(), 11, 0, 20, 0);
    }

    private static void o(Graphics graphics) {
        String string = "" + com.xy.q.m;
        int n2 = string.length();
        com.xy.a.a(S, com.xy.y.c, graphics, string, ac.var_int_a - n2 * 11, 22, 11, S.getHeight(), 11, 0, 20, 0);
    }

    private static void p(Graphics graphics) {
        if (T != null && U != null) {
            int n2 = T.getHeight();
            int n3 = ac.var_int_a - 13;
            int n4 = (ac.var_int_b - n2) / 2;
            int n5 = n2 * (com.xy.z.var_int_a - ac.var_int_b - com.xy.z.var_int_c) / (com.xy.z.var_int_a - ac.var_int_b);
            com.xy.a.a(graphics, T, n3, n4, 0, 0, 12, n2);
            com.xy.a.a(graphics, T, n3 + 4, n4, 13, 0, 4, n2);
            com.xy.a.a(graphics, T, n3, n4, 0, 0, 12, n2 - n5);
            com.xy.a.a(graphics, U, n3 - U.getWidth(), n4 + n2 - n5 - U.getHeight() / 2 - 3);
            return;
        }
        int n6 = ac.var_int_a - 8;
        int n7 = ac.var_int_b >> 2;
        int n8 = ac.var_int_b >> 1;
        graphics.setClip(n6, n7, 4, n8 + 1);
        graphics.setColor(0xFF0000);
        graphics.fillRect(n6 + 1, n7, 2, n8);
        int n9 = n8 * (com.xy.z.var_int_a - ac.var_int_b - com.xy.z.var_int_c) / (com.xy.z.var_int_a - ac.var_int_b);
        graphics.setColor(0xFFFF00);
        graphics.fillRect(n6 + 1, n7 + n8 - n9, 2, n9);
        graphics.setColor(0);
        graphics.drawRect(n6, n7, 3, n8);
        graphics.setClip(0, 0, 240, 320);
        com.xy.a.a(graphics, ac.var_int_a - 14, n7 + n8 - n9, 0, 3, 6);
        com.xy.a.a(graphics, ac.var_int_a - 15, n7 + n8 - n9, 0xFF6633, 3, 4);
    }

    private void q(Graphics object) {
        int n2 = (420 - ac.var_int_b) * (com.xy.z.var_int_a - ac.var_int_b - com.xy.z.var_int_c) / (com.xy.z.var_int_a - ac.var_int_b);
        if (n2 > 420 - ac.var_int_b) {
            n2 = 420 - ac.var_int_b;
        }
        switch (var_byte_d) {
            case 0: 
            case 1: {
                com.xy.a.a((Graphics)object, this.N, ac.var_int_a - this.N.getWidth(), ac.var_int_b - 420 + n2);
                break;
            }
            case 2: 
            case 3: 
            case 4: 
            case 5: 
            case 6: 
            case 8: 
            case 9: 
            case 10: 
            case 11: 
            case 12: 
            case 13: 
            case 14: 
            case 15: {
                com.xy.a.a((Graphics)object, this.N, 0, ac.var_int_b - 420 + n2);
                break;
            }
            case 7: {
                com.xy.a.a((Graphics)object, this.N, 0, ac.var_int_b - 420 + n2);
                com.xy.a.a((Graphics)object, this.N, this.N.getWidth(), ac.var_int_b - 420 + n2);
                com.xy.a.a((Graphics)object, this.N, 2 * this.N.getWidth(), ac.var_int_b - 420 + n2);
                break;
            }
            default: {
                com.xy.a.a((Graphics)object, this.N, ac.var_int_a - this.N.getWidth(), ac.var_int_b - 420 + n2);
            }
        }
        switch (var_byte_d) {
            case 2: 
            case 3: {
                com.xy.a.a((Graphics)object, 2, this.var_javax_microedition_lcdui_Image_arr_c);
                return;
            }
            case 6: 
            case 7: {
                int n3;
                int n4 = ac.var_int_b - 420 + n2;
                Graphics graphics = object;
                object = this;
                for (n3 = 0; n3 < ((x)object).var_int_arr_e.length; ++n3) {
                    if (com.xy.a.int_a(0, 99) != 0) continue;
                    ((x)object).var_boolean_arr_a[n3] = true;
                }
                for (n3 = 0; n3 < ((x)object).var_int_arr_e.length; ++n3) {
                    if (((x)object).var_boolean_arr_a[n3]) {
                        if (var_int_c % 3 == 0) {
                            int n5 = n3;
                            ((x)object).var_int_arr_g[n5] = ((x)object).var_int_arr_g[n5] + 1;
                        }
                        if (((x)object).var_int_arr_g[n3] > 2) {
                            ((x)object).var_int_arr_g[n3] = 0;
                            ((x)object).var_boolean_arr_a[n3] = false;
                        }
                    }
                    com.xy.a.a(graphics, ((x)object).J, ((x)object).var_int_arr_e[n3], ((x)object).var_int_arr_f[n3] + n4, ((x)object).var_int_arr_g[n3] * ((x)object).J.getWidth() / 3, 0, ((x)object).J.getWidth() / 3, ((x)object).J.getHeight());
                }
                return;
            }
            case 10: 
            case 11: {
                if (this.O != null) {
                    if (this.var_int_t == 1) {
                        ++this.var_int_s;
                        if (this.var_int_s >= 0) {
                            this.var_int_t = 0;
                        }
                    } else {
                        --this.var_int_s;
                        if (this.var_int_s <= ac.var_int_a - this.O.getWidth()) {
                            this.var_int_t = 1;
                        }
                    }
                    com.xy.a.a((Graphics)object, this.O, this.var_int_s, ac.var_int_b - 420 + n2);
                }
                if (this.P == null) break;
                com.xy.a.a((Graphics)object, this.P, ac.var_int_a - this.P.getWidth(), ac.var_int_b - 420 + n2);
            }
        }
    }

    private static void r(Graphics graphics) {
        if (com.xy.q.u >= 0) {
            if (com.xy.q.u % 4 < 2) {
                com.xy.a.a(R, com.xy.y.var_java_lang_String_b, graphics, var_java_lang_String_arr_a[0] + var_java_lang_String_arr_a[1], ac.var_int_a / 2, ac.var_int_b / 10, 25, 25, 11, 0, 17, 0);
            }
        } else {
            com.xy.x.var_java_lang_String_arr_a[0] = "";
            com.xy.x.var_java_lang_String_arr_a[1] = "";
        }
        --com.xy.q.u;
    }

    private void a(Graphics graphics, int n2, int n3) {
        graphics.setClip(ac.var_int_a >> 2, 10, ac.var_int_a >> 1, 8);
        graphics.setColor(n2);
        graphics.fillRect(ac.var_int_a >> 2, 10, ac.var_int_a >> 1, 8);
        graphics.setColor(n3);
        graphics.fillRect((ac.var_int_a >> 2) + 2, 12, ((ac.var_int_a >> 1) - 2) * com.xy.q.x / 160, 4);
        com.xy.a.b(graphics, this.x, (ac.var_int_a >> 2) + 1 + ((ac.var_int_a >> 1) - 2) * com.xy.q.x / 160, 7);
    }

    private void s(Graphics graphics) {
        this.c(graphics);
        if (ac.var_int_a == 128) {
            this.b(graphics, 120, ac.var_int_b - 5);
        } else if (ac.var_int_a == 176) {
            this.b(graphics, 160, 204);
        } else if (ac.var_int_a == 208) {
            this.b(graphics, 160, 204);
        } else if (ac.var_int_a == 240) {
            this.b(graphics, 220, 260);
        } else if (ac.var_int_a == 320) {
            this.b(graphics, 260, 240);
        } else if (ac.var_int_a == 360) {
            this.b(graphics, 320, 430);
        }
        com.xy.a.b(graphics, "\u6b63\u5728\u83b7\u53d6\u79ef\u5206", this.var_int_n + ac.var_int_a / 2, ac.var_int_b / 2, 0, 0xFEFEFE, 17);
    }

    private void t(Graphics graphics) {
        this.c(graphics);
        if (ac.var_int_a == 128) {
            this.b(graphics, 120, ac.var_int_b - 5);
        } else if (ac.var_int_a == 176) {
            this.b(graphics, 160, 204);
        } else if (ac.var_int_a == 208) {
            this.b(graphics, 160, 204);
        } else if (ac.var_int_a == 240) {
            this.b(graphics, 230, 300);
        } else if (ac.var_int_a == 320) {
            this.b(graphics, 260, 240);
            graphics.setClip(0, 0, ac.var_int_a, ac.var_int_b);
            graphics.setColor(15394766);
            graphics.fillRect(42, 15, 236, 218);
        } else if (ac.var_int_a == 360) {
            this.b(graphics, 320, 430);
        }
        com.xy.a.a(Q, com.xy.y.var_java_lang_String_a, graphics, "QQ\u793e\u533a", 0, ac.var_int_b - 20, 20, 20, 9, 0, 20, 1);
        com.xy.a.a(graphics, 0);
    }

    private void u(Graphics graphics) {
        this.c(graphics);
        if (ac.var_int_a == 128) {
            this.b(graphics, 120, ac.var_int_b - 5);
        } else if (ac.var_int_a == 176) {
            this.b(graphics, 160, 204);
        } else if (ac.var_int_a == 208) {
            this.b(graphics, 160, 204);
        } else if (ac.var_int_a == 240) {
            this.b(graphics, 220, 260);
        } else if (ac.var_int_a == 320) {
            this.b(graphics, 260, 240);
        } else if (ac.var_int_a == 360) {
            this.b(graphics, 320, 430);
        }
        com.xy.a.b(graphics, "\u83b7\u53d6QQ\u79ef\u5206\u5931\u8d25", this.var_int_n + ac.var_int_a / 2, ac.var_int_b / 2, 0, 0xFEFEFE, 17);
        com.xy.a.a(graphics, 0);
    }

    private void a(Graphics graphics, String string, int n2) {
        com.xy.a.a(Q, com.xy.y.var_java_lang_String_a, graphics, string, this.var_int_n + ac.var_int_a / 2, n2, 20, 20, 9, 0, 17, 0);
    }

    private void a(Graphics graphics, String[] stringArray, int n2, int[] nArray) {
        int n3;
        this.var_int_f = n2;
        this.var_int_e = 26;
        this.var_int_g = stringArray.length;
        if (ac.var_int_a == 360) {
            this.var_int_e = 41;
        }
        for (n3 = 0; n3 < this.var_int_g; ++n3) {
            com.xy.a.a(Q, com.xy.y.var_java_lang_String_a, graphics, stringArray[n3], this.var_int_n + ac.var_int_a / 2, n2 + n3 * this.var_int_e, 20, 20, 9, 2, 17, nArray[n3]);
        }
        if (this.var_boolean_i) {
            n3 = stringArray[this.var_byte_f].length() * 20;
            int n4 = ac.var_int_a / 2 - n3 / 2 - this.F.getWidth() - 15;
            if (n4 < 18) {
                n4 = 18;
            }
            n2 = n2 + 0 + this.var_byte_f * this.var_int_e;
            if (ac.var_int_a == 128) {
                com.xy.a.a(graphics, this.F, n4, n2);
                return;
            }
            int n5 = this.F.getWidth();
            n3 = this.F.getHeight() / 4;
            com.xy.a.a(graphics, this.F, n4, n2, 0, var_int_c % 4 * n3, n5, n3);
        }
    }

    private void b(Graphics graphics, int n2, int n3) {
        int n4 = (ac.var_int_a - n2) / 2 + this.var_int_n;
        int n5 = (ac.var_int_b - n3) / 2;
        int n6 = n3 - ac.var_short_arr_arr_a[0][3] - ac.var_short_arr_arr_a[2][3];
        int n7 = n2 - 2 * ac.var_short_arr_arr_a[0][2];
        graphics.setColor(15783565);
        graphics.setClip(n4 + ac.var_short_arr_arr_a[6][2] - 1, n5 + ac.var_short_arr_arr_a[4][3] - 1, n7 + 2, n6 + 2);
        graphics.fillRect(n4 + ac.var_short_arr_arr_a[6][2] - 1, n5 + ac.var_short_arr_arr_a[4][3] - 1, n7 + 2, n6 + 2);
        if (this.L != null) {
            --this.var_int_r;
            if (this.var_int_r < 20 - this.L.getWidth()) {
                this.var_int_r = ac.var_int_a;
            }
            graphics.setClip(20 + this.var_int_n, n5 + n3 - ac.var_short_arr_arr_a[5][3] - this.K.getHeight() - this.L.getHeight(), ac.var_int_a - 40 + this.var_int_n, this.L.getHeight());
            graphics.drawImage(this.L, this.var_int_r + this.var_int_n, n5 + n3 - ac.var_short_arr_arr_a[5][3] - this.K.getHeight() - this.L.getHeight(), 20);
        }
        if (this.K != null) {
            com.xy.a.b(graphics, this.K, ac.var_int_a / 2 + this.var_int_n, n5 + n3 - ac.var_short_arr_arr_a[5][3] - this.K.getHeight());
        }
        if (this.E == null) {
            graphics.setColor(15783565);
            graphics.setClip(0, 0, ac.var_int_a, ac.var_int_b);
            graphics.fillRect(n4, n5, n2, n3);
            graphics.setColor(10323004);
            graphics.drawRect(n4, n5, n2, n3);
        } else {
            int n8;
            com.xy.a.a(graphics, this.E, n4, n5, ac.var_short_arr_arr_a[0][0], ac.var_short_arr_arr_a[0][1], ac.var_short_arr_arr_a[0][2], ac.var_short_arr_arr_a[0][3]);
            com.xy.a.a(graphics, this.E, n4 + n2 - ac.var_short_arr_arr_a[1][2], n5, ac.var_short_arr_arr_a[1][0], ac.var_short_arr_arr_a[1][1], ac.var_short_arr_arr_a[1][2], ac.var_short_arr_arr_a[1][3]);
            com.xy.a.a(graphics, this.E, n4, n5 + n3 - ac.var_short_arr_arr_a[2][3], ac.var_short_arr_arr_a[2][0], ac.var_short_arr_arr_a[2][1], ac.var_short_arr_arr_a[2][2], ac.var_short_arr_arr_a[2][3]);
            com.xy.a.a(graphics, this.E, n4 + n2 - ac.var_short_arr_arr_a[3][2], n5 + n3 - ac.var_short_arr_arr_a[3][3], ac.var_short_arr_arr_a[3][0], ac.var_short_arr_arr_a[3][1], ac.var_short_arr_arr_a[3][2], ac.var_short_arr_arr_a[3][3]);
            int n9 = n7 / ac.var_short_arr_arr_a[4][2];
            for (n8 = 0; n8 < n9; ++n8) {
                com.xy.a.a(graphics, this.E, n4 + ac.var_short_arr_arr_a[0][2] + n8 * ac.var_short_arr_arr_a[4][2], n5, ac.var_short_arr_arr_a[4][0], ac.var_short_arr_arr_a[4][1], ac.var_short_arr_arr_a[4][2], ac.var_short_arr_arr_a[4][3]);
                com.xy.a.a(graphics, this.E, n4 + ac.var_short_arr_arr_a[2][2] + n8 * ac.var_short_arr_arr_a[5][2], n5 + n3 - ac.var_short_arr_arr_a[5][3], ac.var_short_arr_arr_a[5][0], ac.var_short_arr_arr_a[5][1], ac.var_short_arr_arr_a[5][2], ac.var_short_arr_arr_a[5][3]);
            }
            n8 = n7 % ac.var_short_arr_arr_a[4][2];
            if (n8 > 0) {
                com.xy.a.a(graphics, this.E, n4 + ac.var_short_arr_arr_a[0][2] + n9 * ac.var_short_arr_arr_a[4][2], n5, ac.var_short_arr_arr_a[4][0], ac.var_short_arr_arr_a[4][1], n8, ac.var_short_arr_arr_a[4][3]);
                com.xy.a.a(graphics, this.E, n4 + ac.var_short_arr_arr_a[2][2] + n9 * ac.var_short_arr_arr_a[5][2], n5 + n3 - ac.var_short_arr_arr_a[5][3], ac.var_short_arr_arr_a[5][0], ac.var_short_arr_arr_a[5][1], n8, ac.var_short_arr_arr_a[5][3]);
            }
            for (n7 = 0; n7 < n6 / ac.var_short_arr_arr_a[6][3]; ++n7) {
                com.xy.a.a(graphics, this.E, n4, n5 + ac.var_short_arr_arr_a[0][3] + n7 * ac.var_short_arr_arr_a[6][3], ac.var_short_arr_arr_a[6][0], ac.var_short_arr_arr_a[6][1], ac.var_short_arr_arr_a[6][2], ac.var_short_arr_arr_a[6][3]);
                com.xy.a.a(graphics, this.E, n4 + n2 - ac.var_short_arr_arr_a[7][2], n5 + ac.var_short_arr_arr_a[0][3] + n7 * ac.var_short_arr_arr_a[7][3], ac.var_short_arr_arr_a[7][0], ac.var_short_arr_arr_a[7][1], ac.var_short_arr_arr_a[7][2], ac.var_short_arr_arr_a[7][3]);
            }
            n7 = n6 % ac.var_short_arr_arr_a[6][3];
            if (n7 > 0) {
                com.xy.a.a(graphics, this.E, n4, n5 + ac.var_short_arr_arr_a[0][3] + n6 / ac.var_short_arr_arr_a[6][3] * ac.var_short_arr_arr_a[6][3], ac.var_short_arr_arr_a[6][0], ac.var_short_arr_arr_a[6][1], ac.var_short_arr_arr_a[6][2], n7);
                com.xy.a.a(graphics, this.E, n4 + n2 - ac.var_short_arr_arr_a[7][2], n5 + ac.var_short_arr_arr_a[0][3] + n6 / ac.var_short_arr_arr_a[7][3] * ac.var_short_arr_arr_a[7][3], ac.var_short_arr_arr_a[7][0], ac.var_short_arr_arr_a[7][1], ac.var_short_arr_arr_a[7][2], n7);
            }
        }
        com.xy.a.a(graphics, this.G, n4, n5);
        com.xy.a.a(graphics, this.H, n4 + n2 - this.H.getWidth(), n5);
        com.xy.a.a(graphics, this.I, n4 + n2 - this.I.getWidth(), n5 + n3 - this.I.getHeight());
    }

    private void a(Graphics graphics, String string) {
        if (ac.var_int_a == 128) {
            this.b(graphics, 120, ac.var_int_b - 5);
            if (ac.var_int_b == 128) {
                com.xy.a.a(graphics, string, 10 + this.var_int_n, 15, 102, 89, 0);
                return;
            }
            if (ac.var_int_b == 149) {
                com.xy.a.a(graphics, string, 10 + this.var_int_n, 15, 102, 89, 0);
                return;
            }
            com.xy.a.a(graphics, string, 10 + this.var_int_n, 28, 102, 98, 0);
            return;
        }
        if (ac.var_int_a == 176) {
            this.b(graphics, 160, 204);
            com.xy.a.a(graphics, string, 32 + this.var_int_n, 44, 115, 130, 0);
            return;
        }
        if (ac.var_int_a == 208) {
            this.b(graphics, 160, 204);
            com.xy.a.a(graphics, string, 42 + this.var_int_n, 54, 128, 105, 0);
            return;
        }
        if (ac.var_int_a == 240) {
            this.b(graphics, 220, 260);
            com.xy.a.a(graphics, string, 42 + this.var_int_n, 74, 158, 185, 0);
            return;
        }
        if (ac.var_int_a == 320) {
            this.b(graphics, 260, 240);
            com.xy.a.a(graphics, string, 62 + this.var_int_n, 40, 198, 160, 0);
            return;
        }
        if (ac.var_int_a == 360) {
            this.b(graphics, 320, 430);
            com.xy.a.a(graphics, string, 76 + this.var_int_n, 178, 212, 320, 0);
        }
    }

    private void a(Graphics graphics, int n2) {
        if (this.var_int_i == 0) {
            return;
        }
        Image[] imageArray = new Image[6];
        Image[] imageArray2 = imageArray;
        imageArray[0] = this.var_javax_microedition_lcdui_Image_arr_b[0];
        imageArray2[1] = this.var_javax_microedition_lcdui_Image_arr_b[0];
        imageArray2[2] = this.var_javax_microedition_lcdui_Image_arr_b[2];
        imageArray2[3] = this.var_javax_microedition_lcdui_Image_arr_b[4];
        imageArray2[4] = this.var_javax_microedition_lcdui_Image_arr_b[6];
        imageArray2[5] = this.var_javax_microedition_lcdui_Image_arr_b[6];
        graphics.setClip(0, 0, ac.var_int_a, ac.var_int_b);
        if (((byte)n2 & 1) != 0) {
            imageArray2[0] = this.var_javax_microedition_lcdui_Image_arr_b[1];
        }
        if (((byte)n2 & 2) != 0) {
            imageArray2[1] = this.var_javax_microedition_lcdui_Image_arr_b[1];
        }
        if (((byte)n2 & 4) != 0) {
            imageArray2[2] = this.var_javax_microedition_lcdui_Image_arr_b[3];
        }
        if (((byte)n2 & 8) != 0) {
            imageArray2[3] = this.var_javax_microedition_lcdui_Image_arr_b[5];
        }
        if (((byte)n2 & 0x10) != 0) {
            imageArray2[4] = this.var_javax_microedition_lcdui_Image_arr_b[7];
        }
        if (((byte)n2 & 0x20) != 0) {
            imageArray2[5] = this.var_javax_microedition_lcdui_Image_arr_b[7];
        }
        graphics.drawImage(imageArray2[0], (ac.var_int_a >> 1) - 82, ac.var_int_b, 40);
        graphics.drawRegion(imageArray2[1], 0, 0, imageArray2[1].getWidth(), imageArray2[1].getHeight(), 2, (ac.var_int_a >> 1) + 82, ac.var_int_b, 36);
        graphics.drawImage(imageArray2[2], ac.var_int_a >> 1, ac.var_int_b, 33);
        graphics.drawImage(imageArray2[3], ac.var_int_a >> 1, 0, 17);
        graphics.drawImage(imageArray2[4], (ac.var_int_a >> 1) - 82, ac.var_int_b - 90, 40);
        graphics.drawRegion(imageArray2[5], 0, 0, imageArray2[1].getWidth(), imageArray2[1].getHeight(), 2, (ac.var_int_a >> 1) + 82, ac.var_int_b - 90, 36);
    }

    public static int int_a(int n2) {
        return n2 - var_int_d;
    }

    public static int b(int n2) {
        return n2 * ac.var_int_a >> 7;
    }

    public static int c(int n2) {
        return n2 * ac.var_int_b >> 7;
    }

    static {
        var_java_lang_String_a = "";
        var_boolean_b = false;
        var_int_l = 0;
        var_int_c = 0;
        var_int_m = 0;
        var_boolean_c = false;
        var_byte_d = 0;
        var_com_xy_c_arr_a = new c[300];
        var_java_lang_String_arr_a = new String[]{"", ""};
        var_javax_microedition_lcdui_Image_arr_a = new Image[19];
    }
}

