package com.autoxpress.repository;


import com.autoxpress.entity.StockBatch;
import org.springframework.data.jpa.repository.JpaRepository;

public interface StockBatchRepository extends JpaRepository<StockBatch, Integer> {
}
