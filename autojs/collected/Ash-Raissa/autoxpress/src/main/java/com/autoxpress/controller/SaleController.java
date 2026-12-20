
package com.autoxpress.controller;

import com.autoxpress.entity.Sale;
import com.autoxpress.service.SaleService;

import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/sales")
public class SaleController {

    private final SaleService saleService;

    public SaleController(SaleService saleService) {
        this.saleService = saleService;
    }

    // Create a sale
    @PostMapping
    public ResponseEntity<Sale> createSale(
            @Valid @RequestBody Sale sale) {

        Sale savedSale = saleService.createSale(sale);

        return ResponseEntity.status(HttpStatus.CREATED).body(savedSale);
    }

    // Get all sales
    @GetMapping
    public ResponseEntity<List<Sale>> getAllSales() {
        return ResponseEntity.ok(saleService.getAllSales());
    }

    // Get sale by ID
    @GetMapping("/{id}")
    public ResponseEntity<Sale> getSaleById(@PathVariable Integer id) {
        return ResponseEntity.ok(saleService.getSaleById(id));
    }

    // Update sale
    @PutMapping("/{id}")
    public ResponseEntity<Sale> updateSale(
            @PathVariable Integer id,
            @Valid @RequestBody Sale sale) {

        return ResponseEntity.ok(saleService.updateSale(id, sale));
    }

    // Delete sale
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteSale(@PathVariable Integer id) {

        saleService.deleteSale(id);

        return ResponseEntity.noContent().build();
    }
}
