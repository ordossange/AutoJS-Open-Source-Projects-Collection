package ug.autoxpress.api.service;

import jakarta.validation.constraints.Digits;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Positive;

import java.math.BigDecimal;

/** The JSON sent to POST /api/sales/{id}/payments (a deposit or an instalment of a sale). */
public record PaymentRequest(
        @NotNull @Positive @Digits(integer = 14, fraction = 0) BigDecimal amount,
        @NotNull @Pattern(regexp = "CASH|MOBILE_MONEY|BANK_TRANSFER") String method,
        String reference) {
}
