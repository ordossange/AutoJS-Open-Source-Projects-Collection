package ug.autoxpress.controller;

import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import ug.autoxpress.dto.CreateImportBatchRequest;
import ug.autoxpress.dto.ImportBatchResponse;
import ug.autoxpress.service.ImportBatchService;

import java.util.List;

@RestController
@RequestMapping("/api/imports")
public class ImportBatchController {

    private final ImportBatchService importBatchService;

    public ImportBatchController(ImportBatchService importBatchService) {
        this.importBatchService = importBatchService;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public ImportBatchResponse recordBatch(@Valid @RequestBody CreateImportBatchRequest request) {
        return importBatchService.recordImportBatch(request);
    }

    @GetMapping
    public List<ImportBatchResponse> listBatches() {
        return importBatchService.listBatches();
    }
}
