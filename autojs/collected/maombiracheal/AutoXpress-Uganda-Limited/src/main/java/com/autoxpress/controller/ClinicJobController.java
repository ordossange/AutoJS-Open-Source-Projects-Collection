package com.autoxpress.controller;

import com.autoxpress.entity.ClinicJob;
import com.autoxpress.service.ClinicJobService;
import org.springframework.web.bind.annotation.*;
import org.springframework.http.ResponseEntity;
import java.util.List;

@RestController
@RequestMapping("/api/clinic-jobs")
@CrossOrigin
public class ClinicJobController {

    private final ClinicJobService service;

    public ClinicJobController(ClinicJobService service) {
        this.service = service;
    }

    @GetMapping
    public List<ClinicJob> getAll() {
        return service.getAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<ClinicJob> getById(@PathVariable Integer id) {
        return service.getById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ClinicJob save(@RequestBody ClinicJob job) {
        return service.save(job);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Integer id) {
        service.delete(id);
    }
}
