package com.autoxpress.repository;

import com.autoxpress.entity.ImportBatch;

import org.springframework.data.jpa.repository.Lock;
import jakarta.persistence.LockModeType;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface ImportBatchRepository extends JpaRepository<ImportBatch, Integer> {

    @Lock(LockModeType.PESSIMISTIC_WRITE)
    Optional<ImportBatch> findByBatchId(Integer batchId);
}
