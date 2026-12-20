package ug.autoexpress.finalassesment.TestClinicTransaction;

import ug.autoexpress.finalassesment.dao.ClinicTransactionDAO;
import ug.autoexpress.finalassesment.models.ClinicTransaction;

public class ReadClinicTransaction {

    public static void main(String[] args) {

        ClinicTransactionDAO transactionDAO =
                new ClinicTransactionDAO();

        System.out.println("--- ALL CLINIC TRANSACTIONS ---");

        for (ClinicTransaction transaction :
                transactionDAO.getAllTransactions()) {

            System.out.println("Transaction ID: "
                    + transaction.getTransactionId());

            System.out.println("Customer ID: "
                    + transaction.getCustomerId());

            System.out.println("Service ID: "
                    + transaction.getServiceId());

            System.out.println("Service Date: "
                    + transaction.getServiceDate());

            System.out.println("Quantity: "
                    + transaction.getQuantity());

            System.out.println("Total Amount: UGX "
                    + transaction.getTotalAmount());

            System.out.println("-----------------------------");
        }
    }
}