package ug.autoexpress.finalassesment.models;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

public class ImportBatch {

    private int batchId;
    private int supplierId;
    private LocalDate importDate;
    private String countryOfOrigin;
    private BigDecimal totalCost;
    private LocalDateTime createdAt;

    public ImportBatch(int batchId, int supplierId, LocalDate importDate,
                       String countryOfOrigin, BigDecimal totalCost,
                       LocalDateTime createdAt) {

        this.batchId = batchId;
        this.supplierId = supplierId;
        this.importDate = importDate;
        this.countryOfOrigin = countryOfOrigin;
        this.totalCost = totalCost;
        this.createdAt = createdAt;
    }
    public int getBatchId() {
        return batchId;
    }

    public void setBatchId(int batchId) {
        this.batchId = batchId;
    }

    public int getSupplierId() {
        return supplierId;
    }

    public void setSupplierId(int supplierId) {
        this.supplierId = supplierId;
    }

    public LocalDate getImportDate() {
        return importDate;
    }

    public void setImportDate(LocalDate importDate) {
        this.importDate = importDate;
    }

    public String getCountryOfOrigin() {
        return countryOfOrigin;
    }

    public void setCountryOfOrigin(String countryOfOrigin) {
        this.countryOfOrigin = countryOfOrigin;
    }

    public BigDecimal getTotalCost() {
        return totalCost;
    }

    public void setTotalCost(BigDecimal totalCost) {
        this.totalCost = totalCost;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }}