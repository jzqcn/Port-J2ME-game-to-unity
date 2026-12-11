/*
 * Decompiled with CFR 0.152.
 */
package com.xy;

import com.xy.SmsSender;

final class SmsTask
implements Runnable {
    SmsTask() {
    }

    public final void run() {
        try {
            SmsSender.b();
            return;
        }
        catch (Exception exception) {
            Exception exception2 = exception;
            exception.printStackTrace();
            return;
        }
    }
}

