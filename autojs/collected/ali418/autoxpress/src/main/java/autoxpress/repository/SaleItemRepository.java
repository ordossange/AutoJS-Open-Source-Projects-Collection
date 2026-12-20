package autoxpress.repository;

import autoxpress.entity.SaleItem;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

public interface SaleItemRepository extends JpaRepository<SaleItem, Integer> {

    List<SaleItem> findBySaleId(Integer saleId);
}
