package ug.autoexpress.finalassesment.TestSaleItem;
import ug.autoexpress.finalassesment.dao.SaleItemDAO;
import ug.autoexpress.finalassesment.models.SaleItem;

import java.math.BigDecimal;

public class TestSaleItem {

    public static void main(String[] args) {

        SaleItemDAO saleItemDAO = new SaleItemDAO();

        SaleItem item = new SaleItem(
                0,
                1,
                1,
                2,
                new BigDecimal("30000.00")
        );

        boolean result = saleItemDAO.addSaleItem(item);

        if (result) {
            System.out.println("Sale item registered successfully!");
        } else {
            System.out.println("Failed to register sale item.");
        }
    }
}