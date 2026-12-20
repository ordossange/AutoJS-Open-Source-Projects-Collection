package com.autoxpor.modules.catalogue.controller;

import com.autoxpor.common.Result;
import com.autoxpor.modules.catalogue.service.FavoriteService;
import com.autoxpor.modules.catalogue.vo.VehicleCardVO;
import com.autoxpor.security.RequireRole;
import com.autoxpor.security.Roles;
import com.autoxpor.security.SecurityUtils;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.constraints.NotNull;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Map;

/**
 * Customer favorites (login required, customer role).
 */
@Tag(name = "Favorites", description = "My saved vehicles")
@RestController
@RequestMapping("/api/v1/customers/favorites")
@RequiredArgsConstructor
public class FavoriteController {

    private final FavoriteService favoriteService;

    @Operation(summary = "My favorite vehicles")
    @GetMapping
    @RequireRole({Roles.CUSTOMER})
    public Result<List<VehicleCardVO>> list() {
        Long uid = SecurityUtils.requireUserId();
        return Result.ok(favoriteService.listMine(uid));
    }

    @Operation(summary = "Ids of my favorite vehicles")
    @GetMapping("/ids")
    @RequireRole({Roles.CUSTOMER})
    public Result<List<Long>> ids() {
        Long uid = SecurityUtils.requireUserId();
        return Result.ok(favoriteService.myFavoriteVehicleIds(uid));
    }

    @Operation(summary = "Add vehicle to favorites (idempotent)")
    @PostMapping
    @RequireRole({Roles.CUSTOMER})
    public Result<Void> add(@RequestBody Map<String, @NotNull Long> body) {
        Long uid = SecurityUtils.requireUserId();
        Long vehicleId = body.get("vehicleId");
        if (vehicleId == null) {
            throw com.autoxpor.common.BizException.badRequest("vehicleId is required");
        }
        favoriteService.add(uid, vehicleId);
        return Result.ok();
    }

    @Operation(summary = "Remove vehicle from favorites")
    @DeleteMapping("/{vehicleId}")
    @RequireRole({Roles.CUSTOMER})
    public Result<Void> remove(@PathVariable Long vehicleId) {
        Long uid = SecurityUtils.requireUserId();
        favoriteService.remove(uid, vehicleId);
        return Result.ok();
    }
}
