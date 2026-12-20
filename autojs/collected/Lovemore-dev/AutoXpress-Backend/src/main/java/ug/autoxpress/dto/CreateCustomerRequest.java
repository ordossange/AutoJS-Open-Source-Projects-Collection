package ug.autoxpress.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import ug.autoxpress.model.CustomerType;

public record CreateCustomerRequest(
        @NotNull CustomerType customerType,
        @NotBlank String fullName,
        @NotBlank String phone,
        String email
) {
}
