package com.securitycenter.systemhelper.core.database;

public interface TransactionCallback {

    void handleEvent(Transaction transaction);

}
