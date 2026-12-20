package com.autoxpress.autoxpress.controller;

import com.autoxpress.autoxpress.entity.*;
import com.autoxpress.autoxpress.repository.*;
import com.autoxpress.autoxpress.service.PaymentService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.List;

@RestController
@RequestMapping("/api")
@RequiredArgsConstructor
public class ApiController {

    private final ProductRepository productRepo;
    private final BatchRepository batchRepo;
    private final CustomerRepository customerRepo;
    private final SaleRepository saleRepo;
    private final ClinicServiceRepository clinicRepo;
    private final PaymentService paymentService;

    @GetMapping("/products")
    public List<Product> getAllProducts() {
        return productRepo.findAll();
    }

    @GetMapping("/inventory")
    public List<Batch> getInventory() {
        return batchRepo.findAll();
    }

    @GetMapping("/sales")
    public List<Sale> getAllSales() {
        return saleRepo.findAll();
    }

    @GetMapping("/sales/pending")
    public List<Sale> getPendingSales() {
        return saleRepo.findByStatus("PENDING");
    }

    @GetMapping("/clinic")
    public List<ClinicService> getClinicServices() {
        return clinicRepo.findAll();
    }

    @PostMapping("/payments/{saleId}")
    public Payment recordPayment(@PathVariable Long saleId, @RequestParam BigDecimal amount) {
        return paymentService.recordPayment(saleId, amount);
    }
}