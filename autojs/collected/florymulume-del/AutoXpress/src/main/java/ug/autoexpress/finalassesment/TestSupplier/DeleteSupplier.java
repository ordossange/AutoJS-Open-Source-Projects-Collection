package ug.autoexpress.finalassesment.TestSupplier;

import ug.autoexpress.finalassesment.dao.SupplierDAO;

public class DeleteSupplier {

    public static void main(String[] args) {

        SupplierDAO supplierDAO = new SupplierDAO();

        boolean result = supplierDAO.deleteSupplier(1);

        if (result) {
            System.out.println("Supplier deleted successfully!");
        } else {
            System.out.println("Supplier not found or deletion failed.");
        }
    }}
