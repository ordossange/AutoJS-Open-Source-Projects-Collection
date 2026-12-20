package com.autoxpor.modules.catalogue.service.impl;

import com.autoxpor.common.BizException;
import com.autoxpor.common.PageResult;
import com.autoxpor.modules.catalogue.dto.VehicleQuery;
import com.autoxpor.modules.catalogue.entity.Brand;
import com.autoxpor.modules.catalogue.entity.CarModel;
import com.autoxpor.modules.catalogue.entity.Vehicle;
import com.autoxpor.modules.catalogue.enums.VehicleStatus;
import com.autoxpor.modules.catalogue.mapper.BrandMapper;
import com.autoxpor.modules.catalogue.mapper.CarModelMapper;
import com.autoxpor.modules.catalogue.mapper.VehicleMapper;
import com.autoxpor.modules.catalogue.service.CatalogueService;
import com.autoxpor.modules.catalogue.service.VehicleAssembler;
import com.autoxpor.modules.catalogue.vo.BrandVO;
import com.autoxpor.modules.catalogue.vo.VehicleCardVO;
import com.autoxpor.modules.catalogue.vo.VehicleDetailVO;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;

/**
 * Public catalogue service. Only public-safe vehicles are returned.
 */
@Service
@RequiredArgsConstructor
public class CatalogueServiceImpl implements CatalogueService {

    private static final Set<String> PUBLIC_VISIBLE = Set.of(
            VehicleStatus.PUBLISHED.value(),
            VehicleStatus.RESERVED.value(),
            VehicleStatus.SOLD.value());

    private final BrandMapper brandMapper;
    private final CarModelMapper carModelMapper;
    private final VehicleMapper vehicleMapper;

    @Override
    public List<BrandVO> listBrands(boolean withModels) {
        List<Brand> brands = brandMapper.selectList(Wrappers.lambdaQuery(Brand.class)
                .orderByAsc(Brand::getSort).orderByAsc(Brand::getId));
        List<BrandVO> result = brands.stream().map(b -> {
            BrandVO vo = new BrandVO();
            vo.setId(b.getId());
            vo.setName(b.getName());
            vo.setSlug(b.getSlug());
            vo.setLogoUrl(b.getLogoUrl());
            vo.setSort(b.getSort());
            return vo;
        }).collect(Collectors.toList());
        if (!withModels) {
            return result;
        }
        List<CarModel> models = carModelMapper.selectList(Wrappers.lambdaQuery(CarModel.class)
                .orderByAsc(CarModel::getBrandId).orderByAsc(CarModel::getId));
        Map<Long, List<CarModel>> grouped = models.stream()
                .collect(Collectors.groupingBy(CarModel::getBrandId));
        for (BrandVO vo : result) {
            List<CarModel> children = grouped.getOrDefault(vo.getId(), List.of());
            List<BrandVO.ModelItem> items = children.stream().map(m -> {
                BrandVO.ModelItem mi = new BrandVO.ModelItem();
                mi.setId(m.getId());
                mi.setName(m.getName());
                return mi;
            }).collect(Collectors.toList());
            vo.setModels(items);
        }
        return result;
    }

    @Override
    public List<VehicleCardVO> listFeatured(int limit) {
        List<Vehicle> vehicles = vehicleMapper.selectList(Wrappers.lambdaQuery(Vehicle.class)
                .eq(Vehicle::getStatus, VehicleStatus.PUBLISHED.value())
                .eq(Vehicle::getIsFeatured, true)
                .isNotNull(Vehicle::getPublishedAt)
                .orderByDesc(Vehicle::getPublishedAt)
                .last("LIMIT " + Math.max(1, Math.min(limit, 20))));
        return vehicles.stream().map(VehicleAssembler::toCardVO).toList();
    }

    @Override
    public PageResult<VehicleCardVO> pageVehicles(VehicleQuery query) {
        long pageNum = query.safePageNum();
        long pageSize = query.safePageSize();

        LambdaQueryWrapper<Vehicle> qw = Wrappers.lambdaQuery(Vehicle.class)
                .eq(Vehicle::getStatus, VehicleStatus.PUBLISHED.value())
                .eq(Boolean.TRUE.equals(query.getFeaturedOnly()), Vehicle::getIsFeatured, true)
                .like(StringUtils.hasText(query.getMake()), Vehicle::getMake, query.getMake())
                .eq(StringUtils.hasText(query.getModel()), Vehicle::getModel, query.getModel())
                .ge(query.getMinYear() != null, Vehicle::getYear, query.getMinYear())
                .le(query.getMaxYear() != null, Vehicle::getYear, query.getMaxYear())
                .ge(query.getMinMileage() != null, Vehicle::getMileage, query.getMinMileage())
                .le(query.getMaxMileage() != null, Vehicle::getMileage, query.getMaxMileage())
                .ge(query.getMinPriceAed() != null, Vehicle::getPriceAed, query.getMinPriceAed())
                .le(query.getMaxPriceAed() != null, Vehicle::getPriceAed, query.getMaxPriceAed())
                .eq(StringUtils.hasText(query.getFuelType()), Vehicle::getFuelType, query.getFuelType())
                .eq(StringUtils.hasText(query.getTransmission()), Vehicle::getTransmission, query.getTransmission())
                .isNotNull(Vehicle::getPublishedAt);

        applySort(qw, query.getSortBy());
        IPage<Vehicle> page = vehicleMapper.selectPage(new Page<>(pageNum, pageSize), qw);
        return PageResult.of(page, VehicleAssembler::toCardVO);
    }

    private void applySort(LambdaQueryWrapper<Vehicle> qw, String sortBy) {
        if (!StringUtils.hasText(sortBy)) {
            qw.orderByDesc(Vehicle::getPublishedAt);
            return;
        }
        switch (sortBy) {
            case "price_asc" -> qw.orderByAsc(Vehicle::getPriceAed);
            case "price_desc" -> qw.orderByDesc(Vehicle::getPriceAed);
            case "mileage_asc" -> qw.orderByAsc(Vehicle::getMileage);
            case "mileage_desc" -> qw.orderByDesc(Vehicle::getMileage);
            case "newest" -> qw.orderByDesc(Vehicle::getPublishedAt);
            default -> qw.orderByDesc(Vehicle::getPublishedAt);
        }
    }

    @Override
    public VehicleDetailVO getVehicleDetail(Long id) {
        Vehicle vehicle = getById(id);
        if (vehicle == null || !PUBLIC_VISIBLE.contains(vehicle.getStatus())) {
            throw BizException.notFound("Vehicle not found");
        }
        return VehicleAssembler.toDetailVO(vehicle);
    }

    @Override
    public Vehicle getById(Long id) {
        if (id == null) {
            return null;
        }
        return vehicleMapper.selectById(id);
    }

    @Override
    public VehicleCardVO toCardVO(Vehicle v) {
        return VehicleAssembler.toCardVO(v);
    }

    @Override
    public VehicleDetailVO toDetailVO(Vehicle v) {
        return VehicleAssembler.toDetailVO(v);
    }
}
