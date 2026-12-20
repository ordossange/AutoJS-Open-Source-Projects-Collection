package com.autoxpor.modules.catalogue.entity;

import com.autoxpor.common.BaseEntity;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * car_models - model dictionary belonging to a brand.
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("car_models")
public class CarModel extends BaseEntity {

    private Long brandId;

    private String name;
}
