package ug.autoxpress.api.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import ug.autoxpress.api.model.Product;
import ug.autoxpress.api.model.ProductType;

import java.util.List;

public interface ProductRepository extends JpaRepository<Product, Long> {

    // Spring Data builds the SQL from the method name: select ... from product where product_type = ?
    List<Product> findByProductType(ProductType productType);
}
