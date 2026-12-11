/*
 * Decompiled with CFR 0.152.
 */
import javax.microedition.lcdui.Graphics;

public final class ad
implements f {
    public short a = (short)-1;
    public g b = null;
    public short c = (short)-1;
    public g d = null;
    public short e = (short)-1;
    public g f = null;

    public final int a() {
        return ab.b;
    }

    public final void a(Graphics graphics, int n2, int n3, int n4, boolean bl2) {
        if (this.f == null) {
            return;
        }
        if (bl2) {
            graphics.setColor(16375177);
        } else {
            graphics.setColor(0);
        }
        graphics.drawString(this.f.b, n2 + n4 / 2, n3, 17);
    }
}

