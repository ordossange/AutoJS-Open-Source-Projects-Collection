package autoxpress.repository;

import autoxpress.entity.Payment;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PaymentRepository extends JpaRepository<Payment, Integer> {

    List<Payment> findBySaleId(Integer saleId);
}
