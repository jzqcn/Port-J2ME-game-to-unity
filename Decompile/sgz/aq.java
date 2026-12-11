/*
 * Decompiled with CFR 0.152.
 */
import java.io.DataInputStream;
import java.io.IOException;
import javax.microedition.lcdui.Graphics;

public final class aq {
    private int a = -1;
    private int b = 0;
    private byte[] c = null;
    private short[] d = null;
    private int e = 0;
    private int f = 0;
    private d[] g = null;
    private int h = 0;
    private int i = 0;
    private int j = 0;
    private boolean k = false;

    public final void a() {
        if (this.g == null || this.h < 0 || this.h >= this.g.length) {
            return;
        }
        ++this.i;
        if (this.i > ab.a((int)this.c[this.h])) {
            this.i = 0;
            ++this.h;
        }
        if (this.h >= this.g.length) {
            if (this.b != -1 && this.j >= this.b) {
                this.h = -1;
                return;
            }
            this.h = 0;
            ++this.j;
        }
    }

    public final void a(Graphics graphics, int n2, int n3) {
        this.a(graphics, n2, n3, this.k);
    }

    public final void a(Graphics graphics, int n2, int n3, boolean bl2) {
        if (this.g == null) {
            return;
        }
        int n4 = bl2 ? -this.e : this.e;
        int n5 = this.f;
        if (this.h < 0 || this.h >= this.g.length) {
            this.g[this.g.length - 1].a(graphics, n2 + n4, n3 + n5, bl2);
            return;
        }
        this.g[this.h].a(graphics, n2 + n4, n3 + n5, bl2);
    }

    public final d b() {
        if (this.g == null || this.h >= this.g.length) {
            return null;
        }
        if (this.h < 0) {
            return this.g[this.g.length - 1];
        }
        return this.g[this.h];
    }

    public final void a(DataInputStream dataInputStream, x x2) {
        try {
            int n2;
            this.a = ab.a((int)dataInputStream.readByte());
            int n3 = dataInputStream.readShort();
            this.b = -1;
            this.c = new byte[n3];
            this.g = new d[n3];
            int n4 = dataInputStream.readByte();
            if (n4 > 0) {
                this.d = new short[n4];
                for (int i2 = 0; i2 < n4; ++i2) {
                    this.d[i2] = n2 = ab.a(dataInputStream.readByte());
                }
            }
            for (n2 = 0; n2 < n3; ++n2) {
                n4 = ab.a((int)dataInputStream.readByte());
                this.g[n2] = x2.a(n4);
                this.c[n2] = dataInputStream.readByte();
            }
            return;
        }
        catch (IOException iOException) {
            IOException iOException2 = iOException;
            iOException.printStackTrace();
            return;
        }
    }

    public final int c() {
        return this.h;
    }

    public final void a(int n2) {
        this.h = n2;
    }

    public final void b(int n2) {
        this.b = n2;
    }

    public final int d() {
        return this.b;
    }

    public final int e() {
        return this.a;
    }

    public final aq f() {
        aq aq2 = new aq();
        new aq().a = this.a;
        aq2.b = this.b;
        aq2.c = this.c;
        aq2.e = this.e;
        aq2.f = this.f;
        aq2.h = this.h;
        aq2.i = this.i;
        aq2.j = this.j;
        aq2.g = this.g;
        aq2.k = this.k;
        aq2.d = this.d;
        return aq2;
    }

    public final void a(boolean bl2) {
        this.k = bl2;
    }

    public final boolean g() {
        return this.b < 0 || this.h == -1;
    }

    public final boolean h() {
        return this.k;
    }

    public final boolean i() {
        if (this.d == null || this.d.length == 0) {
            return false;
        }
        for (int i2 = 0; i2 < this.d.length; ++i2) {
            if (this.d[i2] != this.h) continue;
            return true;
        }
        return false;
    }

    public final int j() {
        if (this.g == null) {
            return 0;
        }
        int n2 = 0;
        for (int i2 = 0; i2 < this.g.length; ++i2) {
            int n3 = this.g[i2].a();
            if (n3 <= n2) continue;
            n2 = n3;
        }
        return n2;
    }

    public final int k() {
        if (this.g == null) {
            return 0;
        }
        int n2 = 0;
        for (int i2 = 0; i2 < this.g.length; ++i2) {
            int n3 = this.g[i2].b();
            if (n3 <= n2) continue;
            n2 = n3;
        }
        return n2;
    }

    public final int l() {
        if (this.d == null) {
            return 1;
        }
        return this.d.length;
    }
}

