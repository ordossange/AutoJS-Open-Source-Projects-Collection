package autoxpress.repository;

import autoxpress.entity.BatchItem;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BatchItemRepository extends JpaRepository<BatchItem, Integer> {

    // spring make the sql from the name: WHERE batch_id = ?
    List<BatchItem> findByBatchId(Integer batchId);
}
