/*
 * Decompiled with CFR 0.152.
 */
import game.a;
import javax.microedition.lcdui.Graphics;
import javax.microedition.lcdui.Image;

public final class q
extends u {
    private int p = 149097;
    private int q = 16375686;
    private Image r = null;
    public Image f = null;
    private bn s = null;

    public q(bn bn2) {
        this(bn2, game.a.f, game.a.g, game.a.h, game.a.i);
    }

    public q(bn bn2, int n2, int n3, int n4, int n5) {
        this.c = n2;
        this.d = n3;
        this.i = n4;
        this.j = n5;
        this.s = bn2;
        if (bn2 != null) {
            bn2.g = 4;
            bn2.h = 4;
            bn2.i = n4 - 8;
            bn2.j = n5 - 30 - 8;
            bn2.f = this;
        }
        this.a = 4;
        this.b = 1;
    }

    public final void a(Graphics graphics, int n2, int n3) {
        int[] nArray = ab.a(graphics);
        graphics.clipRect(n2, n3, this.i, this.j);
        int n4 = n3;
        int n5 = n2;
        Graphics graphics2 = graphics;
        q q2 = this;
        graphics2.setColor(q2.n);
        graphics2.fillRect(n5, n4 + 30, q2.i, q2.j - 30);
        if (this.s != null) {
            bn bn2 = this.s;
            n4 = n3;
            n5 = n2;
            graphics2 = graphics;
            q2 = this;
            graphics2.setColor(q2.p);
            graphics2.fillRect(n5, n4, q2.i, 30);
            if (q2.f != null) {
                graphics2.drawImage(q2.f, n5 + q2.i / 2, n4 + 15, 3);
            }
            q2.b(graphics2, n5, n4, q2.i, 30);
            if (bn2 != null) {
                if (bn2.e != null) {
                    graphics2.drawImage(bn2.e, n5 + q2.i / 2, n4 + 15, 3);
                } else if (bn2.d != null) {
                    int n6 = ab.f(bn2.d);
                    ab.a(graphics2, bn2.d, q2.q, n4 + 15 - ab.b / 2, n5 + q2.i / 2 - n6 / 2, n4 + 15 - ab.b / 2, n6, ab.b, true);
                }
            }
            this.s.a(graphics, n2 + this.s.g, n3 + 30 + this.s.h);
            this.b(graphics, n2, n3 + 30, this.i, this.j - 30);
        }
        ab.a(graphics, nArray);
    }

    public final boolean a(int n2, int n3) {
        if (this.s == null) {
            return true;
        }
        if (n2 == -7) {
            this.k = 1;
            return true;
        }
        boolean bl2 = this.s.a(n2, n3);
        n2 = bl2 ? 1 : 0;
        if (bl2) {
            this.k = 0;
        }
        return n2 != 0;
    }

    public final void a() {
        super.a();
        if (this.s != null) {
            this.s.a();
            this.s.c();
        }
    }

    public final void b() {
        super.b();
        if (this.s != null) {
            this.s.d();
        }
    }
}

