package com.autoxpor.modules.catalogue.entity;

import com.autoxpor.common.BaseEntity;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * brands - vehicle make dictionary.
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("brands")
public class Brand extends BaseEntity {

    private String name;

    private String slug;

    private String logoUrl;

    private Integer sort;
}
