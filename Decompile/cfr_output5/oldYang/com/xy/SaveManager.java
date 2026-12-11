/*
 * Decompiled with CFR 0.152.
 */
package com.xy;

import javax.microedition.rms.RecordStore;
import javax.microedition.rms.RecordStoreNotOpenException;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public final class SaveManager {
    private RecordStore a;
    private String a;
    private int a;

    public SaveManager(String string) {
        this.a = string;
    }

    public final int a() {
        try {
            this.a();
            this.a = this.a.getNumRecords();
        }
        catch (RecordStoreNotOpenException recordStoreNotOpenException) {
            RecordStoreNotOpenException recordStoreNotOpenException2 = recordStoreNotOpenException;
            recordStoreNotOpenException.printStackTrace();
        }
        finally {
            this.b();
        }
        return this.a;
    }

    public final byte[] a(int n2) {
        byte[] byArray;
        try {
            if (!this.a()) {
                return null;
            }
            byArray = this.a.getRecord(n2);
        }
        catch (RecordStoreNotOpenException recordStoreNotOpenException) {
            return null;
        }
        catch (Exception exception) {
            return null;
        }
        finally {
            this.b();
        }
        return byArray;
    }

    public final int a(byte[] byArray) {
        int n2 = -1;
        try {
            if (!this.a()) {
                return -1;
            }
            if (this.a.getSizeAvailable() >= byArray.length) {
                n2 = this.a.addRecord(byArray, 0, byArray.length);
            }
        }
        catch (RecordStoreNotOpenException recordStoreNotOpenException) {
            n2 = -1;
        }
        catch (Exception exception) {
            n2 = -1;
        }
        finally {
            this.b();
        }
        return n2;
    }

    public final boolean a(int n2, byte[] byArray) {
        if (!this.a()) {
            return false;
        }
        try {
            this.a.setRecord(n2, byArray, 0, byArray.length);
        }
        catch (Exception exception) {
            return false;
        }
        finally {
            this.b();
        }
        return true;
    }

    private boolean a() {
        if (this.a.length() > 32) {
            return false;
        }
        try {
            this.a = RecordStore.openRecordStore(this.a, true);
        }
        catch (Exception exception) {
            return false;
        }
        return true;
    }

    private boolean b() {
        if (this.a.length() > 32) {
            return false;
        }
        try {
            this.a.closeRecordStore();
            this.a = null;
        }
        catch (Exception exception) {
            return false;
        }
        return true;
    }
}

