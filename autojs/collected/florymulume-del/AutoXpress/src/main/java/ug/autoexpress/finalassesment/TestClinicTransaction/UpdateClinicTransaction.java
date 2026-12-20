package ug.autoexpress.finalassesment.TestClinicTransaction;

import ug.autoexpress.finalassesment.dao.ClinicTransactionDAO;
import ug.autoexpress.finalassesment.models.ClinicTransaction;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public class UpdateClinicTransaction {

    public static void main(String[] args) {

        ClinicTransactionDAO transactionDAO = new ClinicTransactionDAO();

        ClinicTransaction updatedTransaction = new ClinicTransaction(
                1,
                3,
                1,
                LocalDateTime.now(),
                3,
                new BigDecimal("150000")
        );

        boolean result = transactionDAO.updateTransaction(1, updatedTransaction);

        if (result) {
            System.out.println("Clinic transaction updated successfully!");
        } else {
            System.out.println("Clinic transaction not found or update failed.");
        }
    }
}