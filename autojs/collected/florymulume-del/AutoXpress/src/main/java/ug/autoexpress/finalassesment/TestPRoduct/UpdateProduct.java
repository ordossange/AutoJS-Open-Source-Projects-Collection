package ug.autoexpress.finalassesment.TestPRoduct;
import ug.autoexpress.finalassesment.dao.ProductDAO;
import ug.autoexpress.finalassesment.models.Product;

import java.math.BigDecimal;

public class UpdateProduct {

    public static void main(String[] args) {

        ProductDAO productDAO = new ProductDAO();

        Product updatedProduct = new Product(
                3,
                "OIL-009",
                "Engine Oil",
                "Lubricants",
                "5 litres premium engine oil",
                new BigDecimal("90000"),
                30,
                null
        );

        boolean result = productDAO.updateProduct(3, updatedProduct);

        if (result) {
            System.out.println("Product updated successfully!");
        } else {
            System.out.println("Product not found or update failed.");
        }
    }
}