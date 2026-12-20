package ug.autoexpress.finalassesment.TestBatchItem;

import ug.autoexpress.finalassesment.dao.BatchItemDAO;
import ug.autoexpress.finalassesment.models.BatchItem;

import java.math.BigDecimal;

public class TestBatchItem {

    public static void main(String[] args) {

        BatchItemDAO batchItemDAO = new BatchItemDAO();

        BatchItem item = new BatchItem(
                0,
                5,
                2,
                50,
                new BigDecimal("30000.00")
        );

        boolean result = batchItemDAO.addBatchItem(item);

        if (result) {
            System.out.println("Batch item registered successfully!");
        } else {
            System.out.println("Failed to register batch item.");
        }
    }
}