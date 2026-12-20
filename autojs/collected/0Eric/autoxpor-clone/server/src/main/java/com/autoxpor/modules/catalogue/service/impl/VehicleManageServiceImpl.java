package com.autoxpor.modules.catalogue.service.impl;

import com.autoxpor.common.BizException;
import com.autoxpor.common.PageResult;
import com.autoxpor.common.util.JsonUtils;
import com.autoxpor.modules.catalogue.dto.VehicleQuery;
import com.autoxpor.modules.catalogue.dto.VehicleSaveRequest;
import com.autoxpor.modules.catalogue.entity.ListingApproval;
import com.autoxpor.modules.catalogue.entity.Vehicle;
import com.autoxpor.modules.catalogue.enums.VehicleStatus;
import com.autoxpor.modules.catalogue.mapper.ListingApprovalMapper;
import com.autoxpor.modules.catalogue.mapper.VehicleMapper;
import com.autoxpor.modules.catalogue.service.VehicleAssembler;
import com.autoxpor.modules.catalogue.service.VehicleManageService;
import com.autoxpor.modules.catalogue.vo.ManageVehicleVO;
import com.autoxpor.modules.catalogue.vo.VehicleApprovalVO;
import com.autoxpor.modules.user.entity.SupplierProfile;
import com.autoxpor.modules.user.mapper.SupplierProfileMapper;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.StringUtils;

import java.time.LocalDateTime;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/**
 * Supplier vehicle lifecycle + supply review workflow.
 */
@Service
@RequiredArgsConstructor
public class VehicleManageServiceImpl implements VehicleManageService {

    private static final String APPROVAL_PENDING = "pending";
    private static final String APPROVAL_APPROVED = "approved";
    private static final String APPROVAL_REJECTED = "rejected";

    private final VehicleMapper vehicleMapper;
    private final ListingApprovalMapper listingApprovalMapper;
    private final SupplierProfileMapper supplierProfileMapper;

    @Override
    @Transactional
    public ManageVehicleVO create(Long supplierId, VehicleSaveRequest request) {
        Vehicle vehicle = new Vehicle();
        vehicle.setSupplierId(supplierId);
        vehicle.setStatus(VehicleStatus.DRAFT.value());
        applyRequest(vehicle, request);
        vehicle.setIsFeatured(Boolean.TRUE.equals(request.getIsFeatured()));
        vehicleMapper.insert(vehicle);
        return VehicleAssembler.toManageVO(vehicle);
    }

    @Override
    @Transactional
    public ManageVehicleVO update(Long operatorId, Long vehicleId, VehicleSaveRequest request) {
        Vehicle vehicle = requireOwnedVehicle(operatorId, vehicleId);
        VehicleStatus current = VehicleStatus.from(vehicle.getStatus());
        if (current != VehicleStatus.DRAFT && current != VehicleStatus.REJECTED) {
            throw new BizException(40900, "Vehicle can only be edited while draft or rejected");
        }
        applyRequest(vehicle, request);
        vehicleMapper.updateById(vehicle);
        return VehicleAssembler.toManageVO(requireOwnedVehicle(operatorId, vehicleId));
    }

    @Override
    @Transactional
    public void softDelete(Long operatorId, Long vehicleId) {
        Vehicle vehicle = requireOwnedVehicle(operatorId, vehicleId);
        VehicleStatus current = VehicleStatus.from(vehicle.getStatus());
        if (current != VehicleStatus.DRAFT && current != VehicleStatus.REJECTED) {
            throw new BizException(40900, "Only draft/rejected vehicles can be deleted");
        }
        vehicleMapper.deleteById(vehicleId);
    }

    @Override
    @Transactional
    public ManageVehicleVO submitForReview(Long supplierId, Long vehicleId) {
        Vehicle vehicle = requireOwnedVehicle(supplierId, vehicleId);
        VehicleStatus current = VehicleStatus.from(vehicle.getStatus());
        current.assertCanTransitionTo(VehicleStatus.PENDING_APPROVAL);

        // prevent double pending approval
        Long pendingCount = listingApprovalMapper.selectCount(Wrappers.lambdaQuery(ListingApproval.class)
                .eq(ListingApproval::getVehicleId, vehicleId)
                .eq(ListingApproval::getStatus, APPROVAL_PENDING));
        if (pendingCount != null && pendingCount > 0) {
            throw BizException.conflict("Vehicle already pending review");
        }
        vehicle.setStatus(VehicleStatus.PENDING_APPROVAL.value());
        vehicleMapper.updateById(vehicle);

        ListingApproval approval = new ListingApproval();
        approval.setVehicleId(vehicleId);
        approval.setStatus(APPROVAL_PENDING);
        approval.setReason(null);
        listingApprovalMapper.insert(approval);
        return VehicleAssembler.toManageVO(requireOwnedVehicle(supplierId, vehicleId));
    }

    @Override
    public PageResult<ManageVehicleVO> pageSupplierVehicles(Long supplierId, VehicleQuery query) {
        long pageNum = query.safePageNum();
        long pageSize = query.safePageSize();
        LambdaQueryWrapper<Vehicle> qw = Wrappers.lambdaQuery(Vehicle.class)
                .eq(Vehicle::getSupplierId, supplierId)
                .eq(StringUtils.hasText(query.getStatus()), Vehicle::getStatus, query.getStatus())
                .like(StringUtils.hasText(query.getMake()), Vehicle::getMake, query.getMake())
                .orderByDesc(Vehicle::getId);
        IPage<Vehicle> page = vehicleMapper.selectPage(new Page<>(pageNum, pageSize), qw);
        List<ManageVehicleVO> records = page.getRecords().stream()
                .map(v -> withReviewReason(VehicleAssembler.toManageVO(v)))
                .toList();
        return new PageResult<>(page.getTotal(), page.getCurrent(), page.getSize(), records);
    }

    @Override
    public ManageVehicleVO getSupplierVehicle(Long supplierId, Long vehicleId) {
        Vehicle vehicle = requireOwnedVehicle(supplierId, vehicleId);
        return withReviewReason(VehicleAssembler.toManageVO(vehicle));
    }

    @Override
    public PageResult<VehicleApprovalVO> pageApprovals(String status, long pageNum, long pageSize) {
        LambdaQueryWrapper<ListingApproval> qw = Wrappers.lambdaQuery(ListingApproval.class)
                .eq(StringUtils.hasText(status), ListingApproval::getStatus, status)
                .orderByDesc(ListingApproval::getCreatedAt);
        IPage<ListingApproval> page = listingApprovalMapper.selectPage(new Page<>(pageNum, pageSize), qw);
        List<VehicleApprovalVO> records = page.getRecords().stream()
                .map(this::toApprovalVO)
                .toList();
        return new PageResult<>(page.getTotal(), page.getCurrent(), page.getSize(), records);
    }

    @Override
    @Transactional
    public ManageVehicleVO approve(Long managerId, Long vehicleId, String note) {
        Vehicle vehicle = requireVehicle(vehicleId);
        VehicleStatus.from(vehicle.getStatus()).assertCanTransitionTo(VehicleStatus.PUBLISHED);

        ListingApproval approval = latestPendingApproval(vehicleId, true);
        approval.setStatus(APPROVAL_APPROVED);
        approval.setReason(note);
        approval.setReviewedBy(managerId);
        approval.setReviewedAt(LocalDateTime.now());
        listingApprovalMapper.updateById(approval);

        vehicle.setStatus(VehicleStatus.PUBLISHED.value());
        vehicle.setPublishedAt(LocalDateTime.now());
        vehicleMapper.updateById(vehicle);
        return VehicleAssembler.toManageVO(requireVehicle(vehicleId));
    }

    @Override
    @Transactional
    public ManageVehicleVO reject(Long managerId, Long vehicleId, String reason) {
        if (!StringUtils.hasText(reason)) {
            throw BizException.badRequest("Rejection reason is required");
        }
        Vehicle vehicle = requireVehicle(vehicleId);
        VehicleStatus.from(vehicle.getStatus()).assertCanTransitionTo(VehicleStatus.REJECTED);

        ListingApproval approval = latestPendingApproval(vehicleId, true);
        approval.setStatus(APPROVAL_REJECTED);
        approval.setReason(reason);
        approval.setReviewedBy(managerId);
        approval.setReviewedAt(LocalDateTime.now());
        listingApprovalMapper.updateById(approval);

        vehicle.setStatus(VehicleStatus.REJECTED.value());
        vehicleMapper.updateById(vehicle);
        return withReviewReason(VehicleAssembler.toManageVO(requireVehicle(vehicleId)));
    }

    @Override
    public PageResult<ManageVehicleVO> pageAllVehicles(VehicleQuery query) {
        long pageNum = query.safePageNum();
        long pageSize = query.safePageSize();
        LambdaQueryWrapper<Vehicle> qw = Wrappers.lambdaQuery(Vehicle.class)
                .eq(StringUtils.hasText(query.getStatus()), Vehicle::getStatus, query.getStatus())
                .like(StringUtils.hasText(query.getMake()), Vehicle::getMake, query.getMake())
                .eq(StringUtils.hasText(query.getModel()), Vehicle::getModel, query.getModel())
                .orderByDesc(Vehicle::getId);
        IPage<Vehicle> page = vehicleMapper.selectPage(new Page<>(pageNum, pageSize), qw);
        List<ManageVehicleVO> records = page.getRecords().stream()
                .map(v -> withReviewReason(VehicleAssembler.toManageVO(v)))
                .toList();
        return new PageResult<>(page.getTotal(), page.getCurrent(), page.getSize(), records);
    }

    // ---- helpers ----

    private void applyRequest(Vehicle vehicle, VehicleSaveRequest r) {
        vehicle.setMake(r.getMake());
        vehicle.setModel(r.getModel());
        vehicle.setYear(r.getYear());
        vehicle.setMileage(r.getMileage());
        vehicle.setVin(r.getVin());
        vehicle.setFuelType(r.getFuelType());
        vehicle.setTransmission(r.getTransmission());
        vehicle.setEngineCapacity(r.getEngineCapacity());
        vehicle.setColor(r.getColor());
        vehicle.setInteriorColor(r.getInteriorColor());
        vehicle.setDoors(r.getDoors());
        vehicle.setSteeringSide(r.getSteeringSide());
        vehicle.setQuantity(r.getQuantity() == null ? 1 : r.getQuantity());
        vehicle.setDealerPriceAed(r.getDealerPriceAed() == null ? r.getPriceAed() : r.getDealerPriceAed());
        vehicle.setPriceAed(r.getPriceAed());
        vehicle.setCurrency(StringUtils.hasText(r.getCurrency()) ? r.getCurrency() : "AED");
        vehicle.setDescriptionEn(r.getDescriptionEn());
        vehicle.setDescriptionAr(r.getDescriptionAr());
        vehicle.setIsFeatured(Boolean.TRUE.equals(r.getIsFeatured()));
        vehicle.setImages(r.getImages() == null ? "[]" : JsonUtils.toJson(r.getImages()));
    }

    private Vehicle requireOwnedVehicle(Long supplierId, Long vehicleId) {
        Vehicle vehicle = requireVehicle(vehicleId);
        if (vehicle.getSupplierId() == null || !vehicle.getSupplierId().equals(supplierId)) {
            throw BizException.forbidden("Not your vehicle");
        }
        return vehicle;
    }

    private Vehicle requireVehicle(Long vehicleId) {
        Vehicle vehicle = vehicleId == null ? null : vehicleMapper.selectById(vehicleId);
        if (vehicle == null) {
            throw BizException.notFound("Vehicle not found");
        }
        return vehicle;
    }

    private ListingApproval latestPendingApproval(Long vehicleId, boolean requireExists) {
        ListingApproval approval = listingApprovalMapper.selectOne(Wrappers.lambdaQuery(ListingApproval.class)
                .eq(ListingApproval::getVehicleId, vehicleId)
                .eq(ListingApproval::getStatus, APPROVAL_PENDING)
                .orderByDesc(ListingApproval::getId)
                .last("LIMIT 1"));
        if (approval == null && requireExists) {
            throw BizException.conflict("No pending approval record for this vehicle");
        }
        return approval;
    }

    private ManageVehicleVO withReviewReason(ManageVehicleVO vo) {
        if (vo == null) {
            return null;
        }
        if (VehicleStatus.REJECTED.value().equals(vo.getStatus())) {
            ListingApproval last = listingApprovalMapper.selectOne(Wrappers.lambdaQuery(ListingApproval.class)
                    .eq(ListingApproval::getVehicleId, vo.getId())
                    .eq(ListingApproval::getStatus, APPROVAL_REJECTED)
                    .orderByDesc(ListingApproval::getId)
                    .last("LIMIT 1"));
            if (last != null) {
                vo.setReviewReason(last.getReason());
            }
        }
        return vo;
    }

    private VehicleApprovalVO toApprovalVO(ListingApproval approval) {
        VehicleApprovalVO vo = new VehicleApprovalVO();
        vo.setApprovalId(approval.getId());
        vo.setVehicleId(approval.getVehicleId());
        vo.setApprovalStatus(approval.getStatus());
        vo.setReason(approval.getReason());
        vo.setReviewedBy(approval.getReviewedBy());
        vo.setReviewedAt(approval.getReviewedAt());
        vo.setSubmittedAt(approval.getCreatedAt());

        Vehicle vehicle = vehicleMapper.selectById(approval.getVehicleId());
        if (vehicle != null) {
            vo.setMake(vehicle.getMake());
            vo.setModel(vehicle.getModel());
            vo.setYear(vehicle.getYear());
            vo.setMileage(vehicle.getMileage());
            vo.setVin(vehicle.getVin());
            vo.setFuelType(vehicle.getFuelType());
            vo.setTransmission(vehicle.getTransmission());
            vo.setPriceAed(vehicle.getPriceAed());
            vo.setDealerPriceAed(vehicle.getDealerPriceAed());
            vo.setCurrency(vehicle.getCurrency());
            vo.setStatus(vehicle.getStatus());
            vo.setQuantity(vehicle.getQuantity());
            vo.setImages(JsonUtils.toStringList(vehicle.getImages()));
            vo.setSupplierCompany(supplierCompanyName(vehicle.getSupplierId()));
        }
        return vo;
    }

    private String supplierCompanyName(Long supplierId) {
        if (supplierId == null) {
            return null;
        }
        SupplierProfile profile = supplierProfileMapper.selectOne(Wrappers.lambdaQuery(SupplierProfile.class)
                .eq(SupplierProfile::getUserId, supplierId)
                .last("LIMIT 1"));
        return profile == null ? null : profile.getCompanyName();
    }
}
