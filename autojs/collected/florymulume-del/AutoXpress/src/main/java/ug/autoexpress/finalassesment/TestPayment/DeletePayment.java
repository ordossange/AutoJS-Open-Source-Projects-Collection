package ug.autoexpress.finalassesment.TestPayment;
import ug.autoexpress.finalassesment.dao.PaymentDAO;

public class DeletePayment {

    public static void main(String[] args) {

        PaymentDAO paymentDAO = new PaymentDAO();

        int paymentId = 1; // Replace with your actual test payment ID

        boolean result = paymentDAO.deletePayment(paymentId);

        if (result) {
            System.out.println("Payment deleted successfully!");
        } else {
            System.out.println("Payment not found or deletion failed.");
        }
    }
}