package ug.autoxpress.api.service;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;
import ug.autoxpress.api.model.ImportBatch;
import ug.autoxpress.api.model.ImportBatchLine;
import ug.autoxpress.api.model.Product;
import ug.autoxpress.api.model.Supplier;
import ug.autoxpress.api.repository.ImportBatchRepository;
import ug.autoxpress.api.repository.ProductRepository;
import ug.autoxpress.api.repository.SupplierRepository;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

/**
 * Receiving a shipment is ONE transaction: check the products, save the batch and its lines, add the quantities
 * to the stock and set the new resale price of every product. If anything is wrong, nothing is saved.
 */
@Service
public class ImportService {

    private final ImportBatchRepository batchRepository;
    private final SupplierRepository supplierRepository;
    private final ProductRepository productRepository;

    public ImportService(ImportBatchRepository batchRepository, SupplierRepository supplierRepository,
                         ProductRepository productRepository) {
        this.batchRepository = batchRepository;
        this.supplierRepository = supplierRepository;
        this.productRepository = productRepository;
    }

    @Transactional
    public ImportBatch create(ImportRequest request) {
        Supplier supplier = supplierRepository.findById(request.supplierId())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Supplier not found"));

        ImportBatch batch = new ImportBatch();
        batch.setBatchRef(request.batchRef());
        batch.setBatchType(request.batchType());
        batch.setSupplier(supplier);
        batch.setImportDate(request.importDate() == null ? LocalDate.now() : request.importDate());
        batch.setShippingCost(request.shippingCost() == null ? BigDecimal.ZERO : request.shippingCost());
        batch.setCustomsDuty(request.customsDuty() == null ? BigDecimal.ZERO : request.customsDuty());

        // Step 1: check every product. One wrong product rejects the WHOLE import (nothing is changed or saved).
        for (ImportRequest.Line item : request.lines()) {
            Product product = productRepository.findById(item.productId())
                    .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND,
                            "Product " + item.productId() + " not found"));

            // Rule: a TIRE batch holds only tires, a SPARE_PART batch holds only spare parts
            if (product.getProductType() != request.batchType()) {
                throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Product " + product.getSku() + " is a "
                        + product.getProductType() + " but this is a " + request.batchType() + " batch");
            }

            ImportBatchLine line = new ImportBatchLine();
            line.setProduct(product);
            line.setQuantity(item.quantity());
            line.setUnitCost(item.unitCost());
            line.setResalePrice(item.resalePrice());
            batch.addLine(line);
        }

        // Step 2: all products are valid, so the stock goes up and the resale prices change.
        for (ImportBatchLine line : batch.getLines()) {
            Product product = line.getProduct();
            product.setQuantityInStock(product.getQuantityInStock() + line.getQuantity());
            product.setResalePrice(line.getResalePrice());
        }
        return batchRepository.save(batch);       // a duplicate batchRef (or a product twice in one batch) is refused by a UNIQUE constraint (409)
    }

    public List<ImportBatch> list() {
        return batchRepository.findAll();
    }

    public ImportBatch find(Long id) {
        return batchRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Import batch not found"));
    }
}
