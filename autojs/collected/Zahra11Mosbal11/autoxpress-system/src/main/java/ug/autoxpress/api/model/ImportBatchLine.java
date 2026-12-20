package ug.autoxpress.api.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;

import java.math.BigDecimal;

/** Table "import_batch_line": one product in a batch, with the cost and resale price of that batch. */
@Entity
public class ImportBatchLine {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @JsonIgnore                       // avoids an endless loop batch -> line -> batch in the JSON
    @ManyToOne
    private ImportBatch batch;

    @ManyToOne
    private Product product;

    private int quantity;
    private BigDecimal unitCost;
    private BigDecimal resalePrice;

    public Long getId() { return id; }
    public ImportBatch getBatch() { return batch; }
    public void setBatch(ImportBatch batch) { this.batch = batch; }
    public Product getProduct() { return product; }
    public void setProduct(Product product) { this.product = product; }
    public int getQuantity() { return quantity; }
    public void setQuantity(int quantity) { this.quantity = quantity; }
    public BigDecimal getUnitCost() { return unitCost; }
    public void setUnitCost(BigDecimal unitCost) { this.unitCost = unitCost; }
    public BigDecimal getResalePrice() { return resalePrice; }
    public void setResalePrice(BigDecimal resalePrice) { this.resalePrice = resalePrice; }
}
