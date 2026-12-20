package ug.autoxpress.api.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * Table "payment": money received. It belongs to a sale OR to a clinic job:
 * exactly one of saleId / clinicJobId is filled, the other one is null.
 */
@Entity
public class Payment {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long saleId;
    private Long clinicJobId;
    private BigDecimal amount;
    private String method;                     // CASH, MOBILE_MONEY or BANK_TRANSFER
    private String reference;
    private LocalDateTime paidAt;

    public Long getId() { return id; }
    public Long getSaleId() { return saleId; }
    public void setSaleId(Long saleId) { this.saleId = saleId; }
    public Long getClinicJobId() { return clinicJobId; }
    public void setClinicJobId(Long clinicJobId) { this.clinicJobId = clinicJobId; }
    public BigDecimal getAmount() { return amount; }
    public void setAmount(BigDecimal amount) { this.amount = amount; }
    public String getMethod() { return method; }
    public void setMethod(String method) { this.method = method; }
    public String getReference() { return reference; }
    public void setReference(String reference) { this.reference = reference; }
    public LocalDateTime getPaidAt() { return paidAt; }
    public void setPaidAt(LocalDateTime paidAt) { this.paidAt = paidAt; }
}
