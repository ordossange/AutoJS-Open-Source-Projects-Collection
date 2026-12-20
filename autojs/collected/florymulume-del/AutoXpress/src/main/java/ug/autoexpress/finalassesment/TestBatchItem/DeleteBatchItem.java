package ug.autoexpress.finalassesment.TestBatchItem;

import ug.autoexpress.finalassesment.dao.BatchItemDAO;

public class DeleteBatchItem {

    public static void main(String[] args) {

        BatchItemDAO batchItemDAO = new BatchItemDAO();

        int batchItemId = 1; // Replace with your actual test ID

        boolean result = batchItemDAO.deleteBatchItem(batchItemId);

        if (result) {
            System.out.println("Batch item deleted successfully!");
        } else {
            System.out.println("Batch item not found or deletion failed.");
        }
    }
}