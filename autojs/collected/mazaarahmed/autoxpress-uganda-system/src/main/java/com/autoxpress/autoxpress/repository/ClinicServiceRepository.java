package com.autoxpress.autoxpress.repository;

import com.autoxpress.autoxpress.entity.ClinicService;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface ClinicServiceRepository extends JpaRepository<ClinicService, Long> {
    List<ClinicService> findByPaymentStatus(String paymentStatus);
}