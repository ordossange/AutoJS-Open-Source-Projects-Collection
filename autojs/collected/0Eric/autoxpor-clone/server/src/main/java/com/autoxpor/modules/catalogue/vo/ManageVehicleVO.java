package com.autoxpor.modules.catalogue.vo;

import lombok.Data;

import java.util.List;

/**
 * Internal (supplier / supply manager) vehicle view. VIN and cost are exposed
 * here only because these endpoints require supplier/manager roles.
 */
@Data
public class ManageVehicleVO {

    private Long id;
    private Long supplierId;
    private String make;
    private String model;
    private Integer year;
    private Integer mileage;
    private String vin;
    private String fuelType;
    private String transmission;
    private String engineCapacity;
    private String color;
    private String interiorColor;
    private Integer doors;
    private String steeringSide;
    private Integer quantity;
    private Long dealerPriceAed;
    private Long priceAed;
    private String currency;
    private String status;
    private Boolean isFeatured;
    private String publishedAt;
    private List<String> images;
    private String descriptionEn;
    private String descriptionAr;
    /** Latest review reason (when rejected). */
    private String reviewReason;
}
