/*
 * Decompiled with CFR 0.152.
 */
import java.io.DataInputStream;
import java.io.InputStream;

public final class al {
    private String[] a = null;
    private String[][] b = null;

    private al() {
    }

    public static al a(String object) {
        Object object2;
        int n2;
        DataInputStream dataInputStream;
        InputStream inputStream;
        block10: {
            block9: {
                if (object == null) {
                    return null;
                }
                inputStream = null;
                dataInputStream = null;
                inputStream = "".getClass().getResourceAsStream((String)object);
                if (inputStream != null) break block9;
                ab.a(inputStream);
                ab.a(null);
                return null;
            }
            object = new al();
            dataInputStream = new DataInputStream(inputStream);
            n2 = dataInputStream.readShort();
            if (n2 > 0) break block10;
            ab.a(inputStream);
            ab.a(dataInputStream);
            return null;
        }
        try {
            ((al)object).a = new String[n2];
            ((al)object).b = new String[n2][];
            for (int i2 = 0; i2 < n2; ++i2) {
                ((al)object).a[i2] = dataInputStream.readUTF();
                int n3 = dataInputStream.readShort();
                if (n3 <= 0) continue;
                ((al)object).b[i2] = new String[n3];
                for (int i3 = 0; i3 < n3; ++i3) {
                    ((al)object).b[i2][i3] = dataInputStream.readUTF();
                }
            }
            object2 = object;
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
            return null;
        }
        ab.a(inputStream);
        ab.a(dataInputStream);
        return object2;
    }

    public final byte[] b(String string) {
        Object object;
        block5: {
            String string2 = string;
            if (string2 != null) {
                for (int i2 = 0; i2 < ((al)object2).a.length; ++i2) {
                    if (((al)object2).b[i2] == null) continue;
                    for (int i3 = 0; i3 < ((al)object2).b[i2].length; ++i3) {
                        if (!((al)object2).b[i2][i3].equals(string2)) continue;
                        object = ((al)object2).a[i2];
                        break block5;
                    }
                }
            }
            object = object2 = null;
        }
        if (object == null) {
            return null;
        }
        Object object2 = ai.a("/" + (String)object2);
        if (object2 == null) {
            return null;
        }
        return ((ai)object2).b(string);
    }
}

