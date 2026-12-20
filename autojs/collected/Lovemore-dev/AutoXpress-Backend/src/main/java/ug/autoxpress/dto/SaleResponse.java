package ug.autoxpress.dto;

import ug.autoxpress.model.PaymentType;
import ug.autoxpress.model.Sale;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

public record SaleResponse(
        Long id,
        Long customerId,
        String customerName,
        PaymentType paymentType,
        BigDecimal subtotal,
        BigDecimal vatAmount,
        BigDecimal totalAmount,
        BigDecimal amountPaid,
        BigDecimal balance,
        LocalDate dueDate,
        LocalDateTime soldAt,
        List<ItemLine> items
) {
    public record ItemLine(String sku, String productName, int quantity, BigDecimal unitPrice, BigDecimal lineTotal) {
    }

    public static SaleResponse from(Sale sale) {
        List<ItemLine> lines = sale.getItems().stream()
                .map(i -> new ItemLine(
                        i.getProduct().getSku(),
                        i.getProduct().getName(),
                        i.getQuantity(),
                        i.getUnitPrice(),
                        i.lineTotal()
                ))
                .toList();

        return new SaleResponse(
                sale.getId(),
                sale.getCustomer().getId(),
                sale.getCustomer().getFullName(),
                sale.getPaymentType(),
                sale.getSubtotal(),
                sale.getVatAmount(),
                sale.getTotalAmount(),
                sale.getAmountPaid(),
                sale.balance(),
                sale.getDueDate(),
                sale.getSoldAt(),
                lines
        );
    }
}
