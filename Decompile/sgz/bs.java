/*
 * Decompiled with CFR 0.152.
 */
import javax.microedition.lcdui.Graphics;
import javax.microedition.lcdui.Image;

public final class bs
extends am {
    private int c = 0;
    private Image d = null;
    private int e = 0;
    private int f = 0;
    public int a = 0;
    private int g = 0;
    public int b = 0;
    private String h = null;

    public bs(String string, int n2) {
        super((byte)7);
        this.h = string;
        this.c = n2;
    }

    public bs(int n2, Image image) {
        super((byte)5);
        this.c = n2;
        this.d = image;
    }

    public final void a(Graphics graphics, int n2, int n3) {
        switch (this.A) {
            case 4: {
                return;
            }
            case 5: {
                if (this.d != null) {
                    ab.a(graphics, this.d, this.c, n2, n3, 33, true);
                    break;
                }
                graphics.setColor(0);
                graphics.drawString("" + this.c, n2, n3, 33);
                return;
            }
            case 7: {
                if (this.h == null) break;
                ab.a(graphics, 0, this.c, this.h, n2, n3, 33);
            }
        }
    }

    public final void a() {
        if (this.b()) {
            return;
        }
        this.a = this.a;
        this.e = this.e;
        this.B += this.e;
        this.C += this.a;
    }

    public final boolean b() {
        return this.a > 0 && this.C >= this.b || this.a < 0 && this.C <= this.b;
    }
}

