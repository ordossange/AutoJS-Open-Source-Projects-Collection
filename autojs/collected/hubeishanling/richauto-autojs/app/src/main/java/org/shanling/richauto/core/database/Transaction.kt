package org.shanling.richauto.core.database

class Transaction(val database: Database) {

    fun end() {
        database.endTransaction()
    }

    fun succeed() {
        database.setTransactionSuccessful()
    }

}
