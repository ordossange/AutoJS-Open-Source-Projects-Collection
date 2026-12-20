package com.autoxpor.modules.catalogue.controller;

import com.autoxpor.common.PageResult;
import com.autoxpor.common.Result;
import com.autoxpor.modules.catalogue.dto.VehicleQuery;
import com.autoxpor.modules.catalogue.service.CatalogueService;
import com.autoxpor.modules.catalogue.vo.BrandVO;
import com.autoxpor.modules.catalogue.vo.VehicleCardVO;
import com.autoxpor.modules.catalogue.vo.VehicleDetailVO;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

/**
 * Public catalogue endpoints (no authentication).
 */
@Tag(name = "Catalogue (public)", description = "Browse brands, featured and vehicles")
@RestController
@RequestMapping("/api/v1/catalogue")
@RequiredArgsConstructor
@Validated
public class CatalogueController {

    private final CatalogueService catalogueService;

    @Operation(summary = "Brand list with optional cascade models")
    @GetMapping("/brands")
    public Result<List<BrandVO>> brands(@RequestParam(defaultValue = "false") boolean withModels) {
        return Result.ok(catalogueService.listBrands(withModels));
    }

    @Operation(summary = "Featured vehicles (home page)")
    @GetMapping("/vehicles/featured")
    public Result<List<VehicleCardVO>> featured(@RequestParam(defaultValue = "8") int limit) {
        return Result.ok(catalogueService.listFeatured(limit));
    }

    @Operation(summary = "Paged vehicle search with filters")
    @GetMapping("/vehicles")
    public Result<PageResult<VehicleCardVO>> vehicles(VehicleQuery query) {
        return Result.ok(catalogueService.pageVehicles(query));
    }

    @Operation(summary = "Vehicle detail (VIN hidden)")
    @GetMapping("/vehicles/{id}")
    public Result<VehicleDetailVO> vehicle(@PathVariable Long id) {
        return Result.ok(catalogueService.getVehicleDetail(id));
    }
}
