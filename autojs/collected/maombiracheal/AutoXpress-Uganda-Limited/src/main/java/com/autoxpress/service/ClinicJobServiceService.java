package com.autoxpress.service;

import com.autoxpress.entity.ClinicJobService;
import com.autoxpress.repository.ClinicJobServiceRepository;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class ClinicJobServiceService {
    private final ClinicJobServiceRepository repository;

    public ClinicJobServiceService(ClinicJobServiceRepository repository) {
        this.repository = repository;
    }

    public List<ClinicJobService> getAll() {
        return repository.findAll();
    }

    public Optional<ClinicJobService> getById(Integer id) {
        return repository.findById(id);
    }

    public ClinicJobService save(ClinicJobService jobServices) {
        return repository.save(jobServices);
    }

    public void delete(Integer id) {
        repository.deleteById(id);
    }
}
