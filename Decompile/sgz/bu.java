/*
 * Decompiled with CFR 0.152.
 */
import java.io.ByteArrayOutputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import javax.microedition.lcdui.Graphics;

public class bu
extends aw {
    public boolean T = false;
    public int U = -1;
    public az[] V = new az[3];
    public boolean W = false;
    public int X = 5;
    public int Y = 50;
    public int Z = 0;
    public int aa = 0;
    public int ab = 0;
    public int ac = 0;
    public int ad = 0;

    public bu() {
        super((byte)2);
    }

    public void a(DataInputStream object) {
        this.z = ((DataInputStream)object).readByte();
        this.U = this.z;
        this.F = ((DataInputStream)object).readUTF();
        this.K = ((DataInputStream)object).readUTF();
        this.V = new az[3];
        this.V[0] = object = ba.a(((DataInputStream)object).readShort());
        this.i(2);
    }

    public void a(Graphics graphics, int n2, int n3) {
        if (this.N != null) {
            this.N.a(graphics, n2, n3);
        }
    }

    public final byte[] g() {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        DataOutputStream dataOutputStream = new DataOutputStream(byteArrayOutputStream);
        try {
            dataOutputStream.writeShort(this.z);
            dataOutputStream.writeUTF(this.F);
            dataOutputStream.writeUTF(this.K);
            dataOutputStream.writeByte(this.V.length);
            for (int i2 = 0; i2 < this.V.length; ++i2) {
                dataOutputStream.writeShort(this.V[i2] == null ? -1 : (int)this.V[i2].e);
            }
            dataOutputStream.writeByte(this.G);
            dataOutputStream.writeByte(this.X);
            dataOutputStream.writeInt(this.Z);
            dataOutputStream.writeInt(this.Y);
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

    public final void b(DataInputStream dataInputStream) {
        try {
            this.z = dataInputStream.readShort();
            this.U = this.z;
            this.F = dataInputStream.readUTF();
            this.K = dataInputStream.readUTF();
            this.V = new az[dataInputStream.readByte()];
            for (int i2 = 0; i2 < this.V.length; ++i2) {
                this.V[i2] = ba.a(dataInputStream.readShort());
            }
            this.a();
            this.G = dataInputStream.readByte();
            this.X = dataInputStream.readByte();
            this.Z = dataInputStream.readInt();
            this.Y = dataInputStream.readInt();
            return;
        }
        catch (Exception exception) {
            Exception exception2 = exception;
            exception.printStackTrace();
            return;
        }
    }

    public final int a(az az2, int n2) {
        if (n2 < 0 || n2 >= this.V.length || az2 == null || az2.f != 6) {
            return -1;
        }
        y.p.b(az2, 1);
        if (this.V[n2] != null) {
            y.p.a(this.V[n2], 1);
        }
        this.V[n2] = az2;
        this.a();
        return 0;
    }

    private void a() {
        this.aa = 0;
        this.ab = 0;
        this.ac = 0;
        this.ad = 0;
        for (int i2 = 0; i2 < this.V.length; ++i2) {
            if (this.V[i2] == null) continue;
            this.aa += this.V[i2].a;
            this.ab += this.V[i2].b;
            this.ac += this.V[i2].c;
            this.ad += this.V[i2].d;
        }
        if (this.b(501)) {
            this.T = true;
            return;
        }
        this.T = false;
    }

    public final int a(int n2) {
        if (n2 < 0 || n2 >= this.V.length) {
            return -1;
        }
        if (this.V[n2] != null) {
            y.p.a(this.V[n2], 1);
        }
        this.V[n2] = null;
        this.a();
        return 0;
    }

    public final boolean b(int n2) {
        for (int i2 = 0; i2 < this.V.length; ++i2) {
            if (this.V[i2] == null || this.V[i2].e != n2) continue;
            return true;
        }
        return false;
    }
}

