package javax.wireless.messaging;

import java.io.IOException;

/**
 * WMA MessageConnection interface stub.
 */
public interface MessageConnection {
    Message newMessage(String type);
    Message newMessage(String type, String address);
    int numberOfSegments(Message msg);
    Message receive() throws IOException;
    void send(Message msg) throws IOException;
    void setMessageListener(MessageListener listener) throws IOException;
    void close() throws IOException;
}
