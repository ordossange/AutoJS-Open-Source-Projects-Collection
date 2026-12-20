package com.autoxpor.modules.lead.entity;

import com.autoxpor.common.BaseEntity;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * leads - inbound inquiries from the public contact form and vehicle requests.
 * status: new/assigned/contacted/deal/no_response
 * source: form/whatsapp/vehicle_request
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("leads")
public class Lead extends BaseEntity {

    /** general | quote | complaint | partnership | other */
    private String subject;

    private String name;

    private String email;

    private String phone;

    private String message;

    /** form | whatsapp | vehicle_request */
    private String source;

    private Long vehicleId;

    /** new | assigned | contacted | deal | no_response */
    private String status;

    private Long closerId;

    private Long closerManagerId;
}
