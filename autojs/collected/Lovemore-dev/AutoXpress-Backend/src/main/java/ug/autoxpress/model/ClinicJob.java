package ug.autoxpress.model;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.Objects;

@Entity
@Table(name = "clinic_jobs")
public class ClinicJob {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "customer_id")
    private Customer customer;

    @Column(nullable = false, length = 25)
    private String vehiclePlate;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 30)
    private ClinicServiceType serviceType;

    @Column(nullable = false)
    private int tireCount;

    @Column(nullable = false, precision = 12, scale = 0)
    private BigDecimal feeAmount;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    private JobStatus status;

    @Column(length = 255)
    private String technicianNotes;

    @Column(nullable = false)
    private LocalDateTime servicedAt;

    protected ClinicJob() {
    }

    public ClinicJob(Customer customer, String vehiclePlate, ClinicServiceType serviceType,
                     int tireCount, String technicianNotes) {
        if (vehiclePlate == null || vehiclePlate.isBlank()) {
            throw new IllegalArgumentException("Vehicle plate is required");
        }
        this.customer = customer;
        this.vehiclePlate = vehiclePlate.trim().toUpperCase();
        this.serviceType = Objects.requireNonNull(serviceType, "Service type is required");
        this.tireCount = tireCount;
        this.feeAmount = serviceType.calculateFee(tireCount);
        this.status = JobStatus.OPEN;
        this.technicianNotes = technicianNotes;
        this.servicedAt = LocalDateTime.now();
    }

    public void markCompleted() {
        if (this.status == JobStatus.PAID) {
            throw new IllegalStateException("Paid job cannot be reverted to completed");
        }
        this.status = JobStatus.COMPLETED;
    }

    public void markPaid() {
        this.status = JobStatus.PAID;
    }

    public Long getId() {
        return id;
    }

    public Customer getCustomer() {
        return customer;
    }

    public String getVehiclePlate() {
        return vehiclePlate;
    }

    public ClinicServiceType getServiceType() {
        return serviceType;
    }

    public int getTireCount() {
        return tireCount;
    }

    public BigDecimal getFeeAmount() {
        return feeAmount;
    }

    public JobStatus getStatus() {
        return status;
    }

    public String getTechnicianNotes() {
        return technicianNotes;
    }

    public LocalDateTime getServicedAt() {
        return servicedAt;
    }
}
