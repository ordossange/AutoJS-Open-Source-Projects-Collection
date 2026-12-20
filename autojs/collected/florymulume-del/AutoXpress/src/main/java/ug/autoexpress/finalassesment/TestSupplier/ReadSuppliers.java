package ug.autoexpress.finalassesment.TestSupplier;
import ug.autoexpress.finalassesment.dao.SupplierDAO;
import ug.autoexpress.finalassesment.models.Supplier;

public class ReadSuppliers {

    public static void main(String[] args) {

        SupplierDAO supplierDAO = new SupplierDAO();

        for (Supplier supplier : supplierDAO.getAllSuppliers()) {

            System.out.println("----------------------");
            System.out.println("Supplier ID: " + supplier.getSupplierId());
            System.out.println("Supplier Name: " + supplier.getSupplierName());
            System.out.println("Country: " + supplier.getCountry());
            System.out.println("Phone: " + supplier.getPhone());
            System.out.println("Email: " + supplier.getEmail());
            System.out.println("Address: " + supplier.getAddress());
            System.out.println("Created At: " + supplier.getCreatedAt());
        }
    }
}