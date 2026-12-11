/*
 * Decompiled with CFR 0.152.
 */
import javax.microedition.lcdui.Graphics;

public final class m
extends bn {
    private static int a = ab.b * 3;
    private af b = new af();
    private i c = new i();
    private int k = 0;

    public m() {
        super("\u4efb\u52a1");
    }

    public final void a(Graphics graphics, int n2, int n3) {
        super.b(graphics, n2, n3);
    }

    public final void a() {
        int n2;
        this.b.b = 4;
        this.b.c = 4;
        this.b.d = this.i - 8;
        this.b.e = this.j - a - bf.a;
        this.b.a(y.p.q);
        if (y.p.r != null) {
            for (n2 = 0; n2 < y.p.r.length; ++n2) {
                this.b.a(y.p.r[n2]);
            }
        }
        this.a(this.b);
        n2 = 4 + this.b.e;
        this.c(n2);
        this.c.b = 4;
        this.c.c = n2 += bf.a;
        this.c.d = this.i - 8;
        this.c.e = this.j - n2;
        this.a(this.c);
        this.b();
    }

    private void b() {
        Object object = this;
        object = ((m)object).b.g();
        object = object != null ? (s)object : null;
        if (object == null) {
            this.c.a("");
            return;
        }
        this.c.a(((s)object).c);
    }

    public final boolean a(int n2, int n3) {
        this.k = 1 - this.k;
        if (this.k == 0) {
            this.c.a();
        }
        switch (n2) {
            case 50: {
                this.b.a();
                this.b();
                break;
            }
            case 56: {
                this.b.d();
                this.b();
            }
        }
        return false;
    }

    public final void c() {
    }

    public final void d() {
    }
}

