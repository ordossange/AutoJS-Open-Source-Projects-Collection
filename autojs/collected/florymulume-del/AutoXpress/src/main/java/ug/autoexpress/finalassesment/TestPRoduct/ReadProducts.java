package ug.autoexpress.finalassesment.TestPRoduct;

import ug.autoexpress.finalassesment.dao.ProductDAO;
import ug.autoexpress.finalassesment.models.Product;

public class ReadProducts {

    public static void main(String[] args) {

        ProductDAO productDAO = new ProductDAO();

        for (Product product : productDAO.getAllProducts()) {

            System.out.println("----------------------");
            System.out.println("Product ID: " + product.getProductId());
            System.out.println("SKU: " + product.getSku());
            System.out.println("Name: " + product.getName());
            System.out.println("Category: " + product.getCategory());
            System.out.println("Description: " + product.getDescription());
            System.out.println("Unit Price: " + product.getUnitPrice());
            System.out.println("Quantity: " + product.getQuantity());
            System.out.println("Created At: " + product.getCreatedAt());
        }
    }
}