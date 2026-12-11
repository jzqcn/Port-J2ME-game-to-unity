/*
 * Decompiled with CFR 0.152.
 */
package com.xy;

import javax.microedition.rms.RecordStore;
import javax.microedition.rms.RecordStoreNotOpenException;

public final class k {
    private RecordStore var_javax_microedition_rms_RecordStore_a;
    private String var_java_lang_String_a;
    private int var_int_a;

    public k(String string) {
        this.var_java_lang_String_a = string;
    }

    public final int int_a() {
        try {
            this.boolean_a();
            this.var_int_a = this.var_javax_microedition_rms_RecordStore_a.getNumRecords();
        }
        catch (RecordStoreNotOpenException recordStoreNotOpenException) {
            RecordStoreNotOpenException recordStoreNotOpenException2 = recordStoreNotOpenException;
            recordStoreNotOpenException.printStackTrace();
        }
        finally {
            this.b();
        }
        return this.var_int_a;
    }

    public final byte[] a(int n2) {
        byte[] byArray;
        try {
            if (!this.boolean_a()) {
                return null;
            }
            byArray = this.var_javax_microedition_rms_RecordStore_a.getRecord(n2);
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
            if (!this.boolean_a()) {
                return -1;
            }
            if (this.var_javax_microedition_rms_RecordStore_a.getSizeAvailable() >= byArray.length) {
                n2 = this.var_javax_microedition_rms_RecordStore_a.addRecord(byArray, 0, byArray.length);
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
        if (!this.boolean_a()) {
            return false;
        }
        try {
            this.var_javax_microedition_rms_RecordStore_a.setRecord(n2, byArray, 0, byArray.length);
        }
        catch (Exception exception) {
            return false;
        }
        finally {
            this.b();
        }
        return true;
    }

    private boolean boolean_a() {
        if (this.var_java_lang_String_a.length() > 32) {
            return false;
        }
        try {
            this.var_javax_microedition_rms_RecordStore_a = RecordStore.openRecordStore(this.var_java_lang_String_a, true);
        }
        catch (Exception exception) {
            return false;
        }
        return true;
    }

    private boolean b() {
        if (this.var_java_lang_String_a.length() > 32) {
            return false;
        }
        try {
            this.var_javax_microedition_rms_RecordStore_a.closeRecordStore();
            this.var_javax_microedition_rms_RecordStore_a = null;
        }
        catch (Exception exception) {
            return false;
        }
        return true;
    }
}

