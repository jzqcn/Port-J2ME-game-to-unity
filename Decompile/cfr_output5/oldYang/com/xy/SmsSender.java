/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.wireless.messaging.Message
 *  javax.wireless.messaging.MessageConnection
 *  javax.wireless.messaging.TextMessage
 */
package com.xy;

import com.xy.SmsTask;
import javax.microedition.io.Connector;
import javax.wireless.messaging.Message;
import javax.wireless.messaging.MessageConnection;
import javax.wireless.messaging.TextMessage;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public final class SmsSender {
    private static String a = "";
    private static String b = "";
    private static int a = -1;

    public static void a(String string, String string2) {
        a = -1;
        a = string;
        b = string2;
    }

    public static void a() {
        new Thread(new SmsTask()).start();
    }

    public static int a() {
        return a;
    }

    static void b() {
        block4: {
            a = -1;
            try {
                String string = "sms://" + b;
                string = (MessageConnection)Connector.open(string);
                TextMessage textMessage = (TextMessage)string.newMessage("text");
                textMessage.setPayloadText(a);
                string.send((Message)textMessage);
                if (string == null) break block4;
                try {
                    string.close();
                }
                catch (Exception exception) {
                    a = 0;
                    String cfr_ignored_0 = "a" + exception.getMessage();
                    return;
                }
            }
            catch (Exception exception) {
                Exception exception2 = exception;
                exception.printStackTrace();
                String cfr_ignored_1 = "b" + exception2.getMessage();
                a = 0;
                return;
            }
        }
        a = 1;
    }
}

