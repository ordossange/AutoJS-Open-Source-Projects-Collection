package ug.autoexpress.finalassesment.TestPayment;
import ug.autoexpress.finalassesment.dao.PaymentDAO;
import ug.autoexpress.finalassesment.models.Payment;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public class UpdatePayment {

    public static void main(String[] args) {

        PaymentDAO paymentDAO = new PaymentDAO();

        Payment updatedPayment = new Payment(
                1,
                1,
                new BigDecimal("300000.00"),
                LocalDateTime.now(),
                "Cash"
        );

        boolean result = paymentDAO.updatePayment(1, updatedPayment);

        if (result) {
            System.out.println("Payment updated successfully!");
        } else {
            System.out.println("Payment not found or update failed.");
        }
    }
}