package com.autoxpor.modules.catalogue.service;

import com.autoxpor.common.PageResult;
import com.autoxpor.modules.catalogue.dto.VehicleQuery;
import com.autoxpor.modules.catalogue.dto.VehicleSaveRequest;
import com.autoxpor.modules.catalogue.vo.ManageVehicleVO;
import com.autoxpor.modules.catalogue.vo.VehicleApprovalVO;

/**
 * Supplier-side vehicle management + supply-manager review workflow.
 * All state transitions go through the VehicleStatus state machine.
 */
public interface VehicleManageService {

    ManageVehicleVO create(Long supplierId, VehicleSaveRequest request);

    ManageVehicleVO update(Long operatorId, Long vehicleId, VehicleSaveRequest request);

    void softDelete(Long operatorId, Long vehicleId);

    ManageVehicleVO submitForReview(Long supplierId, Long vehicleId);

    PageResult<ManageVehicleVO> pageSupplierVehicles(Long supplierId, VehicleQuery query);

    ManageVehicleVO getSupplierVehicle(Long supplierId, Long vehicleId);

    PageResult<VehicleApprovalVO> pageApprovals(String status, long pageNum, long pageSize);

    ManageVehicleVO approve(Long managerId, Long vehicleId, String note);

    ManageVehicleVO reject(Long managerId, Long vehicleId, String reason);

    PageResult<ManageVehicleVO> pageAllVehicles(VehicleQuery query);
}
