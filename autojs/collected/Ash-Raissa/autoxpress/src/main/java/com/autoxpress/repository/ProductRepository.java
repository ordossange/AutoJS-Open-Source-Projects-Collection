package com.autoxpress.repository;

import com.autoxpress.entity.Product;

import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductRepository  extends JpaRepository<Product, Integer> {

}
