/*
 * Decompiled with CFR 0.152.
 */
import java.io.DataInputStream;

public final class av
extends bl {
    private int a = 0;

    public av() {
        super((byte)2);
    }

    protected final void a(DataInputStream dataInputStream) {
        this.a = dataInputStream.readByte();
    }

    public final int a(ak ak2, ak ak3) {
        if (this.a == 100) {
            return -14;
        }
        int n2 = ab.c(10000);
        int n3 = (ak3.m.s + this.a) * (110 - ak3.g());
        if (y.p.f.aa > 0) {
            n3 += n3 * y.p.f.aa / 100;
        }
        if (n2 < n3) {
            return -14;
        }
        return -16;
    }
}

