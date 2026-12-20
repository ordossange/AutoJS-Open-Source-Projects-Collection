package com.autoxpor.modules.user.entity;

import com.autoxpor.common.BaseEntity;
import com.autoxpor.common.handler.PgJsonbTypeHandler;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * supplier_profiles - extra profile of users who hold the supplier role.
 * phone_numbers is a jsonb array of raw strings.
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName(value = "supplier_profiles", autoResultMap = true)
public class SupplierProfile extends BaseEntity {

    private Long userId;

    private String companyName;

    private String country;

    /** JSON array string of contact phone numbers. */
    @TableField(typeHandler = PgJsonbTypeHandler.class)
    private String phoneNumbers;

    /** active | disabled */
    private String status;
}
