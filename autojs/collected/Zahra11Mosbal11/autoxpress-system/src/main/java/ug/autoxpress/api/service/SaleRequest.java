package ug.autoxpress.api.service;

import jakarta.validation.Valid;
import jakarta.validation.constraints.Digits;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.PositiveOrZero;
import ug.autoxpress.api.model.PaymentType;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

/**
 * The JSON sent to POST /api/sales.
 * For a CASH sale the sale is paid in full automatically (amountPaid is ignored).
 * For a DEFERRED sale a dueDate is required and amountPaid is an optional deposit.
 */
public record SaleRequest(
        @NotNull Long customerId,
        @NotNull PaymentType paymentType,
        LocalDate dueDate,
        @PositiveOrZero @Digits(integer = 14, fraction = 0) BigDecimal amountPaid,
        @Pattern(regexp = "CASH|MOBILE_MONEY|BANK_TRANSFER") String paymentMethod,
        String reference,
        @NotEmpty @Valid List<Item> items) {

    public record Item(@NotNull Long productId, @Min(1) int quantity) { }
}
