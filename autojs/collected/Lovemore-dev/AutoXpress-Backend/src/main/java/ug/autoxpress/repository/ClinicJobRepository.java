package ug.autoxpress.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import ug.autoxpress.model.ClinicJob;
import ug.autoxpress.model.JobStatus;

import java.util.List;

public interface ClinicJobRepository extends JpaRepository<ClinicJob, Long> {
    List<ClinicJob> findByStatus(JobStatus status);
    List<ClinicJob> findByVehiclePlateIgnoreCase(String vehiclePlate);
}
