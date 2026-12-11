/*
 * Decompiled with CFR 0.152.
 */
import javax.microedition.lcdui.Graphics;
import javax.microedition.lcdui.Image;

public final class a {
    private b var_b_a;
    private short[] var_short_arr_a = new short[12];
    private Image[] var_javax_microedition_lcdui_Image_arr_a;

    public a(b b2) {
        this.var_b_a = b2;
        this.var_javax_microedition_lcdui_Image_arr_a = new Image[b2.var_javax_microedition_lcdui_Image_arr_a.length];
    }

    public final void a(int n2) {
        this.var_short_arr_a[0] = (short)n2;
        this.b(0);
    }

    public final int int_a() {
        return this.var_short_arr_a[0];
    }

    public final void b(int n2) {
        this.var_short_arr_a[1] = (short)n2;
        this.c(0);
    }

    public final int b() {
        return this.var_short_arr_a[1];
    }

    public final void c(int n2) {
        this.var_short_arr_a[2] = (short)n2;
        this.var_short_arr_a[4] = 0;
        this.var_short_arr_a[7] = 0;
        this.var_short_arr_a[6] = 0;
        this.var_short_arr_a[9] = 0;
        this.a(false);
    }

    public final int c() {
        return this.var_short_arr_a[2];
    }

    public final int d() {
        return ((byte[])((Object[][])((Object[])this.var_b_a.var_java_lang_Object_arr_arr_a[this.var_short_arr_a[0]][1])[this.var_short_arr_a[1]])[this.var_short_arr_a[2]][0])[0] & 0xFF;
    }

    public final boolean boolean_a() {
        return this.var_short_arr_a[7] != 0;
    }

    public final void a(boolean bl) {
        this.var_short_arr_a[8] = (short)(!bl ? 1 : 0);
    }

    public final void b(boolean bl) {
        this.var_short_arr_a[6] = (short)(bl ? 1 : 0);
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public final void void_a() {
        Object[] objectArray = (Object[])this.var_b_a.var_java_lang_Object_arr_arr_a[this.var_short_arr_a[0]][1];
        if (this.var_short_arr_a[1] >= objectArray.length) {
            return;
        }
        if (this.var_short_arr_a[2] >= (objectArray = (Object[][])objectArray[this.var_short_arr_a[1]]).length) {
            return;
        }
        if (this.var_short_arr_a[6] != 0 || this.var_short_arr_a[7] != 0) return;
        if (this.var_short_arr_a[4] >= (((byte[])objectArray[this.var_short_arr_a[2]][0])[1] & 0xFF)) {
            this.var_short_arr_a[4] = 0;
            if (this.var_short_arr_a[2] >= objectArray.length - 1) {
                this.var_short_arr_a[2] = 0;
                if (this.var_short_arr_a[8] != 1) return;
                this.var_short_arr_a[2] = (short)(objectArray.length - 1);
                this.var_short_arr_a[4] = (short)(((byte[])objectArray[this.var_short_arr_a[2]][0])[1] & 0xFF);
                this.var_short_arr_a[7] = 1;
                return;
            }
            this.var_short_arr_a[2] = (short)(this.var_short_arr_a[2] + 1);
            return;
        }
        this.var_short_arr_a[4] = (short)(this.var_short_arr_a[4] + 1);
    }

    public final void a(Graphics graphics, int n2, int n3) {
        if (this.var_short_arr_a[9] == 0) {
            this.var_b_a.a(graphics, n2, n3, this.var_javax_microedition_lcdui_Image_arr_a, (int)this.var_short_arr_a[0], (int)this.var_short_arr_a[1], (int)this.var_short_arr_a[2], (int)this.var_short_arr_a[5]);
        }
    }
}

