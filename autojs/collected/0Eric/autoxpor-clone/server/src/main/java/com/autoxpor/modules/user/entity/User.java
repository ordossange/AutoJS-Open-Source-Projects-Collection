package com.autoxpor.modules.user.entity;

import com.autoxpor.common.BaseEntity;
import com.autoxpor.common.handler.PgJsonbTypeHandler;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.util.List;

/**
 * users table. roles is stored as PostgreSQL jsonb raw string
 * (e.g. ["customer","supplier"]).
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName(value = "users", autoResultMap = true)
public class User extends BaseEntity {

    private String email;

    private String passwordHash;

    private String firstName;

    private String lastName;

    private String country;

    private String phone;

    /** JSON array string, e.g. ["customer"]. */
    @TableField(typeHandler = PgJsonbTypeHandler.class)
    private String roles;

    private String avatarUrl;

    /** active | disabled */
    private String status;

    /** Convenience view of roles as a list (parses the jsonb raw string). */
    public List<String> roleList() {
        return com.autoxpor.common.util.JsonUtils.toStringList(roles);
    }
}
