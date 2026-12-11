/*
 * Decompiled with CFR 0.152.
 */
import java.io.DataInputStream;
import java.io.InputStream;
import java.util.Hashtable;
import javax.microedition.lcdui.Image;

public final class ai {
    private String[] a = null;
    private int[] b = null;
    private byte[][] c = null;
    private static Hashtable d = new Hashtable();

    public static ai a(String string) {
        if (string == null) {
            return null;
        }
        ai ai2 = (ai)d.get(string);
        if (ai2 != null) {
            return ai2;
        }
        ai2 = new ai(string);
        if (ai2.a == null || ai2.b == null || ai2.c == null) {
            return null;
        }
        return ai2;
    }

    private ai(String string) {
        this.d(string);
    }

    private void d(String object) {
        int n2;
        DataInputStream dataInputStream;
        InputStream inputStream;
        block10: {
            block9: {
                if (object == null) {
                    return;
                }
                inputStream = null;
                dataInputStream = null;
                inputStream = this.getClass().getResourceAsStream((String)object);
                if (inputStream != null) break block9;
                ab.a(inputStream);
                ab.a(null);
                return;
            }
            dataInputStream = new DataInputStream(inputStream);
            n2 = dataInputStream.readShort();
            if (n2 > 0) break block10;
            ab.a(inputStream);
            ab.a(dataInputStream);
            return;
        }
        try {
            int n3;
            this.a = new String[n2];
            this.b = new int[n2];
            for (n3 = 0; n3 < n2; ++n3) {
                this.a[n3] = dataInputStream.readUTF();
                this.b[n3] = dataInputStream.readInt();
            }
            this.c = new byte[n2][];
            for (n3 = 0; n3 < n2; ++n3) {
                this.c[n3] = new byte[this.b[n3]];
                dataInputStream.read(this.c[n3]);
            }
        }
        catch (Exception exception) {
            try {
                object = exception;
                exception.printStackTrace();
            }
            catch (Throwable throwable) {
                ab.a(inputStream);
                ab.a(dataInputStream);
                throw throwable;
            }
            ab.a(inputStream);
            ab.a(dataInputStream);
            return;
        }
        ab.a(inputStream);
        ab.a(dataInputStream);
        return;
    }

    public final byte[] b(String string) {
        if (this.a == null || this.c == null || string == null || this.b == null) {
            return null;
        }
        for (int i2 = 0; i2 < this.a.length; ++i2) {
            if (!this.a[i2].equals(string)) continue;
            return this.c[i2];
        }
        return null;
    }

    public final Image c(String string) {
        if (string == null) {
            return null;
        }
        if (string.startsWith("/")) {
            string = string.substring(1);
        }
        byte[] byArray = ((ai)object).b(string);
        Object object = byArray;
        if (byArray == null) {
            return null;
        }
        return Image.createImage((byte[])object, 0, ((Object)object).length);
    }
}

