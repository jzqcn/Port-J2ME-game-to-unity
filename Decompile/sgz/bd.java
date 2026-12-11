/*
 * Decompiled with CFR 0.152.
 */
import java.io.DataInputStream;

public final class bd
extends bl {
    public int a = 1;
    private int c = 0;
    private int d = 0;
    private int j = 0;
    private int k = 0;
    private int l = 0;
    private int m = 0;
    private int n = 0;
    public boolean b = true;

    public bd() {
        super((byte)1);
    }

    protected final void a(DataInputStream dataInputStream) {
        this.a = dataInputStream.readByte();
        this.c = dataInputStream.readShort();
        this.d = dataInputStream.readByte();
        this.j = dataInputStream.readShort();
        this.k = dataInputStream.readByte();
        this.l = dataInputStream.readByte();
        this.m = dataInputStream.readByte();
        this.n = dataInputStream.readByte();
        this.b = dataInputStream.readBoolean();
    }

    public final int a(ak ak2, ak ak3) {
        int n2 = 0;
        if (this.c > 0) {
            ak3.a(this.c);
            n2 = this.c;
        }
        if (this.j > 0) {
            ak3.d(this.j);
            n2 = this.j;
        }
        if (this.d > 0) {
            n2 = ak3.e(this.d);
        }
        if (this.k > 0) {
            n2 = ak3.f(this.k);
        }
        if (this.l != 0) {
            ak3.n = this.l == 64 ? 0 : (ak3.n &= ~this.l);
            n2 = -12;
        }
        if (this.n > 0) {
            ak3.h(this.n);
        }
        ak3.b(this.m * 100);
        return n2;
    }

    public final String a_() {
        StringBuffer stringBuffer = new StringBuffer();
        if (!this.b) {
            stringBuffer.append("\u4e0d\u8017\u56de\u5408, ");
        }
        stringBuffer.append(this.a == 2 ? "\u5168\u4f53" : "\u5355\u4f53");
        if (this.l != 0) {
            stringBuffer.append(bl.a(this.l));
        }
        if (this.c != 0) {
            stringBuffer.append("\n");
            stringBuffer.append("\u751f\u547d+" + this.c);
        }
        if (this.j != 0) {
            stringBuffer.append("\n");
            stringBuffer.append("\u5185\u529b+" + this.j);
        }
        if (this.d != 0) {
            stringBuffer.append("\n");
            stringBuffer.append("\u751f\u547d+" + this.d + "%");
        }
        if (this.k != 0) {
            stringBuffer.append("\n");
            stringBuffer.append("\u5185\u529b+" + this.k + "%");
        }
        if (this.m != 0) {
            stringBuffer.append("\n");
            stringBuffer.append("\u4eb2\u5bc6+" + this.m);
        }
        if (this.n != 0) {
            stringBuffer.append("\n");
            stringBuffer.append("\u6210\u957f\u7387+" + this.n);
        }
        return stringBuffer.toString();
    }

    public final boolean b() {
        return this.l == 64;
    }
}

