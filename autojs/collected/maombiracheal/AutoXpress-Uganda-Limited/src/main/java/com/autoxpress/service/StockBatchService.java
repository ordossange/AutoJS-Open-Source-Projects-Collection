package com.autoxpress.service;

import com.autoxpress.entity.StockBatch;
import com.autoxpress.repository.StockBatchRepository;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class StockBatchService {
    private final StockBatchRepository repository;

    public StockBatchService(StockBatchRepository repository) {
        this.repository = repository;
    }

    public List<StockBatch> getAll() {
        return repository.findAll();
    }

    public Optional<StockBatch> getById(Integer id) {
        return repository.findById(id);
    }

    public StockBatch save(StockBatch batch) {
        return repository.save(batch);
    }

    public void delete(Integer id) {
        repository.deleteById(id);
    }
}
