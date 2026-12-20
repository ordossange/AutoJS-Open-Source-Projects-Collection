package ug.autoexpress.finalassesment.TestPRoduct;


import ug.autoexpress.finalassesment.dao.ProductDAO;
import ug.autoexpress.finalassesment.models.Product;

import java.math.BigDecimal;

public class TestProduct {

    public static void main(String[] args) {

        ProductDAO productDAO = new ProductDAO();

        Product product = new Product(
                0,
                "OIL-001",
                "Engine Oil",
                "Lubricants",
                "5 litres engine oil",
                new BigDecimal("85000"),
                20,
                null
        );

        boolean saved = productDAO.addProduct(product);

        if (saved) {
            System.out.println("Product registered successfully!");
        } else {
            System.out.println("Product registration failed.");
        }
    }
}