package ug.autoexpress.finalassesment.TestSale;
import ug.autoexpress.finalassesment.dao.SaleDAO;

public class DeleteSale {

    public static void main(String[] args) {

        SaleDAO saleDAO = new SaleDAO();

        int saleId = 1; // Replace with your actual test sale ID

        boolean result = saleDAO.deleteSale(saleId);

        if (result) {
            System.out.println("Sale deleted successfully!");
        } else {
            System.out.println("Sale not found or deletion failed.");
        }
    }
}