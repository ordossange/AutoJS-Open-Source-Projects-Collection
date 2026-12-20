package ug.autoexpress.finalassesment.TestBatchItem;

import ug.autoexpress.finalassesment.dao.BatchItemDAO;
import ug.autoexpress.finalassesment.models.BatchItem;

import java.math.BigDecimal;

public class UpdateBatchItem {

    public static void main(String[] args) {

        BatchItemDAO batchItemDAO = new BatchItemDAO();

        BatchItem updatedItem = new BatchItem(
                1,
                1,
                1,
                60,
                new BigDecimal("32000.00")
        );

        boolean result = batchItemDAO.updateBatchItem(1, updatedItem);

        if (result) {
            System.out.println("Batch item updated successfully!");
        } else {
            System.out.println("Batch item not found or update failed.");
        }
    }
}