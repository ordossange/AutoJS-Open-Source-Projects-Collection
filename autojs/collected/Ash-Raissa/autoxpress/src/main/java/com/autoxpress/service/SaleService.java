
package com.autoxpress.service;

import com.autoxpress.entity.Sale;
import com.autoxpress.entity.SaleItem;
import com.autoxpress.entity.Payment;
import com.autoxpress.entity.PaymentStatus;

import com.autoxpress.exception.ResourceNotFoundException;
import com.autoxpress.exception.BadRequestException;

import com.autoxpress.repository.SaleRepository;
import com.autoxpress.repository.SaleItemRepository;
import com.autoxpress.repository.PaymentRepository;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.List;

@Service
public class SaleService {

    private final SaleRepository saleRepository;
    private final SaleItemRepository saleItemRepository;
    private final PaymentRepository paymentRepository;

    public SaleService(
            SaleRepository saleRepository,
            SaleItemRepository saleItemRepository,
            PaymentRepository paymentRepository) {

        this.saleRepository = saleRepository;
        this.saleItemRepository = saleItemRepository;
        this.paymentRepository = paymentRepository;
    }

    // Save a new sale
    public Sale createSale(Sale sale) {
        sale.setTotalAmount(BigDecimal.ZERO);
        sale.setPaymentStatus(PaymentStatus.UNPAID);

        return saleRepository.save(sale);
    }

    // Get all sales
    public List<Sale> getAllSales() {
        return saleRepository.findAll();
    }

    // Get sale by ID
    public Sale getSaleById(Integer id) {
        return saleRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Sale not found with ID: " + id));
    }

    // Update sale
    public Sale updateSale(Integer id, Sale updatedSale) {

        Sale existingSale = getSaleById(id);

        existingSale.setCustomer(updatedSale.getCustomer());
        existingSale.setEmployee(updatedSale.getEmployee());
        existingSale.setSaleDate(updatedSale.getSaleDate());

        return saleRepository.save(existingSale);
    }

    // Recalculate sale total and payment status
    @Transactional
    public Sale recalculateSale(Integer saleId) {

        Sale sale = getSaleById(saleId);

        List<SaleItem> saleItems =
                saleItemRepository.findBySale_SaleId(saleId);

        BigDecimal totalAmount = saleItems.stream()
                .map(SaleItem::getSubtotal)
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        List<Payment> payments =
                paymentRepository.findBySale_SaleId(saleId);

        BigDecimal totalPaid = payments.stream()
                .map(Payment::getAmountPaid)
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        if (totalPaid.compareTo(totalAmount) > 0) {
            throw new BadRequestException(
                    "Sale total cannot be less than the amount already paid");
        }

        sale.setTotalAmount(totalAmount);

        if (totalPaid.compareTo(BigDecimal.ZERO) == 0) {
            sale.setPaymentStatus(PaymentStatus.UNPAID);

        } else if (totalPaid.compareTo(totalAmount) == 0) {
            sale.setPaymentStatus(PaymentStatus.PAID);

        } else {
            sale.setPaymentStatus(PaymentStatus.PARTIALLY_PAID);
        }

        return saleRepository.save(sale);
    }

    // Delete sale
    public void deleteSale(Integer id) {

        Sale sale = getSaleById(id);

        saleRepository.delete(sale);
    }
}
