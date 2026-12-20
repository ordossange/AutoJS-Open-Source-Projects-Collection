package ug.autoexpress.finalassesment.TestPayment;
import ug.autoexpress.finalassesment.dao.PaymentDAO;
import ug.autoexpress.finalassesment.models.Payment;

import java.util.List;

public class ReadPayments {

    public static void main(String[] args) {

        PaymentDAO paymentDAO = new PaymentDAO();

        List<Payment> payments = paymentDAO.getAllPayments();

        if (payments.isEmpty()) {

            System.out.println("No payments found.");

        } else {

            for (Payment payment : payments) {

                System.out.println("-------------------------");
                System.out.println("Payment ID: " + payment.getPaymentId());
                System.out.println("Sale ID: " + payment.getSaleId());
                System.out.println("Amount Paid: " + payment.getAmountPaid());
                System.out.println("Payment Date: " + payment.getPaymentDate());
                System.out.println("Payment Method: " + payment.getPaymentMethod());
            }
        }
    }
}