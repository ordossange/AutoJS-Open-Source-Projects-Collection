package autoxpress.controller;

import autoxpress.entity.ClinicJob;
import autoxpress.repository.ClinicJobRepository;
import java.util.List;
import org.springframework.data.domain.Sort;
import org.springframework.web.bind.annotation.*;

// urls for the tire clinic book
@RestController
@RequestMapping("/api/jobs")
public class ClinicController {

    private final ClinicJobRepository jobRepo;

    public ClinicController(ClinicJobRepository jobRepo) {
        this.jobRepo = jobRepo;
    }

    @GetMapping
    public List<ClinicJob> jobs() {
        return jobRepo.findAll(Sort.by("jobId"));
    }

    @PostMapping
    public ClinicJob addJob(@RequestBody ClinicJob job) {
        job.jobId = null;
        job.status = "PENDING";
        job.isPaid = false;
        return jobRepo.save(job);
    }

    @PutMapping("/{id}/done")
    public ClinicJob markDone(@PathVariable Integer id) {
        ClinicJob job = find(id);
        job.status = "DONE";
        return jobRepo.save(job);
    }

    @PutMapping("/{id}/paid")
    public ClinicJob markPaid(@PathVariable Integer id) {
        ClinicJob job = find(id);
        job.isPaid = true;
        return jobRepo.save(job);
    }

    private ClinicJob find(Integer id) {
        return jobRepo.findById(id).orElseThrow(() -> new IllegalArgumentException("job not found"));
    }
}
