package com.autoxpor.modules.catalogue.service.impl;

import com.autoxpor.common.BizException;
import com.autoxpor.modules.catalogue.entity.Favorite;
import com.autoxpor.modules.catalogue.entity.Vehicle;
import com.autoxpor.modules.catalogue.enums.VehicleStatus;
import com.autoxpor.modules.catalogue.mapper.FavoriteMapper;
import com.autoxpor.modules.catalogue.mapper.VehicleMapper;
import com.autoxpor.modules.catalogue.service.CatalogueService;
import com.autoxpor.modules.catalogue.service.FavoriteService;
import com.autoxpor.modules.catalogue.vo.VehicleCardVO;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

/**
 * Favorite service implementation.
 */
@Service
@RequiredArgsConstructor
public class FavoriteServiceImpl implements FavoriteService {

    private final FavoriteMapper favoriteMapper;
    private final VehicleMapper vehicleMapper;
    private final CatalogueService catalogueService;

    @Override
    public List<VehicleCardVO> listMine(Long customerId) {
        List<Long> ids = myFavoriteVehicleIds(customerId);
        if (ids.isEmpty()) {
            return List.of();
        }
        Set<String> keepPublishedOrLater = Set.of(
                VehicleStatus.PUBLISHED.value(),
                VehicleStatus.RESERVED.value(),
                VehicleStatus.SOLD.value());
        return ids.stream()
                .map(vehicleMapper::selectById)
                .filter(v -> v != null && keepPublishedOrLater.contains(v.getStatus()))
                .map(catalogueService::toCardVO)
                .collect(Collectors.toList());
    }

    @Override
    public List<Long> myFavoriteVehicleIds(Long customerId) {
        return favoriteMapper.selectList(Wrappers.lambdaQuery(Favorite.class)
                        .eq(Favorite::getCustomerId, customerId)
                        .orderByDesc(Favorite::getCreatedAt))
                .stream().map(Favorite::getVehicleId).toList();
    }

    @Override
    @Transactional
    public void add(Long customerId, Long vehicleId) {
        Vehicle vehicle = vehicleMapper.selectById(vehicleId);
        if (vehicle == null) {
            throw BizException.notFound("Vehicle not found");
        }
        Long exists = favoriteMapper.selectCount(Wrappers.lambdaQuery(Favorite.class)
                .eq(Favorite::getCustomerId, customerId)
                .eq(Favorite::getVehicleId, vehicleId));
        if (exists != null && exists > 0) {
            return; // idempotent
        }
        Favorite favorite = new Favorite();
        favorite.setCustomerId(customerId);
        favorite.setVehicleId(vehicleId);
        favoriteMapper.insert(favorite);
    }

    @Override
    public void remove(Long customerId, Long vehicleId) {
        favoriteMapper.physicallyDelete(customerId, vehicleId);
    }
}
