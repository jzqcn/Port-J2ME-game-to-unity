/*
 * Decompiled with CFR 0.152.
 */
package com.xy;

import com.xy.ac;
import com.xy.l;
import com.xy.q;
import com.xy.x;
import javax.microedition.lcdui.Graphics;

public class i
extends l {
    public int var_int_a;
    private int e;
    public b var_b_a;
    public a var_a_a;
    public boolean var_boolean_a;
    public short var_short_a;
    public int var_int_b;
    public boolean var_boolean_b;

    public i(int n2) {
        this.var_int_a = n2;
        this.e = n2;
        this.var_short_a = 0;
        this.var_boolean_a = false;
    }

    public final void void_a() {
        i i2 = this;
        if (i2.var_boolean_a) {
            i2.var_short_a = (short)(i2.var_short_a + 1);
            if (i2.var_short_a >= 32) {
                i2.var_boolean_a = false;
                i2.var_short_a = 0;
                i2.a(i2.var_int_b, i2.var_boolean_b);
            }
        }
        this.g();
    }

    public final void b(Graphics graphics) {
        graphics.setClip(0, 0, ac.var_int_a, ac.var_int_b);
        this.c(graphics);
        if (x.var_byte_a == 18) {
            this.d(graphics);
        }
    }

    public void c(Graphics graphics) {
    }

    public final void a(int n2, boolean bl) {
        this.var_int_b = n2;
        this.var_boolean_b = bl;
        if (this.var_a_a != null) {
            this.var_a_a.b(this.var_int_b);
            this.var_a_a.a(this.var_boolean_b);
        }
    }

    public void void_b() {
    }

    public final void c() {
        this.var_boolean_a = false;
        this.var_short_a = 0;
        q.var_boolean_a = true;
        q.m += 10000;
        x.var_boolean_b = true;
        this.d();
    }

    public void d() {
    }

    public final int int_a() {
        if (q.var_short_h != 5 && q.var_short_h != 6 && q.var_short_h != 10 && q.var_short_h != 8) {
            return -1;
        }
        for (int i2 = 0; i2 < 5; ++i2) {
            short[][] sArray = this.var_b_a.a(0, this.var_a_a.d(), i2, 0, 0, 0, 0, 0);
            if (sArray == null || sArray.length == 0) continue;
            for (int i3 = 0; i3 < sArray.length; ++i3) {
                if (q.var_int_f <= this.d + sArray[i3][0] || q.var_int_f >= this.d + sArray[i3][0] + sArray[i3][2] || q.var_int_g <= this.e + sArray[i3][1] || q.var_int_g - q.var_int_b >= this.e + sArray[i3][1] + sArray[i3][3]) continue;
                return i2;
            }
        }
        return -1;
    }

    public final void d(Graphics graphics) {
        graphics.setClip(ac.var_int_a >> 2, ac.var_int_b - 11, ac.var_int_a >> 1, 8);
        if (this.var_boolean_a && this.var_short_a % 2 == 1) {
            if (x.var_javax_microedition_lcdui_Image_m != null && x.var_javax_microedition_lcdui_Image_n != null) {
                int n2 = x.var_javax_microedition_lcdui_Image_m.getWidth();
                com.xy.a.a(graphics, x.var_javax_microedition_lcdui_Image_n, (ac.var_int_a - n2) / 2 - x.var_javax_microedition_lcdui_Image_n.getWidth() + 4, ac.var_int_b - 20);
                com.xy.a.a(graphics, x.var_javax_microedition_lcdui_Image_m, (ac.var_int_a - n2) / 2, ac.var_int_b - 20, 0, 25, n2, 14);
                com.xy.a.a(graphics, x.var_javax_microedition_lcdui_Image_m, (ac.var_int_a - n2) / 2, ac.var_int_b - 15, 0, 20, n2 * this.var_int_a / this.e, 5);
                return;
            }
            graphics.setClip(ac.var_int_a >> 2, ac.var_int_b - 11, ac.var_int_a >> 1, 8);
            graphics.setColor(0xFFFF9C);
            graphics.fillRect(ac.var_int_a >> 2, ac.var_int_b - 11, ac.var_int_a >> 1, 8);
            graphics.setColor(65535);
            graphics.fillRect((ac.var_int_a >> 2) + 2, ac.var_int_b - 9, ((ac.var_int_a >> 1) - 4) * this.var_int_a / this.e, 4);
            return;
        }
        if (x.var_javax_microedition_lcdui_Image_m != null && x.var_javax_microedition_lcdui_Image_n != null) {
            int n3 = x.var_javax_microedition_lcdui_Image_m.getWidth();
            com.xy.a.a(graphics, x.var_javax_microedition_lcdui_Image_n, (ac.var_int_a - n3) / 2 - x.var_javax_microedition_lcdui_Image_n.getWidth() + 4, ac.var_int_b - 20);
            com.xy.a.a(graphics, x.var_javax_microedition_lcdui_Image_m, (ac.var_int_a - n3) / 2, ac.var_int_b - 20, 0, 0, n3, 14);
            com.xy.a.a(graphics, x.var_javax_microedition_lcdui_Image_m, (ac.var_int_a - n3) / 2, ac.var_int_b - 15, 0, 20, n3 * this.var_int_a / this.e, 5);
            return;
        }
        graphics.setClip(ac.var_int_a >> 2, ac.var_int_b - 11, ac.var_int_a >> 1, 8);
        graphics.setColor(100);
        graphics.fillRect(ac.var_int_a >> 2, ac.var_int_b - 11, ac.var_int_a >> 1, 8);
        graphics.setColor(0xFF0000);
        graphics.fillRect((ac.var_int_a >> 2) + 2, ac.var_int_b - 9, ((ac.var_int_a >> 1) - 4) * this.var_int_a / this.e, 4);
    }

    public void e() {
        this.var_b_a.a();
        this.var_b_a = null;
        this.var_a_a = null;
    }
}

