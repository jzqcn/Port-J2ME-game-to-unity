/*
 * Decompiled with CFR 0.152.
 */
package com.xy;

import com.xy.n;

final class t
implements Runnable {
    t() {
    }

    public final void run() {
        try {
            n.b();
            return;
        }
        catch (Exception exception) {
            Exception exception2 = exception;
            exception.printStackTrace();
            return;
        }
    }
}

