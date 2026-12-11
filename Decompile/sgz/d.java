/*
 * Decompiled with CFR 0.152.
 */
import java.io.DataInputStream;
import java.io.IOException;
import javax.microedition.lcdui.Graphics;

public final class d {
    private e[] a = null;
    private byte[] b = null;
    private byte[] c = null;
    private byte[] d = null;
    private byte[] e = null;

    public final void a(Graphics graphics, int n2, int n3, boolean bl2) {
        if (this.b == null || this.a == null) {
            return;
        }
        for (int i2 = 0; i2 < this.a.length; ++i2) {
            int n4 = bl2 ? n2 - this.c[i2] - this.a[i2].a(this.b[i2], this.e[i2]) : n2 + this.c[i2];
            this.a[i2].a(graphics, this.b[i2], n4, n3 + this.d[i2], bl2, this.e[i2]);
        }
    }

    public final void a(DataInputStream dataInputStream, x x2) {
        try {
            int n2 = ab.a(dataInputStream.readByte());
            if (n2 <= 0) {
                return;
            }
            this.b = new byte[n2];
            this.a = new e[n2];
            this.c = new byte[n2];
            this.d = new byte[n2];
            this.e = new byte[n2];
            for (int i2 = 0; i2 < n2; ++i2) {
                int n3;
                byte by2 = dataInputStream.readByte();
                short s2 = ab.a(dataInputStream.readByte());
                this.a[i2] = x2.a(s2);
                this.b[i2] = (byte)this.a[i2].a(by2);
                this.c[i2] = dataInputStream.readByte();
                this.d[i2] = dataInputStream.readByte();
                byte by3 = dataInputStream.readByte();
                s2 = by3;
                switch (by3) {
                    case 1: {
                        n3 = 2;
                        break;
                    }
                    case 2: {
                        n3 = 1;
                        break;
                    }
                    case 3: {
                        n3 = 5;
                        break;
                    }
                    case 4: {
                        n3 = 3;
                        break;
                    }
                    case 5: {
                        n3 = 6;
                        break;
                    }
                    default: {
                        n3 = 0;
                    }
                }
                this.e[i2] = n3;
            }
            return;
        }
        catch (IOException iOException) {
            IOException iOException2 = iOException;
            iOException.printStackTrace();
            return;
        }
    }

    public final int a() {
        int n2;
        if (this.a == null) {
            return 0;
        }
        byte by2 = 0;
        for (n2 = 0; n2 < this.a.length; ++n2) {
            if (this.c[n2] >= by2) continue;
            by2 = this.c[n2];
        }
        n2 = 0;
        for (int i2 = 0; i2 < this.a.length; ++i2) {
            int n3 = this.c[i2] + this.a[i2].a(this.b[i2], this.e[i2]);
            if (n3 <= n2) continue;
            n2 = n3;
        }
        return Math.abs(by2 - n2);
    }

    public final int b() {
        int n2;
        if (this.a == null) {
            return 0;
        }
        byte by2 = 0;
        for (n2 = 0; n2 < this.a.length; ++n2) {
            if (this.d[n2] >= by2) continue;
            by2 = this.d[n2];
        }
        n2 = 0;
        for (int i2 = 0; i2 < this.a.length; ++i2) {
            int n3 = this.d[i2] + this.a[i2].b(this.b[i2], this.e[i2]);
            if (n3 <= n2) continue;
            n2 = n3;
        }
        return Math.abs(by2 - n2);
    }
}

