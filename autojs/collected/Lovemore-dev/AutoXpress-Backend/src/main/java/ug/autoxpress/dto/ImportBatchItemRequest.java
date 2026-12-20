package ug.autoxpress.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.math.BigDecimal;

public record ImportBatchItemRequest(
        @NotBlank String sku,
        @Min(1) int quantityReceived,
        @NotNull BigDecimal unitCost,
        @NotNull BigDecimal resalePrice
) {
}
