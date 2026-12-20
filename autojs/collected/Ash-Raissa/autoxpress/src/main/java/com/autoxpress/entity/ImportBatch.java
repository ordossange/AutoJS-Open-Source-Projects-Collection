
package com.autoxpress.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;

import java.math.BigDecimal;
import java.time.LocalDate;

@Entity
@Table(name = "import_batches")
public class ImportBatch {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "batch_id")
    private Integer batchId;


    @NotNull(message = "Product is required")
    @ManyToOne
    @JoinColumn(name = "product_id", nullable = false)
    private Product product;

    @ManyToOne
    @JoinColumn(name = "supplier_id", nullable = false)
    private Supplier supplier;

    @Min(value = 1, message = "Quantity imported must be at least 1")
    @Column(name = "quantity_imported", nullable = false)
    private Integer quantityImported;

    @DecimalMin(value = "0.01", message = "Unit cost must be greater than zero")
    @Column(name = "unit_cost", nullable = false, precision = 12, scale = 2)
    private BigDecimal unitCost;

    @PastOrPresent(message = "Import date cannot be in the future")
    @Column(name = "import_date", nullable = false)
    private LocalDate importDate;

    @DecimalMin(value = "0.01", message = "Resale must be greater than zero")
    @Column(name = "resale_price", nullable = false, precision = 12, scale = 2)
    private BigDecimal resalePrice;

    @Min(value = 0, message = "Quantity remaining cannot be negative")
    @Column(name = "quantity_remaining", nullable = false)
    private Integer quantityRemaining;

    @Enumerated(EnumType.STRING)
    @Column(name = "item_condition", nullable = false)
    private ItemCondition itemCondition;

    public ImportBatch() {
    }

    public ImportBatch(Product product, Supplier supplier,
                       Integer quantityImported, BigDecimal unitCost,
                       LocalDate importDate, BigDecimal resalePrice,
                       Integer quantityRemaining, ItemCondition itemCondition) {
        this.product = product;
        this.supplier = supplier;
        this.quantityImported = quantityImported;
        this.unitCost = unitCost;
        this.importDate = importDate;
        this.resalePrice = resalePrice;
        this.quantityRemaining = quantityRemaining;
        this.itemCondition = itemCondition;
    }

    public Integer getBatchId() {
        return batchId;
    }

    public void setBatchId(Integer batchId) {
        this.batchId = batchId;
    }

    public Product getProduct() {
        return product;
    }

    public void setProduct(Product product) {
        this.product = product;
    }

    public Supplier getSupplier() {
        return supplier;
    }

    public void setSupplier(Supplier supplier) {
        this.supplier = supplier;
    }

    public Integer getQuantityImported() {
        return quantityImported;
    }

    public void setQuantityImported(Integer quantityImported) {
        this.quantityImported = quantityImported;
    }

    public BigDecimal getUnitCost() {
        return unitCost;
    }

    public void setUnitCost(BigDecimal unitCost) {
        this.unitCost = unitCost;
    }

    public LocalDate getImportDate() {
        return importDate;
    }

    public void setImportDate(LocalDate importDate) {
        this.importDate = importDate;
    }

    public BigDecimal getResalePrice() {
        return resalePrice;
    }

    public void setResalePrice(BigDecimal resalePrice) {
        this.resalePrice = resalePrice;
    }

    public Integer getQuantityRemaining() {
        return quantityRemaining;
    }

    public void setQuantityRemaining(Integer quantityRemaining) {
        this.quantityRemaining = quantityRemaining;
    }

    public ItemCondition getItemCondition() {
        return itemCondition;
    }

    public void setItemCondition(ItemCondition itemCondition) {
        this.itemCondition = itemCondition;
    }
}
