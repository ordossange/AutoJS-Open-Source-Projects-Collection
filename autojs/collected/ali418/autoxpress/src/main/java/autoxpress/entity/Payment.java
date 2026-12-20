package autoxpress.entity;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDate;

@Entity
public class Payment {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    public Integer paymentId;

    public Integer saleId;
    public LocalDate payDate = LocalDate.now();
    public BigDecimal amount;
}
