/*
 * Decompiled with CFR 0.152.
 */
import java.io.DataInputStream;
import java.io.DataOutputStream;
import javax.microedition.lcdui.Graphics;

public final class s
implements f {
    public int a = -1;
    public String b = null;
    public String c = null;
    public boolean d = false;

    public final void a(DataOutputStream dataOutputStream) {
        dataOutputStream.writeByte(this.a);
        dataOutputStream.writeBoolean(this.d);
        dataOutputStream.writeUTF(this.b == null ? "" : this.b);
        dataOutputStream.writeUTF(this.c == null ? "" : this.c);
    }

    public final int a() {
        return ab.b;
    }

    public final void a(Graphics graphics, int n2, int n3, int n4, boolean bl2) {
        if (bl2) {
            graphics.setColor(16375177);
        } else {
            graphics.setColor(0);
        }
        if (this.d) {
            graphics.drawString("[\u4e3b]" + this.b, n2 + n4 / 2, n3, 17);
            return;
        }
        graphics.drawString("[\u652f]" + this.b, n2 + n4 / 2, n3, 17);
    }

    public static s a(DataInputStream dataInputStream) {
        s s2 = new s();
        new s().a = dataInputStream.readByte();
        s2.d = dataInputStream.readBoolean();
        s2.b = dataInputStream.readUTF();
        s2.c = dataInputStream.readUTF();
        return s2;
    }
}

