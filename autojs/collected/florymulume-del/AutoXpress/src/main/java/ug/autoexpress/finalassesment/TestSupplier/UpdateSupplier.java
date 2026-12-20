package ug.autoexpress.finalassesment.TestSupplier;

import ug.autoexpress.finalassesment.dao.SupplierDAO;
import ug.autoexpress.finalassesment.models.Supplier;

public class UpdateSupplier {

    public static void main(String[] args) {

        SupplierDAO supplierDAO = new SupplierDAO();

        Supplier updatedSupplier = new Supplier(
                1,
                "Toyota china",
                "China",
                "0712345678",
                "info@toyota.co.china",
                "guangzhou, china",
                null
        );

        boolean result = supplierDAO.updateSupplier(1, updatedSupplier);

        if (result) {
            System.out.println("Supplier updated successfully!");
        } else {
            System.out.println("Supplier not found or update failed.");
        }
    }
}