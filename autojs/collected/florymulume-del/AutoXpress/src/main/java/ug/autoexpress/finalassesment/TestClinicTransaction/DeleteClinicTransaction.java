package ug.autoexpress.finalassesment.TestClinicTransaction;

import ug.autoexpress.finalassesment.dao.ClinicTransactionDAO;

public class DeleteClinicTransaction {

    public static void main(String[] args) {

        ClinicTransactionDAO transactionDAO = new ClinicTransactionDAO();

        boolean result = transactionDAO.deleteTransaction(1);

        if (result) {
            System.out.println("Clinic transaction deleted successfully!");
        } else {
            System.out.println("Clinic transaction not found or deletion failed.");
        }
    }
}