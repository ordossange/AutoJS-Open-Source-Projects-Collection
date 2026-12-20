package ug.autoxpress.dto;

import ug.autoxpress.model.ClinicJob;
import ug.autoxpress.model.ClinicServiceType;
import ug.autoxpress.model.JobStatus;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public record ClinicJobResponse(
        Long id,
        Long customerId,
        String customerName,
        String vehiclePlate,
        ClinicServiceType serviceType,
        int tireCount,
        BigDecimal feeAmount,
        JobStatus status,
        String technicianNotes,
        LocalDateTime servicedAt
) {
    public static ClinicJobResponse from(ClinicJob job) {
        return new ClinicJobResponse(
                job.getId(),
                job.getCustomer() != null ? job.getCustomer().getId() : null,
                job.getCustomer() != null ? job.getCustomer().getFullName() : "Walk-in Motorist",
                job.getVehiclePlate(),
                job.getServiceType(),
                job.getTireCount(),
                job.getFeeAmount(),
                job.getStatus(),
                job.getTechnicianNotes(),
                job.getServicedAt()
        );
    }
}
