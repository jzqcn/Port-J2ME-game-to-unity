/*
 * Decompiled with CFR 0.152.
 */
package com.xy;

import com.xy.ac;
import com.xy.e;
import com.xy.h;
import com.xy.x;
import javax.microedition.lcdui.Graphics;
import javax.microedition.lcdui.Image;

public final class aa {
    private int var_int_a = 0;
    private int var_int_b;
    private byte var_byte_a;
    private Image var_javax_microedition_lcdui_Image_a;
    private Image var_javax_microedition_lcdui_Image_b;
    public static b var_b_a;
    public static a var_a_a;
    private x var_com_xy_x_a;

    public aa(x x2) {
        this.var_com_xy_x_a = x2;
        this.var_byte_a = (byte)10;
        this.var_int_b = 35;
    }

    public final void a() {
        switch (this.var_byte_a) {
            case 0: {
                ++this.var_int_a;
                if (this.var_javax_microedition_lcdui_Image_a == null) {
                    this.var_javax_microedition_lcdui_Image_a = com.xy.a.javax_microedition_lcdui_Image_a(ac.var_java_lang_String_a + "z1");
                }
                if (this.var_int_a != this.var_int_b) break;
                this.var_int_a = 0;
                this.var_byte_a = 1;
                return;
            }
            case 1: {
                ++this.var_int_a;
                this.var_javax_microedition_lcdui_Image_a = null;
                if (this.var_javax_microedition_lcdui_Image_b == null) {
                    this.var_javax_microedition_lcdui_Image_b = com.xy.a.javax_microedition_lcdui_Image_a(ac.var_java_lang_String_a + "z0");
                }
                if (this.var_int_a != this.var_int_b) break;
                this.var_int_a = 0;
                this.var_byte_a = (byte)2;
                return;
            }
            case 2: {
                this.var_javax_microedition_lcdui_Image_b = null;
                if (e.var_byte_arr_a[4] == 1 || e.var_byte_arr_a[6] == 1) {
                    if (h.var_int_a == 0) {
                        h.var_int_a = 2;
                    }
                    x.a((byte)2, true);
                }
                if (e.var_byte_arr_a[5] != 1) break;
                h.var_int_a = 0;
                x.a((byte)2, true);
                return;
            }
            case 10: {
                ++this.var_int_a;
                if (this.var_int_a == 1) {
                    aa.b();
                }
                if (this.var_int_a != this.var_int_b) break;
                this.var_int_a = 0;
                var_a_a.c(1);
                this.var_byte_a = (byte)11;
                return;
            }
            case 11: {
                if (e.var_byte_arr_a[4] == 1 || e.var_byte_arr_a[6] == 1) {
                    var_a_a.b(1);
                    if (h.var_int_a == 0) {
                        h.var_int_a = 2;
                    }
                    this.var_byte_a = (byte)12;
                    this.var_com_xy_x_a.var_com_xy_h_a.a(ac.var_int_arr_a[15], 1);
                }
                if (e.var_byte_arr_a[5] != 1) break;
                var_a_a.b(1);
                h.var_int_a = 0;
                this.var_byte_a = (byte)12;
                return;
            }
            case 12: {
                if (!var_a_a.boolean_a()) break;
                x.a((byte)2, true);
            }
        }
    }

    private static void b() {
        Object[] objectArray = new int[]{};
        var_b_a = new b();
        var_b_a.a(ac.var_java_lang_String_a + "g/gj.dat", null, (int[])objectArray);
        objectArray = ac.var_int_a == 128 ? (Object[])new Image[7] : (Object[])new Image[12];
        for (int i2 = 0; i2 < objectArray.length; ++i2) {
            objectArray[i2] = (int)com.xy.a.javax_microedition_lcdui_Image_a(ac.var_java_lang_String_a + "g/" + i2);
            var_b_a.a(i2, (Image)objectArray[i2]);
        }
        var_a_a = new a(var_b_a);
        var_a_a.b(0);
        var_a_a.a(false);
    }

    public final void a(Graphics graphics) {
        switch (this.var_byte_a) {
            case 0: {
                com.xy.a.b(graphics, 0xFFFFFF);
                if (this.var_javax_microedition_lcdui_Image_a == null) break;
                com.xy.a.b(graphics, 0xFFFFFF);
                graphics.drawImage(this.var_javax_microedition_lcdui_Image_a, ac.var_int_a >> 1, ac.var_int_b >> 1, 3);
                return;
            }
            case 1: {
                com.xy.a.b(graphics, 0xFFFFFF);
                if (this.var_javax_microedition_lcdui_Image_b == null) break;
                graphics.drawImage(this.var_javax_microedition_lcdui_Image_b, ac.var_int_a >> 1, ac.var_int_b >> 1, 3);
                return;
            }
            case 2: {
                com.xy.a.b(graphics, 0xFFFFFF);
                graphics.setColor(0);
                graphics.drawString("\u662f", 1, ac.var_int_b - 1, 36);
                graphics.drawString("\u5426", ac.var_int_a - 1, ac.var_int_b - 1, 40);
                graphics.drawString("\u5f00\u542f\u58f0\u97f3\uff1f", ac.var_int_a >> 1, (ac.var_int_b >> 1) + 20, 17);
                int n2 = ac.var_int_b;
                int n3 = ac.var_int_a;
                n3 = (n3 >> 1) - 32;
                n2 = (n2 >> 1) - 48;
                graphics.setColor(0x505050);
                graphics.fillRoundRect(n3 - 1, n2 - 1, 66, 66, 16, 16);
                graphics.setColor(0xFFFFFF);
                graphics.fillRoundRect(n3, n2, 64, 64, 16, 16);
                graphics.setColor(22708);
                graphics.fillRoundRect(n3 + 2, n2 + 2, 60, 60, 16, 16);
                graphics.setColor(0x505050);
                graphics.fillArc(n3 + 12, (n2 += 2) + 36, 16, 16, 0, 360);
                graphics.fillArc(n3 + 36, n2 + 32, 16, 16, 0, 360);
                graphics.drawLine(n3 + 12 + 8, n2 + 36 + 8, n3 + 12 + 16, n2 + 36 + 8);
                graphics.drawLine(n3 + 36 + 8, n2 + 32 + 8, n3 + 36 + 16, n2 + 32 + 8);
                graphics.fillRect(n3 + 24, n2 + 12, 4, 34);
                graphics.fillRect(n3 + 24, n2 + 12, 24, 4);
                graphics.fillRect(n3 + 48, n2 + 12, 4, 26);
                graphics.setColor(0xFFFFFF);
                graphics.fillArc((n3 -= 2) + 12, (n2 -= 2) + 36, 16, 16, 0, 360);
                graphics.fillArc(n3 + 36, n2 + 32, 16, 16, 0, 360);
                graphics.fillRect(n3 + 24, n2 + 12, 4, 34);
                graphics.fillRect(n3 + 24, n2 + 12, 24, 4);
                graphics.fillRect(n3 + 48, n2 + 12, 4, 26);
                return;
            }
            case 10: {
                com.xy.a.b(graphics, 0);
                if (var_a_a == null) break;
                var_a_a.a(graphics, 0, 0);
                return;
            }
            case 11: {
                com.xy.a.b(graphics, 0);
                var_a_a.a(graphics, 0, 0);
                return;
            }
            case 12: {
                com.xy.a.b(graphics, 0);
                var_a_a.a(graphics, 0, 0);
                var_a_a.void_a();
            }
        }
    }
}

