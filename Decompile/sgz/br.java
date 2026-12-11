/*
 * Decompiled with CFR 0.152.
 */
import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.Hashtable;
import javax.microedition.io.Connection;
import javax.microedition.io.Connector;
import javax.microedition.io.HttpConnection;

public final class br {
    private String a;
    private String b;
    private Hashtable c;
    private byte[] d;

    public br(String string, String string2, byte[] byArray, Hashtable hashtable) {
        this.a = string;
        this.b = string2.toUpperCase();
        this.d = null;
        this.c = hashtable;
    }

    public br(String string, String string2, String string3, Hashtable hashtable) {
        this.a = string;
        this.b = string2.toUpperCase();
        if (string3 != null && !string3.equals("")) {
            if ("GET".equals(this.b)) {
                this.a = string.indexOf("?") >= 0 ? this.a + "&" + string3 : this.a + "?" + string3;
            } else {
                try {
                    this.d = string3.getBytes("UTF-8");
                }
                catch (Exception exception) {
                    this.d = string3.getBytes();
                }
            }
        }
        this.c = hashtable;
    }

    public static Hashtable a(br br2, boolean bl2, String string) {
        if (string == null) {
            string = "";
        }
        return br.a(br2, bl2, string, (byte)0);
    }

    /*
     * Loose catch block
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private static Hashtable a(br br2, boolean bl2, String string, byte by2) {
        Object object;
        InputStream inputStream;
        Connection connection;
        Object object2;
        block45: {
            int n2;
            Object object3;
            block44: {
                block43: {
                    XConnection xConnection;
                    Object object4;
                    Object var13_26;
                    String string2;
                    int n3;
                    boolean bl3;
                    if (br2 == null) {
                        return null;
                    }
                    object2 = br2;
                    object3 = ((br)object2).a;
                    if (object3 == null) return null;
                    if ("".equals(((String)object3).trim())) {
                        return null;
                    }
                    object2 = br2;
                    String string3 = ((br)object2).b;
                    object2 = br2;
                    Hashtable hashtable = ((br)object2).c;
                    object2 = br2;
                    byte[] byArray = ((br)object2).d;
                    connection = null;
                    inputStream = null;
                    object = object3;
                    String string4 = null;
                    if (((String)object).toLowerCase().startsWith("http://")) {
                        object = ((String)object).substring(7);
                    }
                    if ((n2 = ((String)object).indexOf(47)) > 0) {
                        object2 = ((String)object).substring(n2);
                        object = ((String)object).substring(0, n2);
                    } else {
                        object2 = "";
                    }
                    n2 = ((String)object).indexOf(":");
                    if (n2 > -1) {
                        string4 = ((String)object).substring(n2 + 1);
                        object = ((String)object).substring(0, n2);
                    }
                    if (string4 == null) {
                        string4 = ((String)object).equals("wap.moffy.com") ? "9080" : "80";
                    }
                    if (bl2) {
                        object3 = "http://10.0.0.172:80" + (String)object2;
                    }
                    if ("POST".equals(string3)) {
                        bl3 = true;
                        n3 = 3;
                        string2 = object3;
                        var13_26 = null;
                        object4 = null;
                        xConnection = new XConnection();
                        object4 = string2.startsWith("sms") ? xConnection : Connector.open(string2, n3, bl3);
                        connection = (HttpConnection)object4;
                    } else {
                        bl3 = true;
                        n3 = 1;
                        string2 = object3;
                        var13_26 = null;
                        object4 = null;
                        xConnection = new XConnection();
                        object4 = string2.startsWith("sms") ? xConnection : Connector.open(string2, n3, bl3);
                        connection = (HttpConnection)object4;
                    }
                    connection.setRequestMethod(string3);
                    connection.setRequestProperty("Connection", "close");
                    if (hashtable != null) {
                        object2 = hashtable.keys();
                        while (object2.hasMoreElements()) {
                            object3 = (String)object2.nextElement();
                            String string5 = (String)hashtable.get(object3);
                            connection.setRequestProperty((String)object3, string5);
                        }
                    }
                    if (string != null && !"".equals(string.trim())) {
                        connection.setRequestProperty("Referer", string);
                    }
                    if (bl2) {
                        connection.setRequestProperty("X-Online-Host", (String)object + ":" + string4);
                    }
                    if ("POST".equals(string3) && byArray != null) {
                        connection.setRequestProperty("Content-Length", String.valueOf(byArray.length));
                        object2 = connection.openOutputStream();
                        ((OutputStream)object2).write(byArray);
                        ((OutputStream)object2).close();
                    }
                    n2 = connection.getResponseCode();
                    object = new Hashtable();
                    ((Hashtable)object).put("respCode", new Integer(n2));
                    object2 = connection.getHeaderField("Content-Type");
                    if (object2 != null) {
                        ((Hashtable)object).put("contType", object2);
                    }
                    if (n2 == 200 || n2 == 302 || n2 == 301) break block43;
                    connection.close();
                    object3 = object;
                    if (connection == null) return object3;
                    try {
                        connection.close();
                        return object3;
                    }
                    catch (Exception exception) {}
                    return object3;
                }
                if (n2 != 302 && n2 != 301) break block44;
                object3 = connection.getHeaderField("Location");
                if (object3 == null) throw new Exception("WapPay.sendHttpRequest() " + n2 + " Jump==> conn.getRequestProperty(\"Location\") ==null ");
                if ("".equals(((String)object3).trim())) {
                    throw new Exception("WapPay.sendHttpRequest() " + n2 + " Jump==> conn.getRequestProperty(\"Location\") ==null ");
                }
                object2 = br2;
                object2 = br2;
                Hashtable hashtable = br.a(new br((String)object3, "GET", null, ((br)object2).c), bl2, ((br)object2).a);
                if (connection == null) return hashtable;
                try {
                    connection.close();
                    return hashtable;
                }
                catch (Exception exception) {}
                return hashtable;
            }
            inputStream = connection.openInputStream();
            object3 = connection.getHeaderField("content-length");
            try {
                n2 = Integer.parseInt((String)object3);
            }
            catch (Exception exception) {
                n2 = -1;
            }
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            if (n2 > 0) {
                int n4;
                for (int i2 = 0; i2 < n2 && (n4 = inputStream.read()) >= 0; ++i2) {
                    byteArrayOutputStream.write(n4);
                }
            } else {
                int n5;
                while ((n5 = inputStream.read()) != -1) {
                    byteArrayOutputStream.write((byte)n5);
                }
            }
            byte[] byArray = byteArrayOutputStream.toByteArray();
            ((Hashtable)object).put("data", byArray);
            byteArrayOutputStream.close();
            if (inputStream == null) break block45;
            try {
                inputStream.close();
            }
            catch (Exception exception) {}
        }
        if (connection == null) return object;
        try {
            connection.close();
            return object;
        }
        catch (Exception exception) {
            return object;
        }
        catch (SecurityException securityException) {
            try {
                throw securityException;
                catch (Exception exception) {
                    object2 = br2;
                    throw new Exception("WapPay.sendHttpRequest() ==> url: " + ((br)object2).a + " " + exception);
                }
            }
            catch (Throwable throwable) {
                if (inputStream != null) {
                    try {
                        inputStream.close();
                    }
                    catch (Exception exception) {}
                }
                if (connection == null) throw throwable;
                try {
                    connection.close();
                    throw throwable;
                }
                catch (Exception exception) {}
                throw throwable;
            }
        }
    }
}

