package com.autoxpor.modules.user.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;

import java.util.List;

/**
 * Supplier profile create/update payload.
 */
@Data
public class SupplierProfileRequest {

    @NotBlank(message = "companyName is required")
    @Size(max = 255)
    private String companyName;

    @Size(max = 100)
    private String country;

    private List<@Size(max = 50) String> phoneNumbers;
}
