package ug.autoxpress.api.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import ug.autoxpress.api.model.ImportBatch;

public interface ImportBatchRepository extends JpaRepository<ImportBatch, Long> {

    /** true if the product appears on a line of any import batch */
    @Query("select count(l) > 0 from ImportBatchLine l where l.product.id = :productId")
    boolean productIsUsed(@Param("productId") Long productId);
}
