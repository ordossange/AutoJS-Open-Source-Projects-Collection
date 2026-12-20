package com.autoxpor.modules.catalogue.vo;

import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * Vehicle detail VO. Includes localized descriptions; VIN stays hidden from
 * public (guests/customers) — it is only revealed in supplier/manage VOs.
 */
@Data
@EqualsAndHashCode(callSuper = true)
public class VehicleDetailVO extends VehicleCardVO {

    private String descriptionEn;
    private String descriptionAr;
    private String interiorColor;
    private Long dealerPriceAed;
}
