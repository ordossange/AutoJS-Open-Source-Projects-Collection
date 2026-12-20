package autoxpress.service;

import autoxpress.entity.BatchItem;
import autoxpress.entity.ImportBatch;
import autoxpress.entity.Product;
import autoxpress.repository.BatchItemRepository;
import autoxpress.repository.ImportBatchRepository;
import autoxpress.repository.ProductRepository;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

// the logic of the 4quire book: record a new import batch
@Service
public class StockService {

    // what the browser send to us
    public static class Item {
        public Integer productId;
        public Integer quantity;
        public BigDecimal unitCost;
        public BigDecimal resalePrice;
    }

    public static class BatchRequest {
        public Integer supplierId;
        public LocalDate arrivalDate;
        public String notes;
        public List<Item> items;
    }

    private final ImportBatchRepository batchRepo;
    private final BatchItemRepository itemRepo;
    private final ProductRepository productRepo;

    public StockService(ImportBatchRepository batchRepo, BatchItemRepository itemRepo, ProductRepository productRepo) {
        this.batchRepo = batchRepo;
        this.itemRepo = itemRepo;
        this.productRepo = productRepo;
    }

    // Transactional = all save together or nothing (same as commit / rollback)
    @Transactional
    public ImportBatch saveBatch(BatchRequest req) {
        if (req.supplierId == null) {
            throw new IllegalArgumentException("choose a supplier");
        }
        if (req.items == null || req.items.isEmpty()) {
            throw new IllegalArgumentException("add at least one item");
        }

        ImportBatch batch = new ImportBatch();
        batch.supplierId = req.supplierId;
        if (req.arrivalDate != null) {
            batch.arrivalDate = req.arrivalDate;
        }
        batch.notes = req.notes;
        batch = batchRepo.save(batch);

        for (Item i : req.items) {
            if (i.quantity == null || i.quantity <= 0) {
                throw new IllegalArgumentException("quantity must be more than 0");
            }
            if (i.unitCost == null || i.resalePrice == null) {
                throw new IllegalArgumentException("enter unit cost and resale price");
            }
            Product p = productRepo.findById(i.productId)
                    .orElseThrow(() -> new IllegalArgumentException("product " + i.productId + " not found"));

            BatchItem bi = new BatchItem();
            bi.batchId = batch.batchId;
            bi.productId = p.productId;
            bi.quantity = i.quantity;
            bi.unitCost = i.unitCost;
            bi.resalePrice = i.resalePrice;
            itemRepo.save(bi);

            // the stock go up and we keep the newest cost and price
            p.qtyInStock = p.qtyInStock + i.quantity;
            p.unitCost = i.unitCost;
            p.resalePrice = i.resalePrice;
            productRepo.save(p);
        }
        return batch;
    }
}
