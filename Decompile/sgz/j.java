/*
 * Decompiled with CFR 0.152.
 */
import game.a;
import java.util.Stack;
import javax.microedition.lcdui.Graphics;

public abstract class j {
    private static Stack f = new Stack();
    private int g = -1;
    public int a = 0;
    public int b = 0;
    public int c = 0;
    public int d = 0;
    public boolean e = true;

    public j(int n2) {
        this.g = n2;
    }

    public void a() {
        j.b(game.a.j);
        f.push(this);
        game.a.b();
    }

    public void b() {
        f.removeElement(this);
        j.b(game.a.j);
        game.a.a.flushGraphics();
    }

    public abstract boolean c();

    public abstract void a(Graphics var1, int var2, int var3);

    public final void a(Graphics graphics) {
        this.a(graphics, this.c, this.d);
    }

    public final void d() {
        this.a();
        while (true) {
            long l2 = System.currentTimeMillis();
            if (this.c()) break;
            l2 = Math.max(5L, 33L - (System.currentTimeMillis() - l2));
            ab.a(l2);
        }
        this.b();
    }

    public final void e() {
        this.a(game.a.j);
        game.a.a.flushGraphics();
    }

    public static void b(Graphics graphics) {
        if (f.isEmpty()) {
            return;
        }
        for (int i2 = f.size() - 1; i2 >= 0; --i2) {
            j j2;
            j j3 = (j)f.elementAt(i2);
            j3 = j3;
            if (!(j2.g == 3 || j3.g == 1 || j3.g == 4 || j3.g == 2)) continue;
            while (i2 < f.size()) {
                j3 = (j)f.elementAt(i2);
                if (j3.e) {
                    j3.a(graphics);
                }
                ++i2;
            }
            return;
        }
    }

    public static void a(Graphics graphics, int n2, int n3, int n4, int n5) {
        switch (n2) {
            case 1: 
            case 2: {
                graphics.drawImage(ba.k, n3, n4, n5);
                return;
            }
            case 4: {
                graphics.drawImage(ba.n, n3, n4, n5);
                return;
            }
            case 3: {
                graphics.drawImage(ba.m, n3, n4, n5);
                return;
            }
            case 5: {
                graphics.drawImage(ba.l, n3, n4, n5);
            }
        }
    }

    public static j f() {
        if (f.isEmpty()) {
            return null;
        }
        return (j)f.peek();
    }

    public final void g() {
        this.a = 0;
        this.b = 0;
    }
}

