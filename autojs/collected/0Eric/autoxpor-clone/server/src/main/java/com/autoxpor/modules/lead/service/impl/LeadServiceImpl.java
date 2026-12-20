package com.autoxpor.modules.lead.service.impl;

import com.autoxpor.modules.lead.dto.LeadCreateRequest;
import com.autoxpor.modules.lead.entity.Lead;
import com.autoxpor.modules.lead.mapper.LeadMapper;
import com.autoxpor.modules.lead.service.LeadService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

/**
 * Lead intake implementation. Sanitizes source/status defaults.
 */
@Service
@RequiredArgsConstructor
public class LeadServiceImpl implements LeadService {

    private static final String DEFAULT_STATUS = "new";
    private static final String SOURCE_FORM = "form";

    private final LeadMapper leadMapper;

    @Override
    public Lead create(LeadCreateRequest request) {
        Lead lead = new Lead();
        lead.setSubject(request.getSubject());
        lead.setName(request.getName().trim());
        lead.setEmail(request.getEmail().trim().toLowerCase());
        lead.setPhone(request.getPhone());
        lead.setMessage(request.getMessage().trim());
        lead.setVehicleId(request.getVehicleId());
        lead.setStatus(DEFAULT_STATUS);
        String source = StringUtils.hasText(request.getSource()) ? request.getSource() : SOURCE_FORM;
        if (!source.equals("form") && !source.equals("whatsapp") && !source.equals("vehicle_request")) {
            source = SOURCE_FORM;
        }
        lead.setSource(source);
        leadMapper.insert(lead);
        return lead;
    }
}
