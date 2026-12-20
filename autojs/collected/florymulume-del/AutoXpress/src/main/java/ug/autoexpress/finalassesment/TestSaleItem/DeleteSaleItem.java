package ug.autoexpress.finalassesment.TestSaleItem;
import ug.autoexpress.finalassesment.dao.SaleItemDAO;

public class DeleteSaleItem {

    public static void main(String[] args) {

        SaleItemDAO saleItemDAO = new SaleItemDAO();

        int saleItemId = 1; // Replace with your actual test ID

        boolean result = saleItemDAO.deleteSaleItem(saleItemId);

        if (result) {
            System.out.println("Sale item deleted successfully!");
        } else {
            System.out.println("Sale item not found or deletion failed.");
        }
    }
}