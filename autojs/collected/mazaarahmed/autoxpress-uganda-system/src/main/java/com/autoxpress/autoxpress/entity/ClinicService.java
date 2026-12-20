package com.autoxpress.autoxpress.entity;

import jakarta.persistence.*;
import lombok.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "clinic_services")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class ClinicService {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String vehiclePlate;

    @Column(nullable = false)
    private String description;

    @Column(nullable = false, precision = 15, scale = 2)
    private BigDecimal serviceFee;

    private LocalDateTime serviceDate = LocalDateTime.now();

    @Column(nullable = false)
    private String paymentStatus; // PAID or UNPAID

    @ManyToOne
    @JoinColumn(name = "customer_id")
    private Customer customer;
}