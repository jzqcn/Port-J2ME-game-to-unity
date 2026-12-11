/*
 * Decompiled with CFR 0.152.
 */
import java.io.DataInputStream;
import javax.microedition.lcdui.Graphics;

public final class by
extends bl
implements f {
    public int a = -1;
    public byte b = 0;
    private int n = 0;
    public int c = 0;
    public int d = 1;
    public short j = 0;
    private byte o = 0;
    public byte k = 0;
    public byte l = 1;
    private short p = 0;
    private byte q = 0;
    public byte m = (byte)2;

    public by() {
        super((byte)3);
    }

    protected final void a(DataInputStream dataInputStream) {
        this.a = dataInputStream.readShort();
        this.b = dataInputStream.readByte();
        this.n = dataInputStream.readShort();
        this.c = dataInputStream.readShort();
        this.d = dataInputStream.readByte();
        this.j = dataInputStream.readShort();
        this.o = dataInputStream.readByte();
        this.k = dataInputStream.readByte();
        this.l = dataInputStream.readByte();
        this.p = dataInputStream.readShort();
        this.q = dataInputStream.readByte();
        this.m = dataInputStream.readByte();
    }

    public final int a(ak ak2, ak ak3) {
        int n2;
        int n3;
        if (ak2.e > ak2.h) {
            n3 = ak2.e;
            n2 = ak3.f;
        } else {
            n3 = ak2.h;
            n2 = ak3.h;
        }
        int n4 = this.n * n3 / n2 / 2;
        n4 += n4 * ab.d(10) / 100;
        return n4;
    }

    public final int a(ak ak2, ak ak3, boolean bl2) {
        int n2;
        int n3;
        if (this.p != 0) {
            return -this.p;
        }
        if (this.q != 0) {
            return -ak3.c * this.q / 100;
        }
        if (this.n == -100) {
            return 0;
        }
        if (ak2.e > ak2.h) {
            n3 = ak2.e;
            n2 = ak3.f;
        } else {
            n3 = ak2.h;
            n2 = ak3.h * 3 / 4;
        }
        if (bl2) {
            n3 += n3 / 2;
        }
        n3 += n3 * this.n / 100;
        if (ak2.n == 1) {
            n3 /= 2;
        } else if (ak2.n == 1) {
            n3 += n3 / 2;
        }
        if (ak3.n == 4) {
            n2 /= 2;
        } else if (ak3.n == 256) {
            n2 += n2 / 2;
        }
        if (y.p.e(ak2) && y.p.f.ab > 0) {
            n3 += n3 * y.p.f.ab / 100;
        }
        if (y.p.e(ak3) && y.p.f.ac > 0) {
            n2 += n2 * y.p.f.ac / 100;
        }
        if (bl.a(this.b, ak3.m.h)) {
            n3 += n3 / 2;
        }
        if (bl.b(this.b, ak3.m.h)) {
            n3 -= n3 / 2;
        }
        int n4 = n3 - n2;
        n4 += n4 * ab.d(10) / 100;
        return Math.max(3, n4);
    }

    public final short c() {
        if (this.j == 0 || this.k <= 0) {
            return 0;
        }
        if (ab.c(100) < this.o) {
            return this.j;
        }
        return 0;
    }

    public final int a() {
        return ab.b;
    }

    public final void a(Graphics graphics, int n2, int n3, int n4, boolean bl2) {
        graphics.setColor(0xFFFFFF);
        graphics.drawString(this.g, n2 + 4, n3, 20);
        graphics.drawString("" + this.c, n2 + n4 - 8, n3, 24);
    }

    public final String a_() {
        String string = "(" + (this.l == 2 ? "\u5168\u4f53" : "\u5355\u4f53") + ")";
        if (this.j != 0 && this.k > 0) {
            string = string + this.o + "%";
            string = string + bl.a(this.j);
            string = string + this.k + "\u56de\u5408";
        }
        string = string + "\n";
        if (this.n > -100) {
            string = string + bl.a(this.b) + "\u5c5e\u6027";
            string = string + "\u4f24\u5bb3" + (this.n + 100) + "%";
        } else if (this.q != 0) {
            string = string + "\u6062\u590d\u751f\u547d" + this.q + "%";
        }
        return string;
    }
}

