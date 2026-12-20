package ug.autoxpress.controller;

import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import ug.autoxpress.dto.CreateSaleRequest;
import ug.autoxpress.dto.SaleResponse;
import ug.autoxpress.model.PaymentType;
import ug.autoxpress.service.SaleService;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/sales")
public class SaleController {

    private final SaleService saleService;

    public SaleController(SaleService saleService) {
        this.saleService = saleService;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public SaleResponse createSale(@Valid @RequestBody CreateSaleRequest request) {
        return saleService.createSale(request);
    }

    @GetMapping
    public List<SaleResponse> listSales(@RequestParam(required = false) PaymentType paymentType) {
        return saleService.listSales(paymentType);
    }

    @GetMapping("/overdue")
    public List<SaleResponse> listOverdue() {
        return saleService.listOverdueSales();
    }

    @PostMapping("/{id}/payments")
    public SaleResponse recordPayment(@PathVariable Long id, @RequestBody Map<String, BigDecimal> body) {
        BigDecimal amount = body.get("amount");
        return saleService.settleDeferredPayment(id, amount);
    }
}
