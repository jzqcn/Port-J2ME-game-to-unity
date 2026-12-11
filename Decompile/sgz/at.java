/*
 * Decompiled with CFR 0.152.
 */
import java.util.Vector;
import javax.microedition.lcdui.Graphics;

public final class at
extends n {
    private Vector a = new Vector();
    private Vector i = new Vector();
    private int j = 0;
    private int k = 0;
    private int l = 73511;
    private int m = 0xFFFFFF;
    private int n = 0xFFFFFF;

    public at() {
        super(1);
    }

    public final void a() {
        int n2 = this.a.size();
        if (n2 > 0) {
            this.k = (this.k - 1 + n2) % n2;
            this.j();
        }
    }

    public final void d() {
        int n2 = this.a.size();
        if (n2 > 0) {
            this.k = (this.k + 1) % n2;
            this.j();
        }
    }

    private void j() {
        int n2 = this.e / ab.b;
        if (this.k < this.j) {
            this.j = this.k;
            return;
        }
        if (this.k >= this.j + n2 - 1) {
            this.j = this.k - n2 + 1;
        }
    }

    public final void a(Graphics graphics, int n2, int n3) {
        if (this.a.size() == 0 || this.a.size() != this.i.size()) {
            return;
        }
        int n4 = this.e / ab.b;
        if (n4 <= 0) {
            return;
        }
        boolean bl2 = n4 < this.a.size();
        for (int i2 = 0; i2 < n4; ++i2) {
            String string;
            int n5 = n2 + 6;
            int n6 = n3 + i2 * ab.b;
            int n7 = i2 + this.j;
            if (n7 < 0 || n7 >= this.a.size()) continue;
            if (n7 == this.k) {
                graphics.setColor(this.l);
                graphics.fillRect(n2, n6, this.d - 1, ab.b);
                graphics.setColor(this.m);
            } else {
                graphics.setColor(this.n);
            }
            int n8 = n7;
            Object object = this;
            String string2 = n8 < 0 || n8 >= ((at)object).a.size() ? null : ((object = ((at)object).a.elementAt(n8)) == null ? null : (String)object);
            n8 = n7;
            object = this;
            String string3 = n8 < 0 || n8 >= ((at)object).i.size() ? null : (string = (object = ((at)object).i.elementAt(n8)) == null ? null : (String)object);
            if (string2 != null) {
                if (string == null) {
                    graphics.drawString(string2, n2 + this.d / 2, n6, 17);
                } else {
                    graphics.drawString(string2, n5, n6, 20);
                }
            }
            if (string == null) continue;
            if (string2 == null) {
                graphics.drawString(string, n2 + this.d / 2, n6, 17);
                continue;
            }
            graphics.drawString(string, n2 + this.d - 6 - (bl2 ? 6 : 0), n6, 24);
        }
        if (bl2) {
            ab.a(graphics, this.a.size(), this.j, n4, n2 + this.d - 6, n3, this.e);
        }
    }

    public final void a(String string, String string2) {
        this.a.addElement(string);
        this.i.addElement(string2);
    }

    public final int e() {
        return this.k;
    }

    public final void f() {
        this.a.removeAllElements();
        this.i.removeAllElements();
    }

    public final String g() {
        if (this.k < 0 || this.k >= this.a.size()) {
            return null;
        }
        return (String)this.a.elementAt(this.k);
    }

    public final void h() {
        at at2 = this;
        if (this.k >= at2.a.size()) {
            at2 = this;
            this.k = at2.a.size() - 1;
        }
        int n2 = this.e / ab.b;
        this.j = Math.max(0, this.k - n2 + 1);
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

