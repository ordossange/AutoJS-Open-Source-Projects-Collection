
package com.autoxpress.controller;

import com.autoxpress.entity.ImportBatch;
import com.autoxpress.service.ImportBatchService;

import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/import-batches")
public class ImportBatchController {

    private final ImportBatchService importBatchService;

    public ImportBatchController(ImportBatchService importBatchService) {
        this.importBatchService = importBatchService;
    }

    // Create import batch
    @PostMapping
    public ResponseEntity<ImportBatch> createImportBatch(
            @Valid @RequestBody ImportBatch importBatch) {

        ImportBatch savedBatch =
                importBatchService.saveImportBatch(importBatch);

        return ResponseEntity.status(HttpStatus.CREATED).body(savedBatch);
    }

    // Get all import batches
    @GetMapping
    public List<ImportBatch> getAllImportBatches() {
        return importBatchService.getAllImportBatches();
    }

    // Get import batch by ID
    @GetMapping("/{id}")
    public ResponseEntity<ImportBatch> getImportBatchById(
            @PathVariable Integer id) {

        return importBatchService.getImportBatchById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // Delete import batch
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteImportBatch(
            @PathVariable Integer id) {

        if (importBatchService.getImportBatchById(id).isEmpty()) {
            return ResponseEntity.notFound().build();
        }

        importBatchService.deleteImportBatch(id);

        return ResponseEntity.noContent().build();
    }
}
