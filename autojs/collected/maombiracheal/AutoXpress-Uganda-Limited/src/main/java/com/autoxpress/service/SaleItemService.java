package com.autoxpress.service;

import com.autoxpress.entity.SaleItem;
import com.autoxpress.repository.SaleItemRepository;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class SaleItemService {
    private final SaleItemRepository repository;

    public SaleItemService(SaleItemRepository repository) {
        this.repository = repository;
    }

    public List<SaleItem> getAll() {
        return repository.findAll();
    }

    public Optional<SaleItem> getById(Integer id) {
        return repository.findById(id);
    }

    public SaleItem save(SaleItem item) {
        return repository.save(item);
    }

    public void delete(Integer id) {
        repository.deleteById(id);
    }
}
