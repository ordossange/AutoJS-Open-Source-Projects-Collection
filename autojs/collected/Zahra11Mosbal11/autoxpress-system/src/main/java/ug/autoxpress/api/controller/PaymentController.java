package ug.autoxpress.api.controller;

import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;
import ug.autoxpress.api.model.Payment;
import ug.autoxpress.api.service.PaymentRequest;
import ug.autoxpress.api.service.PaymentService;

import java.util.List;

/** Payments of a sale (instalments). A clinic job is paid when it is created, see ClinicJobController. */
@RestController
@RequestMapping("/api")
public class PaymentController {

    private final PaymentService paymentService;

    public PaymentController(PaymentService paymentService) {
        this.paymentService = paymentService;
    }

    @PostMapping("/sales/{saleId}/payments")
    @ResponseStatus(HttpStatus.CREATED)
    public Payment paySale(@PathVariable Long saleId, @Valid @RequestBody PaymentRequest request) {
        return paymentService.paySale(saleId, request);
    }

    @GetMapping("/sales/{saleId}/payments")
    public List<Payment> paymentsOfSale(@PathVariable Long saleId) {
        return paymentService.forSale(saleId);
    }

    @GetMapping("/clinic-jobs/{jobId}/payments")
    public List<Payment> paymentsOfJob(@PathVariable Long jobId) {
        return paymentService.forJob(jobId);
    }
}
