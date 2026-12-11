package javax.wireless.messaging;

/**
 * WMA BinaryMessage interface stub.
 */
public interface BinaryMessage extends Message {
    byte[] getPayloadData();
    void setPayloadData(byte[] data);
}
