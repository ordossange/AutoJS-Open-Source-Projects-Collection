package com.autoxpor.modules.catalogue.entity;

import com.autoxpor.common.BaseEntity;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.time.LocalDateTime;

/**
 * listing_approvals - audit trail of supplier vehicle submission reviews.
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("listing_approvals")
public class ListingApproval extends BaseEntity {

    private Long vehicleId;

    /** pending | approved | rejected */
    private String status;

    private String reason;

    private Long reviewedBy;

    private LocalDateTime reviewedAt;
}
