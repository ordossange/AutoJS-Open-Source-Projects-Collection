package autoxpress.entity;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDate;

@Entity
public class Sale {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    public Integer saleId;

    public Integer customerId;
    public LocalDate saleDate = LocalDate.now();
    public String paymentType;    // CASH or DEFERRED
    public BigDecimal totalAmount = BigDecimal.ZERO;
    public BigDecimal amountPaid = BigDecimal.ZERO;
    public LocalDate dueDate;
}
