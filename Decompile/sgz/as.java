/*
 * Decompiled with CFR 0.152.
 */
import javax.microedition.lcdui.Graphics;

public final class as
implements f {
    public bl a = null;
    public int b = 0;

    public as() {
    }

    public as(bl bl2, int n2) {
        this.a = bl2;
        this.b = n2;
    }

    public final int a() {
        return ab.b;
    }

    public final void a(Graphics graphics, int n2, int n3, int n4, boolean bl2) {
        if (bl2) {
            graphics.setColor(16375177);
        } else {
            graphics.setColor(0);
        }
        graphics.drawString(this.a.g, n2 + 4, n3, 20);
        graphics.drawString("" + this.b, n2 + n4 - 8, n3, 24);
    }
}

