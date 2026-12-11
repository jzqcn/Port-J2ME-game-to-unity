/*
 * Decompiled with CFR 0.152.
 */
import javax.microedition.lcdui.Graphics;
import javax.microedition.lcdui.Image;

public final class ao
extends bn {
    public af a = new af();
    private int b = 1;

    public ao(Image stringArray, String[] stringArray2) {
        super((Image)stringArray);
        stringArray = stringArray2;
        if (stringArray != null) {
            for (int i2 = 0; i2 < stringArray.length; ++i2) {
                this.a.a(new c(stringArray[i2]));
            }
        }
    }

    public final void a(Graphics graphics, int n2, int n3) {
        super.b(graphics, n2, n3);
    }

    public final void a() {
        this.a.b = 4;
        this.a.c = 4;
        this.a.d = this.i - 8;
        this.a.e = this.j - 8;
        this.a(this.a);
    }

    public final boolean a(int n2, int n3) {
        switch (n2) {
            case -7: {
                this.b = 1;
                return true;
            }
            case -6: 
            case 53: {
                this.b = 0;
                return true;
            }
            case 50: {
                this.a.a();
                break;
            }
            case 56: {
                this.a.d();
            }
        }
        return false;
    }

    public final void c() {
    }

    public final void d() {
    }

    public final int b() {
        return this.b;
    }
}

