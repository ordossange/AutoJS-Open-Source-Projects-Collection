package com.autoxpress.autoxpress.repository;

import com.autoxpress.autoxpress.entity.Payment;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PaymentRepository extends JpaRepository<Payment, Long> {
}