/*
 * Decompiled with CFR 0.152.
 */
import javax.microedition.lcdui.Graphics;

public final class l
extends bn {
    private af a = new af();

    public l() {
        super(ab.b("/menu_pic.png"));
    }

    public final void a(Graphics graphics, int n2, int n3) {
        super.b(graphics, n2, n3);
    }

    public final void a() {
        this.a.b = 4;
        this.a.c = 4;
        this.a.d = this.i - 8;
        this.a.e = this.j - 8;
        for (int i2 = 0; i2 < y.p.j.length; ++i2) {
            this.a.a(y.p.j[i2]);
        }
        this.a(this.a);
    }

    public final boolean a(int n2, int n3) {
        switch (n2) {
            case 50: {
                ((l)object).a.a();
                break;
            }
            case 56: {
                ((l)object).a.d();
                break;
            }
            case 53: {
                Object object = ((l)object).a.g();
                if ((object = object == null ? null : (object = (be)object)) == null || !((be)object).a) break;
                object = new cb(((be)object).b);
                object = new q((bn)object);
                v0.n = 9727058;
                ((j)object).d();
            }
        }
        return false;
    }

    public final void c() {
    }

    public final void d() {
    }
}

