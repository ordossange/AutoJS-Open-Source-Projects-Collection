package com.autoxpress.autoxpress.service;

import com.autoxpress.autoxpress.entity.Payment;
import com.autoxpress.autoxpress.entity.Sale;
import com.autoxpress.autoxpress.repository.PaymentRepository;
import com.autoxpress.autoxpress.repository.SaleRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.ArrayList;

@Service
@RequiredArgsConstructor
public class PaymentService {

    private final SaleRepository saleRepo;
    private final PaymentRepository paymentRepo;

    @Transactional
    public Payment recordPayment(Long saleId, BigDecimal amountPaid) {
        if (amountPaid == null || amountPaid.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("Payment amount must be greater than zero.");
        }

        Sale sale = saleRepo.findById(saleId)
                .orElseThrow(() -> new IllegalArgumentException("Sale not found with ID: " + saleId));

        BigDecimal outstanding = sale.getOutstandingBalance();
        if (amountPaid.compareTo(outstanding) > 0) {
            throw new IllegalArgumentException(
                    "Payment (" + amountPaid + " UGX) exceeds outstanding balance (" + outstanding + " UGX)!");
        }

        Payment payment = new Payment();
        payment.setAmountPaid(amountPaid);
        payment.setSale(sale);
        Payment savedPayment = paymentRepo.save(payment);

        if (sale.getPayments() == null) {
            sale.setPayments(new ArrayList<>());
        }
        sale.getPayments().add(savedPayment);

        BigDecimal newBalance = sale.getOutstandingBalance();
        if (newBalance.compareTo(BigDecimal.ZERO) <= 0) {
            sale.setStatus("PAID");
        } else {
            sale.setStatus("PARTIALLY_PAID");
        }
        saleRepo.save(sale);

        return savedPayment;
    }
}