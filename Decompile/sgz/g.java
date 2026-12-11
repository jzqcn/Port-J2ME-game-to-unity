/*
 * Decompiled with CFR 0.152.
 */
import java.io.DataInputStream;

public final class g {
    public short a = 0;
    public String b = "";
    public v c = null;
    private short v = (short)-1;
    public String d = null;
    public short e = 0;
    public short f = 0;
    public String g = null;
    public byte h = 0;
    public byte i = (byte)-1;
    public short j = (short)-1;
    private short w = 1;
    private short x = 1;
    private short y = 1;
    private short z = 1;
    private short A = 1;
    private short B = 1;
    private short C = 0;
    public short k = 0;
    public short l = 0;
    public short m = 0;
    public short n = 0;
    public short o = 0;
    public short p = 0;
    public int q = 0;
    public int r = 1;
    public int s = 0;
    public short t = (short)-1;
    public short[] u = new short[7];
    private static int[] D = new int[]{5, 11, 6, 4, 36, 7};

    public static g a(DataInputStream dataInputStream) {
        int n2;
        g g2 = new g();
        new g().a = dataInputStream.readShort();
        g2.b = dataInputStream.readUTF();
        g2.v = dataInputStream.readShort();
        g2.c = ba.b(g2.v);
        g2.d = "a_" + dataInputStream.readUTF();
        g2.e = dataInputStream.readShort();
        g2.f = dataInputStream.readShort();
        g2.g = dataInputStream.readUTF();
        g2.h = dataInputStream.readByte();
        g2.i = dataInputStream.readByte();
        g2.j = dataInputStream.readShort();
        g2.r = dataInputStream.readByte();
        g2.s = dataInputStream.readByte();
        for (n2 = 0; n2 < D.length; ++n2) {
            if (D[n2] != g2.a) continue;
            g2.s = 1000;
        }
        g2.w = dataInputStream.readShort();
        g2.x = dataInputStream.readShort();
        g2.C = dataInputStream.readShort();
        g2.q = dataInputStream.readShort();
        g2.t = dataInputStream.readShort();
        g2.k = dataInputStream.readShort();
        g2.l = dataInputStream.readShort();
        g2.m = dataInputStream.readShort();
        g2.n = dataInputStream.readShort();
        g2.o = dataInputStream.readShort();
        g2.p = dataInputStream.readShort();
        for (n2 = 0; n2 < g2.u.length; ++n2) {
            g2.u[n2] = dataInputStream.readShort();
        }
        return g2;
    }

    public final String toString() {
        String string = "\u602a\u7269: id=" + this.a + ", \u540d\u79f0=" + this.b + ", \u52a8\u753b\u540d=" + this.d + ", hp=" + this.w + ", mp=" + this.x + ", atk=" + this.y + ", def=" + this.z + ", spd=" + this.A + ", int=" + this.B + ", \u5c5e\u6027=" + this.h;
        string = string + ", \u6210\u957f\u7387[" + this.k + ", " + this.l + ", " + this.m + ", " + this.n + ", " + this.o + ", " + this.p + "]";
        string = string + ", \u6280\u80fd(";
        for (int i2 = 0; i2 < this.u.length; ++i2) {
            string = string + this.u[i2];
            string = string + (i2 == this.u.length - 1 ? ")" : ", ");
        }
        return string;
    }

    public final ak a(int n2) {
        return this.a(n2, -1);
    }

    public final ak a(int n2, int n3) {
        ak ak2 = new ak(this);
        new ak(this).z = this.a;
        ak2.F = this.b;
        ak2.K = this.d;
        ak2.D = this.e;
        ak2.E = this.f;
        short s2 = this.w;
        ak2.c = s2;
        ak2.a = s2;
        short s3 = this.x;
        ak2.d = s3;
        ak2.b = s3;
        ak2.e = 10;
        ak2.f = 10;
        ak2.g = 10;
        ak2.h = 10;
        if (n3 == -1) {
            ak2.g(ab.c(70));
        } else {
            ak2.g(n3);
        }
        ak2.j = 0;
        ak2.k = this.C;
        ak2.a(ba.c(this.u[0]));
        if (ak2.z >= 1 && ak2.z <= 3) {
            ak2.g(70);
            ak2.c(8000);
        }
        for (int i2 = 0; i2 < n2; ++i2) {
            ak2.l();
        }
        ak2.m();
        return ak2;
    }
}

