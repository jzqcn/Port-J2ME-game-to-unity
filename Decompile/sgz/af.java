/*
 * Decompiled with CFR 0.152.
 */
import java.util.Vector;
import javax.microedition.lcdui.Graphics;

public final class af
extends n {
    private Vector i = new Vector();
    private int j = 0;
    private int k = 0;
    public int a = 73511;

    public af() {
        super(9);
    }

    public final void a() {
        int n2 = this.i.size();
        if (n2 > 0) {
            this.k = (this.k - 1 + n2) % n2;
            this.j();
        }
    }

    public final void d() {
        int n2 = this.i.size();
        if (n2 > 0) {
            this.k = (this.k + 1) % n2;
            this.j();
        }
    }

    private void j() {
        if (this.i.size() <= 0) {
            return;
        }
        f f2 = (f)this.i.elementAt(0);
        int n2 = f2.a();
        n2 = this.e / (n2 + 1);
        if (this.k < this.j) {
            this.j = this.k;
            return;
        }
        if (this.k >= this.j + n2 - 1) {
            this.j = this.k - n2 + 1;
        }
    }

    public final void a(Graphics graphics, int n2, int n3) {
        if (this.i.size() == 0) {
            return;
        }
        Object object = (f)this.i.elementAt(0);
        int n4 = object.a();
        int n5 = this.e / (n4 + 1);
        if (n5 <= 0) {
            return;
        }
        boolean bl2 = n5 < this.i.size();
        int n6 = 0;
        int n7 = n3;
        while (n6 < n5) {
            int n8;
            int n9 = n8 = n6 + this.j;
            object = this;
            object = n9 < 0 || n9 >= ((af)object).i.size() ? null : (f)((af)object).i.elementAt(n9);
            if (object == null) {
                return;
            }
            if (n8 == this.k) {
                graphics.setColor(this.a);
                graphics.fillRect(n2, n7, this.d - 1, object.a());
            }
            object.a(graphics, n2, n7, this.d, n8 == this.k);
            ++n6;
            n7 += n4 + 1;
        }
        if (bl2) {
            ab.a(graphics, this.i.size(), this.j, n5, n2 + this.d - 6, n3, this.e);
        }
    }

    public final void a(f f2) {
        if (f2 != null) {
            this.i.addElement(f2);
        }
    }

    public final void b(f f2) {
        if (f2 == null) {
            return;
        }
        this.i.removeElement(f2);
        if (this.k >= this.i.size()) {
            --this.k;
            int n2 = this.e / ab.b;
            if (this.k - n2 >= 0) {
                this.j = this.k - n2 + 1;
            }
        }
    }

    public final int e() {
        return this.i.size();
    }

    public final void f() {
        this.i.removeAllElements();
    }

    public final f g() {
        if (this.k < 0 || this.k >= this.i.size()) {
            return null;
        }
        return (f)this.i.elementAt(this.k);
    }

    public final void h() {
        af af2 = this;
        if (this.k >= af2.i.size()) {
            af2 = this;
            this.k = af2.i.size() - 1;
            int n2 = this.e / ab.b;
            this.j = Math.max(0, this.k - n2 + 1);
        }
    }

    public final void i() {
        this.k = 0;
        this.j = 0;
    }

    public final void a(int n2, int n3) {
        switch (n2) {
            case 50: {
                this.a();
                return;
            }
            case 56: {
                this.d();
            }
        }
    }
}

