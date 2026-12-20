
package com.autoxpress.service;

import com.autoxpress.entity.ImportBatch;
import com.autoxpress.entity.Product;
import com.autoxpress.entity.Supplier;

import com.autoxpress.exception.ResourceNotFoundException;

import com.autoxpress.repository.ImportBatchRepository;
import com.autoxpress.repository.ProductRepository;
import com.autoxpress.repository.SupplierRepository;

import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ImportBatchService {

    private final ImportBatchRepository importBatchRepository;
    private final ProductRepository productRepository;
    private final SupplierRepository supplierRepository;

    public ImportBatchService(
            ImportBatchRepository importBatchRepository,
            ProductRepository productRepository,
            SupplierRepository supplierRepository) {

        this.importBatchRepository = importBatchRepository;
        this.productRepository = productRepository;
        this.supplierRepository = supplierRepository;
    }

    // Create import batch
    public ImportBatch saveImportBatch(ImportBatch importBatch) {

        Integer productId = importBatch.getProduct().getProductId();
        Integer supplierId = importBatch.getSupplier().getSupplierId();

        Product product = productRepository.findById(productId)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Product not found with ID: " + productId));

        Supplier supplier = supplierRepository.findById(supplierId)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Supplier not found with ID: " + supplierId));

        importBatch.setProduct(product);
        importBatch.setSupplier(supplier);

        return importBatchRepository.save(importBatch);
    }

    // Get all import batches
    public List<ImportBatch> getAllImportBatches() {
        return importBatchRepository.findAll();
    }

    // Get import batch by ID
    public Optional<ImportBatch> getImportBatchById(Integer id) {
        return importBatchRepository.findById(id);
    }

    // Delete import batch
    public void deleteImportBatch(Integer id) {

        ImportBatch importBatch = importBatchRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Import batch not found with ID: " + id));

        importBatchRepository.delete(importBatch);
    }
}
