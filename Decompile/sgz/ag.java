/*
 * Decompiled with CFR 0.152.
 */
import game.a;
import javax.microedition.lcdui.Graphics;
import javax.microedition.lcdui.Image;

public abstract class ag
extends j {
    public static Image g = null;
    public int h = 4;
    public int i = 0;
    public int j = 0;
    protected int k = 1;
    private static int f = 16776624;
    public static int l = 2455690;
    public int m = f;
    public int n = l;
    public static final int[] o = new int[]{11570265, 15654798, 10457945, 4795141};
    private int[] p = o;

    public ag() {
        super(5);
    }

    public abstract boolean a(int var1, int var2);

    protected final void c(Graphics graphics) {
        this.b(graphics, this.c, this.d, this.i, this.j);
    }

    protected void b(Graphics graphics, int n2, int n3, int n4, int n5) {
        ag.a(graphics, this.p, n2, n3, n4, n5);
    }

    public static void a(Graphics graphics, int[] nArray, int n2, int n3, int n4, int n5) {
        if (nArray != null) {
            for (int i2 = 0; i2 < nArray.length; ++i2) {
                graphics.setColor(nArray[i2]);
                graphics.drawRect(n2 + i2, n3 + i2, n4 - i2 * 2 - 1, n5 - 2 * (i2 + 1) + 1);
            }
        }
        if (g == null) {
            return;
        }
        ab.a(graphics, g, 0, 0, g.getWidth(), g.getHeight(), 0, n2, n3, 20);
        ab.a(graphics, g, 0, 0, g.getWidth(), g.getHeight(), 2, n2 + n4, n3, 24);
    }

    public static void b(Graphics graphics, int[] nArray, int n2, int n3, int n4, int n5) {
        if (nArray != null) {
            for (int i2 = 0; i2 < nArray.length; ++i2) {
                graphics.setColor(nArray[i2]);
                graphics.drawRect(n2 + i2, n3 + i2, n4 - i2 * 2 - 1, n5 - 2 * (i2 + 1) + 1);
            }
        }
    }

    protected final void b(Graphics graphics, int n2, int n3) {
        graphics.setColor(this.n);
        graphics.fillRoundRect(n2, n3, this.i - 1, this.j - 1, 15, 15);
    }

    public final boolean c() {
        int bl2 = game.a.a();
        int n2 = game.a.c();
        boolean bl3 = this.a(bl2, n2);
        if (this.e && !bl3) {
            this.e();
        }
        return bl3;
    }

    public final int h() {
        return this.k;
    }

    static {
        int[] nArray = new int[]{0xFFFF00, 0xFFFF00, 0xFFFF00};
    }
}

