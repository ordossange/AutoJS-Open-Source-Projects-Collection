package com.autoxpress.controller;

import com.autoxpress.entity.SaleItem;
import com.autoxpress.service.SaleItemService;
import org.springframework.web.bind.annotation.*;
import org.springframework.http.ResponseEntity;
import java.util.List;

@RestController
@RequestMapping("/api/sales-items")
@CrossOrigin
public class SaleItemController {

    private final SaleItemService service;

    public SaleItemController(SaleItemService service) {
        this.service = service;
    }

    @GetMapping
    public List<SaleItem> getAll() {
        return service.getAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<SaleItem> getById(@PathVariable Integer id) {
        return service.getById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public SaleItem save(@RequestBody SaleItem item) {
        return service.save(item);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Integer id) {
        service.delete(id);
    }
}
