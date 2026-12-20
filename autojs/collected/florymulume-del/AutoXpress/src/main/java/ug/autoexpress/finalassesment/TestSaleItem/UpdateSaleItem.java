package ug.autoexpress.finalassesment.TestSaleItem;
import ug.autoexpress.finalassesment.dao.SaleItemDAO;
import ug.autoexpress.finalassesment.models.SaleItem;

import java.math.BigDecimal;

public class UpdateSaleItem {

    public static void main(String[] args) {

        SaleItemDAO saleItemDAO = new SaleItemDAO();

        SaleItem updatedItem = new SaleItem(
                1,
                1,
                1,
                3,
                new BigDecimal("32000.00")
        );

        boolean result = saleItemDAO.updateSaleItem(1, updatedItem);

        if (result) {
            System.out.println("Sale item updated successfully!");
        } else {
            System.out.println("Sale item not found or update failed.");
        }
    }
}