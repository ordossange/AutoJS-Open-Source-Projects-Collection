package com.autoxpor.modules.catalogue.service;

import com.autoxpor.common.util.JsonUtils;
import com.autoxpor.modules.catalogue.entity.Vehicle;
import com.autoxpor.modules.catalogue.vo.ManageVehicleVO;
import com.autoxpor.modules.catalogue.vo.VehicleCardVO;
import com.autoxpor.modules.catalogue.vo.VehicleDetailVO;

import java.time.format.DateTimeFormatter;
import java.util.List;

/**
 * Shared mapper Vehicle entity -> VO layers.
 * Public VOs intentionally exclude vin and dealer cost.
 */
public final class VehicleAssembler {

    private static final DateTimeFormatter TS = DateTimeFormatter.ISO_LOCAL_DATE_TIME;

    private VehicleAssembler() {
    }

    public static VehicleCardVO toCardVO(Vehicle v) {
        VehicleCardVO vo = new VehicleCardVO();
        fillCard(vo, v);
        return vo;
    }

    public static VehicleDetailVO toDetailVO(Vehicle v) {
        VehicleDetailVO vo = new VehicleDetailVO();
        fillCard(vo, v);
        vo.setInteriorColor(v.getInteriorColor());
        vo.setDescriptionEn(v.getDescriptionEn());
        vo.setDescriptionAr(v.getDescriptionAr());
        return vo;
    }

    public static ManageVehicleVO toManageVO(Vehicle v) {
        ManageVehicleVO vo = new ManageVehicleVO();
        vo.setId(v.getId());
        vo.setSupplierId(v.getSupplierId());
        vo.setMake(v.getMake());
        vo.setModel(v.getModel());
        vo.setYear(v.getYear());
        vo.setMileage(v.getMileage());
        vo.setVin(v.getVin());
        vo.setFuelType(v.getFuelType());
        vo.setTransmission(v.getTransmission());
        vo.setEngineCapacity(v.getEngineCapacity());
        vo.setColor(v.getColor());
        vo.setInteriorColor(v.getInteriorColor());
        vo.setDoors(v.getDoors());
        vo.setSteeringSide(v.getSteeringSide());
        vo.setQuantity(v.getQuantity());
        vo.setDealerPriceAed(v.getDealerPriceAed());
        vo.setPriceAed(v.getPriceAed());
        vo.setCurrency(v.getCurrency());
        vo.setStatus(v.getStatus());
        vo.setIsFeatured(v.getIsFeatured());
        vo.setPublishedAt(formatTs(v.getPublishedAt()));
        vo.setImages(images(v));
        vo.setDescriptionEn(v.getDescriptionEn());
        vo.setDescriptionAr(v.getDescriptionAr());
        return vo;
    }

    private static void fillCard(VehicleCardVO vo, Vehicle v) {
        vo.setId(v.getId());
        vo.setMake(v.getMake());
        vo.setModel(v.getModel());
        vo.setYear(v.getYear());
        vo.setMileage(v.getMileage());
        vo.setPriceAed(v.getPriceAed());
        vo.setCurrency(v.getCurrency());
        vo.setFuelType(v.getFuelType());
        vo.setTransmission(v.getTransmission());
        vo.setEngineCapacity(v.getEngineCapacity());
        vo.setColor(v.getColor());
        vo.setDoors(v.getDoors());
        vo.setSteeringSide(v.getSteeringSide());
        vo.setQuantity(v.getQuantity());
        vo.setStatus(v.getStatus());
        vo.setIsFeatured(v.getIsFeatured());
        vo.setPublishedAt(formatTs(v.getPublishedAt()));
        vo.setImages(images(v));
    }

    public static List<String> images(Vehicle v) {
        return JsonUtils.toStringList(v.getImages());
    }

    private static String formatTs(java.time.LocalDateTime dt) {
        return dt == null ? null : dt.format(TS);
    }
}
