package ug.autoexpress.finalassesment.TestSale;
import ug.autoexpress.finalassesment.dao.SaleDAO;
import ug.autoexpress.finalassesment.models.Sale;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public class UpdateSale {

    public static void main(String[] args) {

        SaleDAO saleDAO = new SaleDAO();

        Sale updatedSale = new Sale(
                1,
                1,
                LocalDateTime.now(),
                new BigDecimal("300000.00"),
                "Retail"
        );

        boolean result = saleDAO.updateSale(1, updatedSale);

        if (result) {
            System.out.println("Sale updated successfully!");
        } else {
            System.out.println("Sale not found or update failed.");
        }
    }
}