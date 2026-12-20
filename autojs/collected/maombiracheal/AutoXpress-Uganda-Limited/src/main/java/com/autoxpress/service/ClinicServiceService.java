package com.autoxpress.service;

import com.autoxpress.entity.ClinicService;
import com.autoxpress.repository.ClinicServiceRepository;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class ClinicServiceService {
    private final ClinicServiceRepository repository;

    public ClinicServiceService(ClinicServiceRepository repository) {
        this.repository = repository;
    }

    public List<ClinicService> getAll() {
        return repository.findAll();
    }

    public Optional<ClinicService> getById(Integer id) {
        return repository.findById(id);
    }

    public ClinicService save(ClinicService service) {
        return repository.save(service);
    }

    public void delete(Integer id) {
        repository.deleteById(id);
    }
}
