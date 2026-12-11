package javax.wireless.messaging;

/**
 * WMA (Wireless Messaging API) - Message interface stub.
 */
public interface Message {
    String getAddress();
    void setAddress(String addr);
    java.util.Date getTimestamp();
}
