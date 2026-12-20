package com.autoxpress.service;

import com.autoxpress.entity.Sale;
import com.autoxpress.repository.SaleRepository;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class SaleService {
    private final SaleRepository repository;

    public SaleService(SaleRepository repository) {
        this.repository = repository;
    }

    public List<Sale> getAll() {
        return repository.findAll();
    }

    public Optional<Sale> getById(Integer id) {
        return repository.findById(id);
    }

    public Sale save(Sale sale) {
        return repository.save(sale);
    }

    public void delete(Integer id) {
        repository.deleteById(id);
    }
}
