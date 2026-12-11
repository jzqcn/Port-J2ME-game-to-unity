/*
 * Decompiled with CFR 0.152.
 */
import javax.microedition.lcdui.Graphics;

public final class be
implements f {
    public boolean a = false;
    public g b = null;

    public final int a() {
        return ab.b;
    }

    public final void a(Graphics graphics, int n2, int n3, int n4, boolean bl2) {
        if (bl2) {
            graphics.setColor(16375177);
        } else {
            graphics.setColor(0);
        }
        if (this.a) {
            graphics.drawString(this.b.a + ". " + this.b.b, n2 + n4 / 2, n3, 17);
            return;
        }
        graphics.drawString(this.b.a + ". ???", n2 + n4 / 2, n3, 17);
    }
}

