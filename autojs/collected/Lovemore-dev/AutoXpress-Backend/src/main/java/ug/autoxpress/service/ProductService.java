package ug.autoxpress.service;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import ug.autoxpress.dto.CreateProductRequest;
import ug.autoxpress.dto.ProductResponse;
import ug.autoxpress.exception.ResourceNotFoundException;
import ug.autoxpress.model.Product;
import ug.autoxpress.model.ProductType;
import ug.autoxpress.repository.ProductRepository;

import java.util.List;

@Service
public class ProductService {

    private static final Logger log = LoggerFactory.getLogger(ProductService.class);

    private final ProductRepository productRepository;

    public ProductService(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    @Transactional
    public ProductResponse createProduct(CreateProductRequest req) {
        productRepository.findBySkuIgnoreCase(req.sku()).ifPresent(existing -> {
            throw new IllegalArgumentException("Product with SKU already exists: " + req.sku());
        });

        Product product = new Product(
                req.sku(),
                req.productType(),
                req.name(),
                req.brand(),
                req.specification(),
                req.condition(),
                req.originCountry(),
                req.unitCost(),
                req.resalePrice(),
                req.quantityInStock()
        );

        Product saved = productRepository.save(product);
        log.info("Registered product SKU={} ({}) with initial stock={}",
                saved.getSku(), saved.getProductType(), saved.getQuantityInStock());
        return ProductResponse.from(saved);
    }

    @Transactional(readOnly = true)
    public List<ProductResponse> listProducts(ProductType type) {
        List<Product> products = (type != null)
                ? productRepository.findByProductType(type)
                : productRepository.findAll();

        return products.stream().map(ProductResponse::from).toList();
    }

    @Transactional(readOnly = true)
    public ProductResponse getBySku(String sku) {
        Product product = productRepository.findBySkuIgnoreCase(sku)
                .orElseThrow(() -> new ResourceNotFoundException("Product not found for SKU: " + sku));
        return ProductResponse.from(product);
    }

    @Transactional(readOnly = true)
    public List<ProductResponse> findLowStock(int threshold) {
        return productRepository.findByQuantityInStockLessThan(threshold).stream()
                .map(ProductResponse::from)
                .toList();
    }
}
