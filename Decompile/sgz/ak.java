/*
 * Decompiled with CFR 0.152.
 */
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.util.Vector;
import javax.microedition.lcdui.Graphics;
import javax.microedition.lcdui.Image;

public final class ak
extends aw
implements f {
    public int a = 0;
    public int b = 0;
    public int c = 0;
    public int d = 0;
    public int e = 0;
    public int f = 0;
    public int g = 0;
    public int h = 0;
    private int q = 0;
    private int r = 7000;
    private int s = 0;
    public int i = 0;
    private int t = 0;
    private int u = 0;
    private int v = 0;
    private int w = 0;
    private int x = 0;
    private int y = 0;
    private int T = 0;
    public int j = 0;
    public int k = 1;
    private Vector U = new Vector();
    public boolean l = true;
    public g m = null;
    public int n = 0;
    public int o = 0;
    private static int[] V = new int[]{16691890, 16661051, 0xA80808, 0xA80808, 16661305, 0xA80808};
    private static int[] W = new int[]{10807801, 4313599, 350623, 350623, 4248063, 416159};
    public static final int[] p = new int[]{16512676, 0xFFF244, 9018372, 9018372, 16642626, 8953609};
    private static int X = p.length + 1;
    private static int Y = 2 + (X + 9) * 3 + 2;
    private int Z = 0;

    public ak(g g2) {
        super((byte)3);
        this.m = g2;
    }

    public final String b() {
        return this.F + "(" + this.T + "\u7ea7)";
    }

    public final by c() {
        if (this.U == null || this.U.size() <= 0) {
            return null;
        }
        if (this.n == 16) {
            return ba.c(2001);
        }
        int n2 = ab.c(this.U.size());
        return (by)this.U.elementAt(n2);
    }

    public final void a(int n2) {
        this.a = ab.b(n2 + this.a, this.c, 0);
        if (this.a <= 0) {
            this.b(-500);
            return;
        }
        if (n2 < 0) {
            n2 = -n2 * 100 / this.c / 2;
            this.b(-n2);
        }
    }

    public final void b(int n2) {
        this.r = ab.c(this.r, n2, 10000, 0);
    }

    public final void c(int n2) {
        this.r = ab.b(n2, 10000, 0);
    }

    public final int d() {
        return this.r;
    }

    public final void d(int n2) {
        this.b = ab.b(n2 + this.b, this.d, 0);
    }

    public final int e(int n2) {
        n2 = this.c * n2 / 100;
        this.a = ab.b(n2 + this.a, this.c, 0);
        return n2;
    }

    public final int f(int n2) {
        n2 = this.d * n2 / 100;
        this.b = ab.b(n2 + this.b, this.d, 0);
        return n2;
    }

    public final int g() {
        return this.a * 100 / this.c;
    }

    public final int h() {
        return this.b * 100 / this.d;
    }

    public final boolean i() {
        return this.a <= 0;
    }

    public final int j() {
        return this.T;
    }

    public final int k() {
        return this.b;
    }

    public static int a(ak[] akArray) {
        if (akArray == null) {
            return 1;
        }
        int n2 = 0;
        int n3 = 0;
        for (int i2 = akArray.length - 1; i2 >= 0; --i2) {
            if (akArray[i2] == null) continue;
            n2 += akArray[i2].T;
            ++n3;
        }
        if (n3 == 0 || n2 <= 0) {
            return 1;
        }
        return n2 / n3;
    }

    public final int[] l() {
        Object object;
        if (this.T >= 30) {
            return null;
        }
        int[] nArray = new int[10];
        this.j = ab.c(this.j, -this.k, this.j, 0);
        ++this.T;
        nArray[0] = this.m.k * 100 / 30 * (this.t + this.s) / 10000;
        nArray[1] = this.m.l * 100 / 30 * (this.u + this.s) / 10000;
        nArray[2] = this.m.m * 100 / 30 * (this.v + this.s) / 10000;
        nArray[3] = this.m.n * 100 / 30 * (this.w + this.s) / 10000;
        nArray[4] = this.m.o * 100 / 30 * (this.x + this.s) / 10000;
        nArray[5] = this.m.p * 100 / 30 * (this.y + this.s) / 10000;
        nArray[6] = this.T % 3 == 0 ? 1 : 0;
        nArray[7] = 1;
        this.c += nArray[0];
        this.d += nArray[1];
        this.e += nArray[2];
        this.f += nArray[3];
        this.g += nArray[4];
        this.h += nArray[5];
        this.s += nArray[6];
        this.b(nArray[7]);
        this.m();
        this.b(200);
        this.k = this.k * 11 / 10;
        this.n();
        if (this.T % 5 == 0 && (object = ba.c(this.m.u[this.T / 5])) != null) {
            this.a((by)object);
            nArray[8] = ((bl)object).e;
        }
        nArray[9] = -1;
        if (this.m.i > 0 && this.m.i == this.T && (object = ba.f(this.m.j)) != null) {
            Object object2 = object;
            if (object2 != null) {
                this.m = object2;
                this.D = ((g)object2).e;
                this.E = ((g)object2).f;
                this.F = ((g)object2).b;
                this.z = ((g)object2).a;
                this.K = ((g)object2).d;
                this.T = 1;
                this.e /= 2;
                this.f /= 2;
                this.g /= 2;
                this.h /= 2;
            }
            nArray[9] = ((g)object).a;
        }
        return nArray;
    }

    public final void m() {
        this.t = ab.c(100);
        this.u = ab.c(100);
        this.v = ab.c(100);
        this.w = ab.c(100);
        this.x = ab.c(100);
        this.y = ab.c(100);
    }

    public final void n() {
        this.o = 0;
        this.n = 0;
        this.a = this.c;
        this.b = this.d;
    }

    public final boolean o() {
        return ab.c(100) < (this.r / 100 - 80) / 2;
    }

    public final int p() {
        return this.a;
    }

    public final int a() {
        return Y;
    }

    public final void a(Graphics graphics, int n2, int n3, int n4, boolean bl2) {
        ak ak2 = this;
        int n5 = Y;
        int n6 = n2 + n4 / 4;
        int n7 = n3 + (n5 - 2 - ba.s.getHeight()) / 2;
        int n8 = ab.a.stringWidth(this.F);
        if (bl2) {
            this.Z = (this.Z + 1) % 30;
            ba.a(graphics, this.Z, n6 - n8 / 2 - 2, n7, 10);
            ba.a(graphics, this.Z, n6 + n8 / 2 + 2, n7, 6);
        }
        graphics.setColor(16375665);
        graphics.drawString(this.F, n6 - n8 / 2, n7 -= ab.b / 2, 20);
        if (this.l) {
            graphics.drawImage(ba.z, n6 - ba.s.getWidth() - 2, n3 + n5 - 2, 40);
        }
        graphics.drawImage(ba.s, n6, n3 + n5 - 2, 40);
        ab.b(graphics, ba.e, this.T, n6, n3 + n5 - 2, 36);
        n7 = n3 + 1;
        n6 = n2 + n4 / 2;
        n3 = n4 / 2;
        Image image = ba.p;
        if (image != null) {
            n6 += image.getWidth() + 2;
            n3 -= image.getWidth() + 2 << 1;
        } else {
            n6 += n4 / 10;
            n3 -= n4 / 5;
        }
        if (image != null) {
            graphics.drawImage(image, n6 - 2, n7 + X / 2, 10);
        }
        ab.a(graphics, n6, n7, n3, 0, V, this.g());
        ab.b(graphics, ba.e, this.a, n2 + n4 * 3 / 4 - ba.h / 2, n7 += X, 24);
        ab.b(graphics, ba.e, n2 + n4 * 3 / 4, n7, 17);
        ab.b(graphics, ba.e, this.c, n2 + n4 * 3 / 4 + ba.h / 2, n7, 20);
        n7 += ba.e.getHeight() + 1;
        image = ba.q;
        if (image != null) {
            graphics.drawImage(image, n6 - 2, n7 + X / 2, 10);
        }
        ab.a(graphics, n6, n7, n3, 0, W, this.h());
        ab.b(graphics, ba.e, this.b, n2 + n4 * 3 / 4 - ba.h / 2, n7 += X, 24);
        ab.b(graphics, ba.e, n2 + n4 * 3 / 4, n7, 17);
        ab.b(graphics, ba.e, this.d, n2 + n4 * 3 / 4 + ba.h / 2, n7, 20);
        n7 += ba.e.getHeight() + 1;
        image = ba.r;
        if (image != null) {
            graphics.drawImage(image, n6 - 2, n7 + X / 2, 10);
        }
        ak ak3 = this;
        ab.a(graphics, n6, n7, n3, 0, p, ak3.j * 100 / ak3.k);
        ab.b(graphics, ba.e, this.j, n2 + n4 * 3 / 4 - ba.h / 2, n7 += X, 24);
        ab.b(graphics, ba.e, n2 + n4 * 3 / 4, n7, 17);
        ab.b(graphics, ba.e, this.k, n2 + n4 * 3 / 4 + ba.h / 2, n7, 20);
    }

    public final void a(DataOutputStream dataOutputStream) {
        dataOutputStream.writeShort(this.z);
        dataOutputStream.writeShort(this.m.a);
        dataOutputStream.writeUTF(this.F);
        dataOutputStream.writeShort(this.T);
        dataOutputStream.writeBoolean(this.l);
        dataOutputStream.writeShort(this.a);
        dataOutputStream.writeShort(this.b);
        dataOutputStream.writeShort(this.c);
        dataOutputStream.writeShort(this.d);
        dataOutputStream.writeUTF(this.K);
        dataOutputStream.writeInt(this.j);
        dataOutputStream.writeInt(this.k);
        dataOutputStream.writeShort(this.r);
        dataOutputStream.writeByte(this.q);
        dataOutputStream.writeShort(this.e);
        dataOutputStream.writeShort(this.f);
        dataOutputStream.writeShort(this.g);
        dataOutputStream.writeShort(this.h);
        dataOutputStream.writeByte(this.s);
        dataOutputStream.writeByte(this.t);
        dataOutputStream.writeByte(this.u);
        dataOutputStream.writeByte(this.v);
        dataOutputStream.writeByte(this.w);
        dataOutputStream.writeByte(this.x);
        dataOutputStream.writeByte(this.y);
        dataOutputStream.writeByte(this.U.size());
        for (int i2 = 0; i2 < this.U.size(); ++i2) {
            bl bl2 = (bl)this.U.elementAt(i2);
            dataOutputStream.writeShort(bl2.e);
        }
    }

    public final void a(DataInputStream dataInputStream) {
        this.z = dataInputStream.readShort();
        this.m = ba.f(dataInputStream.readShort());
        this.D = this.m.e;
        this.E = this.m.f;
        this.F = dataInputStream.readUTF();
        this.T = dataInputStream.readShort();
        this.l = dataInputStream.readBoolean();
        this.a = dataInputStream.readShort();
        this.b = dataInputStream.readShort();
        this.c = dataInputStream.readShort();
        this.d = dataInputStream.readShort();
        this.K = dataInputStream.readUTF();
        this.j = dataInputStream.readInt();
        this.k = dataInputStream.readInt();
        this.r = dataInputStream.readShort();
        this.q = dataInputStream.readByte();
        this.e = dataInputStream.readShort();
        this.f = dataInputStream.readShort();
        this.g = dataInputStream.readShort();
        this.h = dataInputStream.readShort();
        this.s = dataInputStream.readByte();
        this.t = dataInputStream.readByte();
        this.u = dataInputStream.readByte();
        this.v = dataInputStream.readByte();
        this.w = dataInputStream.readByte();
        this.x = dataInputStream.readByte();
        this.y = dataInputStream.readByte();
        int n2 = dataInputStream.readByte();
        for (int i2 = 0; i2 < n2; ++i2) {
            by by2 = ba.c(dataInputStream.readShort());
            this.a(by2);
        }
    }

    public final void a(by by2) {
        if (by2 == null) {
            return;
        }
        for (int i2 = 0; i2 < this.U.size(); ++i2) {
            by by3 = (by)this.U.elementAt(i2);
            if (by3.e != by2.e) continue;
            return;
        }
        this.U.addElement(by2);
    }

    public final Vector q() {
        return this.U;
    }

    public final int a(av av2) {
        if (av2 == null) {
            return -16;
        }
        return av2.a(null, this);
    }

    public final String a(ak ak2) {
        if (ak2 == null) {
            return "monster is null";
        }
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.F);
        stringBuffer.append(" -> ");
        stringBuffer.append(ak2.F);
        stringBuffer.append("\n");
        stringBuffer.append("\u7b49\u7ea7:");
        stringBuffer.append(this.T);
        stringBuffer.append(" -> ");
        stringBuffer.append(ak.e(this.T, ak2.T));
        stringBuffer.append(ak2.T);
        stringBuffer.append("#");
        stringBuffer.append("\n");
        stringBuffer.append("\u653b:");
        stringBuffer.append(this.e);
        stringBuffer.append(" -> ");
        stringBuffer.append(ak.e(this.e, ak2.e));
        stringBuffer.append(ak2.e);
        stringBuffer.append("#");
        stringBuffer.append("\n");
        stringBuffer.append("\u9632:");
        stringBuffer.append(this.f);
        stringBuffer.append(" -> ");
        stringBuffer.append(ak.e(this.f, ak2.f));
        stringBuffer.append(ak2.f);
        stringBuffer.append("#");
        stringBuffer.append("\n");
        stringBuffer.append("\u654f:");
        stringBuffer.append(this.g);
        stringBuffer.append(" -> ");
        stringBuffer.append(ak.e(this.g, ak2.g));
        stringBuffer.append(ak2.g);
        stringBuffer.append("#");
        stringBuffer.append("\n");
        stringBuffer.append("\u667a:");
        stringBuffer.append(this.h);
        stringBuffer.append(" -> ");
        stringBuffer.append(ak.e(this.h, ak2.h));
        stringBuffer.append(ak2.h);
        stringBuffer.append("#");
        stringBuffer.append("\n");
        stringBuffer.append("\u6210\u957f\u7387:");
        stringBuffer.append(this.s);
        stringBuffer.append(" -> ");
        stringBuffer.append(ak.e(this.s, ak2.s));
        stringBuffer.append(ak2.s);
        stringBuffer.append("#");
        stringBuffer.append("\n");
        return stringBuffer.toString();
    }

    private static String e(int n2, int n3) {
        if (n2 > n3) {
            return "#990000";
        }
        if (n2 < n3) {
            return "#00CC00";
        }
        return "#ffffff";
    }

    public final boolean r() {
        int n2 = 0;
        if (this.r / 100 < 80) {
            n2 = 0 + (80 - this.r / 100 << 1);
        }
        if (!(y.p.f.b(601) && this.T <= 10 || y.p.f.b(602) && this.T <= 20 || y.p.f.b(603) || y.p.f.X >= this.T)) {
            n2 += this.T - y.p.f.X << 1;
        }
        return ab.c(100) >= n2;
    }

    public final void a(short s2, int n2) {
        this.n = s2;
        this.o = n2;
    }

    public final boolean s() {
        if (this.i <= 0) {
            return true;
        }
        --this.i;
        return false;
    }

    public final int t() {
        if (!y.p.e(this)) {
            return this.g;
        }
        return this.g + this.g * y.p.f.ad / 100;
    }

    public final int u() {
        int n2 = this.m.q << 8;
        for (int i2 = 0; i2 < this.T; ++i2) {
            n2 = n2 * 102 / 100;
        }
        return n2 >> 8;
    }

    public final void g(int n2) {
        this.s = n2;
    }

    public final void h(int n2) {
        this.s = ab.c(this.s, n2, 100, 0);
    }

    public final int v() {
        return this.s;
    }

    public final String w() {
        if (this.s >= 60) {
            return "\u4f18";
        }
        if (this.s >= 40) {
            return "\u826f";
        }
        if (this.s >= 20) {
            return "\u4e2d";
        }
        return "\u5dee";
    }
}

