/*
 * Decompiled with CFR 0.152.
 */
import javax.microedition.lcdui.Graphics;

public final class bf
extends n {
    private static int[] i = ag.o;
    public static final int a = ag.o.length;

    public bf() {
        super(5);
        this.e = a;
    }

    public final void a(Graphics graphics, int n2, int n3) {
        int n4 = n2;
        int n5 = n3;
        n3 = ((n)((Object)graphics2)).d;
        n2 = n5;
        int n6 = n4;
        Graphics graphics2 = graphics;
        n3 = n6 + n3 - 1;
        for (int i2 = 0; i2 < i.length; ++i2) {
            int n7 = n2 + i2;
            graphics2.setColor(i[i2]);
            graphics2.drawLine(n6, n7, n3, n7);
        }
    }

    public final void a(int n2, int n3) {
    }
}

