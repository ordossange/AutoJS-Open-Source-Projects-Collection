package ug.autoxpress.api.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import ug.autoxpress.api.model.ClinicJob;

public interface ClinicJobRepository extends JpaRepository<ClinicJob, Long> {
}
