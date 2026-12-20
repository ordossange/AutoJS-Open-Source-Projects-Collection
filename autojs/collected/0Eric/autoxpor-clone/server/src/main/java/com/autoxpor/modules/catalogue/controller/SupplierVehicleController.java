package com.autoxpor.modules.catalogue.controller;

import com.autoxpor.common.PageResult;
import com.autoxpor.common.Result;
import com.autoxpor.modules.catalogue.dto.VehicleQuery;
import com.autoxpor.modules.catalogue.dto.VehicleSaveRequest;
import com.autoxpor.modules.catalogue.service.VehicleManageService;
import com.autoxpor.modules.catalogue.vo.ManageVehicleVO;
import com.autoxpor.security.RequireRole;
import com.autoxpor.security.Roles;
import com.autoxpor.security.SecurityUtils;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * Supplier vehicle CRUD + submit-for-review. Row-level scoping by supplier id.
 */
@Tag(name = "Supplier vehicles", description = "Supplier creates/edits own vehicles")
@RestController
@RequestMapping("/api/v1/suppliers/vehicles")
@RequiredArgsConstructor
public class SupplierVehicleController {

    private final VehicleManageService vehicleManageService;

    @Operation(summary = "Create vehicle draft")
    @PostMapping
    @RequireRole({Roles.SUPPLIER})
    public Result<ManageVehicleVO> create(@Valid @RequestBody VehicleSaveRequest request) {
        Long uid = SecurityUtils.requireUserId();
        return Result.ok(vehicleManageService.create(uid, request));
    }

    @Operation(summary = "List my vehicles")
    @GetMapping
    @RequireRole({Roles.SUPPLIER})
    public Result<PageResult<ManageVehicleVO>> list(VehicleQuery query) {
        Long uid = SecurityUtils.requireUserId();
        return Result.ok(vehicleManageService.pageSupplierVehicles(uid, query));
    }

    @Operation(summary = "Get my vehicle detail")
    @GetMapping("/{id}")
    @RequireRole({Roles.SUPPLIER})
    public Result<ManageVehicleVO> get(@PathVariable Long id) {
        Long uid = SecurityUtils.requireUserId();
        return Result.ok(vehicleManageService.getSupplierVehicle(uid, id));
    }

    @Operation(summary = "Update my draft/rejected vehicle")
    @PutMapping("/{id}")
    @RequireRole({Roles.SUPPLIER})
    public Result<ManageVehicleVO> update(@PathVariable Long id, @Valid @RequestBody VehicleSaveRequest request) {
        Long uid = SecurityUtils.requireUserId();
        return Result.ok(vehicleManageService.update(uid, id, request));
    }

    @Operation(summary = "Delete my draft/rejected vehicle")
    @DeleteMapping("/{id}")
    @RequireRole({Roles.SUPPLIER})
    public Result<Void> delete(@PathVariable Long id) {
        Long uid = SecurityUtils.requireUserId();
        vehicleManageService.softDelete(uid, id);
        return Result.ok();
    }

    @Operation(summary = "Submit vehicle for review (draft -> pending_approval)")
    @PostMapping("/{id}/submit")
    @RequireRole({Roles.SUPPLIER})
    public Result<ManageVehicleVO> submit(@PathVariable Long id) {
        Long uid = SecurityUtils.requireUserId();
        return Result.ok(vehicleManageService.submitForReview(uid, id));
    }
}
