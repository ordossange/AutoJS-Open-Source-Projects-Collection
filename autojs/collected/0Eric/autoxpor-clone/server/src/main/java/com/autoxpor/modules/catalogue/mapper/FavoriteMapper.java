package com.autoxpor.modules.catalogue.mapper;

import com.autoxpor.modules.catalogue.entity.Favorite;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Delete;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

@Mapper
public interface FavoriteMapper extends BaseMapper<Favorite> {

    /** Physically deletes a favorite row (keeps unique constraint usable). */
    @Delete("DELETE FROM favorites WHERE customer_id = #{customerId} AND vehicle_id = #{vehicleId}")
    int physicallyDelete(@Param("customerId") Long customerId, @Param("vehicleId") Long vehicleId);
}
