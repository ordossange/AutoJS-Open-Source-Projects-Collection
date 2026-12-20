package com.autoxpor.modules.catalogue.service;

import com.autoxpor.modules.catalogue.vo.VehicleCardVO;

import java.util.List;

/**
 * Customer favorites (login required). Physical row deletion keeps the
 * (customer_id, vehicle_id) unique constraint usable after un-favoriting.
 */
public interface FavoriteService {

    List<VehicleCardVO> listMine(Long customerId);

    List<Long> myFavoriteVehicleIds(Long customerId);

    void add(Long customerId, Long vehicleId);

    void remove(Long customerId, Long vehicleId);
}
