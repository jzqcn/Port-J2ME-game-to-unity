/*
 * Decompiled with CFR 0.152.
 */
import java.util.Vector;
import javax.microedition.lcdui.Graphics;
import javax.microedition.lcdui.Image;

public abstract class bn {
    public String d = null;
    public Image e = null;
    public u f = null;
    private Vector a = new Vector();
    public int g = 0;
    public int h = 0;
    public int i = 0;
    public int j = 0;

    public bn(String string) {
        this.d = string;
    }

    public bn(Image image) {
        this.e = image;
    }

    public abstract void a();

    public abstract void c();

    public abstract void d();

    public abstract void a(Graphics var1, int var2, int var3);

    public abstract boolean a(int var1, int var2);

    public final void a(n n2) {
        if (n2 != null) {
            this.a.addElement(n2);
        }
    }

    protected final void c(int n2) {
        bf bf2 = new bf();
        new bf().b = 0;
        bf2.c = n2;
        bf2.d = this.i;
        this.a(bf2);
    }

    protected final void b(Graphics graphics, int n2, int n3) {
        for (int i2 = 0; i2 < this.a.size(); ++i2) {
            n n4 = (n)this.a.elementAt(i2);
            n4.a(graphics, n2 + n4.b, n3 + n4.c);
        }
    }
}

