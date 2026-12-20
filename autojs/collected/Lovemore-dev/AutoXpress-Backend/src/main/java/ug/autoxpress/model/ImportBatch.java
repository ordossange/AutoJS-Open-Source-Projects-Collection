package ug.autoxpress.model;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

@Entity
@Table(name = "import_batches")
public class ImportBatch {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true, length = 50)
    private String batchReference;

    @Column(nullable = false, length = 120)
    private String supplierName;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    private OriginCountry originCountry;

    @Column(nullable = false)
    private LocalDate receivedDate;

    @Column(nullable = false, precision = 14, scale = 0)
    private BigDecimal totalCost = BigDecimal.ZERO;

    @OneToMany(mappedBy = "importBatch", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<ImportBatchItem> items = new ArrayList<>();

    protected ImportBatch() {
    }

    public ImportBatch(String batchReference, String supplierName, OriginCountry originCountry, LocalDate receivedDate) {
        if (batchReference == null || batchReference.isBlank()) {
            throw new IllegalArgumentException("Batch reference is required");
        }
        if (supplierName == null || supplierName.isBlank()) {
            throw new IllegalArgumentException("Supplier name is required");
        }
        Objects.requireNonNull(originCountry, "Origin country is required");
        Objects.requireNonNull(receivedDate, "Received date is required");
        if (receivedDate.isAfter(LocalDate.now())) {
            throw new IllegalArgumentException("Received date cannot be in the future");
        }

        this.batchReference = batchReference.trim().toUpperCase();
        this.supplierName = supplierName.trim();
        this.originCountry = originCountry;
        this.receivedDate = receivedDate;
    }

    public void addItem(ImportBatchItem item) {
        Objects.requireNonNull(item, "Item is required");
        item.attachToBatch(this);
        this.items.add(item);
        recalculateTotalCost();
    }

    private void recalculateTotalCost() {
        this.totalCost = items.stream()
                .map(ImportBatchItem::lineCost)
                .reduce(BigDecimal.ZERO, BigDecimal::add);
    }

    public Long getId() {
        return id;
    }

    public String getBatchReference() {
        return batchReference;
    }

    public String getSupplierName() {
        return supplierName;
    }

    public OriginCountry getOriginCountry() {
        return originCountry;
    }

    public LocalDate getReceivedDate() {
        return receivedDate;
    }

    public BigDecimal getTotalCost() {
        return totalCost;
    }

    public List<ImportBatchItem> getItems() {
        return Collections.unmodifiableList(items);
    }
}
