
package com.autoxpress.service;

import com.autoxpress.entity.SaleItem;
import com.autoxpress.entity.Sale;
import com.autoxpress.entity.Product;
import com.autoxpress.entity.ImportBatch;

import com.autoxpress.exception.ResourceNotFoundException;
import com.autoxpress.exception.BadRequestException;

import com.autoxpress.repository.SaleItemRepository;
import com.autoxpress.repository.SaleRepository;
import com.autoxpress.repository.ProductRepository;
import com.autoxpress.repository.ImportBatchRepository;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.List;

@Service
public class SaleItemService {

    private final SaleItemRepository saleItemRepository;
    private final SaleRepository saleRepository;
    private final ProductRepository productRepository;
    private final ImportBatchRepository importBatchRepository;
    private final SaleService saleService;

    public SaleItemService(
            SaleItemRepository saleItemRepository,
            SaleRepository saleRepository,
            ProductRepository productRepository,
            ImportBatchRepository importBatchRepository,
            SaleService saleService) {

        this.saleItemRepository = saleItemRepository;
        this.saleRepository = saleRepository;
        this.productRepository = productRepository;
        this.importBatchRepository = importBatchRepository;
        this.saleService = saleService;
    }

    // Create sale item
    @Transactional
    public SaleItem createSaleItem(SaleItem saleItem) {

        if (saleItem.getSale() == null ||
                saleItem.getSale().getSaleId() == null) {
            throw new BadRequestException("Sale ID is required");
        }

        if (saleItem.getProduct() == null ||
                saleItem.getProduct().getProductId() == null) {
            throw new BadRequestException("Product ID is required");
        }

        if (saleItem.getImportBatch() == null ||
                saleItem.getImportBatch().getBatchId() == null) {
            throw new BadRequestException("Import batch ID is required");
        }

        if (saleItem.getQuantity() == null ||
                saleItem.getQuantity() <= 0) {
            throw new BadRequestException(
                    "Quantity must be greater than zero");
        }

        if (saleItem.getUnitPrice() == null ||
                saleItem.getUnitPrice().compareTo(BigDecimal.ZERO) <= 0) {
            throw new BadRequestException(
                    "Unit price must be greater than zero");
        }

        Integer saleId = saleItem.getSale().getSaleId();
        Integer productId = saleItem.getProduct().getProductId();
        Integer batchId = saleItem.getImportBatch().getBatchId();

        Sale sale = saleRepository.findById(saleId)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Sale not found with ID: " + saleId));

        Product product = productRepository.findById(productId)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Product not found with ID: " + productId));

        ImportBatch batch = importBatchRepository.findByBatchId(batchId)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Import batch not found with ID: " + batchId));

        if (batch.getProduct() == null ||
                !productId.equals(batch.getProduct().getProductId())) {
            throw new BadRequestException(
                    "Import batch does not belong to the selected product");
        }

        Integer quantityRemaining = batch.getQuantityRemaining();

        if (quantityRemaining == null || quantityRemaining < 0 ||
                quantityRemaining < saleItem.getQuantity()) {
            throw new BadRequestException("Insufficient stock available");
        }

        batch.setQuantityRemaining(
                quantityRemaining - saleItem.getQuantity());
        importBatchRepository.save(batch);

        saleItem.setSale(sale);
        saleItem.setProduct(product);
        saleItem.setImportBatch(batch);

        BigDecimal subtotal = saleItem.getUnitPrice()
                .multiply(BigDecimal.valueOf(saleItem.getQuantity()));

        saleItem.setSubtotal(subtotal);

        SaleItem savedItem = saleItemRepository.save(saleItem);

        saleService.recalculateSale(sale.getSaleId());

        return savedItem;
    }

    // Get all sale items
    public List<SaleItem> getAllSaleItems() {
        return saleItemRepository.findAll();
    }

    // Get sale item by ID
    public SaleItem getSaleItemById(Integer id) {
        return saleItemRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Sale item not found with ID: " + id));
    }

    // Get items by sale ID
    public List<SaleItem> getItemsBySaleId(Integer saleId) {

        if (!saleRepository.existsById(saleId)) {
            throw new ResourceNotFoundException(
                    "Sale not found with ID: " + saleId);
        }

        return saleItemRepository.findBySale_SaleId(saleId);
    }

    // Update sale item
    @Transactional
    public SaleItem updateSaleItem(Integer id, SaleItem updatedItem) {

        SaleItem existingItem = getSaleItemById(id);

        Integer oldSaleId = existingItem.getSale().getSaleId();

        if (updatedItem.getSale() == null ||
                updatedItem.getSale().getSaleId() == null) {
            throw new BadRequestException("Sale ID is required");
        }

        if (updatedItem.getProduct() == null ||
                updatedItem.getProduct().getProductId() == null) {
            throw new BadRequestException("Product ID is required");
        }

        if (updatedItem.getImportBatch() == null ||
                updatedItem.getImportBatch().getBatchId() == null) {
            throw new BadRequestException("Import batch ID is required");
        }

        if (updatedItem.getQuantity() == null ||
                updatedItem.getQuantity() <= 0) {
            throw new BadRequestException(
                    "Quantity must be greater than zero");
        }

        if (updatedItem.getUnitPrice() == null ||
                updatedItem.getUnitPrice().compareTo(BigDecimal.ZERO) <= 0) {
            throw new BadRequestException(
                    "Unit price must be greater than zero");
        }

        Integer saleId = updatedItem.getSale().getSaleId();
        Integer productId = updatedItem.getProduct().getProductId();
        Integer batchId = updatedItem.getImportBatch().getBatchId();

        Sale sale = saleRepository.findById(saleId)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Sale not found with ID: " + saleId));

        Product product = productRepository.findById(productId)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Product not found with ID: " + productId));

        Integer oldBatchId = existingItem.getImportBatch().getBatchId();
        ImportBatch oldBatch;
        ImportBatch batch;

        if (oldBatchId.equals(batchId)) {
            batch = importBatchRepository.findByBatchId(batchId)
                    .orElseThrow(() -> new ResourceNotFoundException(
                            "Import batch not found with ID: " + batchId));
            oldBatch = batch;
        } else if (oldBatchId < batchId) {
            oldBatch = importBatchRepository.findByBatchId(oldBatchId)
                    .orElseThrow(() -> new ResourceNotFoundException(
                            "Import batch not found with ID: " + oldBatchId));
            batch = importBatchRepository.findByBatchId(batchId)
                    .orElseThrow(() -> new ResourceNotFoundException(
                            "Import batch not found with ID: " + batchId));
        } else {
            batch = importBatchRepository.findByBatchId(batchId)
                    .orElseThrow(() -> new ResourceNotFoundException(
                            "Import batch not found with ID: " + batchId));
            oldBatch = importBatchRepository.findByBatchId(oldBatchId)
                    .orElseThrow(() -> new ResourceNotFoundException(
                            "Import batch not found with ID: " + oldBatchId));
        }

        if (batch.getProduct() == null ||
                !productId.equals(batch.getProduct().getProductId())) {
            throw new BadRequestException(
                    "Import batch does not belong to the selected product");
        }

        Integer oldQuantity = existingItem.getQuantity();

        if (oldQuantity == null || oldQuantity <= 0) {
            throw new BadRequestException(
                    "Existing sale item quantity is invalid");
        }

        if (oldBatch.getBatchId().equals(batch.getBatchId())) {
            Integer quantityRemaining = batch.getQuantityRemaining();

            if (quantityRemaining == null || quantityRemaining < 0) {
                throw new BadRequestException("Stock quantity is invalid");
            }

            long availableStock = (long) quantityRemaining + oldQuantity;

            if (availableStock < updatedItem.getQuantity()) {
                throw new BadRequestException("Insufficient stock available");
            }

            long updatedQuantityRemaining =
                    availableStock - updatedItem.getQuantity();

            if (updatedQuantityRemaining > Integer.MAX_VALUE) {
                throw new BadRequestException("Stock quantity is invalid");
            }

            batch.setQuantityRemaining(
                    (int) updatedQuantityRemaining);
            importBatchRepository.save(batch);
        } else {
            Integer oldQuantityRemaining = oldBatch.getQuantityRemaining();
            Integer newQuantityRemaining = batch.getQuantityRemaining();

            if (oldQuantityRemaining == null || oldQuantityRemaining < 0 ||
                    newQuantityRemaining == null || newQuantityRemaining < 0 ||
                    newQuantityRemaining < updatedItem.getQuantity()) {
                throw new BadRequestException("Insufficient stock available");
            }

            long restoredQuantity = (long) oldQuantityRemaining + oldQuantity;

            if (restoredQuantity > Integer.MAX_VALUE) {
                throw new BadRequestException("Stock quantity is invalid");
            }

            oldBatch.setQuantityRemaining(
                    (int) restoredQuantity);
            batch.setQuantityRemaining(
                    newQuantityRemaining - updatedItem.getQuantity());

            importBatchRepository.save(oldBatch);
            importBatchRepository.save(batch);
        }

        existingItem.setSale(sale);
        existingItem.setProduct(product);
        existingItem.setImportBatch(batch);
        existingItem.setQuantity(updatedItem.getQuantity());
        existingItem.setUnitPrice(updatedItem.getUnitPrice());

        BigDecimal subtotal = updatedItem.getUnitPrice()
                .multiply(BigDecimal.valueOf(updatedItem.getQuantity()));

        existingItem.setSubtotal(subtotal);

        SaleItem savedItem = saleItemRepository.save(existingItem);

        saleService.recalculateSale(oldSaleId);

        if (!oldSaleId.equals(sale.getSaleId())) {
            saleService.recalculateSale(sale.getSaleId());
        }

        return savedItem;
    }

    // Delete sale item
    @Transactional
    public void deleteSaleItem(Integer id) {

        SaleItem saleItem = getSaleItemById(id);

        Integer saleId = saleItem.getSale().getSaleId();

        Integer batchId = saleItem.getImportBatch().getBatchId();
        ImportBatch batch = importBatchRepository.findByBatchId(batchId)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Import batch not found with ID: " + batchId));

        Integer quantityRemaining = batch.getQuantityRemaining();
        Integer quantity = saleItem.getQuantity();

        if (quantityRemaining == null || quantityRemaining < 0 ||
                quantity == null || quantity <= 0) {
            throw new BadRequestException("Stock quantity is invalid");
        }

        long restoredQuantity = (long) quantityRemaining + quantity;

        if (restoredQuantity > Integer.MAX_VALUE) {
            throw new BadRequestException("Stock quantity is invalid");
        }

        batch.setQuantityRemaining(
                (int) restoredQuantity);
        importBatchRepository.save(batch);

        saleItemRepository.delete(saleItem);

        saleService.recalculateSale(saleId);
    }
}
