/*
 * Decompiled with CFR 0.152.
 */
import java.io.ByteArrayOutputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import javax.microedition.lcdui.Graphics;

public final class w
extends bu {
    public int a = 0;
    public int b = 0;
    public int c = 0;
    public int d = 0;
    public int e = 0;
    public byte f = 0;
    public byte g = 0;
    public int h = 0;
    public int i = 0;
    public int j = -1;
    public byte k = 1;
    public int l = 0;
    public short[] m = null;
    public byte[] n = null;
    public boolean o = false;
    public String p = null;
    public byte q = 1;
    public String r = null;
    public String s = null;
    public short t = 0;
    public short u = (short)-1;
    public short v = 0;
    public boolean w = false;
    public boolean x = false;
    public byte y = 0;
    private aq ae = null;
    private int af = 0;
    private long ag = 0L;

    public w() {
        this.A = 1;
    }

    public final void a() {
        if (this.e != 1 || this.f == 0 && this.g == 0) {
            return;
        }
        if (this.af > 0) {
            this.a(this.G, 2);
            this.af -= 2;
            if (this.af <= 0) {
                this.a(false);
                return;
            }
        } else if (this.af <= 0 && this.ag < System.currentTimeMillis()) {
            this.ag = System.currentTimeMillis() + 3000L + (long)ab.c(-2000);
            bj bj2 = y.p.l;
            for (int i2 = ab.c(4); i2 <= 3; ++i2) {
                this.i(i2);
                int[] nArray = this.y();
                if (!bj2.a(nArray[0], nArray[1]) || Math.abs(nArray[0] - this.h) > this.f || Math.abs(nArray[1] - this.i) > this.g) continue;
                this.a(true);
                this.af = 16;
                return;
            }
        }
    }

    public final void a(DataInputStream dataInputStream) {
        int n2;
        this.z = dataInputStream.readShort();
        this.F = dataInputStream.readUTF();
        this.K = dataInputStream.readUTF();
        this.U = dataInputStream.readByte();
        w w2 = this;
        if (w2.K != null && (n2 = w2.K.indexOf("r")) >= 0) {
            try {
                w2.U = n2 = Integer.parseInt(w2.K.substring(n2 + 1));
            }
            catch (Exception exception) {}
        }
        this.B = ab.a((int)dataInputStream.readByte()) << 4;
        this.C = ab.a((int)dataInputStream.readByte()) << 4;
        this.j = dataInputStream.readByte();
        this.a = dataInputStream.readByte();
        this.b = dataInputStream.readByte();
        this.c = dataInputStream.readByte();
        this.d = dataInputStream.readByte();
        int n3 = dataInputStream.readByte();
        this.H = (n3 & 1) != 0;
        this.W = (n3 & 2) != 0;
        this.x = (n3 & 4) != 0;
        n2 = (n3 & 8) != 0 ? 1 : 0;
        this.J = (n3 & 0x10) != 0;
        this.e = (n3 & 0x20) >> 5;
        this.f = dataInputStream.readByte();
        this.g = dataInputStream.readByte();
        this.h = this.z();
        this.i = this.A();
        this.y = dataInputStream.readByte();
        if (n2 != 0) {
            this.O = dataInputStream.readByte();
        } else {
            this.i(dataInputStream.readByte());
        }
        if (this.J && n2 == 0) {
            this.O = 0;
        } else if (n2 == 0) {
            n2 = 0;
            n3 = this.G;
            n2 = 0;
            switch (n3) {
                case 2: {
                    n2 = 5;
                    break;
                }
                case 3: {
                    n2 = 3;
                    break;
                }
                case 0: 
                case 1: {
                    n2 = 4;
                }
            }
            this.O = n2 -= 3;
            this.R = this.G == 0;
        }
        this.k = dataInputStream.readByte();
        if (this.k == 2) {
            this.l = dataInputStream.readInt();
            this.m = new short[3];
            for (n3 = 0; n3 < this.m.length; ++n3) {
                this.m[n3] = dataInputStream.readShort();
            }
            this.n = new byte[3];
            for (n3 = 0; n3 < this.n.length; ++n3) {
                this.n[n3] = dataInputStream.readByte();
            }
            this.p = dataInputStream.readUTF();
            this.q = dataInputStream.readByte();
            this.r = dataInputStream.readUTF();
            this.s = dataInputStream.readUTF();
            this.t = dataInputStream.readShort();
            return;
        }
        if (this.k == 3) {
            this.u = dataInputStream.readShort();
            this.v = dataInputStream.readShort();
            this.w = dataInputStream.readBoolean();
            this.J = true;
            if (this.w) {
                this.O = 2;
                return;
            }
            this.O = 0;
        }
    }

    public final byte[] b() {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        DataOutputStream dataOutputStream = new DataOutputStream(byteArrayOutputStream);
        try {
            dataOutputStream.writeShort(((am)object).z());
            dataOutputStream.writeShort(((am)object).A());
            int n2 = ((am)object).H ? 1 : 0;
            int n3 = ((bu)object).W ? 1 : 0;
            int n4 = ((w)object).x ? 1 : 0;
            n2 = (byte)(n2 << 2 | n3 << 1 | n4);
            dataOutputStream.writeByte(n2);
            dataOutputStream.writeByte(((am)object).G);
            dataOutputStream.writeByte(((aw)object).N == null ? -1 : ((aw)object).M);
            dataOutputStream.writeByte(((w)object).j);
            dataOutputStream.writeUTF(((aw)object).K == null ? "" : ((aw)object).K);
            dataOutputStream.writeByte(((aw)object).N == null ? -1 : ((aw)object).N.c());
            dataOutputStream.writeBoolean(((aw)object).N == null ? false : ((aw)object).N.h());
            dataOutputStream.writeByte(((bu)object).U);
            dataOutputStream.writeByte(((w)object).y);
            if (((w)object).k == 2) {
                dataOutputStream.writeBoolean(((w)object).o);
            }
            Object object = byteArrayOutputStream.toByteArray();
            return object;
        }
        catch (IOException iOException) {
            IOException iOException2 = iOException;
            iOException.printStackTrace();
            return null;
        }
        finally {
            ab.a(byteArrayOutputStream);
            ab.a(dataOutputStream);
        }
    }

    public final boolean c() {
        return (this.l >> 24 & 2) != 0;
    }

    public final void a(Graphics graphics, int n2, int n3) {
        super.a(graphics, n2, n3);
        if (this.ae != null) {
            this.ae.a(graphics, n2, n3 - 40);
        }
    }

    public final void d() {
        this.ae = null;
        switch (this.y) {
            case 1: {
                this.ae = x.a("a_r128", 1, -1, false);
                return;
            }
            case 2: {
                this.ae = x.a("a_r128", 0, -1, false);
            }
        }
    }

    public final void e() {
        super.e();
        this.d();
    }

    public final void f() {
        super.f();
        if (this.ae != null) {
            this.ae.a();
        }
    }
}

