package com.autoxpress.controller;

import com.autoxpress.entity.ClinicJobService;
import com.autoxpress.service.ClinicJobServiceService;
import org.springframework.web.bind.annotation.*;
import org.springframework.http.ResponseEntity;
import java.util.List;

@RestController
@RequestMapping("/api/clinic-job-services")
@CrossOrigin
public class ClinicJobServiceController {

    private final ClinicJobServiceService service;

    public ClinicJobServiceController(ClinicJobServiceService service) {
        this.service = service;
    }

    @GetMapping
    public List<ClinicJobService> getAll() {
        return service.getAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<ClinicJobService> getById(@PathVariable Integer id) {
        return service.getById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ClinicJobService save(@RequestBody ClinicJobService item) {
        return service.save(item);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Integer id) {
        service.delete(id);
    }
}
