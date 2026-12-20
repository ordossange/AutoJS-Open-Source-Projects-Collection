package ug.autoexpress.finalassesment.TestSaleItem;
import ug.autoexpress.finalassesment.dao.SaleItemDAO;
import ug.autoexpress.finalassesment.models.SaleItem;

import java.util.List;

public class ReadSaleItems {

    public static void main(String[] args) {

        SaleItemDAO saleItemDAO = new SaleItemDAO();

        List<SaleItem> items = saleItemDAO.getAllSaleItems();

        if (items.isEmpty()) {

            System.out.println("No sale items found.");

        } else {

            for (SaleItem item : items) {

                System.out.println("-------------------------");
                System.out.println("Sale Item ID: " + item.getSaleItemId());
                System.out.println("Sale ID: " + item.getSaleId());
                System.out.println("Product ID: " + item.getProductId());
                System.out.println("Quantity: " + item.getQuantity());
                System.out.println("Unit Price: " + item.getUnitPrice());
            }
        }
    }
}