package ug.autoxpress.api.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import ug.autoxpress.api.model.Sale;

import java.math.BigDecimal;
import java.util.List;

public interface SaleRepository extends JpaRepository<Sale, Long> {

    List<Sale> findByCustomerIdOrderByIdDesc(Long customerId);

    /** true if the product appears on a line of any sale (cancelled sales included) */
    @Query("select count(l) > 0 from SaleLine l where l.product.id = :productId")
    boolean productIsUsed(@Param("productId") Long productId);

    /** What the customer was invoiced on credit (active deferred sales only; cancelled ones are ignored). */
    @Query("""
            select coalesce(sum(s.total), 0) from Sale s
            where s.customer.id = :customerId
              and s.paymentType = ug.autoxpress.api.model.PaymentType.DEFERRED
              and s.status = ug.autoxpress.api.model.SaleStatus.ACTIVE
            """)
    BigDecimal activeDeferredTotal(@Param("customerId") Long customerId);
}
