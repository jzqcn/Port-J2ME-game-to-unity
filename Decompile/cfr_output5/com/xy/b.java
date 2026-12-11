/*
 * Decompiled with CFR 0.152.
 */
package com.xy;

import com.xy.a;
import com.xy.ac;
import javax.microedition.lcdui.Graphics;

public final class b {
    private int b;
    private int c;
    private int d;
    private int e;
    private int f = com.xy.a.int_a();
    private int g;
    private String[] var_java_lang_String_arr_a;
    private String var_java_lang_String_a;
    public int var_int_a;
    private int h;

    public b(String[] stringArray, int n2, int n3, int n4) {
        this.c = n2;
        this.d = n3;
        this.e = n4;
        this.var_java_lang_String_arr_a = stringArray;
    }

    public final void a(int n2) {
        this.f = 22;
    }

    public final void b(int n2) {
        this.g = 2;
    }

    public final void a(Graphics graphics) {
        ++this.b;
        graphics.setClip(0, 0, ac.var_int_a, ac.var_int_b);
        if (this.b % this.g == 0) {
            ++this.h;
        }
        if (this.h > this.var_java_lang_String_arr_a[this.var_int_a].length()) {
            this.h = this.var_java_lang_String_arr_a[this.var_int_a].length();
        }
        this.var_java_lang_String_a = this.var_java_lang_String_arr_a[this.var_int_a].substring(0, this.h);
        String[] stringArray = com.xy.a.a(this.var_java_lang_String_a, this.e);
        for (int i2 = 0; i2 < stringArray.length; ++i2) {
            com.xy.a.b(graphics, stringArray[i2], this.c, this.d + i2 * this.f, 7364673, 0xFFFFFF, 20);
        }
    }

    public final boolean a() {
        if (this.h < this.var_java_lang_String_arr_a[this.var_int_a].length()) {
            this.h = this.var_java_lang_String_arr_a[this.var_int_a].length();
        } else if (this.var_int_a < this.var_java_lang_String_arr_a.length - 1) {
            this.h = 0;
            ++this.var_int_a;
        } else {
            return true;
        }
        return false;
    }
}

