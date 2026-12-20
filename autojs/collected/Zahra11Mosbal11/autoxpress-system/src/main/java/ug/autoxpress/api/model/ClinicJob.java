package ug.autoxpress.api.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

import java.math.BigDecimal;
import java.time.LocalDate;

/**
 * Table "clinic_job": one service done in the tire clinic (for example "Wheel balancing" for 4 tires).
 * A visit with two services is recorded as two rows. The amount is quantity x unitFee.
 * Every clinic job is paid in full when it is recorded: it always has exactly one payment.
 */
@Entity
public class ClinicJob {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long customerId;                   // foreign key to customer.id

    private String vehicleReg;

    private LocalDate jobDate;

    private String serviceDescription;

    private int quantity;

    private BigDecimal unitFee;

    /** Not a column: calculated when needed (and shown in the JSON). */
    public BigDecimal getTotal() {
        return unitFee == null ? BigDecimal.ZERO : unitFee.multiply(BigDecimal.valueOf(quantity));
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public Long getCustomerId() { return customerId; }
    public void setCustomerId(Long customerId) { this.customerId = customerId; }
    public String getVehicleReg() { return vehicleReg; }
    public void setVehicleReg(String vehicleReg) { this.vehicleReg = vehicleReg; }
    public LocalDate getJobDate() { return jobDate; }
    public void setJobDate(LocalDate jobDate) { this.jobDate = jobDate; }
    public String getServiceDescription() { return serviceDescription; }
    public void setServiceDescription(String serviceDescription) { this.serviceDescription = serviceDescription; }
    public int getQuantity() { return quantity; }
    public void setQuantity(int quantity) { this.quantity = quantity; }
    public BigDecimal getUnitFee() { return unitFee; }
    public void setUnitFee(BigDecimal unitFee) { this.unitFee = unitFee; }
}
