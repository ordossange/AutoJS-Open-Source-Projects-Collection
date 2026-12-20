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
import org.springframework.web.server.ResponseStatusException;
import ug.autoxpress.api.model.ClinicJob;
import ug.autoxpress.api.repository.ClinicJobRepository;
import ug.autoxpress.api.service.ClinicJobRequest;
import ug.autoxpress.api.service.PaymentService;

import java.util.List;

/**
 * Tire clinic: a clinic job is a completed service that is paid in full when it is recorded.
 * Creating the job also creates its payment (one transaction, see PaymentService.recordClinicJob).
 */
@RestController
@RequestMapping("/api/clinic-jobs")
public class ClinicJobController {

    private final ClinicJobRepository clinicJobRepository;
    private final PaymentService paymentService;

    public ClinicJobController(ClinicJobRepository clinicJobRepository, PaymentService paymentService) {
        this.clinicJobRepository = clinicJobRepository;
        this.paymentService = paymentService;
    }

    @GetMapping
    public List<ClinicJob> list() {
        return clinicJobRepository.findAll();
    }

    @GetMapping("/{id}")
    public ClinicJob get(@PathVariable Long id) {
        return clinicJobRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Clinic job not found"));
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public ClinicJob create(@Valid @RequestBody ClinicJobRequest request) {
        return paymentService.recordClinicJob(request);
    }
}
