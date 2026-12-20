package ug.autoxpress.api.service;

import jakarta.validation.constraints.Digits;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;

import java.math.BigDecimal;
import java.time.LocalDate;

/**
 * The JSON sent to POST /api/clinic-jobs: one completed service AND how the customer pays for it.
 * The payment is always the full amount (quantity x unitFee), so only the method and reference are sent.
 */
public record ClinicJobRequest(
        @NotNull Long customerId,
        @NotBlank @Size(max = 15) String vehicleReg,
        LocalDate jobDate,
        @NotBlank @Size(max = 100) String serviceDescription,
        @Min(1) int quantity,
        @NotNull @Positive @Digits(integer = 14, fraction = 0) BigDecimal unitFee,
        @NotNull @Pattern(regexp = "CASH|MOBILE_MONEY|BANK_TRANSFER") String paymentMethod,
        String paymentReference) {
}
