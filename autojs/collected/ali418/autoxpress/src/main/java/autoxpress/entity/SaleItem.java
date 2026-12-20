package autoxpress.entity;

import jakarta.persistence.*;
import java.math.BigDecimal;

@Entity
public class SaleItem {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    public Integer saleItemId;

    public Integer saleId;
    public Integer productId;
    public Integer quantity;
    public BigDecimal unitPrice;
}
