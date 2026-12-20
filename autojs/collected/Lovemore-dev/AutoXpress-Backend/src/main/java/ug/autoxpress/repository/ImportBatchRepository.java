package ug.autoxpress.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import ug.autoxpress.model.ImportBatch;

import java.util.Optional;

public interface ImportBatchRepository extends JpaRepository<ImportBatch, Long> {
    Optional<ImportBatch> findByBatchReferenceIgnoreCase(String batchReference);
}
