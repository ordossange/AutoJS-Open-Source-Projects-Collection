package ug.autoexpress.finalassesment.models;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public class ClinicTransaction {

    private int transactionId;
    private int customerId;
    private int serviceId;
    private LocalDateTime serviceDate;
    private int quantity;
    private BigDecimal totalAmount;


    public ClinicTransaction(
            int transactionId,
            int customerId,
            int serviceId,
            LocalDateTime serviceDate,
            int quantity,
            BigDecimal totalAmount) {

        this.transactionId = transactionId;
        this.customerId = customerId;
        this.serviceId = serviceId;
        this.serviceDate = serviceDate;
        this.quantity = quantity;
        this.totalAmount = totalAmount;
    }

    public int getTransactionId() {
        return transactionId;
    }

    public void setTransactionId(int transactionId) {
        this.transactionId = transactionId;
    }

    public int getCustomerId() {
        return customerId;
    }

    public void setCustomerId(int customerId) {
        this.customerId = customerId;
    }

    public int getServiceId() {
        return serviceId;
    }

    public void setServiceId(int serviceId) {
        this.serviceId = serviceId;
    }

    public LocalDateTime getServiceDate() {
        return serviceDate;
    }

    public void setServiceDate(LocalDateTime serviceDate) {
        this.serviceDate = serviceDate;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public BigDecimal getTotalAmount() {
        return totalAmount;
    }

    public void setTotalAmount(BigDecimal totalAmount) {
        this.totalAmount = totalAmount;
    }
}