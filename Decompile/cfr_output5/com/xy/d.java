/*
 * Decompiled with CFR 0.152.
 */
package com.xy;

import com.xy.a;
import com.xy.ac;
import com.xy.l;
import com.xy.q;
import com.xy.w;
import javax.microedition.lcdui.Graphics;

public final class d
extends l {
    private int var_int_a;
    private int b;
    private w var_com_xy_w_a;

    public d(int n2, int n3, w w2) {
        this.a(n2, n3);
        this.void_a(1228);
        this.c((byte)0);
        this.var_com_xy_w_a = w2;
        this.b = 0;
    }

    public final void a(byte by) {
        switch (by) {
            case 0: {
                this.var_int_a = com.xy.a.int_a(64, 96);
                this.void_a();
                this.b = 0;
            }
        }
    }

    public final void b(byte by) {
        switch (by) {
            case 0: {
                if (this.var_int_a <= 0) {
                    this.var_com_xy_w_a.a(this);
                    return;
                }
                if (this.boolean_a()) {
                    this.void_a();
                }
                --this.var_int_a;
            }
        }
    }

    public final void a(Graphics graphics) {
        graphics.setClip(0, 0, ac.var_int_a, ac.var_int_b);
        int n2 = this.b / 3;
        int n3 = this.var_com_xy_w_a.var_javax_microedition_lcdui_Image_a.getWidth();
        int n4 = this.var_com_xy_w_a.var_javax_microedition_lcdui_Image_a.getHeight() / 2;
        com.xy.a.a(graphics, this.var_com_xy_w_a.var_javax_microedition_lcdui_Image_a, this.d - n3 / 2, this.e - n4 / 2, 0, n2 * n4, n3, n4);
        this.b = (this.b + 1) % 6;
    }

    private void void_a() {
        int n2 = com.xy.a.int_a(0, 127);
        int n3 = com.xy.a.int_a(0, 127);
        this.b(n2, n3);
    }

    public final int int_a() {
        if (q.var_int_f > this.d - 15 && q.var_int_f < this.d + 15 && q.var_int_g > this.e - 15 && q.var_int_g < this.e + 15) {
            return 0;
        }
        return -1;
    }
}

