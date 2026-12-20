package com.autoxpor.modules.catalogue.dto;

import com.autoxpor.common.PageQuery;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * Public catalogue filtering query (all optional).
 */
@Data
@EqualsAndHashCode(callSuper = true)
public class VehicleQuery extends PageQuery {

    private String make;
    private String model;
    private Integer minYear;
    private Integer maxYear;
    private Integer minMileage;
    private Integer maxMileage;
    private Long minPriceAed;
    private Long maxPriceAed;
    private String fuelType;
    private String transmission;
    private Boolean featuredOnly;
    /** default filters only published vehicles; admins may override. */
    private String status;
    /** price_asc | price_desc | mileage_asc | mileage_desc | newest */
    private String sortBy;
}
