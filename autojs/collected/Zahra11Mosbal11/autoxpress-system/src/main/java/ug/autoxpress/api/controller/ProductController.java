package ug.autoxpress.api.controller;

import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;
import ug.autoxpress.api.model.Product;
import ug.autoxpress.api.model.ProductType;
import ug.autoxpress.api.repository.ImportBatchRepository;
import ug.autoxpress.api.repository.ProductRepository;
import ug.autoxpress.api.repository.SaleRepository;

import java.util.List;

/** Basic CRUD for products (tires and spare parts). The stock is NOT set here: it moves through imports and sales. */
@RestController
@RequestMapping("/api/products")
public class ProductController {

    private final ProductRepository productRepository;
    private final ImportBatchRepository importBatchRepository;
    private final SaleRepository saleRepository;

    public ProductController(ProductRepository productRepository, ImportBatchRepository importBatchRepository,
                             SaleRepository saleRepository) {
        this.productRepository = productRepository;
        this.importBatchRepository = importBatchRepository;
        this.saleRepository = saleRepository;
    }

    @GetMapping
    public List<Product> list(@RequestParam(required = false) ProductType type) {
        return type == null ? productRepository.findAll() : productRepository.findByProductType(type);
    }

    @GetMapping("/{id}")
    public Product get(@PathVariable Long id) {
        return productRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Product not found"));
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Product create(@Valid @RequestBody Product product) {
        checkTypeColumns(product);
        product.setId(null);
        product.setQuantityInStock(0);              // a new product starts with no stock
        return productRepository.save(product);
    }

    @PutMapping("/{id}")
    public Product update(@PathVariable Long id, @Valid @RequestBody Product changes) {
        checkTypeColumns(changes);
        Product product = get(id);

        // Rule: once a product has been imported or sold, it cannot change from TIRE to SPARE_PART (or back),
        // because old imports and invoices would then describe a different kind of product.
        boolean typeChanges = changes.getProductType() != product.getProductType();
        if (typeChanges && (importBatchRepository.productIsUsed(id) || saleRepository.productIsUsed(id))) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST,
                    "The type of " + product.getSku() + " cannot be changed: it is already used in an import batch or a sale");
        }

        product.setSku(changes.getSku());
        product.setName(changes.getName());
        product.setProductType(changes.getProductType());
        product.setResalePrice(changes.getResalePrice());
        product.setBrand(changes.getBrand());
        product.setSize(changes.getSize());
        product.setTireCondition(changes.getTireCondition());
        product.setPartNumber(changes.getPartNumber());
        product.setCompatibleMake(changes.getCompatibleMake());
        product.setOriginCountry(changes.getOriginCountry());
        return productRepository.save(product);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) {
        productRepository.delete(get(id));          // refused (409) if a sale or import still uses the product
    }

    /** A tire needs brand, size and condition; a spare part needs part number, make and origin country. */
    private void checkTypeColumns(Product p) {
        boolean tireOk = p.getBrand() != null && p.getSize() != null && p.getTireCondition() != null
                && p.getPartNumber() == null && p.getCompatibleMake() == null && p.getOriginCountry() == null;
        boolean partOk = p.getPartNumber() != null && p.getCompatibleMake() != null && p.getOriginCountry() != null
                && p.getBrand() == null && p.getSize() == null && p.getTireCondition() == null;
        boolean valid = p.getProductType() == ProductType.TIRE ? tireOk : partOk;
        if (!valid) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST,
                    "A TIRE needs brand, size and tireCondition only; a SPARE_PART needs partNumber, compatibleMake and originCountry only");
        }
    }
}
