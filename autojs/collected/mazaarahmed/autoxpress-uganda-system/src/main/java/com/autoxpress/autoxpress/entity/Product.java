package com.autoxpress.autoxpress.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "products")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Product {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String name;

    @Column(nullable = false)
    private String category; // TIRE or SPARE_PART

    @Column(name = "item_condition", nullable = false)
    private String itemCondition; // NEW or USED
}