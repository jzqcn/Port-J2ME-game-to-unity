package com.xy;

final class SmsTask
implements Runnable {
    SmsTask() {
    }

    public final void run() {
        try {
            SmsSender.sendSync();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}