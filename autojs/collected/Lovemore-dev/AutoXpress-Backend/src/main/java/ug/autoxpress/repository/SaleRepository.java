package ug.autoxpress.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import ug.autoxpress.model.PaymentType;
import ug.autoxpress.model.Sale;

import java.util.List;

public interface SaleRepository extends JpaRepository<Sale, Long> {
    List<Sale> findByPaymentType(PaymentType paymentType);
    List<Sale> findByCustomerId(Long customerId);
}
