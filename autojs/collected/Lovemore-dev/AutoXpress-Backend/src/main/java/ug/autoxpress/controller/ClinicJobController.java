package ug.autoxpress.controller;

import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import ug.autoxpress.dto.ClinicJobResponse;
import ug.autoxpress.dto.CreateClinicJobRequest;
import ug.autoxpress.model.JobStatus;
import ug.autoxpress.service.ClinicJobService;

import java.util.List;

@RestController
@RequestMapping("/api/clinic-jobs")
public class ClinicJobController {

    private final ClinicJobService clinicJobService;

    public ClinicJobController(ClinicJobService clinicJobService) {
        this.clinicJobService = clinicJobService;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public ClinicJobResponse create(@Valid @RequestBody CreateClinicJobRequest request) {
        return clinicJobService.createJob(request);
    }

    @GetMapping
    public List<ClinicJobResponse> list(@RequestParam(required = false) JobStatus status) {
        return clinicJobService.listJobs(status);
    }

    @PatchMapping("/{id}/status")
    public ClinicJobResponse updateStatus(@PathVariable Long id, @RequestParam JobStatus status) {
        return clinicJobService.updateStatus(id, status);
    }
}
