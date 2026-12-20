package com.autoxpor.modules.lead.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.Data;

/**
 * Public contact/lead submission payload.
 */
@Data
public class LeadCreateRequest {

    @NotBlank(message = "subject is required")
    @Pattern(regexp = "general|quote|complaint|partnership|other",
            message = "subject must be one of general/quote/complaint/partnership/other")
    private String subject;

    @NotBlank(message = "name is required")
    @Size(max = 100)
    private String name;

    @NotBlank(message = "email is required")
    @Email(message = "invalid email")
    @Size(max = 255)
    private String email;

    @Size(max = 50)
    private String phone;

    @NotBlank(message = "message is required")
    @Size(max = 4000)
    private String message;

    /** form | whatsapp | vehicle_request (defaults to form) */
    private String source;

    private Long vehicleId;
}
