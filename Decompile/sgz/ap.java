/*
 * Decompiled with CFR 0.152.
 */
import java.util.Vector;
import javax.microedition.lcdui.Graphics;

public final class ap
extends bn {
    private af a = new af();
    private i b = new i();
    private static int c = ab.b << 1;

    public ap(Vector objectArray) {
        super(ab.b("/menu_item.png"));
        if (objectArray != null) {
            Object[] objectArray2 = new as[objectArray.size()];
            objectArray.copyInto(objectArray2);
            objectArray = objectArray2;
            this.a.f();
            if (objectArray != null) {
                for (int i2 = 0; i2 < objectArray.length; ++i2) {
                    this.a.a((f)objectArray[i2]);
                }
            }
            this.a.h();
            this.e();
        }
    }

    public final void a() {
        this.a.b = 4;
        this.a.c = 4;
        this.a.d = this.i - 8;
        this.a.e = this.j - 4 - 4 - c - bf.a;
        this.a(this.a);
        int n2 = 4 + this.a.e;
        this.c(n2);
        this.b.b = 4;
        this.b.c = n2 += bf.a;
        this.b.d = this.i - 8;
        this.b.e = c;
        this.a(this.b);
        this.e();
    }

    public final void a(Graphics graphics, int n2, int n3) {
        graphics.setColor(2455690);
        graphics.fillRect(n2, n3, this.i, this.j - this.b.e);
        graphics.setColor(9727058);
        graphics.fillRect(n2, n3 + this.j - this.b.e - ag.o.length, this.i, this.b.e + ag.o.length);
        super.b(graphics, n2, n3);
    }

    public final boolean a(int n2, int n3) {
        this.b.a();
        switch (n2) {
            case 50: {
                this.a.a();
                this.e();
                break;
            }
            case 56: {
                this.a.d();
                this.e();
            }
        }
        return false;
    }

    public final as b() {
        f f2 = ((ap)((Object)f2)).a.g();
        if (f2 == null) {
            return null;
        }
        return (as)f2;
    }

    private void e() {
        as as2 = this.b();
        if (as2 != null) {
            this.b.a(as2.a.a_());
            return;
        }
        this.b.a("");
    }

    public final void c() {
    }

    public final void d() {
    }
}

