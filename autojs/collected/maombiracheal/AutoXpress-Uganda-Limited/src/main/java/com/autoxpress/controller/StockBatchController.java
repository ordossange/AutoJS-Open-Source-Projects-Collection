package com.autoxpress.controller;

import com.autoxpress.entity.StockBatch;
import com.autoxpress.service.StockBatchService;
import org.springframework.web.bind.annotation.*;
import org.springframework.http.ResponseEntity;
import java.util.List;

@RestController
@RequestMapping("/api/stock-batches")
@CrossOrigin
public class StockBatchController {

    private final StockBatchService service;

    public StockBatchController(StockBatchService service) {
        this.service = service;
    }

    @GetMapping
    public List<StockBatch> getAll() {
        return service.getAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<StockBatch> getById(@PathVariable Integer id) {
        return service.getById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public StockBatch save(@RequestBody StockBatch batch) {
        return service.save(batch);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Integer id) {
        service.delete(id);
    }
}
