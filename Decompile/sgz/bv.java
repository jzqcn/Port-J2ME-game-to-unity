/*
 * Decompiled with CFR 0.152.
 */
import game.a;
import javax.microedition.lcdui.Graphics;

public final class bv
extends ag {
    private String[] f = null;
    private int p = 0;
    private int q = 0;
    private int r = 0;
    private int s = 0;

    public bv(String string) {
        this.d = 0;
        this.c = 0;
        this.i = game.a.b;
        this.j = game.a.c;
        this.r = this.j / ab.b;
        this.f = ab.a(string, ab.a, this.i);
        if (this.f != null) {
            this.s = Math.max(0, this.d + this.j / 2 - this.f.length * ab.b / 2);
        }
    }

    public final boolean a(int n2, int n3) {
        if (this.f == null) {
            return true;
        }
        if (this.s + this.p * ab.b > game.a.c - ab.b) {
            this.s -= ab.b;
        }
        if (this.p >= this.f.length) {
            return n2 != 0;
        }
        ++this.q;
        if (this.q >= this.f[this.p].length()) {
            ++this.p;
            this.q = 0;
        }
        return false;
    }

    public final void a(Graphics graphics, int n2, int n3) {
        if (this.f == null) {
            return;
        }
        game.a.a(graphics, 0, n2, n3, this.i, this.j);
        graphics.setColor(0xFFFFFF);
        n3 = this.p / this.r;
        int n4 = this.s;
        int n5 = 0;
        while (n5 < this.r) {
            if (n3 >= this.f.length) {
                return;
            }
            if (n3 == this.p) {
                graphics.drawString(this.f[n3].substring(0, this.q), n2, n4, 20);
                return;
            }
            graphics.drawString(this.f[n3], n2, n4, 20);
            ++n5;
            n4 += ab.b;
            ++n3;
        }
    }
}

