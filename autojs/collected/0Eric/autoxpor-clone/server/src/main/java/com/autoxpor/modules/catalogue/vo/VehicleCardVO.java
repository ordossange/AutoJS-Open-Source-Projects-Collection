package com.autoxpor.modules.catalogue.vo;

import lombok.Data;

import java.util.List;

/**
 * Vehicle card VO used in catalogue grids and featured lists.
 * VIN is never exposed here.
 */
@Data
public class VehicleCardVO {

    private Long id;
    private String make;
    private String model;
    private Integer year;
    private Integer mileage;
    private Long priceAed;
    private String currency;
    private String fuelType;
    private String transmission;
    private String engineCapacity;
    private String color;
    private Integer doors;
    private String steeringSide;
    private Integer quantity;
    private String status;
    private Boolean isFeatured;
    private String publishedAt;
    private List<String> images;
}
