
package com.autoxpress.controller;

import com.autoxpress.entity.SaleItem;
import com.autoxpress.service.SaleItemService;

import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/sale-items")
public class SaleItemController {

    private final SaleItemService saleItemService;

    public SaleItemController(SaleItemService saleItemService) {
        this.saleItemService = saleItemService;
    }

    // Create sale item
    @PostMapping
    public ResponseEntity<SaleItem> createSaleItem(
            @Valid @RequestBody SaleItem saleItem) {

        SaleItem savedSaleItem = saleItemService.createSaleItem(saleItem);

        return ResponseEntity.status(HttpStatus.CREATED).body(savedSaleItem);
    }

    // Get all sale items
    @GetMapping
    public ResponseEntity<List<SaleItem>> getAllSaleItems() {
        return ResponseEntity.ok(saleItemService.getAllSaleItems());
    }

    // Get sale item by ID
    @GetMapping("/{id}")
    public ResponseEntity<SaleItem> getSaleItemById(
            @PathVariable Integer id) {

        return ResponseEntity.ok(saleItemService.getSaleItemById(id));
    }

    // Get items by sale ID
    @GetMapping("/sale/{saleId}")
    public ResponseEntity<List<SaleItem>> getItemsBySaleId(
            @PathVariable Integer saleId) {

        return ResponseEntity.ok(
                saleItemService.getItemsBySaleId(saleId));
    }

    // Update sale item
    @PutMapping("/{id}")
    public ResponseEntity<SaleItem> updateSaleItem(
            @PathVariable Integer id,
            @Valid @RequestBody SaleItem saleItem) {

        return ResponseEntity.ok(
                saleItemService.updateSaleItem(id, saleItem));
    }

    // Delete sale item
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteSaleItem(
            @PathVariable Integer id) {

        saleItemService.deleteSaleItem(id);

        return ResponseEntity.noContent().build();
    }
}
