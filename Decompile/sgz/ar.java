/*
 * Decompiled with CFR 0.152.
 */
import javax.microedition.lcdui.Graphics;
import javax.microedition.lcdui.Image;

public final class ar {
    public bj a = null;
    public String b = null;
    public Image c = null;
    public int d = 0;
    public int e = 0;
    public int f = 0;
    public int g = 0;
    public int h = 0;
    public int i = 0;
    public String j = "";
    public byte[] k = null;
    public int l = 0;
    public int m = 0;

    public ar(bj bj2) {
        this.a = bj2;
    }

    public final void a(Graphics graphics, int n2, int n3, int n4, int n5) {
        int n6;
        if (this.c == null) {
            return;
        }
        if ((n2 = ab.a(n2)) == 255 || n2 >= this.e) {
            return;
        }
        n3 = this.l;
        int n7 = this.h;
        int n8 = n2;
        ar ar2 = this;
        switch (n7) {
            case 0: {
                int n9 = n8;
                break;
            }
            case 5: {
                int n9 = n8 % ar2.l * ar2.m + n8 / ar2.l;
                break;
            }
            case 3: {
                int n9 = (ar2.m - n8 / ar2.l - 1) * ar2.l + (ar2.l - 1 - n8 % ar2.l);
                break;
            }
            case 6: {
                int n9 = n8 % ar2.l * ar2.m + (ar2.m - 1 - n8 / ar2.l);
                break;
            }
            case 2: {
                int n9 = n8 / ar2.l * ar2.l + (ar2.l - 1 - n8 % ar2.l);
                break;
            }
            case 7: {
                int n9 = (ar2.l - 1 - n8 % ar2.l) * ar2.m + (ar2.m - 1 - n8 / ar2.l);
                break;
            }
            case 1: {
                int n9 = (ar2.m - 1 - n8 / ar2.l) * ar2.l + n8 % ar2.l;
                break;
            }
            case 4: {
                int n9 = n8 % ar2.l * ar2.m + n8 / ar2.l;
                break;
            }
            default: {
                int n9 = n6 = n8;
            }
        }
        if (this.h == 5 || this.h == 6 || this.h == 7 || this.h == 4) {
            n3 = this.m;
        }
        n8 = n6 % n3 << 4;
        if (this.h == 2 || this.h == 6 || this.h == 7 || this.h == 3) {
            n8 -= 0;
        }
        n6 = n6 / n3 * this.g;
        n3 = this.f;
        n7 = this.g;
        ab.a(graphics, this.c, n8, n6, n3, n7, this.h, n4, n5, 36);
    }
}

