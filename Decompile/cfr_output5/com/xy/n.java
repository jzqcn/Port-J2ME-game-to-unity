/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.wireless.messaging.Message
 *  javax.wireless.messaging.MessageConnection
 *  javax.wireless.messaging.TextMessage
 */
package com.xy;

import com.xy.t;
import javax.microedition.io.Connector;
import javax.wireless.messaging.Message;
import javax.wireless.messaging.MessageConnection;
import javax.wireless.messaging.TextMessage;

public final class n {
    private static String var_java_lang_String_a;
    private static String b;
    private static int var_int_a;

    public static void a(String string, String string2) {
        var_int_a = -1;
        var_java_lang_String_a = string;
        b = string2;
    }

    public static void void_a() {
        new Thread(new t()).start();
    }

    public static int int_a() {
        return var_int_a;
    }

    static void b() {
        block4: {
            var_int_a = -1;
            try {
                String string = "sms://" + b;
                string = (MessageConnection)Connector.open(string);
                TextMessage textMessage = (TextMessage)string.newMessage("text");
                textMessage.setPayloadText(var_java_lang_String_a);
                string.send((Message)textMessage);
                if (string == null) break block4;
                try {
                    string.close();
                }
                catch (Exception exception) {
                    var_int_a = 0;
                    String cfr_ignored_0 = "a" + exception.getMessage();
                    return;
                }
            }
            catch (Exception exception) {
                Exception exception2 = exception;
                exception.printStackTrace();
                String cfr_ignored_1 = "b" + exception2.getMessage();
                var_int_a = 0;
                return;
            }
        }
        var_int_a = 1;
    }

    static {
        var_java_lang_String_a = "";
        b = "";
        var_int_a = -1;
    }
}

