/*
 * Decompiled with CFR 0.152.
 */
public final class bp {
    private b a = null;
    private int b = 0;

    public final void a(Object object) {
        if (object == null) {
            return;
        }
        object = new b(this, object);
        if (object != null) {
            Object object2;
            Object object3 = this;
            if (((bp)object3).a == null) {
                object2 = null;
            } else {
                object3 = ((bp)object3).a;
                while (((b)object3).b != null) {
                    object3 = ((b)object3).b;
                }
                object2 = object3 = object3;
            }
            if (object2 == null) {
                this.a = object;
            } else {
                ((b)object3).b = object;
            }
            ++this.b;
        }
    }

    public final Object a(int n2) {
        Object object;
        if (n2 < 0 || ((bp)object2).a == null) {
            object = null;
        } else {
            Object object2 = ((bp)object2).a;
            while (object2 != null && n2 > 0) {
                object2 = ((b)object2).b;
                --n2;
            }
            object = object2 = object2;
        }
        if (object == null) {
            return null;
        }
        return ((b)object2).a;
    }

    public final int a() {
        return this.b;
    }

    public final boolean b(Object object) {
        if (object == null || ((bp)object2).a == null) {
            return false;
        }
        Object object2 = ((bp)object2).a;
        while (object2 != null) {
            if (((b)object2).a == object) {
                return true;
            }
            object2 = ((b)object2).b;
        }
        return false;
    }
}

