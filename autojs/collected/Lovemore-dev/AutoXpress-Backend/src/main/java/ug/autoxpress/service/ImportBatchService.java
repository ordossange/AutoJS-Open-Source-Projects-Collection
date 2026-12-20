package ug.autoxpress.service;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import ug.autoxpress.dto.CreateImportBatchRequest;
import ug.autoxpress.dto.ImportBatchItemRequest;
import ug.autoxpress.dto.ImportBatchResponse;
import ug.autoxpress.exception.ResourceNotFoundException;
import ug.autoxpress.model.ImportBatch;
import ug.autoxpress.model.ImportBatchItem;
import ug.autoxpress.model.Product;
import ug.autoxpress.repository.ImportBatchRepository;
import ug.autoxpress.repository.ProductRepository;

import java.util.List;

@Service
public class ImportBatchService {

    private static final Logger log = LoggerFactory.getLogger(ImportBatchService.class);

    private final ImportBatchRepository batchRepository;
    private final ProductRepository productRepository;

    public ImportBatchService(ImportBatchRepository batchRepository, ProductRepository productRepository) {
        this.batchRepository = batchRepository;
        this.productRepository = productRepository;
    }

    @Transactional
    public ImportBatchResponse recordImportBatch(CreateImportBatchRequest req) {
        batchRepository.findByBatchReferenceIgnoreCase(req.batchReference()).ifPresent(existing -> {
            throw new IllegalArgumentException("Import batch already recorded: " + req.batchReference());
        });

        ImportBatch batch = new ImportBatch(
                req.batchReference(),
                req.supplierName(),
                req.originCountry(),
                req.receivedDate()
        );

        for (ImportBatchItemRequest line : req.items()) {
            Product product = productRepository.findBySkuIgnoreCase(line.sku())
                    .orElseThrow(() -> new ResourceNotFoundException("Cannot import unknown SKU: " + line.sku()));

            product.receive(line.quantityReceived(), line.unitCost(), line.resalePrice());
            ImportBatchItem item = new ImportBatchItem(
                    product,
                    line.quantityReceived(),
                    line.unitCost(),
                    line.resalePrice()
            );
            batch.addItem(item);
        }

        ImportBatch saved = batchRepository.save(batch);
        log.info("Recorded import batch {} from {} ({} items, total cost UGX {})",
                saved.getBatchReference(), saved.getOriginCountry(),
                saved.getItems().size(), saved.getTotalCost());

        return ImportBatchResponse.from(saved);
    }

    @Transactional(readOnly = true)
    public List<ImportBatchResponse> listBatches() {
        return batchRepository.findAll().stream()
                .map(ImportBatchResponse::from)
                .toList();
    }
}
