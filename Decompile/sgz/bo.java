/*
 * Decompiled with CFR 0.152.
 */
import java.io.ByteArrayOutputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;

public final class bo {
    public int a = 0;
    public int b = 0;
    public int c = 0;
    public int d = 2;
    public String e = "";
    public String f = "";
    public int g = 0;
    public byte[][] h = null;
    public byte[] i = null;
    public bu j = null;
    public aw[] k = null;
    public ak[] l = null;
    public byte[] m = null;
    public as[] n = null;
    public s o = null;
    public s[] p = null;
    public byte q = 0;
    public be[] r = null;
    public byte s = 0;
    public byte t = 0;
    public short[] u = null;
    public short v = 0;
    public byte w = 0;

    public static bo a(DataInputStream dataInputStream) {
        bo bo2 = new bo();
        new bo().r = new be[Math.min(50, ba.D.length)];
        for (int i2 = 0; i2 < bo2.r.length; ++i2) {
            bo2.r[i2] = new be();
            bo2.r[i2].b = ba.D[i2];
            bo2.r[i2].a = false;
        }
        try {
            int n2;
            int n3;
            DataInputStream dataInputStream2 = dataInputStream;
            bo bo3 = bo2;
            bo2.a = dataInputStream2.readInt();
            bo3.e = dataInputStream2.readUTF();
            bo3.f = dataInputStream2.readUTF();
            bo3.b = dataInputStream2.readInt();
            bo3.c = dataInputStream2.readInt();
            bo3.d = dataInputStream2.readByte();
            bo2.g = dataInputStream.readInt();
            dataInputStream2 = dataInputStream;
            bo3 = bo2;
            int n4 = ab.a((int)dataInputStream2.readByte());
            bo3.h = new byte[n4][];
            for (n3 = 0; n3 < n4; ++n3) {
                int n5 = dataInputStream2.readInt();
                bo3.h[n3] = new byte[n5];
                dataInputStream2.read(bo3.h[n3]);
            }
            dataInputStream2 = dataInputStream;
            bo3 = bo2;
            n4 = ab.a((int)dataInputStream2.readByte());
            bo3.n = new as[n4];
            for (n3 = 0; n3 < bo3.n.length; ++n3) {
                if (!dataInputStream2.readBoolean()) continue;
                as as2 = new as();
                new as().b = ab.a((int)dataInputStream2.readByte());
                as2.a = ba.d(dataInputStream2.readShort());
                if (as2.a == null) continue;
                bo3.n[n3] = as2;
            }
            dataInputStream2 = dataInputStream;
            bo3 = bo2;
            n4 = dataInputStream2.readShort();
            bo3.i = new byte[n4];
            for (n2 = 0; n2 < n4; ++n2) {
                bo3.i[n2] = dataInputStream2.readByte();
            }
            dataInputStream2 = dataInputStream;
            bo3 = bo2;
            bo2.j = new bu();
            bo3.j.b(dataInputStream2);
            byte by2 = dataInputStream2.readByte();
            n4 = by2;
            if (by2 > 0) {
                bo3.k = new aw[n4];
                for (n2 = 0; n2 < n4; ++n2) {
                    bo3.k[n2] = new aw(dataInputStream2.readUTF());
                    bo3.k[n2].z = dataInputStream2.readByte();
                }
            }
            dataInputStream2 = dataInputStream;
            bo3 = bo2;
            byte by3 = dataInputStream2.readByte();
            n4 = by3;
            if (by3 > 0) {
                bo3.l = new ak[n4];
                for (n2 = 0; n2 < n4; ++n2) {
                    bo3.l[n2] = new ak(null);
                    bo3.l[n2].a(dataInputStream2);
                }
            }
            dataInputStream2 = dataInputStream;
            bo3 = bo2;
            if (dataInputStream2.readBoolean()) {
                bo3.o = s.a(dataInputStream2);
            }
            byte by4 = dataInputStream2.readByte();
            n4 = by4;
            if (by4 > 0) {
                bo3.p = new s[n4];
                for (n2 = 0; n2 < n4; ++n2) {
                    bo3.p[n2] = s.a(dataInputStream2);
                }
            }
            dataInputStream2 = dataInputStream;
            bo3 = bo2;
            n4 = dataInputStream2.readInt();
            if (n4 <= 0) {
                bo3.m = null;
            } else {
                bo3.m = new byte[n4];
                dataInputStream2.read(bo3.m);
            }
            bo2.q = dataInputStream.readByte();
            dataInputStream2 = dataInputStream;
            bo3 = bo2;
            byte by5 = dataInputStream2.readByte();
            n4 = by5;
            if (by5 > 0) {
                for (n3 = 0; n3 < n4; ++n3) {
                    n2 = dataInputStream2.readShort();
                    for (int i3 = 0; i3 < bo3.r.length; ++i3) {
                        if (bo3.r[i3].b.a != n2) continue;
                        bo3.r[i3].a = true;
                    }
                }
            }
            bo2.s = dataInputStream.readByte();
            bo2.t = dataInputStream.readByte();
            bo2.u = new short[3];
            for (int i4 = 0; i4 < bo2.u.length; ++i4) {
                bo2.u[i4] = dataInputStream.readShort();
            }
        }
        catch (Exception exception) {
            Exception exception2 = exception;
            exception.printStackTrace();
            return null;
        }
        try {
            bo2.v = dataInputStream.readShort();
            bo2.w = dataInputStream.readByte();
        }
        catch (Exception exception) {}
        return bo2;
    }

    public final byte[] a() {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        DataOutputStream dataOutputStream = new DataOutputStream(byteArrayOutputStream);
        try {
            DataOutputStream dataOutputStream2 = dataOutputStream;
            bo bo2 = this;
            dataOutputStream2.writeInt(bo2.a);
            dataOutputStream2.writeUTF(bo2.e);
            dataOutputStream2.writeUTF(bo2.f);
            dataOutputStream2.writeInt(bo2.b);
            dataOutputStream2.writeInt(bo2.c);
            dataOutputStream2.writeByte(bo2.d);
            dataOutputStream.writeInt(this.g);
            this.f(dataOutputStream);
            this.g(dataOutputStream);
            this.e(dataOutputStream);
            this.d(dataOutputStream);
            this.c(dataOutputStream);
            this.b(dataOutputStream);
            dataOutputStream2 = dataOutputStream;
            bo2 = this;
            if (bo2.m == null) {
                dataOutputStream2.writeInt(0);
            } else {
                dataOutputStream2.writeInt(bo2.m.length);
                dataOutputStream2.write(bo2.m);
            }
            dataOutputStream.writeByte(this.q);
            this.a(dataOutputStream);
            dataOutputStream.writeByte(this.s);
            dataOutputStream.writeByte(this.t);
            for (int i2 = 0; i2 < this.u.length; ++i2) {
                dataOutputStream.writeShort(this.u[i2]);
            }
            dataOutputStream.writeShort(this.v);
            dataOutputStream.writeByte(this.w);
            byte[] byArray = byteArrayOutputStream.toByteArray();
            return byArray;
        }
        catch (Exception exception) {
            Exception exception2 = exception;
            exception.printStackTrace();
            return null;
        }
        finally {
            ab.a(byteArrayOutputStream);
            ab.a(dataOutputStream);
        }
    }

    private void a(DataOutputStream dataOutputStream) {
        int n2;
        int n3 = 0;
        for (n2 = 0; n2 < this.r.length; ++n2) {
            if (!this.r[n2].a) continue;
            ++n3;
        }
        dataOutputStream.writeByte(n3);
        for (n2 = 0; n2 < this.r.length; ++n2) {
            if (!this.r[n2].a) continue;
            dataOutputStream.writeShort(this.r[n2].b.a);
        }
    }

    private void b(DataOutputStream dataOutputStream) {
        if (this.o == null) {
            dataOutputStream.writeBoolean(false);
        } else {
            dataOutputStream.writeBoolean(true);
            this.o.a(dataOutputStream);
        }
        if (this.p == null || this.p.length == 0) {
            dataOutputStream.writeByte(0);
            return;
        }
        dataOutputStream.writeByte(this.p.length);
        for (int i2 = 0; i2 < this.p.length; ++i2) {
            this.p[i2].a(dataOutputStream);
        }
    }

    private void c(DataOutputStream dataOutputStream) {
        if (this.l == null) {
            dataOutputStream.writeByte(0);
            return;
        }
        dataOutputStream.writeByte(this.l.length);
        for (int i2 = 0; i2 < this.l.length; ++i2) {
            this.l[i2].a(dataOutputStream);
        }
    }

    private void d(DataOutputStream dataOutputStream) {
        byte[] byArray = this.j.g();
        dataOutputStream.write(byArray);
        if (this.k == null) {
            dataOutputStream.writeByte(0);
            return;
        }
        dataOutputStream.writeByte(this.k.length);
        for (int i2 = 0; i2 < this.k.length; ++i2) {
            dataOutputStream.writeUTF(this.k[i2].K);
            dataOutputStream.writeByte(this.k[i2].z);
        }
    }

    private void e(DataOutputStream dataOutputStream) {
        dataOutputStream.writeShort(this.i.length);
        for (int i2 = 0; i2 < this.i.length; ++i2) {
            dataOutputStream.writeByte(this.i[i2]);
        }
    }

    private void f(DataOutputStream dataOutputStream) {
        dataOutputStream.writeByte(ab.b(this.h.length));
        for (int i2 = 0; i2 < this.h.length; ++i2) {
            dataOutputStream.writeInt(this.h[i2].length);
            dataOutputStream.write(this.h[i2]);
        }
    }

    private void g(DataOutputStream dataOutputStream) {
        dataOutputStream.writeByte(ab.b(this.n.length));
        for (int i2 = 0; i2 < this.n.length; ++i2) {
            as as2 = this.n[i2];
            if (this.n[i2] == null) {
                dataOutputStream.writeBoolean(false);
                continue;
            }
            dataOutputStream.writeBoolean(true);
            dataOutputStream.writeByte(ab.b(as2.b));
            dataOutputStream.writeShort(as2.a.e);
        }
    }
}

