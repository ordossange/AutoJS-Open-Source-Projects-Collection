package ug.autoxpress.api.controller;

import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;
import ug.autoxpress.api.model.ImportBatch;
import ug.autoxpress.api.service.ImportRequest;
import ug.autoxpress.api.service.ImportService;

import java.util.List;

/** Imports: record a shipment (adds stock) and look at past shipments. */
@RestController
@RequestMapping("/api/imports")
public class ImportController {

    private final ImportService importService;

    public ImportController(ImportService importService) {
        this.importService = importService;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public ImportBatch create(@Valid @RequestBody ImportRequest request) {
        return importService.create(request);
    }

    @GetMapping
    public List<ImportBatch> list() {
        return importService.list();
    }

    @GetMapping("/{id}")
    public ImportBatch get(@PathVariable Long id) {
        return importService.find(id);
    }
}
