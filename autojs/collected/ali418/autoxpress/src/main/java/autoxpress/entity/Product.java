package autoxpress.entity;

import jakarta.persistence.*;
import java.math.BigDecimal;

@Entity
public class Product {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    public Integer productId;

    public String name;
    public String category;       // TIRE or SPARE PART
    public String itemCondition;  // NEW or USED
    public String brand;
    public String vehicleType;
    public String size;
    public BigDecimal unitCost = BigDecimal.ZERO;
    public BigDecimal resalePrice = BigDecimal.ZERO;
    public Integer qtyInStock = 0;
}
