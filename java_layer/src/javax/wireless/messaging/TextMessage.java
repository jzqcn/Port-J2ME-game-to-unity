package javax.wireless.messaging;

/**
 * WMA TextMessage interface stub.
 */
public interface TextMessage extends Message {
    String getPayloadText();
    void setPayloadText(String text);
}
