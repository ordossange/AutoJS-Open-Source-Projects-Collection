package ug.autoexpress.finalassesment.TestSale;
import ug.autoexpress.finalassesment.dao.SaleDAO;
import ug.autoexpress.finalassesment.models.Sale;

import java.util.List;

public class ReadSales {

    public static void main(String[] args) {

        SaleDAO saleDAO = new SaleDAO();

        List<Sale> sales = saleDAO.getAllSales();

        if (sales.isEmpty()) {

            System.out.println("No sales found.");

        } else {

            for (Sale sale : sales) {

                System.out.println("-------------------------");
                System.out.println("Sale ID: " + sale.getSaleId());
                System.out.println("Customer ID: " + sale.getCustomerId());
                System.out.println("Sale Date: " + sale.getSaleDate());
                System.out.println("Total Amount: " + sale.getTotalAmount());
                System.out.println("Sale Type: " + sale.getSaleType());
            }
        }
    }
}