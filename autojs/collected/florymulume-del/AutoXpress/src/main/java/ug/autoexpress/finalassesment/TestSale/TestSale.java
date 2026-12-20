package ug.autoexpress.finalassesment.TestSale;
import ug.autoexpress.finalassesment.dao.SaleDAO;
import ug.autoexpress.finalassesment.models.Sale;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public class TestSale {

    public static void main(String[] args) {

        SaleDAO saleDAO = new SaleDAO();

        Sale sale = new Sale(
                0,
                1,
                LocalDateTime.now(),
                new BigDecimal("250000.00"),
                "Retail"
        );

        boolean result = saleDAO.addSale(sale);

        if (result) {
            System.out.println("Sale registered successfully!");
        } else {
            System.out.println("Failed to register sale.");
        }
    }
}