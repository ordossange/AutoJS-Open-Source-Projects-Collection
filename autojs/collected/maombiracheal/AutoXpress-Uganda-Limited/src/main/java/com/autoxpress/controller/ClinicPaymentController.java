package com.autoxpress.controller;

import com.autoxpress.entity.ClinicPayment;
import com.autoxpress.service.ClinicPaymentService;
import org.springframework.web.bind.annotation.*;
import org.springframework.http.ResponseEntity;
import java.util.List;

@RestController
@RequestMapping("/api/clinic-payments")
@CrossOrigin
public class ClinicPaymentController {

    private final ClinicPaymentService service;

    public ClinicPaymentController(ClinicPaymentService service) {
        this.service = service;
    }

    @GetMapping
    public List<ClinicPayment> getAll() {
        return service.getAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<ClinicPayment> getById(@PathVariable Integer id) {
        return service.getById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ClinicPayment save(@RequestBody ClinicPayment payment) {
        return service.save(payment);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Integer id) {
        service.delete(id);
    }
}