package ug.autoexpress.finalassesment.TestClinicTransaction;


import ug.autoexpress.finalassesment.dao.ClinicTransactionDAO;
import ug.autoexpress.finalassesment.models.ClinicTransaction;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public class TestClinicTransaction {

    public static void main(String[] args) {

        ClinicTransactionDAO transactionDAO =
                new ClinicTransactionDAO();

        ClinicTransaction transaction = new ClinicTransaction(
                0,
                3,
                1,
                LocalDateTime.now(),
                2,
                new BigDecimal("100000")
        );

        boolean saved = transactionDAO.addTransaction(transaction);

        if (saved) {
            System.out.println("Clinic transaction registered successfully!");
        } else {
            System.out.println("Failed to register clinic transaction.");
        }
    }
}