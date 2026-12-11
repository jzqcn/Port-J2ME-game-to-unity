/*
 * Decompiled with CFR 0.152.
 */
package com.xy;

import com.xy.a;
import com.xy.ab;
import com.xy.ac;
import com.xy.c;
import com.xy.e;
import com.xy.g;
import com.xy.x;
import com.xy.y;
import java.util.Vector;
import javax.microedition.lcdui.Graphics;
import javax.microedition.lcdui.Image;

public final class q {
    public static int var_int_a;
    public static int var_int_b;
    public static short var_short_a;
    public static int var_int_c;
    public static int var_int_d;
    private static int y;
    public static int var_int_e;
    public static int var_int_f;
    public static int var_int_g;
    private static int z;
    public static int var_int_h;
    private static short var_short_i;
    public static short var_short_b;
    public static boolean var_boolean_a;
    public static String var_java_lang_String_a;
    public static int var_int_i;
    public static int j;
    public static int k;
    public static int l;
    private static int A;
    private static int B;
    private static int C;
    private static g[] var_com_xy_g_arr_a;
    private static Vector var_java_util_Vector_a;
    private static Vector var_java_util_Vector_b;
    public static int[] var_int_arr_a;
    public static short var_short_c;
    public static short var_short_d;
    public static int m;
    public static int n;
    public static int o;
    public static int p;
    public static int q;
    public static int r;
    public static int s;
    public static int t;
    public static int u;
    public static int v;
    public static short var_short_e;
    public static boolean var_boolean_b;
    public static short var_short_f;
    private static boolean var_boolean_d;
    private static int D;
    private static int E;
    private static int F;
    private static int G;
    private static int H;
    private static int I;
    private static int J;
    private static int K;
    private static int L;
    private static int M;
    public static int w;
    public static int x;
    public static boolean var_boolean_c;
    public static short var_short_g;
    public static short var_short_h;
    public static Image var_javax_microedition_lcdui_Image_a;

    public static void a(byte by, int n2, int n3, int n4) {
        var_short_c = 0;
        var_short_d = 0;
        m = 0;
        com.xy.q.b((byte)0, n2, n3, n4);
    }

    public static void b(byte by, int n2, int n3, int n4) {
        var_boolean_b = true;
        var_boolean_a = false;
        var_boolean_c = true;
        x = 0;
        G = 0;
        var_short_h = by;
        var_short_g = by;
        var_int_h = 0;
        z = n2;
        var_int_c = n3;
        var_int_d = n4;
        p = q;
        H = 0;
        var_java_util_Vector_b.removeAllElements();
        var_java_util_Vector_a.removeAllElements();
    }

    public static void void_a() {
        var_short_e = (short)3;
        var_short_f = (short)-1;
    }

    public static void b() {
        int n2;
        var_short_h = var_short_g;
        --w;
        --x;
        switch (var_short_h) {
            case 0: {
                com.xy.q.f();
                break;
            }
            case 1: {
                com.xy.q.f();
                com.xy.q.e();
                ++var_int_h;
                var_int_h = 0;
                var_short_g = (short)5;
                break;
            }
            case 2: {
                com.xy.q.f();
                com.xy.q.e();
                ++var_int_h;
                var_int_h = 0;
                G = 0;
                var_short_g = 1;
                break;
            }
            case 3: {
                com.xy.q.f();
                com.xy.q.e();
                ++var_int_h;
                var_int_h = 0;
                var_short_g = (short)8;
                break;
            }
            case 4: {
                com.xy.q.f();
                com.xy.q.e();
                ++var_int_h;
                var_int_h = 0;
                G = 0;
                var_short_g = (short)3;
                break;
            }
            case 5: {
                com.xy.q.e();
                if (++var_int_h == 1) {
                    com.xy.q.f();
                    var_short_i = 0;
                    H = var_short_a == 1 && x > 0 ? -11 : K;
                    var_int_d += H;
                    break;
                }
                com.xy.q.g();
                if (com.xy.q.boolean_a()) break;
                if (var_int_h > 2) {
                    ++H;
                }
                var_int_d += H;
                if (H <= 1) break;
                var_int_h = 0;
                var_short_g = (short)10;
                break;
            }
            case 6: {
                com.xy.q.e();
                com.xy.q.g();
                if (++var_int_h == 1) {
                    H = L;
                    if (var_short_i == 2) {
                        H = -7;
                    }
                }
                if (com.xy.q.boolean_a()) break;
                var_int_d += H;
                if (++H <= 1) break;
                var_int_h = 0;
                var_short_g = (short)10;
                break;
            }
            case 8: {
                com.xy.q.e();
                com.xy.q.g();
                if (++var_int_h == 1) {
                    var_short_i = 0;
                    H = J;
                    var_int_d += H;
                    break;
                }
                if (com.xy.q.boolean_a()) break;
                if (var_int_h > 2) {
                    ++H;
                }
                var_int_d += H;
                if (H <= 1) break;
                var_int_h = 0;
                var_short_g = (short)10;
                break;
            }
            case 9: {
                com.xy.q.e();
                com.xy.q.g();
                if (++var_int_h == 1) {
                    var_short_i = 0;
                    H = I;
                    var_int_d += H;
                    ++H;
                    break;
                }
                if (com.xy.q.boolean_a()) break;
                var_int_d += H;
                if (++H <= 1) break;
                var_int_h = 0;
                var_short_g = (short)10;
                break;
            }
            case 10: {
                com.xy.q.e();
                ++var_int_h;
                com.xy.q.g();
                if (com.xy.q.boolean_a()) break;
                if (var_int_h == 1) {
                    var_int_d += ++H;
                    break;
                }
                if (++H > 7) {
                    H = 7;
                }
                var_int_d += H;
                if (var_int_g <= ac.var_int_b + 20) break;
                var_int_h = 0;
                var_short_g = (short)12;
                break;
            }
            case 11: {
                com.xy.q.g();
                if (++var_int_h == 1) {
                    com.xy.a.e();
                    w = 50;
                    H = M;
                    if (var_short_d >= 10) {
                        var_com_xy_g_arr_a = new g[10];
                    } else if (var_short_d > 0) {
                        var_com_xy_g_arr_a = new g[4];
                    }
                    if (var_com_xy_g_arr_a != null) {
                        for (n2 = 0; n2 < var_com_xy_g_arr_a.length; ++n2) {
                            com.xy.q.var_com_xy_g_arr_a[n2] = new g(var_int_f, var_int_g);
                        }
                    }
                    if (var_short_d == 0) {
                        var_int_h = 0;
                        var_short_g = (short)12;
                        break;
                    }
                    if ((var_short_d = (short)(var_short_d - 10)) >= 0) break;
                    var_short_d = 0;
                    break;
                }
                if (++H > 7) {
                    H = 7;
                }
                var_int_d += H;
                if (var_int_g <= ac.var_int_b + 20) break;
                var_int_h = 0;
                var_short_g = (short)12;
                break;
            }
            case 12: {
                if (++var_int_h == 1) {
                    H = J;
                    break;
                }
                if (++H > 7) {
                    H = 7;
                    if (var_int_g > ac.var_int_b + 20) {
                        var_int_h = 0;
                        if ((var_short_e = (short)(var_short_e - 1)) <= 0) {
                            var_short_e = 0;
                        }
                        com.xy.x.a((byte)20, true);
                    }
                }
                var_int_d += H;
                break;
            }
            case 13: {
                ++var_int_h;
                com.xy.q.g();
                var_int_d -= 5;
                if (com.xy.x.var_com_xy_c_a == null || com.xy.x.var_int_d > ac.var_int_b / 4) break;
                var_int_h = 0;
                var_short_g = (short)10;
            }
        }
        if (var_com_xy_g_arr_a != null) {
            for (n2 = 0; n2 < var_com_xy_g_arr_a.length; ++n2) {
                if (var_com_xy_g_arr_a[n2] == null) continue;
                var_com_xy_g_arr_a[n2].void_a();
            }
        }
        if (var_com_xy_g_arr_a != null) {
            for (n2 = 0; n2 < var_com_xy_g_arr_a.length; ++n2) {
                int[] nArray;
                if (var_com_xy_g_arr_a[n2] == null || (nArray = var_com_xy_g_arr_a[n2].int_arr_a())[1] >= ac.var_int_b + 30) {
                    continue;
                }
                break;
            }
        } else {
            var_com_xy_g_arr_a = null;
        }
        y = com.xy.x.b(var_int_c);
        var_int_e = com.xy.x.c(var_int_d);
        var_int_f = y;
        var_int_g = com.xy.x.int_a(var_int_e);
    }

    private static boolean boolean_a() {
        int n2 = 1;
        if (var_short_a == 0 && x > 0) {
            n2 = 2;
        }
        if (var_short_i < n2 && (com.xy.e.var_byte_arr_a[4] == 1 || com.xy.e.var_byte_arr_a[0] == 1 || com.xy.e.var_byte_arr_a[8] == 1 || com.xy.e.var_byte_arr_a[9] == 1) && H > L) {
            var_short_i = (short)(var_short_i + 1);
            var_int_h = 0;
            var_short_g = (short)6;
            var_int_d += L;
            return true;
        }
        return false;
    }

    private static void e() {
        int n2;
        if (var_short_a == 3 && x > 0) {
            for (n2 = 0; n2 < com.xy.x.var_com_xy_c_arr_a.length; ++n2) {
                if (com.xy.x.var_com_xy_c_arr_a[n2] == null || com.xy.x.var_com_xy_c_arr_a[n2].var_byte_a < 10 || com.xy.x.var_com_xy_c_arr_a[n2].var_byte_a > 16 || !com.xy.x.var_com_xy_c_arr_a[n2].a(ac.var_int_b / 10, 0) || com.xy.x.var_com_xy_c_arr_a[n2].var_boolean_a) continue;
                com.xy.x.var_com_xy_c_arr_a[n2].var_boolean_a = true;
                var_java_util_Vector_a.addElement(com.xy.x.var_com_xy_c_arr_a[n2]);
                var_java_util_Vector_b.addElement(new ab(var_int_c, var_int_d));
            }
        }
        for (n2 = 0; n2 < var_java_util_Vector_b.size(); ++n2) {
            ab ab2 = (ab)var_java_util_Vector_b.elementAt(n2);
            if (ab2.var_boolean_a) continue;
            c c2 = (c)var_java_util_Vector_a.elementAt(n2);
            int n3 = c2.var_short_b + (c2.var_short_e / 2 << 7) / ac.var_int_b;
            int n4 = c2.var_short_a + (c2.var_short_d / 2 << 7) / ac.var_int_a;
            ab ab3 = ab2;
            int[] nArray = com.xy.a.a(ab3.var_int_a, ab3.b, n4, n3, 1 * ac.var_int_a >> 7);
            ab3.var_int_a += nArray[0];
            ab3.b += nArray[1];
            if (ab2.var_int_a <= c2.var_short_a || ab2.var_int_a >= c2.var_short_a + (c2.var_short_d << 7) / ac.var_int_a || ab2.b <= c2.var_short_b || ab2.b >= c2.var_short_b + (c2.var_short_e << 7) / ac.var_int_b || c2.var_byte_b != 0) continue;
            c2.b();
            ab2.var_boolean_a = true;
        }
    }

    public static void c() {
        if (G > 0) {
            var_boolean_d = true;
            var_int_h = 0;
            var_short_g = (short)6;
            var_short_h = (short)6;
            G = -6;
            F = D;
            return;
        }
        var_boolean_d = true;
        var_int_h = 0;
        var_short_g = (short)6;
        var_short_h = (short)6;
        G = 6;
        E = D;
    }

    public static void d() {
        var_boolean_d = true;
        var_int_h = 0;
        var_short_g = (short)6;
        var_short_h = (short)6;
        G = -6;
        F = D;
    }

    private static void f() {
        if (com.xy.e.var_byte_arr_a[2] == 1 || com.xy.e.var_byte_arr_a[8] == 1) {
            E = 0;
        }
        if (com.xy.e.var_byte_arr_a[3] == 1 || com.xy.e.var_byte_arr_a[9] == 1) {
            F = 0;
        }
    }

    private static void g() {
        if (!var_boolean_d) {
            if (com.xy.e.var_byte_arr_a[2] == -1 || com.xy.e.var_byte_arr_a[8] == -1) {
                E = D;
            }
            if (com.xy.e.var_byte_arr_a[3] == -1 || com.xy.e.var_byte_arr_a[9] == -1) {
                F = D;
            }
            if (com.xy.e.var_byte_arr_a[2] == 1 || com.xy.e.var_byte_arr_a[8] == 1) {
                z = 0;
                G = -2;
                E = 0;
            }
            if (com.xy.e.var_byte_arr_a[2] == 2 || com.xy.e.var_byte_arr_a[8] == 2) {
                if (E <= 0) {
                    z = 0;
                    G = -4;
                } else {
                    --E;
                }
            }
            if (com.xy.e.var_byte_arr_a[3] == 1 || com.xy.e.var_byte_arr_a[9] == 1) {
                z = 1;
                G = 2;
                F = 0;
            }
            if (com.xy.e.var_byte_arr_a[3] == 2 || com.xy.e.var_byte_arr_a[9] == 2) {
                if (F <= 0) {
                    z = 1;
                    G = 4;
                } else {
                    --F;
                }
            }
            var_int_c += G;
            if (G > 0) {
                if (com.xy.x.var_int_c % 2 == 0) {
                    --G;
                }
            } else if (G < 0 && com.xy.x.var_int_c % 2 == 0) {
                ++G;
            }
        }
        var_boolean_d = false;
        if (var_int_c <= 0) {
            var_int_c = 0;
            return;
        }
        if (var_int_c >= 128) {
            var_int_c = 128;
        }
    }

    public static void a(Graphics graphics) {
        int n2;
        int n3;
        int n4;
        y = com.xy.x.b(var_int_c);
        var_int_e = com.xy.x.c(var_int_d);
        var_int_f = y;
        var_int_g = com.xy.x.int_a(var_int_e);
        if (x > 0 && com.xy.x.var_javax_microedition_lcdui_Image_e != null) {
            n4 = com.xy.x.var_javax_microedition_lcdui_Image_e.getHeight() / 4;
            com.xy.a.b(graphics, com.xy.x.var_javax_microedition_lcdui_Image_e, var_int_f, var_int_g + 5, 0, n4 * (com.xy.x.var_int_c % 4), com.xy.x.var_javax_microedition_lcdui_Image_e.getWidth(), n4);
        }
        block0 : switch (var_short_h) {
            case 0: {
                com.xy.a.b(graphics, var_javax_microedition_lcdui_Image_a, var_int_f, var_int_g, ac.var_short_arr_arr_arr_a[var_short_a][z * 9][0], ac.var_short_arr_arr_arr_a[var_short_a][z * 9][1], ac.var_short_arr_arr_arr_a[var_short_a][z * 9][2], ac.var_short_arr_arr_arr_a[var_short_a][z * 9][3]);
                var_int_a = ac.var_short_arr_arr_arr_a[var_short_a][z * 9][2];
                var_int_b = ac.var_short_arr_arr_arr_a[var_short_a][z * 9][3];
                break;
            }
            case 1: 
            case 2: 
            case 3: 
            case 4: {
                com.xy.a.b(graphics, var_javax_microedition_lcdui_Image_a, var_int_f, var_int_g, ac.var_short_arr_arr_arr_a[var_short_a][3 + z * 9][0], ac.var_short_arr_arr_arr_a[var_short_a][3 + z * 9][1], ac.var_short_arr_arr_arr_a[var_short_a][3 + z * 9][2], ac.var_short_arr_arr_arr_a[var_short_a][3 + z * 9][3]);
                var_int_a = ac.var_short_arr_arr_arr_a[var_short_a][3 + z * 9][2];
                var_int_b = ac.var_short_arr_arr_arr_a[var_short_a][3 + z * 9][3];
                break;
            }
            case 5: 
            case 6: 
            case 8: {
                switch (var_int_h % 3) {
                    case 0: {
                        com.xy.a.b(graphics, var_javax_microedition_lcdui_Image_a, var_int_f, var_int_g, ac.var_short_arr_arr_arr_a[var_short_a][5 + z * 9][0], ac.var_short_arr_arr_arr_a[var_short_a][5 + z * 9][1], ac.var_short_arr_arr_arr_a[var_short_a][5 + z * 9][2], ac.var_short_arr_arr_arr_a[var_short_a][5 + z * 9][3]);
                        var_int_a = ac.var_short_arr_arr_arr_a[var_short_a][5 + z * 9][2];
                        var_int_b = ac.var_short_arr_arr_arr_a[var_short_a][5 + z * 9][3];
                        break;
                    }
                    case 1: {
                        com.xy.a.b(graphics, var_javax_microedition_lcdui_Image_a, var_int_f, var_int_g, ac.var_short_arr_arr_arr_a[var_short_a][8 + z * 9][0], ac.var_short_arr_arr_arr_a[var_short_a][8 + z * 9][1], ac.var_short_arr_arr_arr_a[var_short_a][8 + z * 9][2], ac.var_short_arr_arr_arr_a[var_short_a][8 + z * 9][3]);
                        var_int_a = ac.var_short_arr_arr_arr_a[var_short_a][8 + z * 9][2];
                        var_int_b = ac.var_short_arr_arr_arr_a[var_short_a][8 + z * 9][3];
                        break;
                    }
                    case 2: {
                        com.xy.a.b(graphics, var_javax_microedition_lcdui_Image_a, var_int_f, var_int_g, ac.var_short_arr_arr_arr_a[var_short_a][7 + z * 9][0], ac.var_short_arr_arr_arr_a[var_short_a][7 + z * 9][1], ac.var_short_arr_arr_arr_a[var_short_a][7 + z * 9][2], ac.var_short_arr_arr_arr_a[var_short_a][7 + z * 9][3]);
                        var_int_a = ac.var_short_arr_arr_arr_a[var_short_a][7 + z * 9][2];
                        var_int_b = ac.var_short_arr_arr_arr_a[var_short_a][7 + z * 9][3];
                    }
                }
                break;
            }
            case 9: {
                if (H > K) {
                    switch (var_int_h % 3) {
                        case 0: {
                            com.xy.a.b(graphics, var_javax_microedition_lcdui_Image_a, var_int_f, var_int_g, ac.var_short_arr_arr_arr_a[var_short_a][5 + z * 9][0], ac.var_short_arr_arr_arr_a[var_short_a][5 + z * 9][1], ac.var_short_arr_arr_arr_a[var_short_a][5 + z * 9][2], ac.var_short_arr_arr_arr_a[var_short_a][5 + z * 9][3]);
                            var_int_a = ac.var_short_arr_arr_arr_a[var_short_a][5 + z * 9][2];
                            var_int_b = ac.var_short_arr_arr_arr_a[var_short_a][5 + z * 9][3];
                            break;
                        }
                        case 1: {
                            com.xy.a.b(graphics, var_javax_microedition_lcdui_Image_a, var_int_f, var_int_g, ac.var_short_arr_arr_arr_a[var_short_a][8 + z * 9][0], ac.var_short_arr_arr_arr_a[var_short_a][8 + z * 9][1], ac.var_short_arr_arr_arr_a[var_short_a][8 + z * 9][2], ac.var_short_arr_arr_arr_a[var_short_a][8 + z * 9][3]);
                            var_int_a = ac.var_short_arr_arr_arr_a[var_short_a][8 + z * 9][2];
                            var_int_b = ac.var_short_arr_arr_arr_a[var_short_a][8 + z * 9][3];
                            break;
                        }
                        case 2: {
                            com.xy.a.b(graphics, var_javax_microedition_lcdui_Image_a, var_int_f, var_int_g, ac.var_short_arr_arr_arr_a[var_short_a][7 + z * 9][0], ac.var_short_arr_arr_arr_a[var_short_a][7 + z * 9][1], ac.var_short_arr_arr_arr_a[var_short_a][7 + z * 9][2], ac.var_short_arr_arr_arr_a[var_short_a][7 + z * 9][3]);
                            var_int_a = ac.var_short_arr_arr_arr_a[var_short_a][7 + z * 9][2];
                            var_int_b = ac.var_short_arr_arr_arr_a[var_short_a][7 + z * 9][3];
                        }
                    }
                } else {
                    com.xy.a.b(graphics, var_javax_microedition_lcdui_Image_a, var_int_f, var_int_g, ac.var_short_arr_arr_arr_a[var_short_a][1 + z * 9][0], ac.var_short_arr_arr_arr_a[var_short_a][1 + z * 9][1], ac.var_short_arr_arr_arr_a[var_short_a][1 + z * 9][2], ac.var_short_arr_arr_arr_a[var_short_a][1 + z * 9][3]);
                }
                var_int_a = ac.var_short_arr_arr_arr_a[var_short_a][1 + z * 9][2];
                var_int_b = ac.var_short_arr_arr_arr_a[var_short_a][1 + z * 9][3];
                break;
            }
            case 10: {
                com.xy.a.b(graphics, var_javax_microedition_lcdui_Image_a, var_int_f, var_int_g, ac.var_short_arr_arr_arr_a[var_short_a][2 + z * 9][0], ac.var_short_arr_arr_arr_a[var_short_a][2 + z * 9][1], ac.var_short_arr_arr_arr_a[var_short_a][2 + z * 9][2], ac.var_short_arr_arr_arr_a[var_short_a][2 + z * 9][3]);
                var_int_a = ac.var_short_arr_arr_arr_a[var_short_a][2 + z * 9][2];
                var_int_b = ac.var_short_arr_arr_arr_a[var_short_a][2 + z * 9][3];
                break;
            }
            case 11: {
                if (w <= 0 || w % 2 != 0) break;
                com.xy.a.b(graphics, var_javax_microedition_lcdui_Image_a, var_int_f, var_int_g, ac.var_short_arr_arr_arr_a[var_short_a][4 + z * 9][0], ac.var_short_arr_arr_arr_a[var_short_a][4 + z * 9][1], ac.var_short_arr_arr_arr_a[var_short_a][4 + z * 9][2], ac.var_short_arr_arr_arr_a[var_short_a][4 + z * 9][3]);
                var_int_a = ac.var_short_arr_arr_arr_a[var_short_a][4 + z * 9][2];
                var_int_b = ac.var_short_arr_arr_arr_a[var_short_a][4 + z * 9][3];
                break;
            }
            case 12: {
                com.xy.a.b(graphics, var_javax_microedition_lcdui_Image_a, var_int_f, var_int_g, ac.var_short_arr_arr_arr_a[var_short_a][6 + z * 9][0], ac.var_short_arr_arr_arr_a[var_short_a][6 + z * 9][1], ac.var_short_arr_arr_arr_a[var_short_a][6 + z * 9][2], ac.var_short_arr_arr_arr_a[var_short_a][6 + z * 9][3]);
                var_int_a = ac.var_short_arr_arr_arr_a[var_short_a][6 + z * 9][2];
                var_int_b = ac.var_short_arr_arr_arr_a[var_short_a][6 + z * 9][3];
                break;
            }
            case 13: {
                switch (var_int_h % 3) {
                    case 0: {
                        com.xy.a.b(graphics, var_javax_microedition_lcdui_Image_a, var_int_f, var_int_g, ac.var_short_arr_arr_arr_a[var_short_a][5 + z * 9][0], ac.var_short_arr_arr_arr_a[var_short_a][5 + z * 9][1], ac.var_short_arr_arr_arr_a[var_short_a][5 + z * 9][2], ac.var_short_arr_arr_arr_a[var_short_a][5 + z * 9][3]);
                        var_int_a = ac.var_short_arr_arr_arr_a[var_short_a][5 + z * 9][2];
                        var_int_b = ac.var_short_arr_arr_arr_a[var_short_a][5 + z * 9][3];
                        break block0;
                    }
                    case 1: {
                        com.xy.a.b(graphics, var_javax_microedition_lcdui_Image_a, var_int_f, var_int_g, ac.var_short_arr_arr_arr_a[var_short_a][8 + z * 9][0], ac.var_short_arr_arr_arr_a[var_short_a][8 + z * 9][1], ac.var_short_arr_arr_arr_a[var_short_a][8 + z * 9][2], ac.var_short_arr_arr_arr_a[var_short_a][8 + z * 9][3]);
                        var_int_a = ac.var_short_arr_arr_arr_a[var_short_a][8 + z * 9][2];
                        var_int_b = ac.var_short_arr_arr_arr_a[var_short_a][8 + z * 9][3];
                        break block0;
                    }
                    case 2: {
                        com.xy.a.b(graphics, var_javax_microedition_lcdui_Image_a, var_int_f, var_int_g, ac.var_short_arr_arr_arr_a[var_short_a][7 + z * 9][0], ac.var_short_arr_arr_arr_a[var_short_a][7 + z * 9][1], ac.var_short_arr_arr_arr_a[var_short_a][7 + z * 9][2], ac.var_short_arr_arr_arr_a[var_short_a][7 + z * 9][3]);
                        var_int_a = ac.var_short_arr_arr_arr_a[var_short_a][7 + z * 9][2];
                        var_int_b = ac.var_short_arr_arr_arr_a[var_short_a][7 + z * 9][3];
                    }
                }
            }
        }
        if (var_com_xy_g_arr_a != null) {
            for (n4 = 0; n4 < var_com_xy_g_arr_a.length; ++n4) {
                if (var_com_xy_g_arr_a[n4] == null) continue;
                var_com_xy_g_arr_a[n4].a(graphics);
            }
        }
        if (x > 0 && com.xy.x.var_javax_microedition_lcdui_Image_f != null) {
            if (ac.var_int_a == 176) {
                n4 = com.xy.x.var_javax_microedition_lcdui_Image_f.getHeight() / 2;
                com.xy.a.b(graphics, com.xy.x.var_javax_microedition_lcdui_Image_f, var_int_f, var_int_g + 5, 0, n4 * (com.xy.x.var_int_c / 2 % 2), com.xy.x.var_javax_microedition_lcdui_Image_f.getWidth(), n4);
            } else {
                n4 = com.xy.x.var_javax_microedition_lcdui_Image_f.getHeight() / 4;
                com.xy.a.b(graphics, com.xy.x.var_javax_microedition_lcdui_Image_f, var_int_f, var_int_g + 5, 0, n4 * (com.xy.x.var_int_c % 4), com.xy.x.var_javax_microedition_lcdui_Image_f.getWidth(), n4);
            }
        }
        if (var_short_h == 6) {
            if (var_short_i == 0 || var_short_i == 1) {
                if (com.xy.x.var_javax_microedition_lcdui_Image_g != null) {
                    if (ac.var_int_a == 176) {
                        n4 = com.xy.x.var_javax_microedition_lcdui_Image_g.getWidth();
                        n3 = com.xy.x.var_javax_microedition_lcdui_Image_g.getHeight() / 2;
                        com.xy.a.b(graphics, com.xy.x.var_javax_microedition_lcdui_Image_g, var_int_f, var_int_g + 5, 0, n3 * (com.xy.x.var_int_c / 2 % 2), n4, n3);
                    } else {
                        n4 = com.xy.x.var_javax_microedition_lcdui_Image_g.getWidth() / 2;
                        n3 = com.xy.x.var_javax_microedition_lcdui_Image_g.getHeight() / 4;
                        com.xy.a.b(graphics, com.xy.x.var_javax_microedition_lcdui_Image_g, var_int_f, var_int_g + 5, z * n4, n3 * (com.xy.x.var_int_c % 4), n4, n3);
                    }
                }
            } else if (var_short_i == 2 && com.xy.x.var_javax_microedition_lcdui_Image_h != null) {
                n4 = com.xy.x.var_javax_microedition_lcdui_Image_h.getHeight() / 4;
                n3 = com.xy.x.var_javax_microedition_lcdui_Image_h.getWidth() / 2;
                com.xy.a.b(graphics, com.xy.x.var_javax_microedition_lcdui_Image_h, var_int_f, var_int_g + 5, z * n3, n4 * (com.xy.x.var_int_c % 4), n3, n4);
            }
        }
        Graphics graphics2 = graphics;
        for (n3 = 0; n3 < var_java_util_Vector_b.size(); ++n3) {
            ab ab2 = (ab)var_java_util_Vector_b.elementAt(n3);
            if (ab2.var_boolean_a) continue;
            Graphics graphics3 = graphics2;
            ab ab3 = ab2;
            int n5 = com.xy.x.b(ab3.var_int_a);
            n2 = com.xy.x.c(ab3.b);
            n2 = com.xy.x.int_a(n2);
            com.xy.a.b(graphics3, com.xy.x.var_javax_microedition_lcdui_Image_b, n5, n2);
        }
        int n6 = var_int_g - 26;
        n3 = var_int_f;
        graphics2 = graphics;
        n2 = var_java_lang_String_a.length();
        int n7 = n2 * 13;
        if (--j == var_int_i - 1) {
            C = -20;
            A = n3;
            B = n6;
        }
        B += C;
        C += 5;
        if (j > 0) {
            if (A + n7 > ac.var_int_a) {
                com.xy.a.a(com.xy.x.var_javax_microedition_lcdui_Image_k, com.xy.y.d, graphics2, var_java_lang_String_a, ac.var_int_a - n7 - 10, B, 13, 21, 11, 0, 20, 0);
            } else {
                com.xy.a.a(com.xy.x.var_javax_microedition_lcdui_Image_k, com.xy.y.d, graphics2, var_java_lang_String_a, A - 6, B, 13, 21, 11, 0, 20, 0);
            }
        }
        if (B > ac.var_int_b) {
            k = 0;
            l = 0;
        }
    }

    static {
        var_short_b = (short)10;
        var_java_lang_String_a = "";
        var_int_i = 30;
        var_java_util_Vector_a = new Vector();
        var_java_util_Vector_b = new Vector();
        var_int_arr_a = new int[16];
        q = 300;
        r = 12000;
        u = -1;
        var_short_e = (short)3;
        var_short_f = (short)-1;
        D = 8;
        E = 8;
        F = D;
        I = -19;
        J = -13;
        K = -9;
        L = -5;
        M = -6;
    }
}

