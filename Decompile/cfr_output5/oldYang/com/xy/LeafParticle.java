/*
 * Decompiled with CFR 0.152.
 */
package com.xy;

import com.xy.GameRenderer;
import com.xy.GameCanvas;
import javax.microedition.lcdui.Graphics;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public final class LeafParticle {
    private int a;
    private int b;
    private int c;
    private int d;
    private int e;
    private int f;
    private int g;
    private int h;
    private int i;
    private byte a;
    private int j = 100;
    private int[] a = new int[2];

    public LeafParticle(int n2, int n3) {
        int n4;
        int n5 = com.xy.SpriteAnimator.a(5, 60);
        int n6 = com.xy.SpriteAnimator.a(5, 60);
        int n7 = n4 = com.xy.SpriteAnimator.a(6, 12);
        n4 = n6;
        n6 = n5;
        n5 = n3;
        n3 = n2;
        LeafParticle g2 = this;
        g2.a[0] = n3;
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
        this.a = (byte)com.xy.SpriteAnimator.a(0, 1);
        this.a = com.xy.SpriteAnimator.a(0, 3);
    }

    public final void a() {
        LeafParticle g2 = this;
        g2.a[1] = (g2.g * g2.b * g2.b + g2.h * g2.b + g2.i) / g2.j;
        g2.b += g2.f;
        g2.a[0] = g2.a == 0 ? g2.a[0] - g2.f : g2.a[0] + g2.f;
        g2 = this;
        this.a = g2.a;
    }

    public final void a(Graphics graphics) {
        int n2 = GameCanvas.j.getWidth();
        int n3 = GameCanvas.j.getHeight() / 3;
        com.xy.SpriteAnimator.a(graphics, GameCanvas.j, this.a[0], this.a[1], 0, (GameCanvas.c + this.a) % 3 * n3, n2, n3);
    }

    public final int[] a() {
        return this.a;
    }
}

