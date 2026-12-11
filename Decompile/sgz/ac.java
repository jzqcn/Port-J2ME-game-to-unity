/*
 * Decompiled with CFR 0.152.
 */
final class ac {
    ak a;
    private bl b;
    private ak[] c;
    private final bx d;

    public ac(bx bx2, ak ak2, bl bl2, ak[] akArray) {
        this.d = bx2;
        this.a = null;
        this.b = null;
        this.c = null;
        this.a = ak2;
        this.b = bl2;
        this.c = akArray;
    }

    public final void a() {
        if (this.a == null || this.a.i()) {
            return;
        }
        if (this.c == null) {
            if (this.b == null) {
                this.a.a(1);
                this.a.d(1);
            }
            return;
        }
        if (bx.a(this.d, this.a)) {
            bx.c(this.d).d(3, 0);
            bx.c(this.d).d(0, -1);
            bx.a(this.d, bx.c(this.d));
        }
        if (!bx.d(this.d) && bx.a(this.d, this.a) && !this.a.r()) {
            bx.a(this.d, this.a.F + "\u4e0d\u53d7\u63a7\u5236.");
            this.d.e();
            ab.a(500L);
            bx.a(this.d, null);
            return;
        }
        if (this.b != null) {
            switch (this.b.f) {
                case 3: {
                    bx.a(this.d, this.a, this.c, (by)this.b);
                    return;
                }
                case 1: {
                    y.p.b(this.b, 1);
                }
            }
        }
    }
}

