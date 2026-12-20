package ug.autoexpress.finalassesment.TestSupplier;


import ug.autoexpress.finalassesment.dao.SupplierDAO;
import ug.autoexpress.finalassesment.models.Supplier;

public class TestSupplier {

    public static void main(String[] args) {

        SupplierDAO supplierDAO = new SupplierDAO();

        Supplier supplier = new Supplier(
                0,
                "Toyota Uganda",
                "Uganda",
                "0700123456",
                "info@toyota.co.ug",
                "Kampala, Uganda",
                null
        );

        boolean saved = supplierDAO.addSupplier(supplier);

        if (saved) {
            System.out.println("Supplier registered successfully!");
        } else {
            System.out.println("Supplier registration failed.");
        }
    }
}