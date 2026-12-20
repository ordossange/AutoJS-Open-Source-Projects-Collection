package com.autoxpor.modules.catalogue.entity;

import com.autoxpor.common.BaseEntity;
import com.autoxpor.common.handler.PgJsonbTypeHandler;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.time.LocalDateTime;

/**
 * vehicles - the product catalogue. Amounts are stored as integer cents
 * (minor units). images is a jsonb array of strings.
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName(value = "vehicles", autoResultMap = true)
public class Vehicle extends BaseEntity {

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

    private String descriptionEn;

    private String descriptionAr;

    /** Raw JSON object string (jsonb), optional. */
    @TableField(typeHandler = PgJsonbTypeHandler.class)
    private String descriptionFull;

    /** JSON array string of image urls/keys. */
    @TableField(typeHandler = PgJsonbTypeHandler.class)
    private String images;

    /** draft/pending_approval/published/reserved/sold/rejected */
    private String status;

    private Boolean isFeatured;

    private LocalDateTime publishedAt;

    private Integer version;
}
