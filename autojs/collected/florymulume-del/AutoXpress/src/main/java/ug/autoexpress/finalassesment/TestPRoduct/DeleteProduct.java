package ug.autoexpress.finalassesment.TestPRoduct;

import ug.autoexpress.finalassesment.dao.ProductDAO;

public class DeleteProduct {

    public static void main(String[] args) {

        ProductDAO productDAO = new ProductDAO();

        boolean result = productDAO.deleteProduct(1);

        if (result) {
            System.out.println("Product deleted successfully!");
        } else {
            System.out.println("Product not found or deletion failed.");
        }
    }
}