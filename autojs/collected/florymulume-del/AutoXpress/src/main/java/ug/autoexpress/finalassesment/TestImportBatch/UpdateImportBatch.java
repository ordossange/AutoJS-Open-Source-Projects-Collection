package ug.autoexpress.finalassesment.TestImportBatch;

import ug.autoexpress.finalassesment.dao.ImportBatchDAO;
import ug.autoexpress.finalassesment.models.ImportBatch;

import java.math.BigDecimal;
import java.time.LocalDate;

public class UpdateImportBatch {

    public static void main(String[] args) {

        ImportBatchDAO batchDAO = new ImportBatchDAO();

        ImportBatch updatedBatch = new ImportBatch(
                1,
                1,
                LocalDate.now(),
                "Japan",
                new BigDecimal("5500000"),
                null
        );

        boolean result = batchDAO.updateImportBatch(1, updatedBatch);

        if (result) {
            System.out.println("Import batch updated successfully!");
        } else {
            System.out.println("Import batch not found or update failed.");
        }
    }
}