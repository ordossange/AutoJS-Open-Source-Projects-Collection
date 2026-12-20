package ug.autoxpress.api.model;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

/**
 * Table "import_batch": one shipment from one supplier. The products are in its lines.
 * batchType says what the batch contains: only TIRE products or only SPARE_PART products.
 */
@Entity
public class ImportBatch {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String batchRef;

    @Enumerated(EnumType.STRING)
    private ProductType batchType;

    @ManyToOne
    private Supplier supplier;

    private LocalDate importDate;
    private BigDecimal shippingCost = BigDecimal.ZERO;
    private BigDecimal customsDuty = BigDecimal.ZERO;

    // cascade = ALL: saving the batch also saves its lines
    @OneToMany(mappedBy = "batch", cascade = CascadeType.ALL, fetch = FetchType.EAGER)
    private List<ImportBatchLine> lines = new ArrayList<>();

    public void addLine(ImportBatchLine line) {
        line.setBatch(this);
        lines.add(line);
    }

    public Long getId() { return id; }
    public String getBatchRef() { return batchRef; }
    public void setBatchRef(String batchRef) { this.batchRef = batchRef; }
    public ProductType getBatchType() { return batchType; }
    public void setBatchType(ProductType batchType) { this.batchType = batchType; }
    public Supplier getSupplier() { return supplier; }
    public void setSupplier(Supplier supplier) { this.supplier = supplier; }
    public LocalDate getImportDate() { return importDate; }
    public void setImportDate(LocalDate importDate) { this.importDate = importDate; }
    public BigDecimal getShippingCost() { return shippingCost; }
    public void setShippingCost(BigDecimal shippingCost) { this.shippingCost = shippingCost; }
    public BigDecimal getCustomsDuty() { return customsDuty; }
    public void setCustomsDuty(BigDecimal customsDuty) { this.customsDuty = customsDuty; }
    public List<ImportBatchLine> getLines() { return lines; }
}
