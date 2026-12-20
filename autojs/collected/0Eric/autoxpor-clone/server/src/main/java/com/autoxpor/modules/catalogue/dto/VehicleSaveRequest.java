package com.autoxpor.modules.catalogue.dto;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Data;

import java.util.List;

/**
 * Supplier vehicle create/update payload.
 */
@Data
public class VehicleSaveRequest {

    @NotBlank(message = "make is required")
    @Size(max = 100)
    private String make;

    @NotBlank(message = "model is required")
    @Size(max = 100)
    private String model;

    @NotNull(message = "year is required")
    @Min(value = 1980, message = "year too old")
    @Max(value = 2100, message = "invalid year")
    private Integer year;

    @NotNull(message = "mileage is required")
    @Min(value = 0)
    private Integer mileage;

    @Size(max = 50, message = "vin too long")
    private String vin;

    @NotBlank(message = "fuelType is required")
    private String fuelType;

    @NotBlank(message = "transmission is required")
    private String transmission;

    private String engineCapacity;
    private String color;
    private String interiorColor;

    @Min(value = 1)
    @Max(value = 9)
    private Integer doors;

    private String steeringSide;

    @Min(value = 1)
    private Integer quantity;

    @NotNull(message = "priceAed is required")
    @Min(value = 0, message = "price cannot be negative")
    private Long priceAed;

    private Long dealerPriceAed;
    private String currency;

    private String descriptionEn;
    private String descriptionAr;

    private Boolean isFeatured;

    private List<String> images;
}
