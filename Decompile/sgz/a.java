/*
 * Decompiled with CFR 0.152.
 */
import javax.microedition.lcdui.Graphics;

public final class a
extends bn {
    private af a = new af();

    public a(ak[] akArray) {
        super(ab.b("/menu_pets.png"));
        this.a.f();
        if (akArray != null) {
            for (int i2 = 0; i2 < akArray.length; ++i2) {
                this.a.a(akArray[i2]);
            }
        }
    }

    public final void a(Graphics graphics, int n2, int n3) {
        this.b(graphics, n2, n3);
    }

    public final void a() {
        this.a.b = 4;
        this.a.c = 4;
        this.a.d = this.i - 8;
        this.a.e = this.j - 8;
        this.a(this.a);
    }

    public final ak b() {
        f f2 = ((a)((Object)f2)).a.g();
        if (f2 == null) {
            return null;
        }
        return (ak)f2;
    }

    public final boolean a(int n2, int n3) {
        switch (n2) {
            case 50: {
                this.a.a();
                break;
            }
            case 56: {
                this.a.d();
                break;
            }
            case 53: {
                return true;
            }
        }
        return false;
    }

    public final void c() {
    }

    public final void d() {
    }

    public final void a(ak ak2) {
        this.a.b(ak2);
    }

    public final void b(ak ak2) {
        this.a.a(ak2);
    }
}

