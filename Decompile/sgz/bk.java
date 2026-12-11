/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.wireless.messaging.MessageConnection
 *  javax.wireless.messaging.TextMessage
 */
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.Enumeration;
import java.util.Hashtable;
import java.util.Vector;
import javax.microedition.io.Connection;
import javax.microedition.io.Connector;
import javax.microedition.lcdui.Canvas;
import javax.microedition.lcdui.Command;
import javax.microedition.lcdui.CommandListener;
import javax.microedition.lcdui.Display;
import javax.microedition.lcdui.Displayable;
import javax.microedition.lcdui.Font;
import javax.microedition.lcdui.Graphics;
import javax.microedition.lcdui.Image;
import javax.microedition.lcdui.TextBox;
import javax.microedition.midlet.MIDlet;
import javax.microedition.rms.RecordStore;
import javax.microedition.rms.RecordStoreException;
import javax.microedition.rms.RecordStoreNotOpenException;
import javax.wireless.messaging.MessageConnection;
import javax.wireless.messaging.TextMessage;

public final class bk
extends Canvas
implements Runnable,
CommandListener {
    private boolean a = false;
    private static bk b = null;
    private static MIDlet c = null;
    private static boolean d = true;
    private boolean e = true;
    private boolean f = false;
    private int g;
    private int h;
    private Image i = null;
    private Image j = null;
    private int k = 0;
    private int l = 0;
    private int m = 0;
    private int[] n;
    private Vector o = null;
    private Hashtable p = new Hashtable();
    private Hashtable q = new Hashtable();
    private String r;
    private Hashtable s = null;
    private Vector t;
    private Vector u;
    private byte v = 0;
    private long w = 0L;
    private boolean x = false;
    private int y = 0;
    private Hashtable z = null;
    private String A = "a";
    private String B = "b";
    private String C = "c";
    private String D = "d";
    private String E = "e";
    private String F = "f";
    private String G = "g";
    private static Hashtable H = null;
    private static Hashtable I = null;
    private static Hashtable J;
    private static Hashtable K;
    private static Hashtable L;
    private static String M;
    private boolean N = false;
    private TextBox O;
    private Command P;
    private Command Q;
    private Command R;
    private byte S = 0;
    private static String T;
    private String U = "1";
    private String V = "0";
    private int W = 0;
    private String X = "";
    private int Y;
    private static String Z;
    private static String aa;
    private static boolean ab;
    private static String ac;
    private String ad = "";
    private String ae = "";
    private static String af;
    private static String ag;
    private static String[] ah;
    private static String[] ai;
    private static Hashtable aj;
    private int ak = 0;
    private static Hashtable al;
    private Hashtable am = new Hashtable();
    private Hashtable an = new Hashtable();
    private static Hashtable ao;
    private static int ap;
    private String aq = "";
    private String ar = "";
    private String as = "";
    private int at;
    private int au = 0;
    private int av = 0;
    private int aw = 0;
    private int ax = 0;
    private static long ay;
    private static String az;
    private static int aA;
    private static String aB;
    private static String aC;
    private static byte aD;
    private static byte aE;
    private static byte aF;
    private static boolean aG;
    private static String[] aH;
    private static String[] aI;
    private static String aJ;
    private static int aK;
    private static String aL;
    private static String aM;
    private int aN = 1;
    private String aO = "";
    private String aP = "";
    private static String aQ;
    private String aR = "";
    private String[] aS = null;
    private String[] aT = null;
    private String[] aU = null;
    private int aV = -1;
    private byte aW = 1;
    private byte aX = (byte)2;
    private byte aY = (byte)3;
    private String aZ;
    private String ba;
    private static String bb;
    private static String bc;
    private static String bd;
    private static String be;
    private static String bf;
    private static String bg;
    private static Hashtable bh;
    private static int bi;
    private static boolean bj;
    private static char[] bk;
    private static boolean bl;
    private static boolean bm;
    private static String bn;

    private bk(MIDlet stringArray, String string, int n2, int n3, int n4) {
        this.setFullScreenMode(d);
        c = stringArray;
        this.r = string;
        this.g = 0;
        this.h = 0;
        this.Y = n4;
        if (this.g == 0) {
            this.g = this.getWidth();
        }
        if (this.h == 0) {
            this.h = this.getHeight();
        }
        bk.q();
        this.a();
        try {
            if (!bj) {
                this.h();
                stringArray = bk.k();
                if (H != null) {
                    H.put("c", stringArray[0]);
                }
                if (I != null) {
                    I.put("c", stringArray[1]);
                }
            }
        }
        catch (Exception exception) {}
        if (H != null && H.get("c").toString().length() > 0) {
            this.e = false;
        }
    }

    private void a() {
        String[] stringArray;
        Object object;
        block42: {
            int n2;
            this.av = 0;
            this.S = 0;
            this.f = false;
            M = "";
            object = c;
            Z = ((MIDlet)object).getAppProperty("CP");
            Z = Z == null ? "0" : Z.trim();
            aa = ((MIDlet)object).getAppProperty("UA");
            if (aa == null || aa.equals("")) {
                int n3;
                aa = ((MIDlet)object).getAppProperty("MIDlet-Install-Notify");
                aa = aa != null ? ((n2 = aa.indexOf("ua=") + 3) >= 0 ? ((n3 = aa.indexOf("&", n2)) >= 0 ? aa.substring(n2, n3) : "untrust") : "untrust") : "untrust";
            }
            aQ = (aQ = ((MIDlet)object).getAppProperty("MIDlet-Version")) == null ? "1" : aQ.trim();
            ((MIDlet)object).getAppProperty("key");
            try {
                bb = System.getProperty("microedition.platform");
                bc = System.getProperty("microedition.profiles");
                bd = System.getProperty("microedition.configuration");
                be = System.getProperty("microedition.pim.version");
                bf = System.getProperty("wireless.messaging.sms.smsc").trim();
            }
            catch (Exception exception) {}
            af = ((MIDlet)object).getAppProperty("sms_type");
            ag = ((MIDlet)object).getAppProperty("ApplicationID");
            if (!bq.a("sids", aj).equals("") && !bq.a("neetcon", aj).equals("")) {
                try {
                    object = bk.c(bk.d("lakoo", bq.a("neetcon", aj)), ",");
                    if (object != null && ((String[])object).length > 0) {
                        for (n2 = 0; n2 < ((String[])object).length; ++n2) {
                            if (!bf.startsWith(object[n2]) && !bf.startsWith("+" + object[n2])) continue;
                            aj.put("sids", "");
                        }
                    }
                }
                catch (Exception exception) {}
            }
            if (((String)(object = bq.a("keyp", aj))).equals("")) {
                aD = aF;
            }
            if (bq.a("payVer", aj).equals("")) {
                aD = aF;
            }
            ac = bk.d("lakoo", (String)object);
            this.ad = bk.d("lakoo", bq.a("loginUrl", aj));
            this.ae = bk.d("lakoo", bq.a("regUrl", aj));
            aM = bq.a("idType", aj);
            aL = bq.a("idName", aj);
            aJ = bq.a("coinName", aj);
            aK = Integer.parseInt(bq.a("coinExc", aj));
            if (aL.equals("") || aJ.equals("")) {
                aM = "noid";
            }
            try {
                object = bk.c(bq.a("smscheck", aj), ";");
                if (object == null || ((String[])object).length <= 0) break block42;
                for (n2 = 0; n2 < ((String[])object).length; ++n2) {
                    String[] stringArray2 = bk.c((String)object[n2], "|");
                    if (!bf.startsWith(stringArray2[0]) && !bf.startsWith("+" + stringArray2[0])) continue;
                    aj.put("sids", stringArray2[1]);
                    aj.put("locale", stringArray2[2]);
                    aj.put("showlocals", "n");
                    if (stringArray2.length >= 4) {
                        if (stringArray2[4] != null && !stringArray2[4].equals("")) {
                            bk.ah[12] = stringArray2[4];
                        }
                        if (stringArray2[3] != null && !stringArray2[3].equals("")) {
                            bk.ah[9] = stringArray2[3];
                        }
                        if (stringArray2[5] != null && !stringArray2[5].equals("")) {
                            bk.ah[8] = stringArray2[5];
                        }
                    }
                    break;
                }
            }
            catch (Exception exception) {
                exception.printStackTrace();
            }
        }
        if (bk.b(200).equals("")) {
            aD = aF;
        }
        if (!((String)(object = bq.a("isSearchID", aj))).equals("")) {
            ((String)object).toLowerCase().equals("false");
        }
        this.n = new int[10];
        if (!bq.a("colors", aj).equals("") && (stringArray = bk.c(bq.a("colors", aj), ",")).length == 10) {
            for (int i2 = 0; i2 < stringArray.length; ++i2) {
                this.n[i2] = Integer.parseInt(stringArray[i2]);
            }
        }
        object = bq.a("sids", aj);
        try {
            object = bk.d("lakoo", (String)object);
            String[] stringArray3 = bk.c((String)object, ",");
            if (stringArray3 == null || stringArray3.length < 2) {
                object = "";
            }
            aj.put("sids", object);
        }
        catch (Exception exception) {}
        String[] stringArray4 = bk.c(bq.a("charge_14_info", aj), ",");
        if (stringArray4 != null && stringArray4.length > 0) {
            aI = stringArray4;
        }
        stringArray4 = bk.c(bq.a("payMethod", aj), ",");
        Vector vector = new Vector();
        object = new Vector();
        for (int i3 = 0; i3 < stringArray4.length; ++i3) {
            String string = "";
            String string2 = "";
            try {
                int n4 = Integer.parseInt(stringArray4[i3]);
                string = stringArray4[i3];
                switch (n4) {
                    case 0: {
                        string2 = bk.a(25, 0);
                        break;
                    }
                    case 1: {
                        string2 = bk.a(bk.a(1, 1), "$(str)", aJ);
                        break;
                    }
                    case 2: {
                        string2 = bk.a(2, 1);
                        break;
                    }
                    case 3: {
                        string2 = bk.a(3, 1);
                        break;
                    }
                    case 4: {
                        string2 = bk.a(4, 1);
                    }
                }
            }
            catch (Exception exception) {
                exception.printStackTrace();
            }
            vector.addElement(string);
            ((Vector)object).addElement(string2);
        }
        int[] nArray = new int[]{12, 14};
        for (int i4 = 0; i4 < nArray.length; ++i4) {
            if (bq.a("charge_" + nArray[i4], aj).equals("") || nArray[i4] == 14 && Integer.parseInt(aI[0]) < this.Y) continue;
            try {
                int n5 = Integer.parseInt(bk.c(bq.a("charge_" + nArray[i4], aj), "|")[0]);
                if (n5 >= vector.size()) {
                    n5 = vector.size();
                }
                String string = bk.c(bq.a("charge_" + nArray[i4], aj), "|")[1];
                vector.insertElementAt(String.valueOf(nArray[i4]), n5);
                ((Vector)object).insertElementAt(string, n5);
                continue;
            }
            catch (Exception exception) {}
        }
        this.aS = new String[vector.size()];
        this.aT = new String[vector.size()];
        vector.copyInto(this.aS);
        ((Vector)object).copyInto(this.aT);
        try {
            this.ak = Integer.parseInt(bq.a("payDefault", aj));
            this.aN = Integer.parseInt(this.aS[this.ak]);
        }
        catch (Exception exception) {}
        this.i = bq.a("/sns_logo.png");
        this.j = bq.a("/sns_pb.png");
        this.k = bq.b.getHeight() + 2;
        this.P = new Command(bk.a(0, 0), 4, 0);
        this.Q = new Command(bk.a(1, 0), 2, 1);
        H = bq.a("y", "", 5, "n", "", bq.c, "userName", bq.a, this.n[1], this.n[0], this.n[1], this.g - 10, this.k, 60, "y");
        I = bq.a("y", "", 5, "n", "", bq.c, "password", bq.a, this.n[1], this.n[0], this.n[1], this.g - 10, this.k, 60, "n");
        bh = new Hashtable();
        bh.put("Content-Type", "application/x-www-form-urlencoded");
    }

    private void b() {
        this.t = null;
        this.u = null;
        this.s = null;
        this.y = 0;
        this.o = new Vector();
        Vector vector = new Vector();
        vector.addElement(bq.a("n", this.i, 15, "", "", bq.c, "", -1));
        vector.addElement(bq.a("n", this.j, this.g - 5 - this.j.getWidth(), "", "", bq.c, "", -1));
        this.o.addElement(bq.a(vector, this.g, this.i.getHeight() > this.j.getHeight() ? this.i.getHeight() : this.j.getHeight(), this.n[0], -1, "n", "", ""));
        bq.a(this.o, 5, this.n[2], this.g);
    }

    private void a(int n2, String object, String string, String string2, String string3, String string4, int n3) {
        int n4;
        this.b();
        Vector vector = new Vector();
        vector.addElement(bq.a("n", (String)object, 5, "", "", bq.c, "", bq.b, this.n[0], -1, -1, bq.d, 0));
        this.o.addElement(bq.a(vector, this.g, this.k, this.n[6], -1, "n", "", ""));
        bq.a(this.o, 2, -1, this.g);
        object = "";
        if (n2 == 3) {
            object = bk.a(12, 1);
        } else if (n2 == 4) {
            object = bq.a("msg", this.an);
        }
        if (!object.equals("")) {
            object = bk.a(bk.a((String)object, "$(str)", this.aP + ""), bq.a, this.g - 10);
            for (n4 = 0; n4 < ((String[])object).length; ++n4) {
                vector = new Vector();
                vector.addElement(bq.a("n", object[n4], 5, "", "", bq.c, "", bq.a, this.n[1], -1, -1, bq.d, 0));
                this.o.addElement(bq.a(vector, this.g, this.k, this.n[2], -1, "n", "", ""));
            }
        }
        if (n2 == 4) {
            bq.a(this.o, 5, -1, this.g);
            vector = new Vector();
            vector.addElement(bq.a("n", bk.a(57, 1), 5, "", "", bq.c, "", bq.a, this.n[1], -1, -1, bq.e, 0));
            this.o.addElement(bq.a(vector, this.g, this.k, -1, -1, "n", "", ""));
            vector = new Vector();
            L = bq.a("y", "30", 5, "n", "", bq.c, "money", bq.a, this.n[1], this.n[0], this.n[1], 50, this.k, 10, "y");
            vector.addElement(L);
            this.o.addElement(bq.a(vector, this.g, this.k, -1, -1, "n", "", ""));
        }
        bq.a(this.o, 5, -1, this.g);
        vector = new Vector();
        vector.addElement(bq.a("n", bk.a(10, 1), 5, "", "", bq.c, "", bq.a, this.n[1], -1, -1, bq.e, 0));
        this.o.addElement(bq.a(vector, this.g, this.k, -1, -1, "n", "", ""));
        vector = new Vector();
        vector.addElement(J);
        this.o.addElement(bq.a(vector, this.g, this.k, -1, -1, "n", "", ""));
        bq.a(this.o, 5, -1, this.g);
        vector = new Vector();
        vector.addElement(bq.a("n", bk.a(11, 1), 5, "", "", bq.c, "", bq.a, this.n[1], -1, -1, bq.e, 0));
        this.o.addElement(bq.a(vector, this.g, this.k, -1, -1, "n", "", ""));
        vector = new Vector();
        vector.addElement(K);
        this.o.addElement(bq.a(vector, this.g, this.k, -1, -1, "n", "", ""));
        bq.a(this.o, 15, -1, this.g);
        vector = new Vector();
        vector.addElement(bq.a("y", bk.a(0, 0), 5, "m", String.valueOf(n3), bq.c, "", bq.b, this.n[1], this.n[4], -1, bq.e, this.g - 10));
        this.o.addElement(bq.a(vector, this.g, this.k, -1, -1, "n", "", ""));
        object = bq.a("all_desc", this.an);
        if (!object.equals("")) {
            bq.a(this.o, 5, -1, this.g);
            object = bk.a(bk.a((String)object, "$(str)", this.aP + ""), bq.a, this.g - 10);
            for (n4 = 0; n4 < ((String[])object).length; ++n4) {
                vector = new Vector();
                vector.addElement(bq.a("n", object[n4], 5, "", "", bq.c, "", bq.a, this.n[1], -1, -1, bq.d, 0));
                this.o.addElement(bq.a(vector, this.g, this.k, this.n[2], -1, "n", "", ""));
            }
        }
        bq.a(this.p, bk.a(0, 0), string, string2);
        bq.a(this.q, bk.a(1, 0), string3, string4);
        this.v = (byte)4;
    }

    private void a(String[] stringArray, Vector[] vectorArray, String string, String string2, String string3, String string4, String string5, String string6, String string7, String string8, String string9, String string10) {
        Vector vector;
        this.b();
        for (int i2 = 0; i2 < stringArray.length; ++i2) {
            vector = new Vector();
            vector.addElement(bq.a("n", stringArray[i2], 5, "", "", bq.c, "", bq.b, this.n[0], -1, -1, bq.d, 0));
            this.o.addElement(bq.a(vector, this.g, this.k, this.n[6], -1, "n", "", ""));
            bq.a(this.o, 2, this.n[2], this.g);
            for (int i3 = 0; i3 < vectorArray[i2].size(); ++i3) {
                String[] stringArray2 = bk.a((String)vectorArray[i2].elementAt(i3), bq.a, this.g - 10);
                for (int i4 = 0; i4 < stringArray2.length; ++i4) {
                    vector = new Vector();
                    vector.addElement(bq.a("n", stringArray2[i4], 5, "", "", bq.c, "", bq.a, this.n[1], -1, -1, bq.d, 0));
                    this.o.addElement(bq.a(vector, this.g, this.k, this.n[2], -1, "n", "", ""));
                }
            }
            bq.a(this.o, 2, this.n[2], this.g);
        }
        vector = new Vector();
        vector.addElement(bq.a("y", string7, 0, string8, string9, bq.c, "", bq.b, this.n[1], this.n[4], -1, bq.e, this.g));
        this.o.addElement(bq.a(vector, this.g, this.k, -1, -1, "n", "", ""));
        if (string10 != null && string10 == this.E) {
            if (!aM.equals("noid") && this.aS.length != 1 && (this.W <= 0 || this.W >= this.Y) && bq.a("showpaylist", aj).toLowerCase().equals("y")) {
                bq.a(this.o, 2, this.n[2], this.g);
                vector = new Vector();
                vector.addElement(bq.a("y", bk.a(22, 0) + bk.a(0, 1), 0, "q", "payList", bq.c, "", bq.b, this.n[1], this.n[4], -1, bq.e, this.g));
                this.o.addElement(bq.a(vector, this.g, this.k, -1, -1, "n", "", ""));
            }
            if (this.aU != null && this.aU.length > 0 && (this.W <= 0 || this.W >= this.Y) && bq.a("showlocals", aj).toLowerCase().equals("y")) {
                bq.a(this.o, 2, this.n[2], this.g);
                vector = new Vector();
                vector.addElement(bq.a("y", bk.a(30, 0), 0, "q", "localeList2", bq.c, "", bq.b, this.n[1], this.n[4], -1, bq.e, this.g));
                this.o.addElement(bq.a(vector, this.g, this.k, -1, -1, "n", "", ""));
            }
        }
        bq.a(this.p, string, string2, string3);
        bq.a(this.q, string4, string5, string6);
        this.v = (byte)4;
    }

    private void c() {
        this.b();
        this.aN = Integer.parseInt(this.aS[this.ak]);
        Vector vector = new Vector();
        vector.addElement(bq.a("n", bk.a(20, 0), 5, "", "", bq.c, "", bq.b, this.n[0], -1, -1, bq.d, 0));
        this.o.addElement(bq.a(vector, this.g, this.k, this.n[6], -1, "n", "", ""));
        bq.a(this.o, 2, this.n[2], this.g);
        String[] stringArray = bk.a(this.X, bq.a, this.g - 10);
        for (int i2 = 0; i2 < stringArray.length; ++i2) {
            vector = new Vector();
            vector.addElement(bq.a("n", stringArray[i2], 5, "", "", bq.c, "", bq.a, this.n[1], -1, -1, bq.d, 0));
            this.o.addElement(bq.a(vector, this.g, this.k, this.n[2], -1, "n", "", ""));
        }
        bq.a(this.o, 5, this.n[2], this.g);
        vector = new Vector();
        vector.addElement(bq.a("n", bk.a(21, 0), 5, "", "", bq.c, "", bq.b, this.n[0], -1, -1, bq.d, 0));
        this.o.addElement(bq.a(vector, this.g, this.k, this.n[6], -1, "n", "", ""));
        if (!aM.equals("noid")) {
            vector = new Vector();
            vector.addElement(bq.a("n", aJ + "\uff1a" + this.Y * aK / 100, 5, "", "", bq.c, "", bq.a, this.n[1], -1, -1, bq.d, 0));
            this.o.addElement(bq.a(vector, this.g, this.k, this.n[2], -1, "n", "", ""));
            if (aI != null && Integer.parseInt(aI[0]) >= this.Y) {
                vector = new Vector();
                vector.addElement(bq.a("n", aI[2] + "\uff1a" + this.Y * Integer.parseInt(aI[1]), 5, "", "", bq.c, "", bq.a, this.n[1], -1, -1, bq.d, 0));
                this.o.addElement(bq.a(vector, this.g, this.k, this.n[2], -1, "n", "", ""));
            }
        }
        vector = new Vector();
        vector.addElement(bq.a("n", aH[3] + "\uff1a" + bk.b(this.Y), 5, "", "", bq.c, "", bq.a, this.n[1], -1, -1, bq.d, 0));
        this.o.addElement(bq.a(vector, this.g, this.k, this.n[2], -1, "n", "", ""));
        if (this.aU != null && this.aU.length > 0 && bq.a("showlocals", aj).toLowerCase().equals("y")) {
            vector = new Vector();
            vector.addElement(bq.a("n", this.aU[0], 5, "", "", bq.c, "", bq.a, this.n[1], -1, -1, bq.d, 0));
            this.o.addElement(bq.a(vector, this.g, this.k, this.n[2], -1, "n", "", ""));
        }
        if (!aM.equals("noid") && this.aS.length != 1) {
            vector = new Vector();
            vector.addElement(bq.a("n", bk.a(0, 1) + "\uff1a" + this.h(this.aS[this.ak]), 5, "", "", bq.c, "", bq.a, this.n[1], -1, -1, bq.d, 0));
            this.o.addElement(bq.a(vector, this.g, this.k, this.n[2], -1, "n", "", ""));
        }
        bq.a(this.o, 10, this.n[2], this.g);
        vector = new Vector();
        vector.addElement(bq.a("y", bk.a(0, 0), 0, "t", String.valueOf(this.aN), bq.c, "", bq.b, this.n[1], this.n[4], -1, bq.e, this.g));
        this.o.addElement(bq.a(vector, this.g, this.k, -1, -1, "n", "", ""));
        bq.a(this.o, 2, this.n[2], this.g);
        if (!aM.equals("noid") && this.aS.length != 1 && bq.a("showpaylist", aj).toLowerCase().equals("y")) {
            vector = new Vector();
            vector.addElement(bq.a("y", bk.a(22, 0) + bk.a(0, 1), 0, "q", "payList", bq.c, "", bq.b, this.n[1], this.n[4], -1, bq.e, this.g));
            this.o.addElement(bq.a(vector, this.g, this.k, -1, -1, "n", "", ""));
        }
        if (this.aU != null && this.aU.length > 0 && (this.W <= 0 || this.W >= this.Y) && bq.a("showlocals", aj).toLowerCase().equals("y")) {
            bq.a(this.o, 1, this.n[2], this.g);
            vector = new Vector();
            vector.addElement(bq.a("y", bk.a(30, 0), 0, "q", "localeList1", bq.c, "", bq.b, this.n[1], this.n[4], -1, bq.e, this.g));
            this.o.addElement(bq.a(vector, this.g, this.k, -1, -1, "n", "", ""));
        }
        bq.a(this.o, 2, this.n[2], this.g);
        if (aH[0].equals("cn")) {
            vector = new Vector();
            vector.addElement(bq.a("y", bk.a(26, 0) + ":" + (ab ? bk.a(27, 0) : bk.a(28, 0)).toString(), 0, "q", "connList", bq.c, bk.a(29, 0), bq.b, this.n[1], this.n[4], -1, bq.e, this.g));
            this.o.addElement(bq.a(vector, this.g, this.k, -1, -1, "n", "", ""));
        }
        bq.a(this.o, 16, this.n[2], this.g);
        vector = new Vector();
        vector.addElement(bq.a("n", "Ver\uff1a2.0.15", 5, "", "", bq.c, "", bq.a, this.n[1], -1, -1, bq.d, 0));
        this.o.addElement(bq.a(vector, this.g, this.k, this.n[2], -1, "n", "", ""));
        bq.a(this.p, bk.a(0, 0), "o", "");
        bq.a(this.q, bk.a(1, 0), "p", "");
        this.v = (byte)4;
    }

    protected final void paint(Graphics graphics) {
        graphics.setColor(this.n[2]);
        graphics.fillRect(0, 0, this.g, this.h);
        this.m = 0;
        if (this.t == null || this.v == 4) {
            this.t = new Vector();
            this.u = new Vector();
            this.v = (byte)5;
        }
        if (this.o != null) {
            for (int i2 = 0; i2 < this.o.size(); ++i2) {
                this.a(graphics, (Hashtable)this.o.elementAt(i2));
            }
        }
        this.l = this.m;
        if (this.v == 5) {
            this.v = (byte)-1;
        }
        bq.a(graphics, this.g, this.h, this.k, this.n, this.p.get("c").toString(), this.q.get("c").toString());
        if (this.z != null) {
            Object object = this.z.get("a").toString();
            if (object == "a") {
                bq.a(graphics, this.z, this.g, this.h, this.k, this.n);
                return;
            }
            if (object == "b") {
                object = (Vector)this.z.get("c");
                Vector vector = new Vector();
                for (int i3 = ((Vector)object).size() - 1; i3 >= 0; --i3) {
                    String[] stringArray = bk.a((String)((Vector)object).elementAt(i3), bq.a, Integer.parseInt(this.z.get("r").toString()) - bq.a.getHeight());
                    for (int i4 = 0; i4 < stringArray.length; ++i4) {
                        vector.addElement(stringArray[i4]);
                    }
                }
                bq.a(graphics, this.z, this.k, this.n, vector);
            }
        }
    }

    private void a(Graphics graphics, Hashtable object) {
        int n2 = Integer.parseInt(((Hashtable)object).get("q").toString());
        if (this.m + this.y < this.h && this.m + this.y + n2 > 0) {
            bq.a(graphics, (Hashtable)object, this.m, this.y);
            object = (Vector)((Hashtable)object).get("c");
            if (object != null) {
                for (int i2 = 0; i2 < ((Vector)object).size(); ++i2) {
                    Object[] objectArray;
                    Hashtable hashtable = (Hashtable)((Vector)object).elementAt(i2);
                    String string = hashtable.get("a").toString();
                    if (string == "2") {
                        bq.a(graphics, hashtable, n2, this.m, this.y);
                    }
                    if (string == "5") {
                        bq.b(graphics, hashtable, n2, this.m, this.y);
                    }
                    if (string == "1" && (objectArray = bq.a(graphics, hashtable, n2, this.s, this.m, this.y, this.n)) != null) {
                        this.a((Hashtable)objectArray[0], Integer.parseInt(objectArray[1].toString()), Integer.parseInt(objectArray[2].toString()), Integer.parseInt(objectArray[3].toString()), Integer.parseInt(objectArray[4].toString()));
                    }
                    if (string != "3" || (objectArray = bq.a(graphics, hashtable, n2, this.k, this.s, this.m, this.y, this.g, this.h, this.n)) == null) continue;
                    this.a((Hashtable)objectArray[0], Integer.parseInt(objectArray[1].toString()), Integer.parseInt(objectArray[2].toString()), Integer.parseInt(objectArray[3].toString()), Integer.parseInt(objectArray[4].toString()));
                }
            }
        }
        this.m += n2;
    }

    public final void run() {
        Object object;
        Object object2;
        Object object3;
        Object object4 = this;
        if (bj) {
            long l2 = System.currentTimeMillis();
            ((bk)object4).z = bq.a("n", ((bk)object4).g, ((bk)object4).h, ((bk)object4).k);
            bq.a(((bk)object4).z, "\u6b63\u5728\u521d\u59cb\u5316\u6570\u636e\uff0c\u8bf7\u7a0d\u7b49");
            object3 = null;
            object2 = new byte[1024];
            try {
                RecordStore.deleteRecordStore("gil_api_private");
            }
            catch (Exception exception) {}
            try {
                object3 = RecordStore.openRecordStore("gil_api_private", true);
                ((RecordStore)object3).addRecord((byte[])object2, 0, 200);
                ((RecordStore)object3).addRecord((byte[])object2, 0, 100);
                ((RecordStore)object3).addRecord((byte[])object2, 0, 700);
                ((RecordStore)object3).addRecord((byte[])object2, 0, 1);
                ((RecordStore)object3).addRecord((byte[])object2, 0, 1);
                ((RecordStore)object3).addRecord((byte[])object2, 0, 1);
                ((RecordStore)object3).addRecord((byte[])object2, 0, 1);
            }
            catch (Exception exception) {
                aD = aE;
            }
            bk.a((RecordStore)object3);
            try {
                RecordStore.deleteRecordStore("wappay_gil_api" + bq.a("rmsName", aj));
            }
            catch (Exception exception) {}
            try {
                object3 = RecordStore.openRecordStore("wappay_gil_api" + bq.a("rmsName", aj), true, 1, false);
                if (bj) {
                    ((RecordStore)object3).addRecord((byte[])object2, 0, 1);
                    ((RecordStore)object3).addRecord((byte[])object2, 0, 100);
                }
            }
            catch (Exception exception) {
                aG = false;
            }
            try {
                object = object3 = RecordStore.openRecordStore("wappay_gil_api" + bq.a("rmsName", aj), "lakoo", "\u62c9\u9614\u901a");
                object2 = object4;
                object2 = new ByteArrayInputStream(((RecordStore)object).getRecord(2));
                object = new DataInputStream((InputStream)object2);
                H.put("c", ((DataInputStream)object).readUTF());
                I.put("c", ((DataInputStream)object).readUTF());
                ab = ((DataInputStream)object).readBoolean();
                ((DataInputStream)object).readBoolean();
                az = ((DataInputStream)object).readUTF();
                ((DataInputStream)object).readInt();
                aB = ((DataInputStream)object).readUTF();
                ((DataInputStream)object).close();
                ((ByteArrayInputStream)object2).close();
            }
            catch (Exception exception) {}
            bk.a((RecordStore)object3);
            object3 = "";
            object2 = "";
            try {
                object3 = H.get("c").toString();
                object2 = I.get("c").toString();
            }
            catch (Exception exception) {}
            if (aD == 0) {
                ay = System.currentTimeMillis();
                bk.i();
                bk.a((String)object3, (String)object2);
            }
            if (System.currentTimeMillis() - l2 < 1000L) {
                bq.a(1000L - (System.currentTimeMillis() - l2));
            }
            bj = false;
            ((bk)object4).z = null;
        }
        while (this.x) {
            switch (this.S) {
                case 1: {
                    if (this.O != null) {
                        this.a(this.O);
                    }
                    object4 = this.O.getString();
                    if (this.R == this.P) {
                        this.s.put("c", object4);
                    }
                    this.v = (byte)4;
                    this.S = 0;
                    break;
                }
                case 5: {
                    if (this.o() < 0) {
                        this.e = false;
                        this.z.put("v", "y");
                        this.S = 0;
                        break;
                    }
                    this.e = false;
                    this.S = (byte)2;
                    break;
                }
                case 2: {
                    if ((M == null || M.equals("")) && this.p() < 0) {
                        this.e = false;
                        this.z.put("v", "y");
                        this.S = 0;
                        break;
                    }
                    this.e = false;
                    if (this.aV == this.aX) {
                        this.z = null;
                        this.x = false;
                        break;
                    }
                    if (this.aV == this.aY) {
                        this.S = (byte)6;
                        break;
                    }
                    this.S = (byte)3;
                    break;
                }
                case 3: {
                    if (aM.equals("noid")) {
                        this.z = bq.a("n", this.g, this.h, this.k);
                        bq.a(this.z, bk.a(11, 0));
                    }
                    if (M == null || M.equals("")) {
                        try {
                            object4 = bk.k();
                            if (H != null) {
                                H.put("c", object4[0]);
                            }
                            if (I != null) {
                                I.put("c", object4[1]);
                            }
                        }
                        catch (Exception exception) {}
                        if (H == null || H.get("c").toString() == null || H.get("c").toString().equals("")) {
                            if (this.aN == 3 || this.aN == 4) {
                                this.b("r", this.B);
                                this.S = 0;
                                break;
                            }
                            if (this.ae == null || this.ae.equals("")) {
                                this.b("r", this.B);
                                this.S = 0;
                                break;
                            }
                            if (this.o() < 0) {
                                this.z.put("v", "y");
                                this.S = 0;
                                break;
                            }
                        }
                    }
                    if ((M == null || M.equals("")) && this.p() < 0) {
                        this.S = 0;
                        this.z.put("v", "y");
                        this.S = 0;
                        break;
                    }
                    this.d();
                    this.v = (byte)4;
                    this.S = 0;
                    break;
                }
                case 4: {
                    Object object5;
                    object4 = this;
                    if (((bk)object4).z == null) {
                        ((bk)object4).z = bq.a("n", ((bk)object4).g, ((bk)object4).h, ((bk)object4).k);
                        bq.a(((bk)object4).z, bk.a(61, 1));
                    }
                    bn = "";
                    boolean bl2 = bq.a("addtimes", aj).toLowerCase().equals("n") ? bk.e(((bk)object4).aq, ((bk)object4).ar) : bk.e(((bk)object4).aq, ((bk)object4).ar + (((bk)object4).av + 1));
                    if (bl2 && bn.equals("2.0.15p")) {
                        ++((bk)object4).aw;
                        ++((bk)object4).ax;
                        ((bk)object4).W += ((bk)object4).au;
                        bk.a(((bk)object4).U, ((bk)object4).W);
                        ++((bk)object4).av;
                        if (((bk)object4).W < ((bk)object4).Y) {
                            object5 = bq.a("msg2", ((bk)object4).an);
                            if (((String)object5).equals("")) {
                                object5 = bk.a(8, 0) + "\uff0c" + bk.a(10, 0);
                            }
                            object3 = bk.a(bk.a(bk.a(bk.a((String)object5, "$(str3)", ((bk)object4).as), "$(str2)", ((bk)object4).at - ((bk)object4).av + ""), "$(str1)", ((bk)object4).av + ""), "$(str4)", bk.b(((bk)object4).Y));
                            object2 = new Vector();
                            ((Vector)object2).addElement(object3);
                            if (H.get("c").toString() != null && !"".equals(H.get("c").toString()) && !aM.equals("noid")) {
                                ((Vector)object2).addElement(aL + ":" + " " + H.get("c").toString());
                                ((Vector)object2).addElement(bk.a(5, 1) + ":" + " " + I.get("c").toString());
                            }
                            ((bk)object4).z = null;
                            ((bk)object4).S = 0;
                            super.a(new String[]{bk.a(20, 0)}, new Vector[]{object2}, bk.a(0, 0), "o", "", "", "", "", bk.a(0, 0), "m", String.valueOf(4), ((bk)object4).E);
                        } else {
                            aA += ((bk)object4).W;
                            bk.a(H.get("c").toString(), I.get("c").toString());
                            ((bk)object4).am.remove(((bk)object4).U);
                            object5 = bk.b(((bk)object4).Y);
                            if (!aJ.equals("") && !aM.equals("noid")) {
                                try {
                                    aK = Integer.parseInt(bq.a("coinExc", aj));
                                    int n2 = ((bk)object4).Y * aK / 100;
                                    object5 = n2 + aJ + "(" + (String)object5 + ")";
                                }
                                catch (Exception exception) {
                                    aD = aF;
                                    break;
                                }
                            }
                            object3 = new Vector();
                            if (!bq.a("msg4", ((bk)object4).an).equals("")) {
                                ((Vector)object3).addElement(bq.a("msg4", ((bk)object4).an) + " " + (String)object5);
                            } else {
                                ((Vector)object3).addElement(bk.a(19, 0) + " " + (String)object5);
                            }
                            if (!aM.equals("noid")) {
                                if (((bk)object4).W - ((bk)object4).Y > 0 && H.get("c").toString() != null && !"".equals(H.get("c").toString())) {
                                    object2 = bk.a(bk.a(bk.a(50, 1), "$(str)", aL + " " + H.get("c").toString() + " "), "$(str1)", aJ);
                                    ((Vector)object3).addElement(object2);
                                }
                                ((Vector)object3).addElement(bq.a("lidmsg", ((bk)object4).an));
                            }
                            ((bk)object4).f = true;
                            ((bk)object4).z = null;
                            ((bk)object4).S = 0;
                            super.a(new String[]{bk.a(20, 0)}, new Vector[]{object3}, bk.a(0, 0), "o", "", bk.a(1, 0), "p", "", bk.a(0, 0), "p", "", "");
                        }
                        super.b(((bk)object4).U, 2);
                        break;
                    }
                    ((bk)object4).z.put("v", "y");
                    bq.a(((bk)object4).z, bk.a(7, 0));
                    ((bk)object4).S = 0;
                    break;
                }
                case 6: {
                    object4 = this;
                    if (((bk)object4).z == null) {
                        ((bk)object4).z = bq.a("n", ((bk)object4).g, ((bk)object4).h, ((bk)object4).k);
                    }
                    bq.a(((bk)object4).z, bk.a(bk.a(20, 1), "$(str)", bq.a("sentName", aj)));
                    String string = aM;
                    if (string == null || string.equals("") || string.equals("noid")) {
                        string = "lakoo";
                    }
                    Object object5 = new StringBuffer();
                    ((StringBuffer)object5).append("cmd=update");
                    ((StringBuffer)object5).append("&c=" + ((bk)object4).r);
                    ((StringBuffer)object5).append("&cp=" + Z);
                    ((StringBuffer)object5).append("&event=1");
                    ((StringBuffer)object5).append("&score=" + ((bk)object4).aZ);
                    ((StringBuffer)object5).append("&msg=" + ((bk)object4).ba);
                    ((StringBuffer)object5).append("&k=" + M);
                    ((StringBuffer)object5).append("&idType=" + string);
                    if (!bq.a("isUpID", aj).equals("n")) {
                        ((StringBuffer)object5).append("&lid=" + H.get("c").toString());
                    }
                    try {
                        object3 = new br(ac + "gs/partner/achieve.do", T, ((StringBuffer)object5).toString(), bh);
                        new Hashtable();
                        object2 = br.a((br)object3, ab, "");
                        object3 = new String((byte[])((Hashtable)object2).get("data"), "UTF-8");
                        object2 = "";
                        if (((String)object3).indexOf("code") > 0) {
                            int n3 = ((String)object3).indexOf(":\"") + 2;
                            int n4 = ((String)object3).indexOf("\"", n3);
                            object2 = ((String)object3).substring(n3, n4);
                        } else {
                            object = new Vector();
                            ((Vector)object).addElement(bk.a(bk.a(52, 1), "$(str)", bq.a("sentName", aj)));
                            ((Vector)object).addElement(bq.a("ContactUs", aj));
                            super.a(new String[]{bk.a(20, 0)}, new Vector[]{object}, bk.a(0, 0), "o", "", bk.a(1, 0), "p", "", bk.a(0, 0), "p", "", "");
                        }
                        if ("1".equals(object2) || "-56".equals(object2)) {
                            ((bk)object4).f = true;
                            object = new Vector();
                            ((Vector)object).addElement(bk.a(bk.a(53, 1), "$(str)", bq.a("sentName", aj)));
                            super.a(new String[]{bk.a(20, 0)}, new Vector[]{object}, bk.a(0, 0), "o", "", bk.a(1, 0), "p", "", bk.a(0, 0), "p", "", "");
                        } else {
                            object = new Vector();
                            ((Vector)object).addElement(bk.a(bk.a(52, 1), "$(str)", bq.a("sentName", aj)));
                            ((Vector)object).addElement(bq.a("ContactUs", aj));
                            super.a(new String[]{bk.a(20, 0)}, new Vector[]{object}, bk.a(0, 0), "o", "", bk.a(1, 0), "p", "", bk.a(0, 0), "p", "", "");
                        }
                    }
                    catch (Exception exception) {
                        object2 = new Vector();
                        ((Vector)object2).addElement(bk.a(bk.a(52, 1), "$(str)", bq.a("sentName", aj)));
                        ((Vector)object2).addElement(bq.a("ContactUs", aj));
                        super.a(new String[]{bk.a(20, 0)}, new Vector[]{object2}, bk.a(0, 0), "o", "", bk.a(1, 0), "p", "", bk.a(0, 0), "p", "", "");
                    }
                    this.z = null;
                    this.v = (byte)4;
                    this.S = 0;
                    break;
                }
                case 8: {
                    this.b(bq.a("getphone", this.an));
                    this.v = (byte)4;
                    this.S = 0;
                    break;
                }
                case 9: {
                    this.f();
                    this.v = (byte)4;
                    this.S = 0;
                    break;
                }
                case 7: 
                case 10: {
                    this.e();
                    this.v = (byte)4;
                    this.S = 0;
                }
            }
            if (aD == 1) {
                object4 = bk.a(14, 0) + bk.a(15, 0) + bk.a(16, 0) + "\n" + bq.a("ContactUs", aj) + "\n";
                this.z = bq.a("y", this.g, this.h, this.k);
                this.z.put("v", "y");
                bq.a(this.z, (String)object4);
                aD = 0;
            }
            bq.a(50L);
        }
        bk.s();
    }

    private void d() {
        int n2;
        this.f = false;
        if (this.z == null) {
            this.z = bq.a("n", this.g, this.h, this.k);
        }
        if ((n2 = this.a(this.aN)) == -902) {
            n2 = this.a(this.aN);
        }
        if (n2 == -106) {
            ab = !ab;
            n2 = this.a(this.aN);
        }
        this.aO = "";
        if (n2 > 0) {
            this.aN = n2;
        }
        this.S = 0;
        this.z.put("v", "y");
        switch (n2) {
            case 0: {
                if (Integer.parseInt((String)this.an.get("status")) >= 0) {
                    int n3 = Integer.parseInt(bq.a("consume", this.an));
                    String string = bq.a("balance", this.an);
                    aA += n3;
                    ay = System.currentTimeMillis();
                    bk.a(this.U, this.Y);
                    Vector vector = new Vector();
                    vector.addElement(bk.a(5, 0));
                    if (!aM.equals("noid")) {
                        vector.addElement(aL + ":" + " " + H.get("c").toString());
                        vector.addElement(bk.a(5, 1) + ":" + " " + I.get("c").toString());
                        if (!aJ.equals("")) {
                            vector.addElement(bq.a("msg", this.an));
                        } else {
                            vector.addElement(bk.a(41, 1) + ":" + bk.b(n3));
                            vector.addElement(bk.a(42, 1) + ":" + bk.b(Integer.parseInt(string)));
                        }
                        vector.addElement(bq.a("lidmsg", this.an));
                    }
                    this.a(new String[]{bk.a(20, 0)}, new Vector[]{vector}, bk.a(0, 0), "o", "", bk.a(1, 0), "p", "", bk.a(0, 0), "p", "", "");
                    this.f = true;
                    this.z = null;
                    return;
                }
                Vector vector = new Vector();
                vector.addElement(bq.a("msg", this.an));
                vector.addElement(bq.a("ContactUs", aj));
                this.a(new String[]{bk.a(20, 0)}, new Vector[]{vector}, bk.a(0, 0), "o", "", bk.a(1, 0), "p", "", bk.a(0, 0), "p", "", "");
                this.f = false;
                this.z = null;
                return;
            }
            case 2: {
                this.as = bq.a("price", this.an);
                this.au = Integer.parseInt(bq.a("lb", this.an));
                this.at = Integer.parseInt(bq.a("times", this.an));
                this.aq = bq.a("shortcode", this.an);
                this.ar = bq.a("content", this.an);
                this.t();
                this.z = null;
                return;
            }
            case 3: {
                if (this.h(String.valueOf(n2)).equals("")) {
                    bq.a(this.z, bk.a(4, 0) + "\u3002" + n2 + "\n" + bq.a("ContactUs", aj));
                    return;
                }
                J = bq.a("y", "", 5, "n", "", bq.c, "cardno", bq.a, this.n[1], this.n[0], this.n[1], this.g - 10, this.k, 25, "y");
                K = bq.a("y", "", 5, "n", "", bq.c, "cardpwd", bq.a, this.n[1], this.n[0], this.n[1], this.g - 10, this.k, 25, "y");
                this.b("r", this.C);
                this.z = null;
                return;
            }
            case 4: {
                if (this.h(String.valueOf(n2)).equals("")) {
                    bq.a(this.z, bk.a(4, 0) + "\u3002" + n2 + "\n" + bq.a("ContactUs", aj));
                    return;
                }
                J = bq.a("y", "", 5, "n", "", bq.c, "cardno", bq.a, this.n[1], this.n[0], this.n[1], this.g - 10, this.k, 50, "y");
                K = bq.a("y", "", 5, "n", "", bq.c, "cardpwd", bq.a, this.n[1], this.n[0], this.n[1], this.g - 10, this.k, 50, "y");
                this.b("r", this.G);
                this.z = null;
                return;
            }
            case 12: {
                this.z = null;
                String string = bq.a("msg1", this.an);
                Vector vector = new Vector();
                vector.addElement(string);
                String string2 = "r";
                string = this.A;
                if (!bq.a("sids", aj).equals("")) {
                    string2 = "p";
                    string = "";
                }
                this.a(new String[]{bk.a(20, 0)}, new Vector[]{vector}, bk.a(0, 0), "o", "", bk.a(1, 0), string2, string, bk.a(0, 0), "m", String.valueOf(8), this.F);
                return;
            }
            case 14: {
                Vector vector = new Vector();
                vector.addElement(bq.a("msg", this.an));
                this.a(new String[]{bk.a(20, 0)}, new Vector[]{vector}, bk.a(0, 0), "o", "", bk.a(1, 0), "p", "", bk.a(0, 0), "p", "", "");
                try {
                    bk.a(4, String.valueOf(++bi).getBytes(), "gil_api_private");
                }
                catch (Exception exception) {}
                this.f = true;
                this.z = null;
                return;
            }
        }
        String string = bq.a("msg", this.an);
        string = string != null && string.length() > 0 ? string + "(" + n2 + ")" : bk.a(4, 0) + ":" + n2;
        bq.a(this.z, string);
    }

    private void e() {
        String string = null;
        String string2 = null;
        int n2 = 0;
        try {
            string = J.get("c").toString();
            string2 = K.get("c").toString();
            if (this.aN == 4 && !L.get("c").equals("")) {
                n2 = Integer.parseInt(L.get("c").toString());
                this.aP = String.valueOf(n2);
            }
        }
        catch (Exception exception) {
            exception.printStackTrace();
        }
        if (string == null || "".equals(string) || string2 == null || "".equals(string2) || this.aN == 4 && n2 <= 0) {
            this.z = null;
            return;
        }
        if (this.z == null) {
            this.z = bq.a("n", this.g, this.h, this.k);
        }
        try {
            bq.a(this.z, bk.a(14, 1));
            String[] stringArray = bk.a(bq.a("orderID", this.an), H.get("c").toString(), M, this.r, aQ, Z, "" + this.aP, string, string2, bq.a("payurl", this.an), ab, T);
            int n3 = Integer.parseInt(stringArray[0]);
            if (this.aN == 3) {
                if (n3 == -425 || n3 == -417 || n3 == -422 || n3 == -415) {
                    bq.a(this.z, bk.a(44, 1) + "(" + n3 + ")");
                    this.z.put("v", "y");
                    return;
                }
                if (n3 < 0) {
                    bq.a(this.z, stringArray[1] + "(" + stringArray[0] + ")");
                    this.z.put("v", "y");
                    return;
                }
                string2 = stringArray[2];
                do {
                    bq.a(1000L);
                    stringArray = bk.a(string2, bq.a("checkurl", this.an), ab);
                    n3 = Integer.parseInt(stringArray[0]);
                    if (n3 != 0) continue;
                    this.aN = 1;
                    this.d();
                    return;
                } while (n3 == 2 || n3 == -423 || n3 == -419);
                if (n3 == -425 || n3 == -417 || n3 == -422 || n3 == -415) {
                    bq.a(this.z, bk.a(44, 1) + "(" + n3 + ")");
                    this.z.put("v", "y");
                    return;
                }
                string2 = stringArray[1];
                if (string2 == null || "".equals(string2)) {
                    string2 = bk.a(4, 0);
                }
                bq.a(this.z, string2 + "(" + n3 + ")\n" + bk.a(46, 1) + bq.a("ContactUs", aj) + "\n");
                this.z.put("v", "y");
                return;
            }
            if (this.aN == 4) {
                if (n3 >= 0) {
                    this.aN = 1;
                    this.d();
                    return;
                }
                if (n3 == -425 || n3 == -417 || n3 == -422 || n3 == -415) {
                    bq.a(this.z, bk.a(44, 1) + "(" + n3 + ")");
                    this.z.put("v", "y");
                    return;
                }
                string2 = stringArray[1];
                if (string2 == null || "".equals(string2)) {
                    string2 = bk.a(4, 0);
                }
                bq.a(this.z, string2 + "(" + n3 + ")\n" + bk.a(46, 1) + bq.a("ContactUs", aj) + "\n");
                this.z.put("v", "y");
            }
            return;
        }
        catch (Exception exception) {
            bq.a(this.z, bk.a(46, 1));
            this.z.put("v", "y");
            return;
        }
    }

    private static String[] a(String object, String object2, String string, String string2, String string3, String string4, String string5, String string6, String string7, String object3, boolean bl2, String string8) {
        String[] stringArray = new String[3];
        if (string == null || string.equals("") || string2 == null || string2.equals("") || string6 == null || string6.equals("") || string7 == null || string7.equals("")) {
            stringArray[0] = "-1";
            stringArray[1] = "params error";
            return stringArray;
        }
        Object object4 = object3 == null || ((String)object3).equals("") ? "http://59.42.254.3:8081/pay/largecharge.do" : object3;
        string6 = bk.a(string6);
        string7 = bk.a(string7);
        object3 = new StringBuffer();
        ((StringBuffer)object3).append("oid=" + (String)object).append("&");
        ((StringBuffer)object3).append("u=" + (String)object2).append("&");
        ((StringBuffer)object3).append("k=" + string).append("&");
        ((StringBuffer)object3).append("c=" + string2).append("&");
        ((StringBuffer)object3).append("v=" + string3).append("&");
        ((StringBuffer)object3).append("cp=" + string4).append("&");
        ((StringBuffer)object3).append("t=3&");
        ((StringBuffer)object3).append("goodsType=" + string5).append("&");
        ((StringBuffer)object3).append("sn=" + string6).append("&");
        ((StringBuffer)object3).append("pwd=" + string7);
        ((StringBuffer)object3).append("&dt=2");
        object = ((StringBuffer)object3).toString();
        object = new br((String)object4, string8, (String)object, bh);
        try {
            object = br.a((br)object, bl2, null);
        }
        catch (Exception exception) {
            object2 = exception;
            exception.printStackTrace();
            stringArray[0] = "-1";
            stringArray[1] = ((Throwable)object2).toString();
            stringArray[2] = "-1";
            return stringArray;
        }
        if (object == null) {
            stringArray[0] = "-1";
            stringArray[1] = "Response==null";
            stringArray[2] = "-1";
            return stringArray;
        }
        int n2 = Integer.parseInt(((Hashtable)object).get("respCode").toString());
        if (n2 >= 200 && n2 <= 299 && ((Hashtable)object).get("data") != null) {
            return bk.a((byte[])((Hashtable)object).get("data"));
        }
        stringArray[0] = "-1";
        stringArray[1] = "ResponseCode==" + n2;
        stringArray[2] = "-1";
        return stringArray;
    }

    private static String[] a(String object, String object2, boolean bl2) {
        String[] stringArray = new String[2];
        if (object == null || ((String)object).equals("")) {
            stringArray[0] = "-1";
            stringArray[1] = "orderId is null";
            return stringArray;
        }
        if (object2 == null || ((String)object2).equals("")) {
            object2 = "http://59.42.254.3:8081/pay/largecheck.do";
        }
        object = (String)object2 + "?payid=" + (String)object;
        object = new br((String)object, "GET", null, null);
        try {
            object = br.a((br)object, bl2, null);
        }
        catch (Exception exception) {
            object2 = exception;
            exception.printStackTrace();
            stringArray[0] = "-1";
            stringArray[1] = ((Throwable)object2).toString();
            return stringArray;
        }
        if (object == null) {
            stringArray[0] = "-1";
            stringArray[1] = "Response==null";
            return stringArray;
        }
        int n2 = Integer.parseInt(((Hashtable)object).get("respCode").toString());
        if (n2 >= 200 && n2 <= 299 && ((Hashtable)object).get("data") != null) {
            return bk.b((byte[])((Hashtable)object).get("data"));
        }
        stringArray[0] = "-1";
        stringArray[1] = "ResponseCode==" + n2;
        return stringArray;
    }

    private static String[] a(byte[] object) {
        String[] stringArray = new String[7];
        String[] stringArray2 = stringArray;
        stringArray[0] = "-1";
        object = new ByteArrayInputStream((byte[])object);
        DataInputStream dataInputStream = new DataInputStream((InputStream)object);
        try {
            stringArray2[0] = Integer.toString(dataInputStream.readInt());
            stringArray2[1] = dataInputStream.readUTF();
            stringArray2[2] = dataInputStream.readUTF();
            stringArray2[3] = dataInputStream.readUTF();
            stringArray2[4] = dataInputStream.readUTF();
            stringArray2[5] = dataInputStream.readUTF();
            stringArray2[6] = dataInputStream.readUTF();
            ((ByteArrayInputStream)object).close();
            dataInputStream.close();
        }
        catch (Exception exception) {}
        return stringArray2;
    }

    private static String[] b(byte[] object) {
        String[] stringArray = new String[2];
        object = new ByteArrayInputStream((byte[])object);
        DataInputStream dataInputStream = new DataInputStream((InputStream)object);
        try {
            int n2 = dataInputStream.readInt();
            String string = dataInputStream.readUTF();
            ((ByteArrayInputStream)object).close();
            dataInputStream.close();
            stringArray[0] = Integer.toString(n2);
            stringArray[1] = string;
            return stringArray;
        }
        catch (Exception exception) {
            stringArray[0] = "-1";
            stringArray[1] = "parseQueryResponse() ERR:" + exception.toString();
            return stringArray;
        }
    }

    private static String a(String string) {
        String string2 = "4vmgYafLZd";
        if (string == null || string.equals("") || string2.equals("")) {
            return null;
        }
        byte[] byArray = new byte[string.length()];
        String string3 = "";
        int n2 = 0;
        for (int i2 = 0; i2 < string.length(); ++i2) {
            byte by2 = (byte)string.charAt(i2);
            if (n2 == string2.length()) {
                n2 = 0;
            }
            int n3 = string2.charAt(n2);
            byArray[i2] = (byte)(by2 ^ n3);
            String string4 = Integer.toHexString(byArray[i2]);
            for (n3 = string4.length(); n3 < 2; ++n3) {
                string4 = "0" + string4;
            }
            string3 = string3 + string4;
            ++n2;
        }
        return string3;
    }

    private void b(String string) {
        int n2;
        Object object;
        Object object2;
        if (this.z == null) {
            this.z = bq.a("n", this.g, this.h, this.k);
        }
        bq.a(this.z, bk.a(11, 0));
        try {
            object2 = new StringBuffer();
            Object object3 = new br(string, T, ((StringBuffer)object2).toString(), bh);
            new Hashtable();
            object = br.a((br)object3, ab, "");
            object3 = ((Hashtable)object).get("contType").toString();
            object2 = null;
            if (object3 != null && ((String)object3).indexOf("audio/midi") != -1 && ((Hashtable)object).get("data") != null) {
                object2 = (byte[])((Hashtable)object).get("data");
            }
            if (object2 != null && ((Object)object2).length > 5) {
                String string2;
                object2 = new ByteArrayInputStream((byte[])object2);
                object = new DataInputStream((InputStream)object2);
                n2 = ((DataInputStream)object).readInt();
                while ((string2 = ((DataInputStream)object).readUTF()) != null && !"".equals(string2)) {
                    String string3 = ((DataInputStream)object).readUTF();
                    this.an.put(string2, string3);
                }
                ((DataInputStream)object).close();
                ((ByteArrayInputStream)object2).close();
            } else {
                n2 = -4;
            }
        }
        catch (Exception exception) {
            n2 = -5;
        }
        if (n2 < 0) {
            object2 = bq.a("msg", this.an);
            object2 = object2 != null && ((String)object2).length() > 0 ? (String)object2 + "(" + n2 + ")" : "error:" + n2;
            bq.a(this.z, (String)object2);
            this.z.put("v", "y");
            return;
        }
        object2 = "";
        try {
            br br2 = new br(bq.a("cmcclogin", this.an), "GET", "", bh);
            new Hashtable();
            object = br.a(br2, ab, "");
            object2 = new String((byte[])((Hashtable)object).get("data"), "UTF-8");
        }
        catch (Exception exception) {
            exception.printStackTrace();
        }
        if (((String)object2).indexOf("hRet=0") < 0) {
            if (((String)object2).indexOf("hRet=1") >= 0) {
                int n3 = ((String)object2).indexOf("status=") + 7;
                int n4 = ((String)object2).indexOf("\r", n3);
                String string4 = ((String)object2).substring(n3, n4);
                bq.a(this.z, "error:" + string4);
                this.z.put("v", "y");
                return;
            }
            bq.a(this.z, "\u8bf7\u4f7f\u7528\u79fb\u52a8\u624b\u673aCMWAP\u65b9\u5f0f\u8fdb\u884c\u5145\u503c\uff1a" + ((String)object2).trim());
            this.z.put("v", "y");
            return;
        }
        int n5 = ((String)object2).indexOf("userId=") + 7;
        int n6 = ((String)object2).indexOf("\r", n5);
        aC = ((String)object2).substring(n5, n6);
        this.as = bq.a("price", this.an);
        this.au = Integer.parseInt(bq.a("msgcost", this.an));
        this.at = Integer.parseInt(bq.a("times", this.an));
        this.aq = string;
        this.ar = bq.a("msg2", this.an);
        this.f();
    }

    private void f() {
        Object object;
        Object object2;
        if (this.z == null) {
            this.z = bq.a("n", this.g, this.h, this.k);
            bq.a(this.z, bk.a(11, 0));
        }
        String string = "";
        try {
            object2 = new br(bq.a("yzchargeurl", this.an) + aC, T, "", bh);
            new Hashtable();
            object = br.a((br)object2, ab, "");
            string = new String((byte[])((Hashtable)object).get("data"), "UTF-8");
        }
        catch (Exception exception) {}
        if (string.equals("")) {
            bq.a(this.z, bk.a(4, 0) + ":-100");
            this.z.put("v", "y");
            return;
        }
        if (string.indexOf("result=0") == -1 && this.av == 0) {
            object2 = "";
            try {
                object2 = (String)object2 + bk.a(4, 0) + "\uff1a";
                object2 = (String)object2 + string.substring(string.indexOf("description=") + 12, string.length());
            }
            catch (Exception exception) {}
            bq.a(this.z, (String)object2);
            this.z.put("v", "y");
            return;
        }
        ++this.aw;
        ++this.ax;
        this.W += this.au;
        bk.a(this.U, this.W);
        ++this.av;
        if (this.W < this.Y) {
            object2 = bk.b(this.Y);
            object = bk.b(this.Y - this.W);
            string = bk.b(this.W);
            string = bk.a(bk.a(bk.a(bk.a(bk.a(bk.a(bk.a(this.ar, "$(str3)", this.as), "$(str2)", this.at - this.av + ""), "$(str1)", this.av + ""), "$(str4)", bk.b(this.Y)), "$(str12)", (String)object), "$(str11)", string), "$(str10)", (String)object2);
            object2 = new Vector();
            ((Vector)object2).addElement(string);
            if (H.get("c").toString() != null && !"".equals(H.get("c").toString()) && !aM.equals("noid")) {
                ((Vector)object2).addElement(aL + ":" + " " + H.get("c").toString());
                ((Vector)object2).addElement(bk.a(5, 1) + ":" + " " + I.get("c").toString());
            }
            this.z = null;
            this.S = 0;
            this.a(new String[]{bk.a(20, 0)}, new Vector[]{object2}, bk.a(0, 0), "o", "", "", "", "", bk.a(0, 0), "m", String.valueOf(9), this.E);
        } else {
            this.am.remove(this.U);
            object2 = bk.b(this.Y);
            if (!aJ.equals("") && !aM.equals("noid")) {
                try {
                    aK = Integer.parseInt(bq.a("coinExc", aj));
                    int n2 = this.Y * aK / 100;
                    object2 = n2 + aJ + "(" + (String)object2 + ")";
                }
                catch (Exception exception) {
                    aD = aF;
                    return;
                }
            }
            object = new Vector();
            if (!bq.a("msg4", this.an).equals("")) {
                ((Vector)object).addElement(bq.a("msg4", this.an) + " " + (String)object2);
            } else {
                ((Vector)object).addElement(bk.a(19, 0) + " " + (String)object2);
            }
            if (!aM.equals("noid")) {
                if (this.W - this.Y > 0 && H.get("c").toString() != null && !"".equals(H.get("c").toString())) {
                    string = bk.a(bk.a(bk.a(50, 1), "$(str)", aL + " " + H.get("c").toString() + " "), "$(str1)", aJ);
                    ((Vector)object).addElement(string);
                }
                ((Vector)object).addElement(bq.a("lidmsg", this.an));
            }
            this.f = true;
            this.z = null;
            this.S = 0;
            this.a(new String[]{bk.a(20, 0)}, new Vector[]{object}, bk.a(0, 0), "o", "", bk.a(1, 0), "p", "", bk.a(0, 0), "p", "", "");
        }
        this.b(this.U, 12);
    }

    private int a(int n2) {
        bk.a(this.U, this.W);
        Object object = aM;
        if (object == null || ((String)object).equals("") || ((String)object).equals("noid")) {
            object = "lakoo";
        }
        Object object2 = new StringBuffer();
        ((StringBuffer)object2).append("idType=" + (String)object);
        ((StringBuffer)object2).append("&gc=" + this.r);
        ((StringBuffer)object2).append("&gv=" + aQ);
        ((StringBuffer)object2).append("&ua=" + aa);
        ((StringBuffer)object2).append("&ua2=" + aB);
        ((StringBuffer)object2).append("&cp=" + Z);
        ((StringBuffer)object2).append("&rop=" + this.aR);
        ((StringBuffer)object2).append("&pv=2.0.15");
        ((StringBuffer)object2).append("&op=" + this.U);
        ((StringBuffer)object2).append("&opd=" + this.V);
        ((StringBuffer)object2).append("&lb=" + this.Y);
        ((StringBuffer)object2).append("&ct=" + n2);
        ((StringBuffer)object2).append("&wt=" + bi);
        if (!bq.a("isUpID", aj).equals("n")) {
            ((StringBuffer)object2).append("&lid=" + H.get("c").toString());
        }
        ((StringBuffer)object2).append("&key=" + M);
        ((StringBuffer)object2).append("&mobile=" + az);
        ((StringBuffer)object2).append("&sms=" + this.aw);
        ((StringBuffer)object2).append("&sid=" + ay);
        ((StringBuffer)object2).append("&lastct=" + this.aO);
        ((StringBuffer)object2).append("&locale=" + aH[0]);
        if (T.equals("POST")) {
            ((StringBuffer)object2).append("&platform=" + bb);
            ((StringBuffer)object2).append("&profiles=" + bc);
            ((StringBuffer)object2).append("&configuration=" + bd);
            ((StringBuffer)object2).append("&pimVer=" + be);
            ((StringBuffer)object2).append("&smsc=" + bf);
            ((StringBuffer)object2).append("&mmsc=" + bg);
        }
        if (af != null && !af.equals("")) {
            ((StringBuffer)object2).append("&sms_type=" + af);
            ((StringBuffer)object2).append("&apid=" + ag);
        }
        Object object3 = new br(ac + "gs/partner/getpayinfo.do", T, ((StringBuffer)object2).toString(), bh);
        try {
            if (!aM.endsWith("noid")) {
                bq.a(this.z, bk.a(11, 0));
            }
            if ((object3 = ((Hashtable)(object = br.a((br)object3, ab, ""))).get("contType").toString()) != null && ((String)object3).indexOf("audio/midi") < 0) {
                return -902;
            }
        }
        catch (SecurityException securityException) {
            bq.a(this.z, bk.a(40, 1));
            return -901;
        }
        catch (Exception exception) {
            bq.a(this.z, bk.a(39, 1) + ": " + bk.a(38, 1));
            return -106;
        }
        if (object == null) {
            bq.a(this.z, bk.a(39, 1) + ": -4 " + bk.a(37, 1));
            return -4;
        }
        int n3 = Integer.parseInt(((Hashtable)object).get("respCode").toString());
        if (n3 >= 200 && n3 <= 299 && ((Hashtable)object).get("data") != null) {
            this.aw = 0;
            this.g();
            Object object4 = (byte[])((Hashtable)object).get("data");
            object4 = new ByteArrayInputStream((byte[])object4);
            object = new DataInputStream((InputStream)object4);
            try {
                String string;
                bq.a(this.z, bk.a(60, 1));
                int n4 = ((DataInputStream)object).readInt();
                while ((string = ((DataInputStream)object).readUTF()) != null && !"".equals(string)) {
                    String string2 = ((DataInputStream)object).readUTF();
                    this.an.put(string, string2);
                }
                ((DataInputStream)object).close();
                ((ByteArrayInputStream)object4).close();
                bq.a(this.z, bk.a(36, 1));
                return n4;
            }
            catch (Exception exception) {
                object2 = exception;
                exception.printStackTrace();
                bq.a(this.z, bk.a(39, 1) + ": -6 " + bk.a(35, 1) + ":" + object2);
                return -6;
            }
        }
        bq.a(this.z, bk.a(39, 1) + ": -5 " + bk.a(34, 1));
        bq.a(this.z, "respCode==" + n3);
        return -5;
    }

    private static void a(RecordStore recordStore) {
        if (recordStore == null) {
            return;
        }
        try {
            recordStore.closeRecordStore();
            return;
        }
        catch (RecordStoreNotOpenException recordStoreNotOpenException) {
            recordStoreNotOpenException.printStackTrace();
            return;
        }
        catch (RecordStoreException recordStoreException) {
            recordStoreException.printStackTrace();
            return;
        }
    }

    private static byte[] a(int n2, byte[] byArray, String object) {
        byte[] byArray2 = null;
        object = RecordStore.openRecordStore((String)object, false);
        if (byArray == null) {
            byArray2 = new byte[((RecordStore)object).getRecordSize(n2)];
            ((RecordStore)object).getRecord(n2, byArray2, 0);
        } else {
            ((RecordStore)object).setRecord(n2, byArray, 0, byArray.length);
        }
        bk.a((RecordStore)object);
        return byArray2;
    }

    private void g() {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        DataOutputStream dataOutputStream = new DataOutputStream(byteArrayOutputStream);
        int n2 = ((bk)object).am.size();
        Enumeration enumeration = ((bk)object).am.keys();
        try {
            dataOutputStream.writeInt(n2);
            dataOutputStream.writeInt(((bk)object).aw);
            dataOutputStream.writeInt(((bk)object).ax);
            while (enumeration.hasMoreElements()) {
                String string = (String)enumeration.nextElement();
                byte[] byArray = (byte[])((bk)object).am.get(string);
                dataOutputStream.writeUTF(string);
                dataOutputStream.writeInt(byArray.length);
                dataOutputStream.write(byArray);
            }
            Object object = byteArrayOutputStream.toByteArray();
            bk.a(3, (byte[])object, "gil_api_private");
            dataOutputStream.close();
            byteArrayOutputStream.close();
            return;
        }
        catch (Exception exception) {
            aD = aE;
            return;
        }
    }

    private void h() {
        try {
            Object object = bk.a(3, null, "gil_api_private");
            ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream((byte[])object);
            DataInputStream dataInputStream = new DataInputStream(byteArrayInputStream);
            int n2 = dataInputStream.readInt();
            this.aw = dataInputStream.readInt();
            this.ax = dataInputStream.readInt();
            for (int i2 = 0; i2 < n2; ++i2) {
                object = dataInputStream.readUTF();
                byte[] byArray = new byte[dataInputStream.readInt()];
                dataInputStream.readFully(byArray);
                this.am.put(object, byArray);
            }
            dataInputStream.close();
            byteArrayInputStream.close();
            return;
        }
        catch (Exception exception) {
            exception.printStackTrace();
            return;
        }
    }

    private boolean c(String object) {
        if ((object = this.am.get(object)) == null) {
            return false;
        }
        object = (byte[])object;
        try {
            object = new ByteArrayInputStream((byte[])object);
            DataInputStream dataInputStream = new DataInputStream((InputStream)object);
            try {
                ap = dataInputStream.readInt();
            }
            catch (Exception exception) {}
            this.aq = dataInputStream.readUTF();
            this.ar = dataInputStream.readUTF();
            this.au = dataInputStream.readInt();
            this.av = dataInputStream.readInt();
            this.at = dataInputStream.readInt();
            this.as = dataInputStream.readUTF();
            dataInputStream.close();
            ((ByteArrayInputStream)object).close();
            return true;
        }
        catch (Exception exception) {
            exception.printStackTrace();
            return false;
        }
    }

    private void b(String string, int n2) {
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            DataOutputStream dataOutputStream = new DataOutputStream(byteArrayOutputStream);
            dataOutputStream.writeInt(n2);
            dataOutputStream.writeUTF(this.aq);
            dataOutputStream.writeUTF(this.ar);
            dataOutputStream.writeInt(this.au);
            dataOutputStream.writeInt(this.av);
            dataOutputStream.writeInt(this.at);
            dataOutputStream.writeUTF(this.as);
            this.am.put(string, byteArrayOutputStream.toByteArray());
            dataOutputStream.close();
            byteArrayOutputStream.close();
            this.g();
            return;
        }
        catch (Exception exception) {
            exception.printStackTrace();
            return;
        }
    }

    private static void i() {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        DataOutputStream dataOutputStream = new DataOutputStream(byteArrayOutputStream);
        int n2 = al.size();
        Enumeration enumeration = al.keys();
        try {
            dataOutputStream.writeInt(n2);
            while (enumeration.hasMoreElements()) {
                String string = (String)enumeration.nextElement();
                int n3 = bk.d(string);
                long l2 = bk.e(string);
                dataOutputStream.writeUTF(string);
                dataOutputStream.writeInt(n3);
                dataOutputStream.writeLong(l2);
            }
            byte[] byArray = byteArrayOutputStream.toByteArray();
            bk.a(1, byArray, "gil_api_private");
            dataOutputStream.close();
            byteArrayOutputStream.close();
            return;
        }
        catch (Exception exception) {
            aD = aE;
            return;
        }
    }

    private static int d(String object) {
        if ((object = al.get(object)) != null) {
            return (Integer)object;
        }
        return 0;
    }

    private static long e(String object) {
        if ((object = ao.get(object)) != null) {
            return (Long)object;
        }
        return System.currentTimeMillis();
    }

    private static void j() {
        Object object = bk.a(1, null, "gil_api_private");
        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream((byte[])object);
        DataInputStream dataInputStream = new DataInputStream(byteArrayInputStream);
        int n2 = dataInputStream.readInt();
        for (int i2 = 0; i2 < n2; ++i2) {
            object = dataInputStream.readUTF();
            int n3 = dataInputStream.readInt();
            long l2 = dataInputStream.readLong();
            al.put(object, new Integer(n3));
            ao.put(object, new Long(l2));
        }
        dataInputStream.close();
        byteArrayInputStream.close();
    }

    public static void a(String string, int n2) {
        al.put(string, new Integer(n2));
        bk.i();
    }

    private static void a(String object, String string) {
        Object object2 = new ByteArrayOutputStream();
        Object object3 = new DataOutputStream((OutputStream)object2);
        byte[] byArray = null;
        try {
            if (object == null) {
                object = "";
            }
            if (string == null) {
                string = "";
            }
            ((DataOutputStream)object3).writeUTF((String)object);
            ((DataOutputStream)object3).writeUTF(string);
            ((DataOutputStream)object3).writeBoolean(ab);
            ((DataOutputStream)object3).writeBoolean(ab);
            ((DataOutputStream)object3).writeUTF(az);
            ((DataOutputStream)object3).writeInt(aA);
            ((DataOutputStream)object3).writeUTF(aB);
            byArray = ((ByteArrayOutputStream)object2).toByteArray();
            bk.a(2, byArray, "gil_api_private");
            ((DataOutputStream)object3).close();
            ((ByteArrayOutputStream)object2).close();
        }
        catch (Exception exception) {
            aD = aE;
        }
        try {
            if (aG) {
                object2 = "wappay_gil_api" + bq.a("rmsName", aj);
                string = byArray;
                object = RecordStore.openRecordStore((String)object2, false, 1, false);
                if (string == null) {
                    object3 = new byte[((RecordStore)object).getRecordSize(2)];
                    ((RecordStore)object).getRecord(2, (byte[])object3, 0);
                } else {
                    ((RecordStore)object).setRecord(2, (byte[])string, 0, ((String)string).length);
                }
                bk.a((RecordStore)object);
            }
            return;
        }
        catch (Exception exception) {
            return;
        }
    }

    private static String[] k() {
        String[] stringArray = new String[2];
        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bk.a(2, null, "gil_api_private"));
        DataInputStream dataInputStream = new DataInputStream(byteArrayInputStream);
        stringArray[0] = dataInputStream.readUTF();
        stringArray[1] = dataInputStream.readUTF();
        ab = dataInputStream.readBoolean();
        dataInputStream.readBoolean();
        az = dataInputStream.readUTF();
        aA = dataInputStream.readInt();
        aB = dataInputStream.readUTF();
        dataInputStream.close();
        byteArrayInputStream.close();
        try {
            if ((H == null || H.get("c") == null || H.get("c").equals("")) && bq.a("proxy", aj).toLowerCase().equals("true")) {
                ab = true;
            }
            if (bq.a("method", aj).toLowerCase().equals("get")) {
                T = "GET";
            }
        }
        catch (Exception exception) {
            exception.printStackTrace();
        }
        return stringArray;
    }

    public final void commandAction(Command command, Displayable displayable) {
        if (displayable != this.O) {
            return;
        }
        if (this.O == null) {
            return;
        }
        if (command == this.Q || command == this.P || command == null) {
            this.R = command;
            this.N = false;
            return;
        }
    }

    protected final void pointerPressed(int n2, int n3) {
        int n4;
        int n5;
        if (this.z != null) {
            String[] stringArray = this.z.get("a").toString();
            if (stringArray == "a") {
                stringArray = (String[])this.z.get("c");
                int n6 = Integer.parseInt(this.z.get("r").toString());
                int n7 = Integer.parseInt(this.z.get("q").toString());
                int n8 = Integer.parseInt(this.z.get("d").toString());
                int n9 = Integer.parseInt(this.z.get("m").toString());
                int n10 = n7 / stringArray.length;
                if (n2 >= n8 && n2 <= n8 + n6 && n3 >= n9 && n3 <= n9 + n7) {
                    for (n6 = 0; n6 < stringArray.length; ++n6) {
                        if (n3 <= n9 + n10 * n6 || n3 >= n9 + n10 * (n6 + 1)) continue;
                        this.b(((String[])this.z.get("e"))[n6], ((String[])this.z.get("f"))[n6]);
                        this.z = null;
                        break;
                    }
                }
                if (this.z != null) {
                    n6 = Integer.parseInt(this.z.get("t").toString());
                    if (n3 >= this.h - this.k && n2 <= this.g / 3) {
                        this.b(((String[])this.z.get("e"))[n6], ((String[])this.z.get("f"))[n6]);
                        this.z = null;
                        return;
                    }
                    if (n3 >= this.h - this.k && n2 >= this.g - this.g / 3) {
                        this.b("u", "");
                        this.z = null;
                    }
                }
                return;
            }
            if (stringArray == "b" && this.z.get("v").toString() == "y") {
                this.z = null;
            }
            return;
        }
        bk bk2 = this;
        if (bk2.u != null) {
            for (int i2 = 0; i2 < bk2.u.size(); ++i2) {
                Hashtable hashtable = (Hashtable)bk2.u.elementAt(i2);
                int n11 = Integer.parseInt(hashtable.get("d").toString());
                int n12 = Integer.parseInt(hashtable.get("m").toString());
                int n13 = Integer.parseInt(hashtable.get("r").toString());
                int n14 = Integer.parseInt(hashtable.get("q").toString());
                if (n2 < n11 || n2 > n11 + n13 || n3 < n12 || n3 > n12 + n14) continue;
                n5 = i2;
                break;
            }
        } else {
            n5 = n4 = -1;
        }
        if (n5 >= 0 && n3 < this.h - this.k) {
            this.s = (Hashtable)this.t.elementAt(n4);
            this.v = (byte)3;
            return;
        }
        bk bk3 = this;
        if (n3 >= bk3.h - bk3.k && n2 <= bk3.g / 3) {
            bk3.b(bk3.p.get("e").toString(), bk3.p.get("f").toString());
            return;
        }
        if (n3 >= bk3.h - bk3.k && n2 >= bk3.g - bk3.g / 3) {
            bk3.b(bk3.q.get("e").toString(), bk3.q.get("f").toString());
        }
    }

    protected final void keyPressed(int n2) {
        int n3;
        block23: {
            block26: {
                block25: {
                    String string;
                    block24: {
                        n3 = 0;
                        try {
                            n3 = this.getGameAction(n2);
                        }
                        catch (Exception exception) {}
                        if ((n2 == -6 || n2 == -21 || n2 == 21) && n3 != 6 && n3 != 1 && n3 != 2 && n3 != 5) {
                            n3 = 9;
                        }
                        if ((n2 == -7 || n2 == -22 || n2 == 22) && n3 != 6 && n3 != 1 && n3 != 2 && n3 != 5) {
                            n3 = 10;
                        }
                        if (this.v == 4 || this.v == 5) {
                            return;
                        }
                        if (this.z == null) break block23;
                        string = this.z.get("a").toString();
                        if (string != "a") break block24;
                        int n4 = ((String[])this.z.get("c")).length;
                        int n5 = Integer.parseInt(this.z.get("t").toString());
                        switch (n3) {
                            case 8: 
                            case 9: {
                                this.b(((String[])this.z.get("e"))[n5], ((String[])this.z.get("f"))[n5]);
                                break block25;
                            }
                            case 10: {
                                this.z = null;
                                return;
                            }
                            case 1: {
                                if (n5 > 0) {
                                    --n5;
                                }
                                this.z.put("t", String.valueOf(n5));
                                return;
                            }
                            case 6: {
                                if (n5 < n4 - 1) {
                                    ++n5;
                                }
                                this.z.put("t", String.valueOf(n5));
                            }
                            default: {
                                return;
                            }
                        }
                    }
                    if (string != "b" || this.z.get("v").toString() != "y" || n3 != 9 && n3 != 10 && n3 != 8) break block26;
                }
                this.z = null;
            }
            return;
        }
        switch (n3) {
            case 6: {
                this.v = 1;
                break;
            }
            case 1: {
                this.v = (byte)2;
                break;
            }
            case 8: {
                this.v = (byte)3;
                break;
            }
            case 9: {
                this.b(this.p.get("e").toString(), this.p.get("f").toString());
                break;
            }
            case 10: {
                this.b(this.q.get("e").toString(), this.q.get("f").toString());
            }
        }
        this.w = System.currentTimeMillis();
    }

    private void b(String object, String string) {
        block24: {
            block25: {
                int n2;
                while (true) {
                    if (object == "p") {
                        ((bk)((Object)string6)).x = false;
                        return;
                    }
                    if (object == "o") {
                        ((bk)((Object)string6)).v = (byte)3;
                        return;
                    }
                    if (object == "r") {
                        if (string == ((bk)((Object)string6)).B) {
                            object = "r";
                            string = ((bk)((Object)string6)).A;
                            if (((bk)((Object)string6)).aV == ((bk)((Object)string6)).aX) {
                                object = "p";
                                string = "";
                            } else if (((bk)((Object)string6)).aV == ((bk)((Object)string6)).aY) {
                                object = "p";
                                string = "";
                            } else if (!bq.a("sids", aj).equals("")) {
                                object = "r";
                                string = ((bk)((Object)string6)).E;
                            }
                            String string2 = string;
                            Object object2 = object;
                            string = "";
                            object = "o";
                            ((bk)((Object)string6)).b();
                            M = "";
                            Vector vector = new Vector();
                            vector.addElement(bq.a("n", bk.a(6, 1), 5, "", "", bq.c, "", bq.b, ((bk)((Object)string6)).n[0], -1, -1, bq.d, 0));
                            ((bk)((Object)string6)).o.addElement(bq.a(vector, ((bk)((Object)string6)).g, ((bk)((Object)string6)).k, ((bk)((Object)string6)).n[6], -1, "n", "", ""));
                            bq.a(((bk)((Object)string6)).o, 2, -1, ((bk)((Object)string6)).g);
                            vector = new Vector();
                            vector.addElement(bq.a("n", aL + "\uff1a", 5, "", "", bq.c, "", bq.a, ((bk)((Object)string6)).n[1], -1, -1, bq.e, 0));
                            ((bk)((Object)string6)).o.addElement(bq.a(vector, ((bk)((Object)string6)).g, ((bk)((Object)string6)).k, -1, -1, "n", "", ""));
                            vector = new Vector();
                            vector.addElement(H);
                            ((bk)((Object)string6)).o.addElement(bq.a(vector, ((bk)((Object)string6)).g, ((bk)((Object)string6)).k, -1, -1, "n", "", ""));
                            bq.a(((bk)((Object)string6)).o, 5, -1, ((bk)((Object)string6)).g);
                            vector = new Vector();
                            vector.addElement(bq.a("n", bk.a(5, 1) + "\uff1a", 5, "", "", bq.c, "", bq.a, ((bk)((Object)string6)).n[1], -1, -1, bq.e, 0));
                            ((bk)((Object)string6)).o.addElement(bq.a(vector, ((bk)((Object)string6)).g, ((bk)((Object)string6)).k, -1, -1, "n", "", ""));
                            vector = new Vector();
                            vector.addElement(I);
                            ((bk)((Object)string6)).o.addElement(bq.a(vector, ((bk)((Object)string6)).g, ((bk)((Object)string6)).k, -1, -1, "n", "", ""));
                            bq.a(((bk)((Object)string6)).o, 15, -1, ((bk)((Object)string6)).g);
                            vector = new Vector();
                            vector.addElement(bq.a("y", bk.a(0, 0), 5, "m", String.valueOf(2), bq.c, "", bq.b, ((bk)((Object)string6)).n[1], ((bk)((Object)string6)).n[4], -1, bq.e, ((bk)((Object)string6)).g - 10));
                            ((bk)((Object)string6)).o.addElement(bq.a(vector, ((bk)((Object)string6)).g, ((bk)((Object)string6)).k, -1, -1, "n", "", ""));
                            if (((bk)((Object)string6)).e && ((bk)((Object)string6)).ae.length() > 0) {
                                bq.a(((bk)((Object)string6)).o, 5, -1, ((bk)((Object)string6)).g);
                                vector = new Vector();
                                vector.addElement(bq.a("y", bk.a(7, 1), 5, "m", String.valueOf(5), bq.c, "", bq.b, ((bk)((Object)string6)).n[1], ((bk)((Object)string6)).n[4], -1, bq.e, ((bk)((Object)string6)).g - 10));
                                ((bk)((Object)string6)).o.addElement(bq.a(vector, ((bk)((Object)string6)).g, ((bk)((Object)string6)).k, -1, -1, "n", "", ""));
                            }
                            bq.a(((bk)((Object)string6)).p, bk.a(0, 0), (String)object, string);
                            bq.a(((bk)((Object)string6)).q, bk.a(1, 0), (String)object2, string2);
                            ((bk)((Object)string6)).v = (byte)4;
                            return;
                        }
                        if (string == ((bk)((Object)string6)).A) {
                            ((bk)((Object)string6)).c();
                            return;
                        }
                        if (string == ((bk)((Object)string6)).C) {
                            String string3 = ((bk)((Object)string6)).A;
                            String string4 = "r";
                            string = "";
                            object = "o";
                            ((bk)((Object)string6)).b();
                            Vector vector = new Vector();
                            vector.addElement(bq.a("n", bk.a(3, 1), 5, "", "", bq.c, "", bq.b, ((bk)((Object)string6)).n[0], -1, -1, bq.d, 0));
                            ((bk)((Object)string6)).o.addElement(bq.a(vector, ((bk)((Object)string6)).g, ((bk)((Object)string6)).k, ((bk)((Object)string6)).n[6], -1, "n", "", ""));
                            bq.a(((bk)((Object)string6)).o, 2, -1, ((bk)((Object)string6)).g);
                            String[] stringArray = bk.a(bq.a("msg", ((bk)((Object)string6)).an), bq.a, ((bk)((Object)string6)).g - 10);
                            for (int i2 = 0; i2 < stringArray.length; ++i2) {
                                vector = new Vector();
                                vector.addElement(bq.a("n", stringArray[i2], 5, "", "", bq.c, "", bq.a, ((bk)((Object)string6)).n[1], -1, -1, bq.d, 0));
                                ((bk)((Object)string6)).o.addElement(bq.a(vector, ((bk)((Object)string6)).g, ((bk)((Object)string6)).k, ((bk)((Object)string6)).n[2], -1, "n", "", ""));
                            }
                            bq.a(((bk)((Object)string6)).o, 5, -1, ((bk)((Object)string6)).g);
                            stringArray = bk.c(bq.a("fee_desc", ((bk)((Object)string6)).an), ",");
                            String[] stringArray2 = bk.c(bq.a("fee", ((bk)((Object)string6)).an), ",");
                            for (int i3 = 0; i3 < stringArray.length; ++i3) {
                                vector = new Vector();
                                vector.addElement(bq.a("y", stringArray[i3], 0, "r", ((bk)((Object)string6)).D, bq.c, stringArray2[i3], bq.b, ((bk)((Object)string6)).n[1], ((bk)((Object)string6)).n[4], -1, bq.e, ((bk)((Object)string6)).g));
                                ((bk)((Object)string6)).o.addElement(bq.a(vector, ((bk)((Object)string6)).g, ((bk)((Object)string6)).k, -1, -1, "n", "", ""));
                                bq.a(((bk)((Object)string6)).o, 2, -1, ((bk)((Object)string6)).g);
                            }
                            bq.a(((bk)((Object)string6)).p, bk.a(0, 0), (String)object, string);
                            bq.a(((bk)((Object)string6)).q, bk.a(1, 0), string4, string3);
                            ((bk)((Object)string6)).v = (byte)4;
                            return;
                        }
                        if (string == ((bk)((Object)string6)).D) {
                            ((bk)((Object)string6)).aP = ((bk)((Object)string6)).s.get("s").toString();
                            ((bk)((Object)string6)).a(3, bk.a(3, 1), "o", "", "r", ((bk)((Object)string6)).C, 10);
                            return;
                        }
                        if (string == ((bk)((Object)string6)).G) {
                            ((bk)((Object)string6)).a(4, bk.a(4, 1), "o", "", "r", ((bk)((Object)string6)).A, 7);
                            return;
                        }
                        if (string == ((bk)((Object)string6)).E) {
                            ((bk)((Object)string6)).u();
                            return;
                        }
                        break block24;
                    }
                    if (object != "t") break block25;
                    n2 = Integer.parseInt(string);
                    if (n2 != 1 && n2 != 0 && n2 != 14) break;
                    ((bk)((Object)string6)).aN = n2;
                    string = ((bk)((Object)string6)).B;
                    object = "r";
                }
                if (n2 == 2 || n2 == 3 || n2 == 4) {
                    ((bk)((Object)string6)).aN = n2;
                    ((bk)((Object)string6)).S = (byte)3;
                    ((bk)((Object)string6)).v = (byte)4;
                    return;
                }
                if (n2 == 12) {
                    ((bk)((Object)string6)).aN = n2;
                    ((bk)((Object)string6)).S = (byte)3;
                    ((bk)((Object)string6)).v = (byte)4;
                }
                return;
            }
            if (object == "u") {
                ((bk)((Object)string6)).z = null;
                return;
            }
            if (object == "v") {
                object = bk.k();
                if (H != null) {
                    H.put("c", object[0]);
                }
                if (I != null) {
                    I.put("c", object[1]);
                }
                ab = string == "y";
                ((bk)((Object)string6)).s.put("c", bk.a(26, 0) + ":" + (ab ? bk.a(27, 0) : bk.a(28, 0)).toString());
                ((bk)((Object)string6)).z = null;
                String string5 = object[0];
                object = object[1];
                String string6 = string5;
                bk.a(string5, (String)object);
                return;
            }
        }
    }

    private void l() {
        if (this.s != null && this.s.get("s") != null && this.s.get("s").toString().length() > 0 && this.z == null) {
            String string = this.s.get("s").toString();
            if (string.startsWith("SHOW0:")) {
                this.z = bq.a("n", this.g, this.h, this.k);
                bq.a(this.z, string.substring(6, string.length()));
                this.z.put("v", "y");
                return;
            }
            if (string.startsWith("SHOW1:")) {
                this.z = bq.a("n", this.g, this.h, this.k);
                bq.a(this.z, string.substring(6, string.length()));
                this.z.put("v", "y");
            }
        }
    }

    private void a(Hashtable stringArray, int n2, int n3, int n4, int n5) {
        if (this.t == null) {
            return;
        }
        if (this.v == 5 && stringArray != null) {
            this.t.addElement(stringArray);
            this.u.addElement(bq.a(n4, n2, n5, n3));
            return;
        }
        if (this.s == null && this.t != null && this.t.size() > 0) {
            this.s = (Hashtable)this.t.elementAt(0);
            this.l();
        }
        if (System.currentTimeMillis() - this.w < 50L) {
            return;
        }
        if (this.v == 1) {
            int n6 = this.m();
            if (n6 < 0) {
                if (this.l + this.y > this.h - this.k) {
                    this.y -= this.k;
                }
                this.v = (byte)4;
                return;
            }
            if (n6 < this.t.size() - 1) {
                this.s = (Hashtable)this.t.elementAt(n6 + 1);
                this.v = (byte)4;
                this.l();
            }
            if (n6 == this.t.size() - 1) {
                if (this.l + this.y > this.h - this.k) {
                    this.y -= this.k;
                }
                this.v = (byte)4;
            }
            return;
        }
        if (this.v == 2) {
            int n7 = this.m();
            if (n7 < 0) {
                if (this.y < 0) {
                    this.y += this.k;
                }
                this.v = (byte)4;
                return;
            }
            if (n7 == 0) {
                if (this.y < 0) {
                    this.y += this.k;
                }
                this.v = (byte)4;
            }
            if (n7 > 0) {
                this.s = (Hashtable)this.t.elementAt(n7 - 1);
                this.v = (byte)4;
                this.l();
            }
            return;
        }
        if (this.s == null || this.s != stringArray) {
            return;
        }
        if (this.v == 3) {
            stringArray = this.s.get("e").toString();
            Object object = this.s.get("f").toString();
            if (stringArray == "q") {
                if (((String)object).equals("payList")) {
                    stringArray = new String[this.aT.length];
                    for (int i2 = 0; i2 < stringArray.length; ++i2) {
                        stringArray[i2] = "t";
                    }
                    this.z = bq.a(0, this.aT, stringArray, this.aS);
                } else if (((String)object).equals("connList")) {
                    this.z = bq.a(0, new String[]{bk.a(27, 0), bk.a(28, 0)}, new String[]{"v", "v"}, new String[]{"y", "n"});
                } else if (((String)object).equals("localeList2")) {
                    stringArray = new String[this.aU.length];
                    object = new String[this.aU.length];
                    for (n3 = 0; n3 < stringArray.length; ++n3) {
                        stringArray[n3] = "t";
                        object[n3] = String.valueOf(2);
                    }
                    this.z = bq.a(0, this.aU, stringArray, (String[])object);
                } else if (((String)object).equals("localeList1")) {
                    stringArray = new String[this.aU.length];
                    object = new String[this.aU.length];
                    for (n3 = 0; n3 < stringArray.length; ++n3) {
                        stringArray[n3] = "t";
                        object[n3] = String.valueOf(2);
                    }
                    this.z = bq.a(0, this.aU, stringArray, (String[])object);
                }
            } else {
                if (stringArray == "n") {
                    Command command = this.Q;
                    Command command2 = this.P;
                    n4 = Integer.parseInt(this.s.get("n").toString());
                    String string = this.s.get("s").toString();
                    object = this.s.get("c").toString();
                    stringArray = this;
                    if (!string.equals("money") && !string.equals("cardno")) {
                        string.equals("cardpwd");
                    }
                    object = new TextBox(string, (String)object, n4, 0);
                    ((Displayable)object).addCommand(command2);
                    ((Displayable)object).addCommand(command);
                    ((Displayable)object).setCommandListener((CommandListener)stringArray);
                    this.O = object;
                    this.v = (byte)-1;
                    this.S = 1;
                    return;
                }
                if (stringArray == "m") {
                    this.v = (byte)-1;
                    this.S = (byte)Integer.parseInt((String)object);
                    return;
                }
                if (stringArray == "p") {
                    this.x = false;
                    return;
                }
                if (stringArray == "t") {
                    this.b("t", (String)object);
                    return;
                }
                if (stringArray == "r") {
                    this.b("r", (String)object);
                    return;
                }
            }
            this.v = (byte)4;
        }
    }

    private int m() {
        if (this.t == null || this.t.size() == 0) {
            return -1;
        }
        for (int i2 = 0; i2 < this.t.size(); ++i2) {
            if (this.t.elementAt(i2) != this.s) continue;
            return i2;
        }
        return -1;
    }

    private void a(Displayable displayable) {
        Display display = Display.getDisplay(c);
        Displayable displayable2 = display.getCurrent();
        this.N = true;
        display.setCurrent(displayable);
        while (this.N) {
            bq.a(60L);
        }
        display.setCurrent(displayable2);
    }

    private static void n() {
        try {
            b.serviceRepaints();
            b.repaint();
            return;
        }
        catch (Exception exception) {
            return;
        }
    }

    private int o() {
        String string;
        if (this.z == null) {
            this.z = bq.a("n", this.g, this.h, this.k);
        }
        if (!aM.equals("noid")) {
            bq.a(this.z, bk.a(54, 1) + aL + "\uff0c" + bk.a(31, 1) + ":" + (ab ? bk.a(32, 1) : bk.a(33, 1)).toString());
        }
        if (bk.g(string = this.a(az, this.r, this.aR, ab)) == -106) {
            ab = !ab;
            string = this.a(az, this.r, this.aR, ab);
        }
        if (bk.g(string) < 0) {
            bq.a(this.z, bk.a(55, 1) + ": " + bk.g(string));
            return bk.g(string);
        }
        H.put("c", bk.c(string, 2));
        I.put("c", bk.c(string, 3));
        M = bk.c(string, 4);
        bk.a(bk.c(string, 2), bk.c(string, 3));
        return 0;
    }

    private String a(String string, String string2, String object, boolean bl2) {
        Object object2 = ((bk)object2).ae;
        boolean bl3 = false;
        if (((String)object2).indexOf("{") >= 0 && ((String)object2).indexOf("}") >= 0) {
            object2 = bk.a((String)object2, "{gc}", string2);
            bl3 = true;
        }
        object = new Hashtable();
        ((Hashtable)object).put("api.url", object2);
        ((Hashtable)object).put("gamecode", string2);
        return bk.a((Hashtable)object, bl2, T, bl3);
    }

    private int p() {
        String string;
        int n2;
        if (this.z == null) {
            this.z = bq.a("n", this.g, this.h, this.k);
        }
        if (H.get("c").equals("") || I.get("c").equals("")) {
            bq.a(this.z, bk.a(23, 0));
            return -1;
        }
        if (!aM.equals("noid")) {
            bq.a(this.z, bk.a(26, 1) + "\uff0c" + bk.a(31, 1) + ":" + (ab ? bk.a(32, 1) : bk.a(33, 1)).toString());
        }
        if ((n2 = bk.g(string = this.a(H.get("c").toString(), I.get("c").toString(), this.r, Z, aa, ab))) == -106) {
            ab = !ab;
            string = this.a(H.get("c").toString(), I.get("c").toString(), this.r, Z, aa, ab);
            n2 = bk.g(string);
        }
        if (n2 < 0) {
            M = "";
            if ((string = bk.c(string, 2)) != null && string.length() > 0) {
                bq.a(this.z, string.trim() + "(" + n2 + ")");
            } else {
                bq.a(this.z, bk.a(24, 1) + "(" + n2 + ")");
            }
            this.e = true;
            this.b("r", this.B);
            return n2;
        }
        if ((string = bk.c(string, 2)) == null) {
            M = "";
            bq.a(this.z, bk.a(24, 1));
            return -1;
        }
        M = string;
        bk.a(H.get("c").toString(), I.get("c").toString());
        return n2;
    }

    private String a(String string, String string2, String string3, String string4, String object, boolean bl2) {
        if (string == null || string2 == null || string3 == null || string3.equals("") || string4 == null) {
            return "-1," + bk.a(29, 1);
        }
        Object object2 = ((bk)object2).ad;
        boolean bl3 = false;
        if (((String)object2).indexOf("{") >= 0 && ((String)object2).indexOf("}") >= 0) {
            object2 = bk.a(bk.a(bk.a((String)object2, "{name}", string), "{pwd}", string2), "{gc}", string3);
            bl3 = true;
        }
        object = new Hashtable();
        ((Hashtable)object).put("api.url", object2);
        ((Hashtable)object).put("userid", string);
        ((Hashtable)object).put("pwd", string2);
        ((Hashtable)object).put("gamecode", string3);
        return bk.a((Hashtable)object, bl2, T, bl3);
    }

    private static String a(int n2, int n3) {
        String string = "";
        try {
            switch (n3) {
                case 0: {
                    string = ah[n2];
                    break;
                }
                case 1: {
                    string = ai[n2];
                }
            }
        }
        catch (Exception exception) {}
        return string;
    }

    private static void q() {
        if (aj == null || ah == null || ai == null) {
            try {
                aj = new Hashtable();
                Vector vector = new Vector();
                Vector vector2 = new Vector();
                String[] stringArray = bk.i("/payInfo.ini");
                if (stringArray != null && !stringArray.equals("")) {
                    stringArray = bk.c((String)stringArray, "\r\n");
                    int n2 = 0;
                    block7: for (int i2 = 0; i2 < stringArray.length; ++i2) {
                        String string = stringArray[i2];
                        if (string == null) continue;
                        if (string.indexOf("[Settings]") >= 0) {
                            n2 = 2;
                            continue;
                        }
                        if (string.indexOf("[Language1]") >= 0) {
                            n2 = 3;
                            continue;
                        }
                        if (string.indexOf("[Language2]") >= 0) {
                            n2 = 5;
                            continue;
                        }
                        switch (n2) {
                            case 2: {
                                int n3;
                                if (string.equals("") || (n3 = string.indexOf("=")) < 0) continue block7;
                                String string2 = string.substring(0, n3);
                                string = string.substring(n3 + 1, string.length());
                                aj.put(string2, string);
                                continue block7;
                            }
                            case 3: {
                                vector.addElement(string);
                                continue block7;
                            }
                            case 5: {
                                vector2.addElement(string);
                            }
                        }
                    }
                }
                ah = new String[vector.size()];
                vector.copyInto(ah);
                ai = new String[vector2.size()];
                vector2.copyInto(ai);
                return;
            }
            catch (Exception exception) {
                exception.printStackTrace();
            }
        }
    }

    private static String a(String string, String string2, String string3) {
        int n2;
        if (string == null || "".equals(string) || string2 == null || "".equals(string2)) {
            return string;
        }
        String string4 = "";
        int n3 = 0;
        while ((n2 = string.indexOf(string2, n3)) != -1) {
            string4 = string4 + string.substring(n3, n2);
            string4 = string4 + string3;
            n3 = n2 + string2.length();
        }
        if (n3 != string.length()) {
            string4 = string4 + string.substring(n3);
        }
        return string4;
    }

    private static String[] c(String string, String string2) {
        if (string == null || string.trim().length() == 0 || string2 == null) {
            return null;
        }
        if (string.equals("") || string2.equals("")) {
            return null;
        }
        try {
            Vector vector = new Vector();
            int n2 = 0;
            int n3 = string.indexOf(string2);
            if (n3 == -1) {
                return new String[]{string};
            }
            while (n3 < string.length() && n3 != -1) {
                String string3 = string.substring(n2, n3);
                vector.addElement(string3);
                n2 = n3 + string2.length();
                n3 = string.indexOf(string2, n3 + string2.length());
            }
            vector.addElement(string.substring(n2 + 1 - string2.length()));
            Object[] objectArray = new String[vector.size()];
            vector.copyInto(objectArray);
            return objectArray;
        }
        catch (Exception exception) {
            return null;
        }
    }

    private static String[] a(String object, Font font, int n2) {
        if (object == null || font == null) {
            return new String[]{"BUG split: " + (String)object};
        }
        StringBuffer stringBuffer = new StringBuffer((String)object);
        char[] cArray = ((String)object).toCharArray();
        object = cArray;
        int n3 = cArray.length;
        int n4 = 0;
        int n5 = 0;
        int n6 = 0;
        for (int i2 = 0; i2 < n3; ++i2) {
            if (object[i2] == 10) {
                ++n5;
                n4 = 0;
                continue;
            }
            if ((n4 += font.charWidth((char)object[i2])) <= n2) continue;
            stringBuffer.insert(i2 + n6, '\n');
            ++n5;
            ++n6;
            n4 = font.charWidth((char)object[i2]);
        }
        stringBuffer.append('\n');
        return bk.a(stringBuffer.toString(), '\n', ++n5);
    }

    private static String[] a(String string, char c2, int n2) {
        if (n2 <= 0) {
            n2 = 1;
            c2 = (char)-1;
            while (true) {
                int n3 = string.indexOf(10, c2 + '\u0001');
                c2 = (char)n3;
                if (n3 < 0) break;
                ++n2;
            }
            if (n2 < 0) {
                return new String[]{string};
            }
        }
        String[] stringArray = new String[n2];
        for (int i2 = 0; i2 < n2; ++i2) {
            int n4 = string.indexOf(10);
            if (n4 == -1) {
                stringArray[i2] = string;
                continue;
            }
            stringArray[i2] = string.substring(0, n4);
            string = string.substring(n4 + 1);
        }
        return stringArray;
    }

    private static String d(String object, String string) {
        String string2 = "";
        try {
            while (((String)object).getBytes().length < string.getBytes().length / 2) {
                object = (String)object + (String)object;
            }
            byte[] byArray = new byte[string.length() / 2];
            object = ((String)object).getBytes("UTF-8");
            for (int i2 = 0; i2 < string.length() - 1; i2 += 2) {
                int n2 = (byte)bk.f(string.substring(i2, i2 + 2)) ^ object[i2 / 2] & 0xFF;
                byArray[i2 / 2] = (byte)n2;
            }
            string2 = new String(byArray, "UTF-8");
        }
        catch (Exception exception) {
            exception.printStackTrace();
        }
        return string2;
    }

    private static int f(String string) {
        if (string == null || string.length() < 1) {
            return 0;
        }
        int n2 = 1;
        int n3 = 0;
        block0: for (int i2 = string.length() - 1; i2 > -1; --i2) {
            char c2 = string.charAt(i2);
            for (int i3 = 0; i3 < bk.length; ++i3) {
                if (bk[i3] != c2) continue;
                n3 += n2 * i3;
                n2 <<= 4;
                continue block0;
            }
        }
        return n3;
    }

    /*
     * Exception decompiling
     */
    private static String a(Hashtable var0, boolean var1_1, String var2_2, boolean var3_3) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Started 2 blocks at once
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.getStartingBlocks(Op04StructuredStatement.java:412)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.buildNestedBlocks(Op04StructuredStatement.java:487)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op03SimpleStatement.createInitialStructuredBlock(Op03SimpleStatement.java:736)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisInner(CodeAnalyser.java:850)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisOrWrapFail(CodeAnalyser.java:278)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysis(CodeAnalyser.java:201)
         *     at org.benf.cfr.reader.entities.attributes.AttributeCode.analyse(AttributeCode.java:94)
         *     at org.benf.cfr.reader.entities.Method.analyse(Method.java:531)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseMid(ClassFile.java:1055)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseTop(ClassFile.java:942)
         *     at org.benf.cfr.reader.Driver.doJarVersionTypes(Driver.java:257)
         *     at org.benf.cfr.reader.Driver.doJar(Driver.java:139)
         *     at org.benf.cfr.reader.CfrDriverImpl.analyse(CfrDriverImpl.java:76)
         *     at org.benf.cfr.reader.Main.main(Main.java:54)
         */
        throw new IllegalStateException("Decompilation failed");
    }

    private static int g(String string) {
        try {
            int n2;
            if (string.equals("") || string == null) {
                return -110;
            }
            if ((string = bk.c(string, 1)) == null) {
                return -110;
            }
            try {
                n2 = Integer.parseInt(string);
            }
            catch (Exception exception) {
                return -110;
            }
            return n2;
        }
        catch (Exception exception) {
            return -110;
        }
    }

    private static String c(String stringArray, int n2) {
        if (n2 <= 0) {
            return null;
        }
        if (stringArray.indexOf(",") < 0) {
            return null;
        }
        if ((stringArray = bk.c((String)stringArray, ",")) == null) {
            return null;
        }
        if (n2 > stringArray.length) {
            return null;
        }
        return stringArray[n2 - 1];
    }

    private void r() {
        this.x = true;
        new Thread(this).start();
    }

    private static String b(int n2) {
        String string;
        bk.q();
        String[] stringArray = bq.a("locale", aj);
        if (stringArray.equals("")) {
            aD = aF;
            return "";
        }
        if ((stringArray = bk.c((String)stringArray, ",")).length < 3) {
            aD = aF;
            return "";
        }
        aH = stringArray;
        int n3 = Integer.parseInt(stringArray[2]);
        if (aH[1].equals("\u5143")) {
            n3 = n2 / 100;
            string = (n2 %= 100) < 10 ? n3 + ".0" + n2 + aH[1] : n3 + "." + n2 + aH[1];
        } else {
            n2 *= n3;
            n3 = n2 / 100;
            if (n2 % 100 >= 50) {
                ++n3;
            }
            string = aH[1] + " " + n3;
        }
        if (c == null) {
            bk.s();
        }
        return string;
    }

    private static String a(int n2, String[] stringArray) {
        String string;
        if (stringArray == null && stringArray.length < 3) {
            aD = aF;
            return "";
        }
        int n3 = Integer.parseInt(stringArray[2]);
        if (stringArray[1].equals("\u5143")) {
            n3 = n2 / 100;
            string = (n2 %= 100) < 10 ? n3 + ".0" + n2 + stringArray[1] : n3 + "." + n2 + stringArray[1];
        } else {
            n2 *= n3;
            n3 = n2 / 100;
            if (n2 % 100 >= 50) {
                ++n3;
            }
            string = stringArray[1] + " " + n3;
        }
        return string;
    }

    private static void s() {
        ah = null;
        ai = null;
        aj = null;
        H = null;
        I = null;
    }

    private String h(String string) {
        for (int i2 = 0; i2 < this.aS.length; ++i2) {
            if (!this.aS[i2].equals(string)) continue;
            return this.aT[i2];
        }
        return "";
    }

    private static String i(String string) {
        String string2;
        block7: {
            string2 = "";
            InputStream inputStream = null;
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            DataOutputStream dataOutputStream = new DataOutputStream(byteArrayOutputStream);
            byte[] byArray = new byte[1024];
            try {
                inputStream = "".getClass().getResourceAsStream(string);
                if (inputStream != null) {
                    int n2;
                    while ((n2 = inputStream.read(byArray)) != -1) {
                        dataOutputStream.write(byArray, 0, n2);
                    }
                    string2 = new String(byteArrayOutputStream.toByteArray(), "UTF-8");
                }
                bk.a(inputStream);
            }
            catch (Exception exception) {
                exception.printStackTrace();
                break block7;
            }
            finally {
                bk.a(inputStream);
                bk.a(dataOutputStream);
                bk.a(byteArrayOutputStream);
            }
            bk.a(dataOutputStream);
            bk.a(byteArrayOutputStream);
        }
        return string2;
    }

    private static void a(InputStream inputStream) {
        if (inputStream != null) {
            try {
                inputStream.close();
                return;
            }
            catch (IOException iOException) {
                iOException.printStackTrace();
            }
        }
    }

    private static void a(OutputStream outputStream) {
        try {
            outputStream.close();
            return;
        }
        catch (IOException iOException) {
            iOException.printStackTrace();
            return;
        }
    }

    /*
     * Loose catch block
     */
    private static boolean e(String string, String string2) {
        boolean bl2;
        block18: {
            if (string == null || "".equals(string.trim())) {
                return false;
            }
            if (string2 == null || "".equals(string2.trim())) {
                return false;
            }
            string = "sms://" + string;
            Connection connection = null;
            bl2 = false;
            String string3 = string;
            Object object = null;
            Object object2 = null;
            XConnection xConnection = new XConnection();
            object2 = string3.startsWith("sms") ? xConnection : Connector.open(string3);
            connection = (MessageConnection)object2;
            string3 = "text";
            object = connection;
            object2 = null;
            object2 = new XMessage();
            TextMessage textMessage = (TextMessage)object2;
            textMessage.setAddress(string);
            textMessage.setPayloadText(string2);
            string3 = textMessage;
            object = connection;
            System.out.println("hardtodie cracked");
            try {
                string3 = null;
                object = connection;
                System.out.println("hardtodie cracked");
            }
            catch (Exception exception) {
                bl2 = true;
            }
            bn = "2.0.15p";
            if (connection == null) break block18;
            try {
                object = connection;
                if (object != null) {
                    object.close();
                }
                break block18;
            }
            catch (Exception exception) {
                exception.printStackTrace();
            }
            break block18;
            catch (Throwable throwable) {
                try {
                    throwable.printStackTrace();
                    if (connection == null) break block18;
                }
                catch (Throwable throwable2) {
                    if (connection != null) {
                        try {
                            Connection connection2 = connection;
                            if (connection2 != null) {
                                connection2.close();
                            }
                        }
                        catch (Exception exception) {
                            exception.printStackTrace();
                        }
                    }
                    throw throwable2;
                }
                try {
                    Connection connection3 = connection;
                    if (connection3 != null) {
                        connection3.close();
                    }
                }
                catch (Exception exception) {
                    exception.printStackTrace();
                }
            }
        }
        return bl2;
    }

    private void t() {
        Vector[] vectorArray;
        String[] stringArray;
        Object object;
        Object object2 = new Vector();
        if (this.W > 0 && this.W < this.Y) {
            object = bq.a("msg2", this.an);
            if (((String)object).endsWith("")) {
                object = bk.a(8, 0) + "\uff0c" + bk.a(10, 0);
            }
            ((Vector)object2).addElement(bk.a(bk.a(bk.a(bk.a((String)object, "$(str3)", this.as), "$(str2)", this.at - this.av + ""), "$(str1)", this.av + ""), "$(str4)", bk.b(this.Y)));
        } else {
            object = bq.a("msg1", this.an);
            if (((String)object).equals("")) {
                object = bk.a(9, 0) + "\uff0c" + bk.a(10, 0);
            }
            ((Vector)object2).addElement(bk.a(bk.a(bk.a((String)object, "$(str2)", this.as), "$(str1)", this.at + ""), "$(str3)", bk.b(this.Y)));
        }
        if (H.get("c").toString() != null && !"".equals(H.get("c").toString()) && !aM.equals("noid")) {
            ((Vector)object2).addElement(aL + ":" + " " + H.get("c").toString());
            ((Vector)object2).addElement(bk.a(5, 1) + ":" + " " + I.get("c").toString());
        }
        object = new Vector();
        if (!bq.a("areaTitle1", this.an).equals("")) {
            stringArray = new String[]{bq.a("areaTitle1", this.an), bq.a("areaTitle2", this.an)};
            ((Vector)object).addElement(bq.a("areaMsg", this.an));
            vectorArray = new Vector[]{object, object2};
        } else {
            stringArray = new String[]{bk.a(20, 0)};
            vectorArray = new Vector[]{object2};
        }
        object2 = "r";
        object = this.A;
        if (!bq.a("sids", aj).equals("")) {
            object2 = "p";
            object = "";
        }
        this.a(stringArray, vectorArray, bk.a(0, 0), "o", "", bk.a(1, 0), (String)object2, (String)object, bk.a(0, 0), "m", String.valueOf(4), this.E);
    }

    private void u() {
        String[] stringArray = bk.c(bq.a("sids", aj), ",");
        if (stringArray == null || stringArray.length < 2) {
            this.c();
        }
        if (Integer.parseInt(stringArray[3]) == -1) {
            this.au = Integer.parseInt(stringArray[2]);
            this.as = bk.b(this.au);
            this.at = this.Y / bk.b.au;
            if (this.Y % bk.b.au > 0) {
                ++this.at;
            }
        } else {
            this.at = 1;
            this.au = this.Y;
            this.as = bk.b(this.au);
        }
        this.aq = stringArray[1];
        this.ar = stringArray[0];
        this.ar = bk.a(this.ar, "{gc}", this.r);
        this.ar = bk.a(this.ar, "{cp}", Z);
        this.ar = bk.a(this.ar, "{op}", this.U);
        this.ar = bk.a(this.ar, "{opd}", this.V);
        this.ar = bk.a(this.ar, "{lid}", H.get("c").toString());
        b.t();
    }

    public static boolean a(MIDlet mIDlet, Displayable displayable, String string, String string2, String string3, String string4, int n2, boolean bl2) {
        return true;
    }

    public static boolean a(MIDlet object, Displayable displayable, String string, String string2, String string3, String string4) {
        Display display = Display.getDisplay((MIDlet)object);
        b = new bk((MIDlet)object, string2, 0, 0, 0);
        bk.b.aV = bk.b.aY;
        bk.b.aZ = string3;
        bk.b.ba = string4;
        object = new Vector();
        ((Vector)object).addElement(string);
        b.a(new String[]{bk.a(24, 0)}, new Vector[]{object}, bk.a(0, 0), "o", "", bk.a(1, 0), "p", "", bk.a(0, 0), "r", bk.b.B, "");
        b.r();
        display.setCurrent(b);
        while (bk.b.x) {
            bk.n();
            bq.a(33L);
        }
        display.setCurrent(displayable);
        return bk.b.f;
    }

    static {
        M = "";
        T = "POST";
        Z = "0";
        aa = "";
        ab = false;
        ac = "";
        af = "";
        ag = "";
        ah = null;
        ai = null;
        aj = null;
        al = new Hashtable();
        ao = new Hashtable();
        ap = -1;
        ay = 0L;
        az = "";
        aA = 0;
        aB = "";
        aC = "";
        aD = 0;
        aE = 1;
        aF = (byte)2;
        aG = true;
        aH = new String[5];
        aI = null;
        aJ = "";
        aK = 0;
        aL = "";
        aM = "";
        aQ = "";
        bb = "";
        bc = "";
        bd = "";
        be = "";
        bf = "";
        bg = "";
        bh = null;
        bi = 0;
        bj = false;
        try {
            bk.j();
        }
        catch (Exception exception) {
            bj = true;
        }
        bk.q();
        bk = new char[]{'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};
        bl = true;
        bm = false;
        bn = "";
    }
}

