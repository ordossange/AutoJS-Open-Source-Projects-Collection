package com.autoxpor.modules.catalogue.vo;

import lombok.Data;

import java.time.LocalDateTime;
import java.util.List;

/**
 * Approval workbench item: listing_approval record + vehicle snapshot.
 * Internal endpoint only (supply_manager/admin), VIN is included.
 */
@Data
public class VehicleApprovalVO {

    private Long approvalId;
    private Long vehicleId;
    /** pending | approved | rejected */
    private String approvalStatus;
    private String reason;
    private Long reviewedBy;
    private LocalDateTime reviewedAt;
    private LocalDateTime submittedAt;

    private String make;
    private String model;
    private Integer year;
    private Integer mileage;
    private String vin;
    private String fuelType;
    private String transmission;
    private Long priceAed;
    private Long dealerPriceAed;
    private String currency;
    private String status;
    private Integer quantity;
    private List<String> images;
    private String supplierCompany;
}
