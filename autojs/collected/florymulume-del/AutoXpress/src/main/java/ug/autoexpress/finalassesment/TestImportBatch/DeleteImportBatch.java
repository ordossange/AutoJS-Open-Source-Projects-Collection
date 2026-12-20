package ug.autoexpress.finalassesment.TestImportBatch;

import ug.autoexpress.finalassesment.dao.ImportBatchDAO;

public class DeleteImportBatch {

    public static void main(String[] args) {

        ImportBatchDAO batchDAO = new ImportBatchDAO();

        int batchId = 1; // Replace with your test batch ID

        boolean result = batchDAO.deleteImportBatch(batchId);

        if (result) {
            System.out.println("Import batch deleted successfully!");
        } else {
            System.out.println("Import batch not found or deletion failed.");
        }
    }
}