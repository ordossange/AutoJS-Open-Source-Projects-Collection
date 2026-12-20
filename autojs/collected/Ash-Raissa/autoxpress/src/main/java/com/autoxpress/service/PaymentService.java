
package com.autoxpress.service;

import com.autoxpress.entity.Payment;
import com.autoxpress.entity.Sale;
import com.autoxpress.entity.PaymentStatus;

import com.autoxpress.exception.ResourceNotFoundException;
import com.autoxpress.exception.BadRequestException;

import com.autoxpress.repository.PaymentRepository;
import com.autoxpress.repository.SaleRepository;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Service
public class PaymentService {

    private final PaymentRepository paymentRepository;
    private final SaleRepository saleRepository;

    public PaymentService(
            PaymentRepository paymentRepository,
            SaleRepository saleRepository) {

        this.paymentRepository = paymentRepository;
        this.saleRepository = saleRepository;
    }

    // Create payment
    @Transactional
    public Payment createPayment(Payment payment) {

        if (payment.getSale() == null ||
                payment.getSale().getSaleId() == null) {

            throw new BadRequestException("Sale ID is required");
        }

        Integer saleId = payment.getSale().getSaleId();

        Sale sale = saleRepository.findById(saleId)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Sale not found with ID: " + saleId));

        BigDecimal amountPaid = payment.getAmountPaid();

        if (amountPaid == null ||
                amountPaid.compareTo(BigDecimal.ZERO) <= 0) {

            throw new BadRequestException(
                    "Payment amount must be greater than zero");
        }

        if (sale.getTotalAmount() == null) {
            throw new BadRequestException(
                    "Sale total amount cannot be null");
        }

        List<Payment> existingPayments =
                paymentRepository.findBySale_SaleId(sale.getSaleId());

        BigDecimal totalPaid = existingPayments.stream()
                .map(Payment::getAmountPaid)
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        BigDecimal balance = sale.getTotalAmount().subtract(totalPaid);

        if (amountPaid.compareTo(balance) > 0) {
            throw new BadRequestException(
                    "Payment exceeds outstanding balance");
        }

        payment.setSale(sale);

        if (payment.getPaymentDate() == null) {
            payment.setPaymentDate(LocalDateTime.now());
        }

        Payment savedPayment = paymentRepository.save(payment);

        BigDecimal newTotalPaid = totalPaid.add(amountPaid);

        if (newTotalPaid.compareTo(BigDecimal.ZERO) == 0) {
            sale.setPaymentStatus(PaymentStatus.UNPAID);

        } else if (newTotalPaid.compareTo(sale.getTotalAmount()) == 0) {
            sale.setPaymentStatus(PaymentStatus.PAID);

        } else {
            sale.setPaymentStatus(PaymentStatus.PARTIALLY_PAID);
        }

        saleRepository.save(sale);

        return savedPayment;
    }

    // Get all payments
    public List<Payment> getAllPayments() {
        return paymentRepository.findAll();
    }

    // Get payment by ID
    public Payment getPaymentById(Integer id) {
        return paymentRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Payment not found with ID: " + id));
    }

    // Get payments by sale ID
    public List<Payment> getPaymentsBySaleId(Integer saleId) {

        if (!saleRepository.existsById(saleId)) {
            throw new ResourceNotFoundException(
                    "Sale not found with ID: " + saleId);
        }

        return paymentRepository.findBySale_SaleId(saleId);
    }
}
