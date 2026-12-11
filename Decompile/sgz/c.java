/*
 * Decompiled with CFR 0.152.
 */
import javax.microedition.lcdui.Graphics;

public final class c
implements f {
    public String a = null;
    private int b = 0;

    public c(String string) {
        this.a = string;
    }

    public final int a() {
        return ab.b;
    }

    public final void a(Graphics graphics, int n2, int n3, int n4, boolean bl2) {
        if (bl2) {
            graphics.setColor(16244593);
        } else {
            graphics.setColor(0xFFFFFF);
        }
        if (this.a != null) {
            int n5 = ab.a.stringWidth(this.a);
            n2 = n2 + n4 / 2 - n5 / 2;
            graphics.drawString(this.a, n2, n3, 20);
            if (bl2) {
                this.b = (this.b + 1) % 30;
                ba.a(graphics, this.b, n2 - 4, n3 + ab.b / 2, 10);
                ba.a(graphics, this.b, n2 + n5 + 4, n3 + ab.b / 2, 6);
            }
        }
    }
}

