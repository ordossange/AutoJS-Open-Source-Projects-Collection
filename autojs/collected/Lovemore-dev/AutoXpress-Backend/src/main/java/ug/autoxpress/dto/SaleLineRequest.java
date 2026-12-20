package ug.autoxpress.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;

public record SaleLineRequest(
        @NotBlank String sku,
        @Min(1) int quantity
) {
}
