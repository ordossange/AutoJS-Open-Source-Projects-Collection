package com.autoxpor.modules.catalogue.service;

import com.autoxpor.common.PageResult;
import com.autoxpor.modules.catalogue.dto.VehicleQuery;
import com.autoxpor.modules.catalogue.entity.Vehicle;
import com.autoxpor.modules.catalogue.vo.BrandVO;
import com.autoxpor.modules.catalogue.vo.VehicleCardVO;
import com.autoxpor.modules.catalogue.vo.VehicleDetailVO;

import java.util.List;

/**
 * Public catalogue queries (brands, featured, paged listing, detail).
 * All VOs are public-safe (VIN stripped).
 */
public interface CatalogueService {

    List<BrandVO> listBrands(boolean withModels);

    List<VehicleCardVO> listFeatured(int limit);

    PageResult<VehicleCardVO> pageVehicles(VehicleQuery query);

    VehicleDetailVO getVehicleDetail(Long id);

    /** Fetch a vehicle by id (used internally by other domains); must not be soft-deleted. */
    Vehicle getById(Long id);

    /** Public-safe map from entity to card VO. */
    VehicleCardVO toCardVO(Vehicle v);

    /** Public-safe map from entity to detail VO. */
    VehicleDetailVO toDetailVO(Vehicle v);
}
