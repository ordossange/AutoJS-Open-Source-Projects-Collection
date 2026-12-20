package com.autoxpor.modules.catalogue.controller;

import com.autoxpor.common.PageResult;
import com.autoxpor.common.Result;
import com.autoxpor.modules.catalogue.dto.VehicleQuery;
import com.autoxpor.modules.catalogue.service.VehicleManageService;
import com.autoxpor.modules.catalogue.vo.ManageVehicleVO;
import com.autoxpor.modules.catalogue.vo.VehicleApprovalVO;
import com.autoxpor.security.RequireRole;
import com.autoxpor.security.Roles;
import com.autoxpor.security.SecurityUtils;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

/**
 * Supply manager review workbench (vehicle approval).
 */
@Tag(name = "Supply review", description = "Approve/reject supplier vehicles")
@RestController
@RequestMapping("/api/v1/supply")
@RequiredArgsConstructor
public class SupplyApprovalController {

    private final VehicleManageService vehicleManageService;

    @Operation(summary = "Approval queue")
    @GetMapping("/approvals")
    @RequireRole({Roles.SUPPLY_MANAGER, Roles.ADMIN})
    public Result<PageResult<VehicleApprovalVO>> approvals(@RequestParam(required = false) String status,
                                                           @RequestParam(defaultValue = "1") long pageNum,
                                                           @RequestParam(defaultValue = "10") long pageSize) {
        return Result.ok(vehicleManageService.pageApprovals(status, pageNum, pageSize));
    }

    @Operation(summary = "Approve a pending vehicle (publishes it)")
    @PostMapping("/approvals/{vehicleId}/approve")
    @RequireRole({Roles.SUPPLY_MANAGER, Roles.ADMIN})
    public Result<ManageVehicleVO> approve(@PathVariable Long vehicleId,
                                           @RequestBody(required = false) Map<String, String> body) {
        Long uid = SecurityUtils.requireUserId();
        String note = body == null ? null : body.get("note");
        return Result.ok(vehicleManageService.approve(uid, vehicleId, note));
    }

    @Operation(summary = "Reject a pending vehicle (with reason)")
    @PostMapping("/approvals/{vehicleId}/reject")
    @RequireRole({Roles.SUPPLY_MANAGER, Roles.ADMIN})
    public Result<ManageVehicleVO> reject(@PathVariable Long vehicleId,
                                          @RequestBody(required = false) Map<String, String> body) {
        Long uid = SecurityUtils.requireUserId();
        String reason = body == null ? null : body.get("reason");
        return Result.ok(vehicleManageService.reject(uid, vehicleId, reason));
    }

    @Operation(summary = "All vehicles across suppliers (management view)")
    @GetMapping("/vehicles")
    @RequireRole({Roles.SUPPLY_MANAGER, Roles.ADMIN})
    public Result<PageResult<ManageVehicleVO>> vehicles(VehicleQuery query) {
        return Result.ok(vehicleManageService.pageAllVehicles(query));
    }
}
