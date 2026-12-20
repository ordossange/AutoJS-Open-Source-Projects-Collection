package com.autoxpress.autoxpress.repository;

import com.autoxpress.autoxpress.entity.Sale;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface SaleRepository extends JpaRepository<Sale, Long> {
    List<Sale> findByStatus(String status);
    List<Sale> findByPaymentType(String paymentType);
}