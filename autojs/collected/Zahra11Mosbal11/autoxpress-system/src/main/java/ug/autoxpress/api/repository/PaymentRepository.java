package ug.autoxpress.api.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import ug.autoxpress.api.model.Payment;

import java.math.BigDecimal;
import java.util.List;

public interface PaymentRepository extends JpaRepository<Payment, Long> {

    List<Payment> findBySaleIdOrderByPaidAt(Long saleId);

    List<Payment> findByClinicJobIdOrderByPaidAt(Long clinicJobId);

    // coalesce(..., 0) turns "no payments yet" (null) into 0
    @Query("select coalesce(sum(p.amount), 0) from Payment p where p.saleId = :saleId")
    BigDecimal totalPaidOnSale(@Param("saleId") Long saleId);

    @Query("select coalesce(sum(p.amount), 0) from Payment p where p.clinicJobId = :jobId")
    BigDecimal totalPaidOnJob(@Param("jobId") Long jobId);

    /** Money already received on the customer's active deferred sales. */
    @Query("""
            select coalesce(sum(p.amount), 0) from Payment p, Sale s
            where p.saleId = s.id
              and s.customer.id = :customerId
              and s.paymentType = ug.autoxpress.api.model.PaymentType.DEFERRED
              and s.status = ug.autoxpress.api.model.SaleStatus.ACTIVE
            """)
    BigDecimal paidOnActiveDeferredSales(@Param("customerId") Long customerId);
}
