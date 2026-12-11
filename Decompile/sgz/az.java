/*
 * Decompiled with CFR 0.152.
 */
import java.io.DataInputStream;

public final class az
extends bl {
    public byte a = 0;
    public byte b = 0;
    public byte c = 0;
    public byte d = 0;

    public az() {
        super((byte)6);
    }

    protected final void a(DataInputStream dataInputStream) {
        this.a = dataInputStream.readByte();
        this.b = dataInputStream.readByte();
        this.c = dataInputStream.readByte();
        this.d = dataInputStream.readByte();
    }

    public final int a(ak ak2, ak ak3) {
        return 0;
    }

    public final String a_() {
        StringBuffer stringBuffer = new StringBuffer();
        if (this.b != 0) {
            stringBuffer.append("\u653b\u51fb\u52a0\u6210:" + this.b);
        }
        if (this.c != 0) {
            stringBuffer.append(stringBuffer.length() == 0 ? "" : "\n");
            stringBuffer.append("\u9632\u5fa1\u52a0\u6210:" + this.c);
        }
        if (this.a != 0) {
            stringBuffer.append(stringBuffer.length() == 0 ? "" : "\n");
            stringBuffer.append("\u6355\u6349\u52a0\u6210:" + this.a);
        }
        if (this.d != 0) {
            stringBuffer.append(stringBuffer.length() == 0 ? "" : "\n");
            stringBuffer.append("\u901f\u5ea6\u52a0\u6210:" + this.d);
        }
        if (this.h != null && this.h.trim().length() > 0) {
            stringBuffer.append(stringBuffer.length() == 0 ? "" : "\n");
            stringBuffer.append(this.h);
        }
        return stringBuffer.toString();
    }
}

