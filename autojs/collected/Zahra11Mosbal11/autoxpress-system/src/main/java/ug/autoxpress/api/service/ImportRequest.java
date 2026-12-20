package ug.autoxpress.api.service;

import jakarta.validation.Valid;
import jakarta.validation.constraints.Digits;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.PositiveOrZero;
import ug.autoxpress.api.model.ProductType;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

/**
 * The JSON sent to POST /api/imports: one shipment with one or more product lines.
 * batchType is TIRE or SPARE_PART: every product in the batch must be of that type.
 */
public record ImportRequest(
        @NotBlank String batchRef,
        @NotNull ProductType batchType,
        @NotNull Long supplierId,
        LocalDate importDate,
        @PositiveOrZero @Digits(integer = 14, fraction = 0) BigDecimal shippingCost,
        @PositiveOrZero @Digits(integer = 14, fraction = 0) BigDecimal customsDuty,
        @NotEmpty @Valid List<Line> lines) {

    public record Line(
            @NotNull Long productId,
            @Min(1) int quantity,
            @NotNull @Positive @Digits(integer = 14, fraction = 0) BigDecimal unitCost,
            @NotNull @Positive @Digits(integer = 14, fraction = 0) BigDecimal resalePrice) { }
}
