package ug.autoxpress.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import ug.autoxpress.model.Product;
import ug.autoxpress.model.ProductType;

import java.util.List;
import java.util.Optional;

public interface ProductRepository extends JpaRepository<Product, Long> {
    Optional<Product> findBySkuIgnoreCase(String sku);
    List<Product> findByProductType(ProductType productType);
    List<Product> findByQuantityInStockLessThan(int threshold);
}
