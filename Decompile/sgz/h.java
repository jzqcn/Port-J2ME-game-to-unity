/*
 * Decompiled with CFR 0.152.
 */
import javax.microedition.lcdui.Graphics;

public final class h
extends bn {
    private String a = null;
    private bw b = new bw();

    public h(String string, String string2) {
        super(string);
        this.a = string2;
        this.b.a = 0xFFFFFF;
    }

    public final void a(Graphics graphics, int n2, int n3) {
        this.b(graphics, n2, n3);
    }

    public final void a() {
        this.b.b = 4;
        this.b.c = 4;
        this.b.d = this.i - 8;
        this.b.e = this.j - 8;
        this.b.a(this.a);
        this.a(this.b);
    }

    public final boolean a(int n2, int n3) {
        switch (n3) {
            case -7: 
            case 53: {
                return true;
            }
            case 50: {
                this.b.a();
                break;
            }
            case 56: {
                this.b.d();
            }
        }
        return false;
    }

    public final void c() {
    }

    public final void d() {
    }
}

