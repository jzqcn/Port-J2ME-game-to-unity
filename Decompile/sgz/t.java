/*
 * Decompiled with CFR 0.152.
 */
import game.a;
import java.util.Vector;
import javax.microedition.lcdui.Graphics;

final class t
extends bn {
    private at a;
    private Vector b;
    private i[] c;
    private int k;
    private int l;
    private ak m;
    private final bx n;

    public t(bx object, ak ak2) {
        super("#FFAD00" + ak2.F + "# \u51fa\u6218\uff01");
        this.n = object;
        this.a = new at();
        this.b = new Vector();
        this.c = new i[2];
        this.k = 0;
        this.l = 0;
        this.m = null;
        this.m = ak2;
        this.b = ak2.q();
        for (int i2 = 0; i2 < this.b.size(); ++i2) {
            object = (by)this.b.elementAt(i2);
            this.a.a(((bl)object).g, "" + ((by)object).c);
        }
        this.a.a("\u4f11\u606f", "+1");
        this.a(this.a);
    }

    private by b() {
        int n2 = this.a.e();
        if (n2 < 0 || n2 >= this.b.size()) {
            return null;
        }
        return (by)this.b.elementAt(n2);
    }

    public final void a(Graphics graphics, int n2, int n3) {
        super.b(graphics, n2, n3);
        int n4 = graphics.getClipX();
        int n5 = graphics.getClipY();
        int n6 = graphics.getClipWidth();
        int n7 = graphics.getClipHeight();
        graphics.setClip(0, 0, game.a.b, game.a.c);
        bx.a(this.n, graphics);
        graphics.setClip(n4, n5, n6, n7);
        if (this.k > 0) {
            ab.a(graphics, ba.i, 0, n2 + 4 + 5 - this.l / 2, n3 + this.j - 4, 36);
        }
        if (this.k < this.c.length - 1) {
            ab.a(graphics, ba.i, 2, n2 - 4 + this.i - 5 + this.l / 2, n3 + this.j - 4, 40);
        }
    }

    private void e() {
        String string;
        i i2;
        by by2 = ((t)((Object)by3)).b();
        if (by2 == null) {
            ((t)((Object)by3)).c[0].a("\u4f11\u606f\u4e00\u56de\u5408,\u751f\u547d\u548c\u5185\u529b\u5404\u56de\u590d1");
            i2 = ((t)((Object)by3)).c[1];
            string = null;
        } else {
            ((t)((Object)by3)).c[0].a(by2.a_());
            i2 = ((t)((Object)by3)).c[1];
            by by3 = by2;
            string = by3.j != 0 ? bl.a(by3.j) : "\u65e0\u9644\u52a0\u4f5c\u7528";
        }
        i2.a(string);
    }

    public final void a() {
        int n2 = ab.b << 1;
        this.a.b = 4;
        this.a.c = 4;
        this.a.d = this.i - 8;
        this.a.e = this.j - 8 - bf.a - n2 - ba.i.getHeight();
        this.a(this.a);
        int n3 = 4 + this.a.e;
        this.c(n3);
        this.c[0] = new i();
        this.c[0].f = 8;
        this.c[0].b = 8;
        this.c[0].c = this.c[0].g = (n3 += bf.a);
        this.c[0].d = this.i - (this.c[0].b << 1);
        this.c[0].e = n2;
        this.c[0].h = this.i / 8;
        this.a(this.c[0]);
        this.c[1] = new i();
        this.c[1].b = this.c[1].f = 8 + this.i;
        this.c[1].c = this.c[1].g = n3;
        this.c[1].d = this.i - (this.c[0].b << 1);
        this.c[1].e = n2;
        this.c[1].h = this.i / 8;
        this.a(this.c[1]);
        this.e();
    }

    public final boolean a(int n2, int n3) {
        this.l = (this.l + 1) % 20;
        if (this.l == 10) {
            this.d = "#FF0000" + this.m.F + "# \u51fa\u6218\uff01";
        } else if (this.l == 0) {
            this.d = "#00FF00" + this.m.F + "# \u51fa\u6218\uff01";
        }
        if (!this.h()) {
            return false;
        }
        switch (n2) {
            case -7: {
                return true;
            }
            case 50: {
                this.a.a();
                this.e();
                break;
            }
            case 56: {
                this.a.d();
                this.e();
                break;
            }
            case 52: {
                this.g();
                break;
            }
            case 54: {
                this.f();
                break;
            }
            case 53: {
                Object object = this;
                n3 = this.a.e();
                if (n3 >= ((t)object).b.size()) {
                    object = new ac(this.n, this.m, null, null);
                    bx.a(this.n, (ac)object);
                    return true;
                }
                object = this.b();
                if (object == null) {
                    return false;
                }
                if (((by)object).c > this.m.k()) {
                    new ax("\u5185\u529b\u4e0d\u8db3\uff0c\u8bf7\u4f7f\u7528\u8865\u836f", 2000L).d();
                    return false;
                }
                ak[] akArray = ((by)object).d == 1 ? bx.a(this.n) : bx.b(this.n);
                int n4 = ((by)object).l == 2 ? akArray.length : 1;
                if ((akArray = bx.a(this.n, akArray, ((bl)object).b(), n4, (bl)(((by)object).d == 1 ? object : null))) == null) {
                    bx.a(this.n, this.m.F + "(" + bl.a(this.m.m.h) + ")");
                    return false;
                }
                object = new ac(this.n, this.m, (bl)object, akArray);
                bx.a(this.n, (ac)object);
                return true;
            }
        }
        return false;
    }

    private void f() {
        if (this.k >= this.c.length - 1) {
            return;
        }
        for (int i2 = 0; i2 < this.c.length; ++i2) {
            this.c[i2].f -= this.i;
        }
        this.k = (this.k + 1 + this.c.length) % this.c.length;
    }

    private void g() {
        if (this.k <= 0) {
            return;
        }
        for (int i2 = 0; i2 < this.c.length; ++i2) {
            this.c[i2].f += this.i;
        }
        this.k = (this.k - 1 + this.c.length) % this.c.length;
    }

    private boolean h() {
        boolean bl2 = true;
        for (int i2 = 0; i2 < this.c.length; ++i2) {
            this.c[i2].b();
            bl2 |= this.c[i2].c();
        }
        return bl2;
    }

    public final void c() {
    }

    public final void d() {
    }
}

