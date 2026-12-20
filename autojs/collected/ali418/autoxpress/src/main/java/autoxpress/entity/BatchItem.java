package autoxpress.entity;

import jakarta.persistence.*;
import java.math.BigDecimal;

@Entity
public class BatchItem {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    public Integer batchItemId;

    public Integer batchId;
    public Integer productId;
    public Integer quantity;
    public BigDecimal unitCost;
    public BigDecimal resalePrice;
}
