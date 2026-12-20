package ug.autoexpress.finalassesment.TestBatchItem;


import ug.autoexpress.finalassesment.dao.BatchItemDAO;
import ug.autoexpress.finalassesment.models.BatchItem;

import java.util.List;

public class ReadBatchItems {

    public static void main(String[] args) {

        BatchItemDAO batchItemDAO = new BatchItemDAO();

        List<BatchItem> items = batchItemDAO.getAllBatchItems();

        if (items.isEmpty()) {
            System.out.println("No batch items found.");
        } else {

            for (BatchItem item : items) {

                System.out.println("-------------------------");
                System.out.println("Batch Item ID: " + item.getBatchItemId());
                System.out.println("Batch ID: " + item.getBatchId());
                System.out.println("Product ID: " + item.getProductId());
                System.out.println("Quantity: " + item.getQuantity());
                System.out.println("Unit Cost: " + item.getUnitCost());
            }
        }
    }
}