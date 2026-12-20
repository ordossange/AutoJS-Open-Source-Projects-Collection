package ug.autoxpress.api.controller;

import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;
import ug.autoxpress.api.model.Sale;
import ug.autoxpress.api.service.SaleRequest;
import ug.autoxpress.api.service.SaleService;

import java.util.List;

/** Sales: record a sale (cash or deferred), look at sales, cancel a sale. */
@RestController
@RequestMapping("/api/sales")
public class SaleController {

    private final SaleService saleService;

    public SaleController(SaleService saleService) {
        this.saleService = saleService;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Sale create(@Valid @RequestBody SaleRequest request) {
        return saleService.create(request);
    }

    @GetMapping
    public List<Sale> list(@RequestParam(required = false) Long customerId) {
        return saleService.list(customerId);
    }

    @GetMapping("/{id}")
    public Sale get(@PathVariable Long id) {
        return saleService.find(id);
    }

    @PatchMapping("/{id}/cancel")
    public Sale cancel(@PathVariable Long id) {
        return saleService.cancel(id);
    }
}
