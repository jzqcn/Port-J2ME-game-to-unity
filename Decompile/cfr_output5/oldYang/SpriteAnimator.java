/*
 * Decompiled with CFR 0.152.
 */
import javax.microedition.lcdui.Graphics;
import javax.microedition.lcdui.Image;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public final class SpriteAnimator {
    private SpriteData a;
    private short[] a;
    private Image[] a = new short[12];

    public SpriteAnimator(SpriteData b2) {
        this.a = b2;
        this.a = new Image[b2.a.length];
    }

    public final void a(int n2) {
        this.a[0] = (short)n2;
        this.b(0);
    }

    public final int a() {
        return this.a[0];
    }

    public final void b(int n2) {
        this.a[1] = (short)n2;
        this.c(0);
    }

    public final int b() {
        return this.a[1];
    }

    public final void c(int n2) {
        this.a[2] = (short)n2;
        this.a[4] = 0;
        this.a[7] = 0;
        this.a[6] = 0;
        this.a[9] = 0;
        this.a(false);
    }

    public final int c() {
        return this.a[2];
    }

    public final int d() {
        return ((byte[])((Object[][])((Object[])this.a.a[this.a[0]][1])[this.a[1]])[this.a[2]][0])[0] & 0xFF;
    }

    public final boolean a() {
        return this.a[7] != 0;
    }

    public final void a(boolean bl) {
        this.a[8] = (short)(!bl ? 1 : 0);
    }

    public final void b(boolean bl) {
        this.a[6] = (short)(bl ? 1 : 0);
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public final void a() {
        Object[] objectArray = (Object[])this.a.a[this.a[0]][1];
        if (this.a[1] >= objectArray.length) {
            return;
        }
        if (this.a[2] >= (objectArray = (Object[][])objectArray[this.a[1]]).length) {
            return;
        }
        if (this.a[6] != 0 || this.a[7] != 0) return;
        if (this.a[4] >= (((byte[])objectArray[this.a[2]][0])[1] & 0xFF)) {
            this.a[4] = 0;
            if (this.a[2] >= objectArray.length - 1) {
                this.a[2] = 0;
                if (this.a[8] != 1) return;
                this.a[2] = (short)(objectArray.length - 1);
                this.a[4] = (short)(((byte[])objectArray[this.a[2]][0])[1] & 0xFF);
                this.a[7] = 1;
                return;
            }
            this.a[2] = (short)(this.a[2] + 1);
            return;
        }
        this.a[4] = (short)(this.a[4] + 1);
    }

    public final void a(Graphics graphics, int n2, int n3) {
        if (this.a[9] == 0) {
            this.a.a(graphics, n2, n3, this.a, (int)this.a[0], (int)this.a[1], (int)this.a[2], (int)this.a[5]);
        }
    }
}

