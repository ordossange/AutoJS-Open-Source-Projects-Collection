package com.autoxpress.service;

import com.autoxpress.entity.ClinicPayment;
import com.autoxpress.repository.ClinicPaymentRepository;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class ClinicPaymentService {
    private final ClinicPaymentRepository repository;

    public ClinicPaymentService(ClinicPaymentRepository repository) {
        this.repository = repository;
    }

    public List<ClinicPayment> getAll() {
        return repository.findAll();
    }

    public Optional<ClinicPayment> getById(Integer id) {
        return repository.findById(id);
    }

    public ClinicPayment save(ClinicPayment payment) {
        return repository.save(payment);
    }

    public void delete(Integer id) {
        repository.deleteById(id);
    }
}