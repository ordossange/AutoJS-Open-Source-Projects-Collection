package com.autoxpress.service;

import com.autoxpress.entity.ClinicJob;
import com.autoxpress.repository.ClinicJobRepository;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class ClinicJobService {
    private final ClinicJobRepository repository;

    public ClinicJobService(ClinicJobRepository repository) {
        this.repository = repository;
    }

    public List<ClinicJob> getAll() {
        return repository.findAll();
    }

    public Optional<ClinicJob> getById(Integer id) {
        return repository.findById(id);
    }

    public ClinicJob save(ClinicJob job) {
        return repository.save(job);
    }

    public void delete(Integer id) {
        repository.deleteById(id);
    }
}
