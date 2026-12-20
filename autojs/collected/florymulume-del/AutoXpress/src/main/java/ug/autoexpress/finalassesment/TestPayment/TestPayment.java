package ug.autoexpress.finalassesment.TestPayment;
import ug.autoexpress.finalassesment.dao.PaymentDAO;
import ug.autoexpress.finalassesment.models.Payment;

import java.math.BigDecimal;

public class TestPayment {

    public static void main(String[] args) {

        PaymentDAO paymentDAO = new PaymentDAO();

        Payment payment = new Payment(
                0,
                1,
                new BigDecimal("250000.00"),
                null,
                "Mobile Money"
        );

        boolean result = paymentDAO.addPayment(payment);

        if (result) {
            System.out.println("Payment registered successfully!");
        } else {
            System.out.println("Failed to register payment.");
        }
    }
}