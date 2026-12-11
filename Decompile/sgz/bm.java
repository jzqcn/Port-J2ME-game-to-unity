/*
 * Decompiled with CFR 0.152.
 */
import game.a;
import java.util.Vector;
import javax.microedition.lcdui.Graphics;

final class bm
extends bn {
    private Vector a = null;
    private at b = new at();
    private i c = new i();
    private bl k = null;

    public bm(int n2) {
        super("\u7269\u54c1");
        this.a = y.p.e(n2);
    }

    public final bl b() {
        return this.k;
    }

    public final void a(Graphics graphics, int n2, int n3) {
        game.a.a(graphics, ag.l, n2, n3, this.i, this.j);
        super.b(graphics, n2, n3);
    }

    private void e() {
        if (this.a.size() > 0) {
            as as2 = (as)this.a.elementAt(this.b.e());
            this.c.a(as2.a.a_());
        }
    }

    public final void a() {
        this.b.b = 4;
        this.b.c = 4;
        this.b.d = this.i - 8;
        this.b.e = this.j - 8 - bf.a - 40;
        for (int i2 = 0; i2 < this.a.size(); ++i2) {
            as as2 = (as)this.a.elementAt(i2);
            this.b.a(as2.a.g, "" + as2.b);
        }
        this.a(this.b);
        int n2 = 4 + this.b.e;
        this.c(n2);
        this.c.b = 4;
        this.c.c = n2 += bf.a;
        this.c.d = this.i - 8;
        this.c.e = 40;
        this.a(this.c);
        this.e();
    }

    public final boolean a(int n2, int n3) {
        this.c.a();
        switch (n2) {
            case -7: {
                return true;
            }
            case 50: {
                this.b.a();
                this.e();
                break;
            }
            case 56: {
                this.b.d();
                this.e();
                break;
            }
            case 53: {
                if (this.a.size() <= 0) break;
                as as2 = (as)this.a.elementAt(this.b.e());
                this.k = as2.a;
                return true;
            }
        }
        return false;
    }

    public final void c() {
    }

    public final void d() {
    }
}

