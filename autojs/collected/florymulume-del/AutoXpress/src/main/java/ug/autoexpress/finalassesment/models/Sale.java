package ug.autoexpress.finalassesment.models;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public class Sale {

    private int saleId;
    private int customerId;
    private LocalDateTime saleDate;
    private BigDecimal totalAmount;
    private String saleType;

    public Sale(int saleId, int customerId,
                LocalDateTime saleDate,
                BigDecimal totalAmount,
                String saleType) {

        this.saleId = saleId;
        this.customerId = customerId;
        this.saleDate = saleDate;
        this.totalAmount = totalAmount;
        this.saleType = saleType;
    }

    public int getSaleId() {
        return saleId;
    }

    public void setSaleId(int saleId) {
        this.saleId = saleId;
    }

    public int getCustomerId() {
        return customerId;
    }

    public void setCustomerId(int customerId) {
        this.customerId = customerId;
    }

    public LocalDateTime getSaleDate() {
        return saleDate;
    }

    public void setSaleDate(LocalDateTime saleDate) {
        this.saleDate = saleDate;
    }

    public BigDecimal getTotalAmount() {
        return totalAmount;
    }

    public void setTotalAmount(BigDecimal totalAmount) {
        this.totalAmount = totalAmount;
    }

    public String getSaleType() {
        return saleType;
    }

    public void setSaleType(String saleType) {
        this.saleType = saleType;
    }
}