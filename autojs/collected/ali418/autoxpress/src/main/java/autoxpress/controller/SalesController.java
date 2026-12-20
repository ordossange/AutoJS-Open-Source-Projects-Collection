package autoxpress.controller;

import autoxpress.entity.Customer;
import autoxpress.entity.Sale;
import autoxpress.entity.SaleItem;
import autoxpress.repository.CustomerRepository;
import autoxpress.repository.SaleItemRepository;
import autoxpress.repository.SaleRepository;
import autoxpress.service.SalesService;
import java.math.BigDecimal;
import java.util.List;
import java.util.Map;
import org.springframework.data.domain.Sort;
import org.springframework.web.bind.annotation.*;

// urls for the sales book: customers, sales and payments
@RestController
@RequestMapping("/api")
public class SalesController {

    private final CustomerRepository customerRepo;
    private final SaleRepository saleRepo;
    private final SaleItemRepository saleItemRepo;
    private final SalesService salesService;

    public SalesController(CustomerRepository customerRepo, SaleRepository saleRepo,
                           SaleItemRepository saleItemRepo, SalesService salesService) {
        this.customerRepo = customerRepo;
        this.saleRepo = saleRepo;
        this.saleItemRepo = saleItemRepo;
        this.salesService = salesService;
    }

    @GetMapping("/customers")
    public List<Customer> customers() {
        return customerRepo.findAll(Sort.by("customerId"));
    }

    @PostMapping("/customers")
    public Customer addCustomer(@RequestBody Customer c) {
        c.customerId = null;
        return customerRepo.save(c);
    }

    @GetMapping("/sales")
    public List<Sale> sales() {
        return saleRepo.findAll(Sort.by("saleId"));
    }

    @PostMapping("/sales")
    public Sale newSale(@RequestBody SalesService.SaleRequest req) {
        return salesService.createSale(req);
    }

    @GetMapping("/sales/{id}/items")
    public List<SaleItem> saleItems(@PathVariable Integer id) {
        return saleItemRepo.findBySaleId(id);
    }

    // body is like {"amount": 50000}
    @PostMapping("/sales/{id}/payments")
    public Sale pay(@PathVariable Integer id, @RequestBody Map<String, BigDecimal> body) {
        return salesService.addPayment(id, body.get("amount"));
    }
}
