/*
 * Decompiled with CFR 0.152.
 */
import java.io.DataInputStream;
import java.io.InputStream;
import javax.microedition.lcdui.Font;
import javax.microedition.lcdui.Graphics;
import javax.microedition.lcdui.Image;

public final class b {
    private static Font var_javax_microedition_lcdui_Font_a;
    private static Font var_javax_microedition_lcdui_Font_b;
    private static Font c;
    private byte[] var_byte_arr_a;
    private boolean var_boolean_a;
    Object[][] var_java_lang_Object_arr_arr_a;
    private Object[][] var_java_lang_Object_arr_arr_b;
    Image[] var_javax_microedition_lcdui_Image_arr_a;
    private String[][] var_java_lang_String_arr_arr_a;

    static {
        var_javax_microedition_lcdui_Font_a = Font.getFont(0, 0, 8);
        var_javax_microedition_lcdui_Font_b = Font.getFont(0, 0, 0);
        c = Font.getFont(0, 0, 16);
    }

    public b() {
        byte[] byArray = new byte[8];
        byArray[1] = 6;
        byArray[2] = 2;
        byArray[3] = 4;
        byArray[4] = 1;
        byArray[5] = 7;
        byArray[6] = 3;
        byArray[7] = 5;
        this.var_byte_arr_a = byArray;
    }

    public final void a(int n2, Image image) {
        this.var_javax_microedition_lcdui_Image_arr_a[n2] = image;
    }

    public final void a() {
        int n2 = 0;
        while (n2 < this.var_javax_microedition_lcdui_Image_arr_a.length) {
            this.var_javax_microedition_lcdui_Image_arr_a[n2] = null;
            ++n2;
        }
        System.gc();
    }

    private void a(DataInputStream dataInputStream, int n2) {
        try {
            int n3;
            Object[] objectArray;
            Object object;
            int n4;
            this.var_java_lang_Object_arr_arr_a[n2] = new Object[3];
            int n5 = dataInputStream.readByte() & 0xFF;
            Object[][] objectArray2 = new Object[n5][3];
            int n6 = 0;
            while (n6 < n5) {
                int n7 = dataInputStream.readByte() & 0xFF;
                Object object2 = new Object[n7][3];
                n4 = 0;
                while (n4 < n7) {
                    byte[] byArray = new byte[1];
                    object = byArray;
                    byArray[0] = dataInputStream.readByte();
                    object2[n4][0] = object;
                    byte[] byArray2 = null;
                    objectArray = null;
                    if (object[0] == 0) {
                        byArray2 = new byte[3];
                        objectArray = new short[2];
                        byArray2[0] = dataInputStream.readByte();
                        byArray2[1] = dataInputStream.readByte();
                        byArray2[2] = dataInputStream.readByte();
                        objectArray[0] = dataInputStream.readShort();
                        objectArray[1] = dataInputStream.readShort();
                    } else if (object[0] == 1) {
                        objectArray = new short[4];
                        byArray2 = new byte[3];
                        objectArray[0] = dataInputStream.readShort();
                        objectArray[1] = dataInputStream.readShort();
                        byArray2[0] = dataInputStream.readByte();
                        byArray2[1] = dataInputStream.readByte();
                        byArray2[2] = dataInputStream.readByte();
                        objectArray[2] = dataInputStream.readShort();
                        objectArray[3] = dataInputStream.readShort();
                    } else if (object[0] == 2) {
                        objectArray = new short[4];
                        byArray2 = new byte[3];
                        objectArray[0] = dataInputStream.readShort();
                        objectArray[1] = dataInputStream.readShort();
                        byArray2[0] = dataInputStream.readByte();
                        byArray2[1] = dataInputStream.readByte();
                        byArray2[2] = dataInputStream.readByte();
                        objectArray[2] = dataInputStream.readShort();
                        objectArray[3] = dataInputStream.readShort();
                    } else if (object[0] == 3) {
                        objectArray = new short[2];
                        byte[] byArray3 = new byte[7];
                        byArray2 = byArray3;
                        byArray3[0] = dataInputStream.readByte();
                        byArray2[1] = dataInputStream.readByte();
                        byArray2[2] = dataInputStream.readByte();
                        byArray2[3] = dataInputStream.readByte();
                        byArray2[4] = dataInputStream.readByte();
                        byArray2[5] = dataInputStream.readByte();
                        byArray2[6] = dataInputStream.readByte();
                        objectArray[0] = dataInputStream.readShort();
                        objectArray[1] = dataInputStream.readShort();
                    } else if (object[0] == 4) {
                        short[] sArray = new short[4];
                        objectArray = sArray;
                        sArray[0] = dataInputStream.readShort();
                        objectArray[1] = dataInputStream.readShort();
                        objectArray[2] = dataInputStream.readShort();
                        objectArray[3] = dataInputStream.readShort();
                    } else if (object[0] == 5) {
                        short[] sArray = new short[2];
                        objectArray = sArray;
                        sArray[0] = dataInputStream.readShort();
                        objectArray[1] = dataInputStream.readShort();
                    } else if (object[0] == 6) {
                        objectArray = new short[2];
                        byte[] byArray4 = new byte[2];
                        byArray2 = byArray4;
                        byArray4[0] = dataInputStream.readByte();
                        byArray2[1] = dataInputStream.readByte();
                        objectArray[0] = dataInputStream.readShort();
                        objectArray[1] = dataInputStream.readShort();
                    }
                    object2[n4][1] = byArray2;
                    object2[n4][2] = objectArray;
                    ++n4;
                }
                objectArray2[n6][0] = object2;
                n4 = dataInputStream.readByte() & 0xFF;
                object = new Object[n4];
                n3 = 0;
                while (n3 < n4) {
                    int n8 = dataInputStream.readByte() & 0xFF;
                    Object[] objectArray3 = new Object[n8];
                    n7 = 0;
                    while (n7 < n8) {
                        short[] sArray = new short[4];
                        object2 = sArray;
                        sArray[0] = dataInputStream.readShort();
                        object2[1] = (Object[])dataInputStream.readShort();
                        object2[2] = (Object[])dataInputStream.readShort();
                        object2[3] = (Object[])dataInputStream.readShort();
                        objectArray3[n7] = object2;
                        ++n7;
                    }
                    object[n3] = (byte)objectArray3;
                    ++n3;
                }
                objectArray2[n6][1] = object;
                n3 = dataInputStream.readByte() & 0xFF;
                objectArray = new Object[n3];
                int n9 = 0;
                while (n9 < n3) {
                    n7 = dataInputStream.readByte() & 0xFF;
                    object2 = new Object[n7];
                    n4 = 0;
                    while (n4 < n7) {
                        short[] sArray = new short[2];
                        object = sArray;
                        sArray[0] = dataInputStream.readShort();
                        object[1] = dataInputStream.readShort();
                        object2[n4] = object;
                        ++n4;
                    }
                    objectArray[n9] = (byte)object2;
                    ++n9;
                }
                objectArray2[n6][2] = objectArray;
                ++n6;
            }
            this.var_java_lang_Object_arr_arr_a[n2][0] = objectArray2;
            n6 = dataInputStream.readByte() & 0xFF;
            Object[] objectArray4 = new Object[n6];
            int n10 = 0;
            while (n10 < n6) {
                n4 = dataInputStream.readByte() & 0xFF;
                object = new Object[n4][2];
                n3 = 0;
                while (n3 < n4) {
                    byte[] byArray = new byte[2];
                    objectArray = byArray;
                    byArray[0] = dataInputStream.readByte();
                    objectArray[1] = dataInputStream.readByte();
                    object[n3][0] = objectArray;
                    short[] sArray = new short[2];
                    short[] sArray2 = sArray;
                    sArray[0] = dataInputStream.readShort();
                    sArray2[1] = dataInputStream.readShort();
                    object[n3][1] = sArray2;
                    ++n3;
                }
                objectArray4[n10] = object;
                ++n10;
            }
            this.var_java_lang_Object_arr_arr_a[n2][1] = objectArray4;
            return;
        }
        catch (Exception exception) {
            exception.printStackTrace();
            return;
        }
    }

    public final boolean a(String object, int[] nArray, int[] nArray2) {
        this.var_boolean_a = false;
        object = this.getClass().getResourceAsStream((String)object);
        if (object == null) {
            return false;
        }
        object = new DataInputStream((InputStream)object);
        try {
            int n2;
            int n3 = ((DataInputStream)object).readByte() & 0xFF;
            b b2 = this;
            this.var_java_lang_Object_arr_arr_a = null;
            System.gc();
            b2.var_java_lang_Object_arr_arr_a = new Object[n3][];
            int n4 = 0;
            int n5 = 0;
            while (n4 < n3) {
                n2 = ((DataInputStream)object).readInt();
                if (nArray == null || n5 < nArray.length && nArray[n5] == n4) {
                    this.a((DataInputStream)object, n4);
                    ++n5;
                } else {
                    ((DataInputStream)object).skip(n2);
                }
                ++n4;
            }
            this.var_java_lang_Object_arr_arr_b = new Object[((DataInputStream)object).readByte() & 0xFF][2];
            this.var_javax_microedition_lcdui_Image_arr_a = new Image[this.var_java_lang_Object_arr_arr_b.length];
            n4 = 0;
            while (n4 < this.var_java_lang_Object_arr_arr_b.length) {
                short[][] sArray = new short[((DataInputStream)object).readByte() & 0xFF][4];
                n2 = 0;
                while (n2 < sArray.length) {
                    int n6 = 0;
                    while (n6 < sArray[n2].length) {
                        sArray[n2][n6] = ((DataInputStream)object).readShort();
                        ++n6;
                    }
                    ++n2;
                }
                this.var_java_lang_Object_arr_arr_b[n4][0] = ((DataInputStream)object).readUTF();
                this.var_java_lang_Object_arr_arr_b[n4][1] = sArray;
                ++n4;
            }
            this.var_java_lang_String_arr_arr_a = new String[((DataInputStream)object).readByte() & 0xFF][];
            n4 = 0;
            while (n4 < this.var_java_lang_String_arr_arr_a.length) {
                this.var_java_lang_String_arr_arr_a[n4] = new String[((DataInputStream)object).readByte() & 0xFF];
                int n7 = 0;
                while (n7 < this.var_java_lang_String_arr_arr_a[n4].length) {
                    this.var_java_lang_String_arr_arr_a[n4][n7] = ((DataInputStream)object).readUTF();
                    ++n7;
                }
                ++n4;
            }
            if (nArray2 == null) {
                n4 = 0;
                while (n4 < this.var_java_lang_Object_arr_arr_b.length) {
                    this.a(n4);
                    ++n4;
                }
            } else {
                n4 = 0;
                while (n4 < nArray2.length) {
                    this.a(nArray2[n4]);
                    ++n4;
                }
            }
            ((DataInputStream)object).close();
        }
        catch (Exception exception) {
            exception.printStackTrace();
            return false;
        }
        this.var_boolean_a = true;
        return this.var_boolean_a;
    }

    private Image a(int n2) {
        if (n2 >= this.var_javax_microedition_lcdui_Image_arr_a.length || n2 < 0) {
            return null;
        }
        if (this.var_javax_microedition_lcdui_Image_arr_a[n2] == null) {
            try {
                this.var_javax_microedition_lcdui_Image_arr_a[n2] = Image.createImage((String)this.var_java_lang_Object_arr_arr_b[n2][0]);
            }
            catch (Exception exception) {
                exception.printStackTrace();
            }
        }
        return this.var_javax_microedition_lcdui_Image_arr_a[n2];
    }

    public final short[] a(int n2, int n3, int n4, int n5, int n6, int n7, int n8, int n9, int n10) {
        Object[] objectArray = (Object[])((Object[][])objectArray.var_java_lang_Object_arr_arr_a[n2][0])[n3][1];
        if (n4 >= objectArray.length) {
            return null;
        }
        if (n5 >= (objectArray = (Object[])objectArray[n4]).length) {
            return null;
        }
        n2 = n9 + ((short[])objectArray[n5])[0];
        n3 = n10 + ((short[])objectArray[n5])[1];
        if ((n8 & 2) > 0) {
            n2 = -n2 - ((short[])objectArray[n5])[2] + 1;
        }
        if ((n8 & 4) > 0) {
            n3 = -n3 - ((short[])objectArray[n5])[3] + 1;
        }
        short[] sArray = new short[4];
        short[] sArray2 = sArray;
        sArray[0] = (short)(n2 + n6);
        sArray2[1] = (short)(n3 + n7);
        sArray2[2] = ((short[])objectArray[n5])[2];
        sArray2[3] = ((short[])objectArray[n5])[3];
        return sArray2;
    }

    public final short[][] a(int n2, int n3, int n4, int n5, int n6, int n7, int n8, int n9) {
        Object object = (Object[])((Object[][])this.var_java_lang_Object_arr_arr_a[0][0])[n3][1];
        if (n4 >= ((Object[])object).length) {
            return null;
        }
        object = new short[((Object[])object[n4]).length][];
        n5 = 0;
        while (n5 < ((Object[])object).length) {
            object[n5] = this.a(0, n3, n4, n5, 0, 0, 0, 0, 0);
            ++n5;
        }
        return object;
    }

    private void a(Graphics graphics, int n2, int n3, Image[] imageArray, int n4, int n5, int n6, int n7, int n8) {
        Object[][] objectArray = (Object[][])((Object[][])this.var_java_lang_Object_arr_arr_a[n4][0])[n5][0];
        n5 = 0;
        while (n5 < objectArray.length) {
            switch (((byte[])objectArray[n5][0])[0]) {
                case 0: {
                    int n9 = n6;
                    int n10 = n5;
                    Object[][] objectArray2 = objectArray;
                    Object object = imageArray;
                    Object object2 = graphics;
                    Object object3 = this;
                    int n11 = ((byte[])objectArray2[n10][1])[0] & 0xFF;
                    Object[] objectArray3 = object != null && ((Object[][])object).length > n11 && object[n11] != null ? object[n11] : super.a(n11);
                    if (objectArray3 == null) break;
                    int n12 = ((byte[])objectArray2[n10][1])[1] & 0xFF;
                    object = ((short[][])((b)object3).var_java_lang_Object_arr_arr_b[n11][1])[n12];
                    n11 = ((byte[])objectArray2[n10][1])[2];
                    int n13 = ((short[])objectArray2[n10][2])[0];
                    int n14 = ((short[])objectArray2[n10][2])[1];
                    n10 = n7 + n13;
                    n14 = n8 + n14;
                    if ((n11 & 1) > 0) {
                        if ((n6 & 2) > 0 && (n6 & 4) > 0) {
                            n10 = -n10 - object[3] + 1;
                            n14 = -n14 - object[2] + 1;
                        } else if ((n6 & 2) > 0) {
                            n10 = -n10 - object[3] + 1;
                            n9 = n6 & 0xFFFFFFFD | 4;
                        } else if ((n6 & 4) > 0) {
                            n14 = -n14 - object[2] + 1;
                            n9 = n6 & 0xFFFFFFFB | 2;
                        }
                    } else {
                        if ((n6 & 2) > 0) {
                            n10 = -n10 - object[2] + 1;
                        }
                        if ((n6 & 4) > 0) {
                            n14 = -n14 - object[3] + 1;
                        }
                        if ((n6 & 1) > 0) {
                            n13 = n14;
                            n14 = -n10 - object[2] + 1;
                            n10 = n13;
                        }
                    }
                    ((Graphics)object2).drawRegion((Image)objectArray3, (int)object[0], (int)object[1], (int)object[2], (int)object[3], ((b)object3).var_byte_arr_a[n11 ^ n9], n2 + n10, n3 + n14, 0);
                    break;
                }
                case 1: {
                    int n15 = n5;
                    Object object2 = objectArray;
                    Object object3 = graphics;
                    byte[] byArray = (byte[])object2[n15][1];
                    Object object = (short[])object2[n15][2];
                    int n16 = n7 + object[2];
                    int n17 = n8 + object[3];
                    if ((n6 & 2) > 0) {
                        n16 = -n16 - object[0] + 1;
                    }
                    if ((n6 & 4) > 0) {
                        n17 = -n17 - object[1] + 1;
                    }
                    ((Graphics)object3).setColor(byArray[0] & 0xFF, byArray[1] & 0xFF, byArray[2] & 0xFF);
                    ((Graphics)object3).fillRect(n2 + n16, n3 + n17, (int)object[0], (int)object[1]);
                    break;
                }
                case 2: {
                    int n18 = n5;
                    Object object2 = objectArray;
                    Object object3 = graphics;
                    byte[] byArray = (byte[])object2[n18][1];
                    Object object = (short[])object2[n18][2];
                    int n19 = n7 + object[2];
                    int n20 = n8 + object[3];
                    if ((n6 & 2) > 0) {
                        n19 = -n19 - object[0] + 1;
                    }
                    if ((n6 & 4) > 0) {
                        n20 = -n20 - object[1] + 1;
                    }
                    ((Graphics)object3).setColor(byArray[0] & 0xFF, byArray[1] & 0xFF, byArray[2] & 0xFF);
                    ((Graphics)object3).drawRect(n2 + n19, n3 + n20, (int)object[0], (int)object[1]);
                    break;
                }
                case 3: {
                    int n21 = n5;
                    Object object = objectArray;
                    Object object2 = graphics;
                    Object object3 = this;
                    byte[] byArray = (byte[])object[n21][1];
                    if (((b)object3).var_java_lang_String_arr_arr_a == null || ((b)object3).var_java_lang_String_arr_arr_a[byArray[0]] == null || ((b)object3).var_java_lang_String_arr_arr_a[byArray[0]][byArray[1]] == null) break;
                    object = (short[])object[n21][2];
                    ((Graphics)object2).setColor(byArray[2] & 0xFF, byArray[3] & 0xFF, byArray[4] & 0xFF);
                    if (byArray[5] == 0) {
                        ((Graphics)object2).setFont(var_javax_microedition_lcdui_Font_a);
                    } else if (byArray[5] == 1) {
                        ((Graphics)object2).setFont(var_javax_microedition_lcdui_Font_b);
                    } else if (byArray[5] == 2) {
                        ((Graphics)object2).setFont(c);
                    }
                    if (byArray[6] == 0) {
                        ((Graphics)object2).drawString(((b)object3).var_java_lang_String_arr_arr_a[byArray[0]][byArray[1]], n2 + n7 + object[0], n3 + n8 + object[1], 20);
                        break;
                    }
                    if (byArray[6] == 1) {
                        ((Graphics)object2).drawString(((b)object3).var_java_lang_String_arr_arr_a[byArray[0]][byArray[1]], n2 + n7 + object[0], n3 + n8 + object[1], 17);
                        break;
                    }
                    if (byArray[6] != 2) break;
                    ((Graphics)object2).drawString(((b)object3).var_java_lang_String_arr_arr_a[byArray[0]][byArray[1]], n2 + n7 + object[0], n3 + n8 + object[1], 24);
                    break;
                }
                case 4: {
                    break;
                }
                case 5: {
                    break;
                }
                case 6: {
                    int n10 = n5;
                    Object[][] objectArray2 = objectArray;
                    Object object = imageArray;
                    Object object2 = graphics;
                    Object object3 = this;
                    byte[] byArray = (byte[])objectArray2[n10][1];
                    short[] sArray = (short[])objectArray2[n10][2];
                    super.a((Graphics)object2, n2, n3, (Image[])object, (int)byArray[0], (int)byArray[1], n6, n7 + sArray[0], n8 + sArray[1]);
                }
            }
            ++n5;
        }
    }

    public final void a(Graphics graphics, int n2, int n3, Image[] imageArray, int n4, int n5, int n6, int n7) {
        if (n4 >= this.var_java_lang_Object_arr_arr_a.length) {
            return;
        }
        Object[] objectArray = (Object[])this.var_java_lang_Object_arr_arr_a[n4][1];
        if (n5 >= objectArray.length) {
            return;
        }
        Object[][] objectArray2 = (Object[][])objectArray[n5];
        if (n6 >= objectArray2.length) {
            return;
        }
        int n8 = ((byte[])objectArray2[n6][0])[0] & 0xFF;
        short s2 = ((short[])objectArray2[n6][1])[0];
        short s3 = ((short[])objectArray2[n6][1])[1];
        this.a(graphics, n2, n3, imageArray, n4, n8, n7, (int)s2, (int)s3);
    }
}

