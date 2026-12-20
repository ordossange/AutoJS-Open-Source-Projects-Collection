package com.autoxpor.modules.lead.service;

import com.autoxpor.modules.lead.dto.LeadCreateRequest;
import com.autoxpor.modules.lead.entity.Lead;

/**
 * Lead intake (public contact form + vehicle request).
 */
public interface LeadService {

    Lead create(LeadCreateRequest request);
}
