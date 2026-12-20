package ug.autoxpress.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import ug.autoxpress.model.Condition;
import ug.autoxpress.model.OriginCountry;
import ug.autoxpress.model.ProductType;

import java.math.BigDecimal;

public record CreateProductRequest(
        @NotBlank String sku,
        @NotNull ProductType productType,
        @NotBlank String name,
        String brand,
        String specification,
        @NotNull Condition condition,
        @NotNull OriginCountry originCountry,
        @NotNull BigDecimal unitCost,
        @NotNull BigDecimal resalePrice,
        @Min(0) int quantityInStock
) {
}
