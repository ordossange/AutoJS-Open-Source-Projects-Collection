package ug.autoxpress.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import ug.autoxpress.model.ClinicServiceType;

public record CreateClinicJobRequest(
        Long customerId,
        @NotBlank String vehiclePlate,
        @NotNull ClinicServiceType serviceType,
        @Min(1) int tireCount,
        String technicianNotes
) {
}
