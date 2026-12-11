/*
 * Decompiled with CFR 0.152.
 */
import java.io.DataInputStream;
import java.io.IOException;
import javax.microedition.lcdui.Graphics;
import javax.microedition.lcdui.Image;

public final class e {
    public String a = null;
    private Image b = null;
    private byte[] c = null;
    private byte[] d = null;
    private byte[] e = null;
    private byte[] f = null;
    private byte[] g = null;

    public e(String string) {
        this.a = string;
    }

    public final void a(Graphics graphics, byte by2, int n2, int n3, boolean bl2, byte by3) {
        if (by2 < 0 || by2 >= this.d.length) {
            return;
        }
        int n4 = ab.a((int)this.d[by2]);
        int n5 = ab.a((int)this.e[by2]);
        int n6 = ab.a((int)this.f[by2]);
        by2 = (byte)ab.a((int)this.g[by2]);
        if (bl2) {
            ab.a(graphics, this.b, n4, n5, n6, by2, ab.e(by3), n2, n3, 20);
            return;
        }
        ab.a(graphics, this.b, n4, n5, n6, by2, by3, n2, n3, 20);
    }

    public final int a(byte by2) {
        if (this.c == null) {
            return -1;
        }
        for (int i2 = 0; i2 < this.c.length; ++i2) {
            if (this.c[i2] != by2) continue;
            return i2;
        }
        return -1;
    }

    public final void a(DataInputStream dataInputStream) {
        try {
            DataInputStream dataInputStream2 = dataInputStream;
            e e2 = iOException2;
            int n2 = ab.a(dataInputStream2.readByte());
            if (n2 > 0) {
                e2.c = new byte[n2];
                e2.d = new byte[n2];
                e2.e = new byte[n2];
                e2.f = new byte[n2];
                e2.g = new byte[n2];
                for (int i2 = 0; i2 < n2; ++i2) {
                    e2.c[i2] = dataInputStream2.readByte();
                    e2.d[i2] = dataInputStream2.readByte();
                    e2.e[i2] = dataInputStream2.readByte();
                    e2.f[i2] = dataInputStream2.readByte();
                    e2.g[i2] = dataInputStream2.readByte();
                }
            }
            ((e)((Object)iOException2)).b = Image.createImage(dataInputStream);
            return;
        }
        catch (IOException iOException) {
            IOException iOException2 = iOException;
            iOException.printStackTrace();
            return;
        }
    }

    public final int a(int n2, int n3) {
        if (this.f == null || n2 < 0 || n2 >= this.f.length) {
            return 0;
        }
        if (n3 == 5 || n3 == 6) {
            return ab.a((int)this.g[n2]);
        }
        return ab.a((int)this.f[n2]);
    }

    public final int b(int n2, int n3) {
        if (this.g == null || n2 < 0 || n2 >= this.g.length) {
            return 0;
        }
        if (n3 == 5 || n3 == 6) {
            return ab.a((int)this.f[n2]);
        }
        return ab.a((int)this.g[n2]);
    }

    public final Image a() {
        return this.b;
    }
}

