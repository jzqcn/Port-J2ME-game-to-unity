/*
 * Decompiled with CFR 0.152.
 */
import java.io.ByteArrayInputStream;
import java.io.DataInputStream;
import java.io.InputStream;
import java.util.Enumeration;
import java.util.Hashtable;

public final class x {
    private String a = null;
    private Hashtable b = null;
    private Hashtable c = null;
    private Hashtable d = null;

    private x(String string) {
        this.a = string;
        this.b = new Hashtable();
        this.c = new Hashtable();
        this.d = new Hashtable();
    }

    public final d a(int n2) {
        return (d)this.c.get(new Integer(n2));
    }

    public final e a(short s2) {
        Object object = ((x)object).b.get(new Short(s2));
        if (object == null) {
            return null;
        }
        return (e)object;
    }

    public final aq a(int n2, boolean bl2) {
        aq aq2 = (aq)((x)((Object)aq2)).d.get(new Integer(n2));
        if (aq2 != null) {
            aq2.a(bl2);
            return aq2.f();
        }
        return null;
    }

    private void a(DataInputStream dataInputStream) {
        int n2 = ab.a((int)dataInputStream.readByte());
        if (n2 <= 0) {
            return;
        }
        for (int i2 = 0; i2 < n2; ++i2) {
            aq aq2 = new aq();
            aq2.a(dataInputStream, this);
            this.d.put(new Integer(aq2.e()), aq2);
        }
    }

    private void b(DataInputStream dataInputStream) {
        int n2 = ab.a(dataInputStream.readByte());
        if (n2 <= 0) {
            return;
        }
        for (int i2 = 0; i2 < n2; ++i2) {
            d d2 = new d();
            int n3 = ab.a((int)dataInputStream.readByte());
            d2.a(dataInputStream, this);
            this.c.put(new Integer(n3), d2);
        }
    }

    public final e a(String string) {
        if (string == null || string.trim().length() == 0) {
            return null;
        }
        Enumeration enumeration = ((x)((Object)enumeration)).b.elements();
        while (enumeration.hasMoreElements()) {
            e e2 = (e)enumeration.nextElement();
            if (!e2.a.equals(string)) continue;
            return e2;
        }
        return null;
    }

    public static x b(String string) {
        if (string == null) {
            return null;
        }
        x x2 = ba.b(string);
        if (x2 != null) {
            return x2;
        }
        x2 = x.c(string);
        return x2;
    }

    public static aq a(String object, int n2, int n3, boolean bl2) {
        if ((object = x.b((String)object)) == null) {
            return null;
        }
        if ((object = ((x)object).a(n2, false)) == null) {
            return null;
        }
        ((aq)object).b(-1);
        return object;
    }

    private static x c(String object) {
        if (object == null || ((String)object).trim().length() == 0) {
            return null;
        }
        Object object2 = ba.a.b((String)object + ".s");
        if (object2 == null) {
            return null;
        }
        object2 = new ByteArrayInputStream((byte[])object2);
        DataInputStream dataInputStream = new DataInputStream((InputStream)object2);
        try {
            object = new x((String)object);
            DataInputStream dataInputStream2 = dataInputStream;
            x x2 = object;
            DataInputStream dataInputStream3 = dataInputStream2;
            x x3 = object;
            int n2 = ab.a(dataInputStream3.readByte());
            if (n2 > 0) {
                for (int i2 = 0; i2 < n2; ++i2) {
                    Object object3;
                    short s2 = ab.a(dataInputStream3.readByte());
                    String string = dataInputStream3.readUTF();
                    Object object4 = string;
                    object4 = string;
                    Object object5 = ba.a(string);
                    if (object5 != null) {
                        object3 = object5;
                    } else {
                        Object object6;
                        byte[] byArray = ba.a.b((String)object4 + ".f");
                        object5 = byArray;
                        if (byArray == null) {
                            object6 = null;
                        } else {
                            object5 = new ByteArrayInputStream((byte[])object5);
                            DataInputStream dataInputStream4 = new DataInputStream((InputStream)object5);
                            object4 = new e((String)object4);
                            ((e)object4).a(dataInputStream4);
                            ab.a((InputStream)object5);
                            ab.a(dataInputStream4);
                            object6 = object4;
                        }
                        object3 = object4 = (object5 = object6);
                    }
                    if (object3 == null) continue;
                    x3.b.put(new Short(s2), object4);
                }
            }
            x2.b(dataInputStream2);
            x2.a(dataInputStream2);
            return object;
        }
        catch (Exception exception) {
            object = exception;
            exception.printStackTrace();
            return null;
        }
        finally {
            ab.a((InputStream)object2);
            ab.a(dataInputStream);
        }
    }

    public final String a() {
        return this.a;
    }
}

