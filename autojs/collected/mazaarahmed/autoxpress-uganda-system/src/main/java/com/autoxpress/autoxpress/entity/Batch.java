package com.autoxpress.autoxpress.entity;

import jakarta.persistence.*;
import lombok.*;
import java.math.BigDecimal;
import java.time.LocalDate;

@Entity
@Table(name = "batches")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Batch {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true)
    private String batchCode;

    @Column(nullable = false)
    private String originCountry; // Italy, Germany, Japan, Kenya, China

    private LocalDate importDate = LocalDate.now();

    @Column(nullable = false, precision = 15, scale = 2)
    private BigDecimal unitCost;

    @Column(nullable = false, precision = 15, scale = 2)
    private BigDecimal resalePrice;

    @Column(nullable = false)
    private Integer qtyAvailable;

    @ManyToOne
    @JoinColumn(name = "product_id", nullable = false)
    private Product product;
}