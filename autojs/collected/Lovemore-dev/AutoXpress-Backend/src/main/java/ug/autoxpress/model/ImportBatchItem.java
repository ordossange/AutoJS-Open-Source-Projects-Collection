package ug.autoxpress.model;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.util.Objects;

@Entity
@Table(name = "import_batch_items")
public class ImportBatchItem {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "batch_id", nullable = false)
    private ImportBatch importBatch;

    @ManyToOne(fetch = FetchType.EAGER, optional = false)
    @JoinColumn(name = "product_id", nullable = false)
    private Product product;

    @Column(nullable = false)
    private int quantityReceived;

    @Column(nullable = false, precision = 12, scale = 0)
    private BigDecimal unitCost;

    @Column(nullable = false, precision = 12, scale = 0)
    private BigDecimal resalePrice;

    protected ImportBatchItem() {
    }

    public ImportBatchItem(Product product, int quantityReceived, BigDecimal unitCost, BigDecimal resalePrice) {
        if (quantityReceived <= 0) {
            throw new IllegalArgumentException("quantityReceived must be positive");
        }
        if (unitCost == null || unitCost.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("unitCost must be positive");
        }
        if (resalePrice == null || resalePrice.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("resalePrice must be positive");
        }

        this.product = Objects.requireNonNull(product, "product is required");
        this.quantityReceived = quantityReceived;
        this.unitCost = unitCost;
        this.resalePrice = resalePrice;
    }

    void attachToBatch(ImportBatch batch) {
        this.importBatch = batch;
    }

    public BigDecimal lineCost() {
        return unitCost.multiply(BigDecimal.valueOf(quantityReceived));
    }

    public Long getId() {
        return id;
    }

    public Product getProduct() {
        return product;
    }

    public int getQuantityReceived() {
        return quantityReceived;
    }

    public BigDecimal getUnitCost() {
        return unitCost;
    }

    public BigDecimal getResalePrice() {
        return resalePrice;
    }
}
