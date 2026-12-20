package ug.autoexpress.finalassesment.TestImportBatch;

import ug.autoexpress.finalassesment.dao.ImportBatchDAO;
import ug.autoexpress.finalassesment.models.ImportBatch;

public class ReadImportBatches {

    public static void main(String[] args) {

        ImportBatchDAO batchDAO = new ImportBatchDAO();

        for (ImportBatch batch : batchDAO.getAllImportBatches()) {

            System.out.println("----------------------");
            System.out.println("Batch ID: " + batch.getBatchId());
            System.out.println("Supplier ID: " + batch.getSupplierId());
            System.out.println("Import Date: " + batch.getImportDate());
            System.out.println("Country of Origin: " + batch.getCountryOfOrigin());
            System.out.println("Total Cost: " + batch.getTotalCost());
            System.out.println("Created At: " + batch.getCreatedAt());
        }
    }
}