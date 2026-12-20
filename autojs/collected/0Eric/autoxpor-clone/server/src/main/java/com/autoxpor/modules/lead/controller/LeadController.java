package com.autoxpor.modules.lead.controller;

import com.autoxpor.common.Result;
import com.autoxpor.modules.lead.dto.LeadCreateRequest;
import com.autoxpor.modules.lead.service.LeadService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

/**
 * Public lead/contact endpoints (no authentication).
 */
@Tag(name = "Leads (public)", description = "Contact form and vehicle request intake")
@RestController
@RequestMapping("/api/v1/leads")
@RequiredArgsConstructor
public class LeadController {

    private final LeadService leadService;

    @Operation(summary = "Submit a contact/quote lead")
    @PostMapping
    public Result<Map<String, Object>> create(@Valid @RequestBody LeadCreateRequest request) {
        var lead = leadService.create(request);
        return Result.ok(Map.of(
                "id", lead.getId(),
                "subject", lead.getSubject(),
                "status", lead.getStatus(),
                "message", "Thank you, we will contact you shortly."
        ));
    }
}
