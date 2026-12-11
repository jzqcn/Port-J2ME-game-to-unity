/*
 * Decompiled with CFR 0.152.
 */
import java.util.Vector;
import javax.microedition.lcdui.Graphics;

public class aw
extends am {
    public boolean J = false;
    public String K = "";
    public x L = null;
    public int M = -1;
    protected aq N = null;
    public int O = 0;
    public int P = 0;
    public int Q = -1;
    public boolean R = false;
    private Vector a = new Vector();
    public boolean S = false;

    protected aw(byte by2) {
        super(by2);
    }

    public aw(x x2) {
        super((byte)6);
        this.L = x2;
    }

    public aw(String string) {
        super((byte)6);
        this.K = string;
    }

    public final void l(int n2) {
        this.a(n2, 0, -1, this.S, false);
    }

    public final void a(int n2, boolean bl2) {
        this.a(0, 0, -1, this.S, true);
    }

    public final void c(int n2, int n3) {
        this.a(n2, 0, n3, this.S, false);
    }

    public final void a(int n2, int n3, int n4, boolean bl2) {
        this.a(n2, n3, n4, bl2, false);
    }

    public final void a(int n2, int n3, int n4, boolean bl2, boolean bl3) {
        if (this.L != null && (this.N == null || this.M != n2 || this.N.h() != bl2 || bl3)) {
            this.M = n2;
            this.N = this.L.a(n2, bl2);
            if (this.N != null) {
                this.N.a(bl2);
                this.N.a(n3);
                this.N.b(n4);
            }
        }
    }

    public void f() {
        if (this.N != null) {
            this.N.a();
            if (this.B() && this.a.size() > 0) {
                int[] nArray = (int[])this.a.elementAt(0);
                this.a.removeElementAt(0);
                this.c(nArray[0], nArray[1]);
            }
        }
    }

    public void a(Graphics graphics, int n2, int n3) {
        if (this.N != null) {
            this.N.a(graphics, n2, n3);
        }
    }

    public void e() {
        aq aq2;
        this.L = x.b(this.K);
        if (this.L != null && (aq2 = this.L.a(0, false)) != null) {
            this.D = aq2.j();
            this.E = aq2.k();
        }
    }

    public final boolean B() {
        return this.N == null || this.N.g();
    }

    public final void a(boolean bl2) {
        if (this.J) {
            return;
        }
        int n2 = 0;
        boolean bl3 = false;
        switch (this.G) {
            case 2: {
                n2 = 5;
                break;
            }
            case 3: {
                n2 = 3;
                break;
            }
            case 1: {
                n2 = 4;
                break;
            }
            case 0: {
                n2 = 4;
                bl3 = true;
            }
        }
        int n3 = n2 = bl2 ? n2 : n2 - 3;
        if (this.N == null || this.M != n2 || bl3 != this.N.h()) {
            this.a(n2, 0, -1, bl3, false);
        }
    }

    public final void C() {
        this.L = null;
        this.N = null;
    }

    public final void d(int n2, int n3) {
        this.a.addElement(new int[]{n2, n3});
    }

    public final boolean D() {
        return this.N != null && this.N.i();
    }

    public final int E() {
        if (this.N == null) {
            return -1;
        }
        return this.N.c();
    }

    public final boolean F() {
        if (this.N == null) {
            return false;
        }
        return this.N.h();
    }

    public final aq G() {
        return this.N;
    }

    public final int H() {
        if (this.N == null) {
            return -1;
        }
        return this.N.d();
    }

    public final boolean I() {
        return this.a == null || this.a.isEmpty();
    }
}

