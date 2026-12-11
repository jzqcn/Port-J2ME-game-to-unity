/*
 * Decompiled with CFR 0.152.
 */
package com.xy;

import com.xy.a;
import com.xy.ac;
import com.xy.l;
import com.xy.q;
import com.xy.r;
import javax.microedition.lcdui.Graphics;

public final class j
extends l {
    private r var_com_xy_r_a;
    private int var_int_a;

    public j(int n2, int n3, int n4, r r2) {
        this.a(n2, n3);
        this.void_a(4096);
        int n5 = n4;
        n4 = n3;
        n3 = n2;
        j j2 = this;
        int n6 = 0;
        int n7 = 0;
        switch (n5) {
            case 0: {
                n6 = 148;
                n7 = n4 + (148 - n3);
                break;
            }
            case 1: {
                n6 = 148;
                n7 = n4 - (148 - n3);
                break;
            }
            case 2: {
                n6 = -20;
                n7 = n4 - (n3 - -20);
                break;
            }
            case 3: {
                n6 = -20;
                n7 = n4 + (n3 - -20);
            }
        }
        j2.b(n6, n7);
        this.var_com_xy_r_a = r2;
        this.var_int_a = 0;
        this.c((byte)0);
    }

    public final void a(byte by) {
        switch (by) {
            case 0: {
                this.var_int_a = 0;
            }
        }
    }

    public final void b(byte by) {
        switch (by) {
            case 0: {
                if (!this.boolean_a()) break;
                this.var_com_xy_r_a.a(this);
            }
        }
    }

    public final void a(Graphics graphics) {
        graphics.setClip(0, 0, ac.var_int_a, ac.var_int_b);
        int n2 = this.var_com_xy_r_a.var_javax_microedition_lcdui_Image_a.getWidth();
        int n3 = this.var_com_xy_r_a.var_javax_microedition_lcdui_Image_a.getHeight() / 3;
        com.xy.a.a(graphics, this.var_com_xy_r_a.var_javax_microedition_lcdui_Image_a, this.d - n2 / 2, this.e - n3 / 2, 0, this.var_int_a * n3, n2, n3);
        this.var_int_a = (this.var_int_a + 1) % 3;
    }

    public final int int_a() {
        if (q.var_int_f > this.d - 20 && q.var_int_f < this.d + 20 && q.var_int_g > this.e - 20 && q.var_int_g < this.e + 20) {
            return 0;
        }
        return -1;
    }
}

