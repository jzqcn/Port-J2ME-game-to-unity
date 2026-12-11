/*
 * Decompiled with CFR 0.152.
 */
package com.xy;

import com.xy.GameRenderer;
import com.xy.GameConfig;
import javax.microedition.lcdui.Graphics;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public final class TextTyper {
    private int b;
    private int c;
    private int d;
    private int e;
    private int f = com.xy.SpriteAnimator.a();
    private int g;
    private String[] a;
    private String a;
    public int a;
    private int h;

    public TextTyper(String[] stringArray, int n2, int n3, int n4) {
        this.c = n2;
        this.d = n3;
        this.e = n4;
        this.a = stringArray;
    }

    public final void a(int n2) {
        this.f = 22;
    }

    public final void b(int n2) {
        this.g = 2;
    }

    public final void a(Graphics graphics) {
        ++this.b;
        graphics.setClip(0, 0, GameConfig.a, GameConfig.b);
        if (this.b % this.g == 0) {
            ++this.h;
        }
        if (this.h > this.a[this.a].length()) {
            this.h = this.a[this.a].length();
        }
        this.a = this.a[this.a].substring(0, this.h);
        String[] stringArray = com.xy.SpriteAnimator.a(this.a, this.e);
        for (int i2 = 0; i2 < stringArray.length; ++i2) {
            com.xy.SpriteAnimator.b(graphics, stringArray[i2], this.c, this.d + i2 * this.f, 7364673, 0xFFFFFF, 20);
        }
    }

    public final boolean a() {
        if (this.h < this.a[this.a].length()) {
            this.h = this.a[this.a].length();
        } else if (this.a < this.a.length - 1) {
            this.h = 0;
            ++this.a;
        } else {
            return true;
        }
        return false;
    }
}

