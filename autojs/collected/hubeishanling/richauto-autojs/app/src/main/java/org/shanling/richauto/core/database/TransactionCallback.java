package org.shanling.richauto.core.database;

public interface TransactionCallback {

    void handleEvent(Transaction transaction);

}
