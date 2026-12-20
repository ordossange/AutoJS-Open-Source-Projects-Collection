package ug.autoxpress.service;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import ug.autoxpress.dto.ClinicJobResponse;
import ug.autoxpress.dto.CreateClinicJobRequest;
import ug.autoxpress.exception.ResourceNotFoundException;
import ug.autoxpress.model.ClinicJob;
import ug.autoxpress.model.Customer;
import ug.autoxpress.model.JobStatus;
import ug.autoxpress.repository.ClinicJobRepository;
import ug.autoxpress.repository.CustomerRepository;

import java.util.List;

@Service
public class ClinicJobService {

    private static final Logger log = LoggerFactory.getLogger(ClinicJobService.class);

    private final ClinicJobRepository clinicJobRepository;
    private final CustomerRepository customerRepository;

    public ClinicJobService(ClinicJobRepository clinicJobRepository, CustomerRepository customerRepository) {
        this.clinicJobRepository = clinicJobRepository;
        this.customerRepository = customerRepository;
    }

    @Transactional
    public ClinicJobResponse createJob(CreateClinicJobRequest req) {
        Customer customer = null;
        if (req.customerId() != null) {
            customer = customerRepository.findById(req.customerId())
                    .orElseThrow(() -> new ResourceNotFoundException("Customer not found: " + req.customerId()));
        }

        ClinicJob job = new ClinicJob(
                customer,
                req.vehiclePlate(),
                req.serviceType(),
                req.tireCount(),
                req.technicianNotes()
        );

        ClinicJob saved = clinicJobRepository.save(job);
        log.info("Tire clinic job ID={} created for vehicle {} ({}, fee UGX {})",
                saved.getId(), saved.getVehiclePlate(), saved.getServiceType(), saved.getFeeAmount());

        return ClinicJobResponse.from(saved);
    }

    @Transactional
    public ClinicJobResponse updateStatus(Long jobId, JobStatus newStatus) {
        ClinicJob job = clinicJobRepository.findById(jobId)
                .orElseThrow(() -> new ResourceNotFoundException("Clinic job not found: " + jobId));

        switch (newStatus) {
            case COMPLETED -> job.markCompleted();
            case PAID -> job.markPaid();
            case OPEN -> throw new IllegalArgumentException("Cannot reopen an existing clinic job");
        }

        log.info("Tire clinic job ID={} updated to status {}", jobId, newStatus);
        return ClinicJobResponse.from(job);
    }

    @Transactional(readOnly = true)
    public List<ClinicJobResponse> listJobs(JobStatus status) {
        List<ClinicJob> jobs = (status != null)
                ? clinicJobRepository.findByStatus(status)
                : clinicJobRepository.findAll();

        return jobs.stream().map(ClinicJobResponse::from).toList();
    }
}
