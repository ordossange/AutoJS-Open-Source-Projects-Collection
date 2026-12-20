package autoxpress.controller;

import autoxpress.entity.BatchItem;
import autoxpress.entity.ImportBatch;
import autoxpress.entity.Product;
import autoxpress.entity.Supplier;
import autoxpress.repository.BatchItemRepository;
import autoxpress.repository.ImportBatchRepository;
import autoxpress.repository.ProductRepository;
import autoxpress.repository.SupplierRepository;
import autoxpress.service.StockService;
import java.util.List;
import org.springframework.data.domain.Sort;
import org.springframework.web.bind.annotation.*;

// urls for the 4quire book: suppliers, products and import batches
@RestController
@RequestMapping("/api")
public class StockController {

    private final SupplierRepository supplierRepo;
    private final ProductRepository productRepo;
    private final ImportBatchRepository batchRepo;
    private final BatchItemRepository batchItemRepo;
    private final StockService stockService;

    public StockController(SupplierRepository supplierRepo, ProductRepository productRepo,
                           ImportBatchRepository batchRepo, BatchItemRepository batchItemRepo,
                           StockService stockService) {
        this.supplierRepo = supplierRepo;
        this.productRepo = productRepo;
        this.batchRepo = batchRepo;
        this.batchItemRepo = batchItemRepo;
        this.stockService = stockService;
    }

    @GetMapping("/suppliers")
    public List<Supplier> suppliers() {
        return supplierRepo.findAll(Sort.by("supplierId"));
    }

    @PostMapping("/suppliers")
    public Supplier addSupplier(@RequestBody Supplier s) {
        s.supplierId = null;
        return supplierRepo.save(s);
    }

    @GetMapping("/products")
    public List<Product> products() {
        return productRepo.findAll(Sort.by("productId"));
    }

    @PostMapping("/products")
    public Product addProduct(@RequestBody Product p) {
        p.productId = null;
        p.qtyInStock = 0;   // stock start from 0, it go up when we record a batch
        return productRepo.save(p);
    }

    @GetMapping("/batches")
    public List<ImportBatch> batches() {
        return batchRepo.findAll(Sort.by("batchId"));
    }

    @PostMapping("/batches")
    public ImportBatch addBatch(@RequestBody StockService.BatchRequest req) {
        return stockService.saveBatch(req);
    }

    @GetMapping("/batches/{id}/items")
    public List<BatchItem> batchItems(@PathVariable Integer id) {
        return batchItemRepo.findByBatchId(id);
    }
}
