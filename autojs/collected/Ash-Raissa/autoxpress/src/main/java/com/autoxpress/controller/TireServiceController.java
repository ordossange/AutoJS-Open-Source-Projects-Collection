
package com.autoxpress.controller;

import com.autoxpress.entity.TireService;
import com.autoxpress.service.TireServiceService;

import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/tire-services")
public class TireServiceController {

    private final TireServiceService tireServiceService;

    public TireServiceController(TireServiceService tireServiceService) {
        this.tireServiceService = tireServiceService;
    }

    // Create tire service
    @PostMapping
    public ResponseEntity<TireService> createTireService(
            @Valid @RequestBody TireService tireService) {

        TireService savedService =
                tireServiceService.createTireService(tireService);

        return ResponseEntity.status(HttpStatus.CREATED).body(savedService);
    }

    // Get all tire services
    @GetMapping
    public ResponseEntity<List<TireService>> getAllTireServices() {
        return ResponseEntity.ok(
                tireServiceService.getAllTireServices());
    }

    // Get tire service by ID
    @GetMapping("/{id}")
    public ResponseEntity<TireService> getTireServiceById(
            @PathVariable Integer id) {

        return ResponseEntity.ok(
                tireServiceService.getTireServiceById(id));
    }

    // Update tire service
    @PutMapping("/{id}")
    public ResponseEntity<TireService> updateTireService(
            @PathVariable Integer id,
            @Valid @RequestBody TireService tireService) {

        return ResponseEntity.ok(
                tireServiceService.updateTireService(id, tireService));
    }

    // Delete tire service
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteTireService(
            @PathVariable Integer id) {

        tireServiceService.deleteTireService(id);

        return ResponseEntity.noContent().build();
    }
}
