package com.autoxpress.entity;


import jakarta.persistence.*;
import java.math.BigDecimal;

@Entity
@Table(name = "clinic_job_services")
public class ClinicJobService {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "job_service_id")
    private Integer jobServiceId;

    @ManyToOne
    @JoinColumn(name = "job_id", nullable = false)
    private ClinicJob clinicJob;

    @ManyToOne
    @JoinColumn(name = "service_id", nullable = false)
    private ClinicService clinicService;

    @Column(name = "quantity")
    private Integer quantity;

    @Column(name = "unit_price", precision = 12, scale = 2)
    private BigDecimal unitPrice;

    @Column(name = "subtotal", precision = 12, scale = 2)
    private BigDecimal subtotal;

    public ClinicJobService() {
    }

    // Getters and Setters

    public Integer getJobServiceId() {
        return jobServiceId;
    }

    public void setJobServiceId(Integer jobServiceId) {
        this.jobServiceId = jobServiceId;
    }

    public ClinicJob getClinicJob() {
        return clinicJob;
    }

    public void setClinicJob(ClinicJob clinicJob) {
        this.clinicJob = clinicJob;
    }

    public ClinicService getClinicService() {
        return clinicService;
    }

    public void setClinicService(ClinicService clinicService) {
        this.clinicService = clinicService;
    }

    public Integer getQuantity() {
        return quantity;
    }

    public void setQuantity(Integer quantity) {
        this.quantity = quantity;
    }

    public BigDecimal getUnitPrice() {
        return unitPrice;
    }

    public void setUnitPrice(BigDecimal unitPrice) {
        this.unitPrice = unitPrice;
    }

    public BigDecimal getSubtotal() {
        return subtotal;
    }

    public void setSubtotal(BigDecimal subtotal) {
        this.subtotal = subtotal;
    }
}
