package com.xy;

import javax.microedition.rms.RecordStore;
import javax.microedition.rms.RecordStoreNotOpenException;

public final class SaveManager {
    private RecordStore recordStore;
    private String storeName;
    private int recordCount;

    public SaveManager(String storeName) {
        this.storeName = storeName;
    }

    public final int getRecordCount() {
        try {
            this.openStore();
            this.recordCount = this.recordStore.getNumRecords();
        } catch (RecordStoreNotOpenException e) {
            e.printStackTrace();
        }
        finally {
            this.closeStore();
        }
        return this.recordCount;
    }

    public final byte[] readRecord(int recordId) {
        byte[] data;
        try {
            if (!this.openStore()) {
                return null;
            }
            data = this.recordStore.getRecord(recordId);
        } catch (RecordStoreNotOpenException e) {
            e.printStackTrace();
            return null;
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        } finally {
            this.closeStore();
        }
        return data;
    }

    public final int addRecord(byte[] data) {
        int recordId = -1;
        try {
            if (!this.openStore()) {
                return -1;
            }
            if (this.recordStore.getSizeAvailable() >= data.length) {
                recordId = this.recordStore.addRecord(data, 0, data.length);
            }
        } catch (RecordStoreNotOpenException e) {
            recordId = -1;
        } catch (Exception e) {
            e.printStackTrace();
            recordId = -1;
        } finally {
            this.closeStore();
        }
        return recordId;
    }

    public final boolean updateRecord(int recordId, byte[] data) {
        if (!this.openStore()) {
            return false;
        }
        try {
            this.recordStore.setRecord(recordId, data, 0, data.length);
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        } finally {
            this.closeStore();
        }
        return true;
    }

    private boolean openStore() {
        if (this.storeName.length() > 32) {
            return false;
        }
        try {
            this.recordStore = RecordStore.openRecordStore(this.storeName, true);
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
        return true;
    }

    private boolean closeStore() {
        if (this.storeName.length() > 32) {
            return false;
        }
        try {
            this.recordStore.closeRecordStore();
            this.recordStore = null;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
        return true;
    }
}