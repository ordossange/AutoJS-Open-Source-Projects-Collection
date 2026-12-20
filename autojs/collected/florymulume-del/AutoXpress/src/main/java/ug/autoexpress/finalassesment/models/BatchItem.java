package ug.autoexpress.finalassesment.models;

import java.math.BigDecimal;

public class BatchItem {

    private int batchItemId;
    private int batchId;
    private int productId;
    private int quantity;
    private BigDecimal unitCost;

    public BatchItem(int batchItemId, int batchId,
                     int productId, int quantity,
                     BigDecimal unitCost) {

        this.batchItemId = batchItemId;
        this.batchId = batchId;
        this.productId = productId;
        this.quantity = quantity;
        this.unitCost = unitCost;
    }

    public int getBatchItemId() {
        return batchItemId;
    }

    public void setBatchItemId(int batchItemId) {
        this.batchItemId = batchItemId;
    }

    public int getBatchId() {
        return batchId;
    }

    public void setBatchId(int batchId) {
        this.batchId = batchId;
    }

    public int getProductId() {
        return productId;
    }

    public void setProductId(int productId) {
        this.productId = productId;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public BigDecimal getUnitCost() {
        return unitCost;
    }

    public void setUnitCost(BigDecimal unitCost) {
        this.unitCost = unitCost;
    }
}
