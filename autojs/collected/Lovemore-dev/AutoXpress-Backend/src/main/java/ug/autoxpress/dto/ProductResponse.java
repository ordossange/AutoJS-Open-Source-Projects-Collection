package ug.autoxpress.dto;

import ug.autoxpress.model.Condition;
import ug.autoxpress.model.OriginCountry;
import ug.autoxpress.model.Product;
import ug.autoxpress.model.ProductType;

import java.math.BigDecimal;

public record ProductResponse(
        Long id,
        String sku,
        ProductType productType,
        String name,
        String brand,
        String specification,
        Condition condition,
        OriginCountry originCountry,
        BigDecimal unitCost,
        BigDecimal resalePrice,
        int quantityInStock,
        BigDecimal totalStockValue
) {
    public static ProductResponse from(Product product) {
        return new ProductResponse(
                product.getId(),
                product.getSku(),
                product.getProductType(),
                product.getName(),
                product.getBrand(),
                product.getSpecification(),
                product.getItemCondition(),
                product.getOriginCountry(),
                product.getUnitCost(),
                product.getResalePrice(),
                product.getQuantityInStock(),
                product.stockValueAtResale()
        );
    }
}
