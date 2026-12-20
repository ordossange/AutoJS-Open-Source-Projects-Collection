package ug.autoexpress.finalassesment.TestImportBatch;

import ug.autoexpress.finalassesment.dao.ImportBatchDAO;
import ug.autoexpress.finalassesment.models.ImportBatch;

import java.math.BigDecimal;
import java.time.LocalDate;

public class TestImportBatch {

    public static void main(String[] args) {

        ImportBatchDAO batchDAO = new ImportBatchDAO();

        ImportBatch batch = new ImportBatch(
                0,
                1,
                LocalDate.now(),
                "Japan",
                new BigDecimal("5000000"),
                null
        );

        boolean saved = batchDAO.addImportBatch(batch);

        if (saved) {
            System.out.println("Import batch registered successfully!");
        } else {
            System.out.println("Import batch registration failed.");
        }
    }
}