/*
 * Decompiled with CFR 0.152.
 */
import javax.microedition.lcdui.Graphics;

public final class bi
implements f {
    public as a = null;
    public int b = 0;

    public bi(as as2, int n2) {
        this.a = as2;
        this.b = n2;
    }

    public final int a() {
        return ab.b;
    }

    public final void a(Graphics graphics, int n2, int n3, int n4, boolean bl2) {
        if (this.a == null) {
            return;
        }
        if (bl2) {
            graphics.setColor(16375177);
        } else {
            graphics.setColor(0);
        }
        graphics.drawString(this.a.a.g, n2 + 4, n3, 20);
        graphics.drawString("" + this.b, n2 + n4 - 8, n3, 24);
    }
}

