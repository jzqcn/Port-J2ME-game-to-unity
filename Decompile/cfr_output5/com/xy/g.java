/*
 * Decompiled with CFR 0.152.
 */
package com.xy;

import com.xy.a;
import com.xy.x;
import javax.microedition.lcdui.Graphics;

public final class g {
    private int var_int_a;
    private int b;
    private int c;
    private int d;
    private int e;
    private int f;
    private int g;
    private int h;
    private int i;
    private byte var_byte_a;
    private int j = 100;
    private int[] var_int_arr_a = new int[2];

    public g(int n2, int n3) {
        int n4;
        int n5 = com.xy.a.int_a(5, 60);
        int n6 = com.xy.a.int_a(5, 60);
        int n7 = n4 = com.xy.a.int_a(6, 12);
        n4 = n6;
        n6 = n5;
        n5 = n3;
        n3 = n2;
        g g2 = this;
        g2.var_int_arr_a[0] = n3;
        g2.b = n3;
        g2.c = n5;
        g2.d = n6;
        g2.e = n4;
        g2.f = n7;
        n3 = g2.b;
        n5 = g2.c;
        n6 = g2.b + g2.d / 2;
        n4 = g2.c - g2.e;
        n7 = g2.b + g2.d;
        int n8 = g2.c;
        g2.h = ((n5 - n8) * (n3 * n3 - n6 * n6) - (n5 - n4) * (n3 * n3 - n7 * n7)) * g2.j / ((n3 - n7) * (n3 * n3 - n6 * n6) - (n3 - n6) * (n3 * n3 - n7 * n7));
        g2.g = ((n5 - n4) * g2.j - g2.h * (n3 - n6)) / (n3 * n3 - n6 * n6);
        g2.i = n5 * g2.j - g2.g * n3 * n3 - g2.h * n3;
        this.var_byte_a = (byte)com.xy.a.int_a(0, 1);
        this.var_int_a = com.xy.a.int_a(0, 3);
    }

    public final void void_a() {
        g g2 = this;
        g2.var_int_arr_a[1] = (g2.g * g2.b * g2.b + g2.h * g2.b + g2.i) / g2.j;
        g2.b += g2.f;
        g2.var_int_arr_a[0] = g2.var_byte_a == 0 ? g2.var_int_arr_a[0] - g2.f : g2.var_int_arr_a[0] + g2.f;
        g2 = this;
        this.var_int_arr_a = g2.var_int_arr_a;
    }

    public final void a(Graphics graphics) {
        int n2 = x.var_javax_microedition_lcdui_Image_j.getWidth();
        int n3 = x.var_javax_microedition_lcdui_Image_j.getHeight() / 3;
        com.xy.a.a(graphics, x.var_javax_microedition_lcdui_Image_j, this.var_int_arr_a[0], this.var_int_arr_a[1], 0, (x.var_int_c + this.var_int_a) % 3 * n3, n2, n3);
    }

    public final int[] int_arr_a() {
        return this.var_int_arr_a;
    }
}

