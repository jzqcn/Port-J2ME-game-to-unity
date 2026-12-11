package com.xy;

public final class SmsSender {
    private static String messageText;
    private static String phoneNumber;
    private static int sendStatus;

    public static void SmsSender(String text, String phone) {
        sendStatus = -1;
        messageText = text;
        phoneNumber = phone;
    }

    public static void sendAsync() {
        sendStatus = 1;
    }

    public static int getSendStatus() {
        return sendStatus;
    }

    static void sendSync() {
        sendStatus = 1;
    }

    static {
        messageText = "";
        phoneNumber = "";
        sendStatus = -1;
    }
}