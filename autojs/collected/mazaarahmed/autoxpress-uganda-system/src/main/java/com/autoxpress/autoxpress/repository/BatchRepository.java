package com.autoxpress.autoxpress.repository;

import com.autoxpress.autoxpress.entity.Batch;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface BatchRepository extends JpaRepository<Batch, Long> {
    List<Batch> findByQtyAvailableGreaterThan(Integer qty);
    boolean existsByBatchCodeIgnoreCase(String batchCode);
}