package ug.autoxpress.api.service;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;
import ug.autoxpress.api.model.ClinicJob;
import ug.autoxpress.api.model.Payment;
import ug.autoxpress.api.model.Sale;
import ug.autoxpress.api.model.SaleStatus;
import ug.autoxpress.api.repository.ClinicJobRepository;
import ug.autoxpress.api.repository.CustomerRepository;
import ug.autoxpress.api.repository.PaymentRepository;
import ug.autoxpress.api.repository.SaleRepository;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

/**
 * Payments. A sale can receive a deposit and instalments (many payments).
 * A clinic job is paid once, in full, at the moment it is recorded.
 */
@Service
public class PaymentService {

    private final PaymentRepository paymentRepository;
    private final SaleRepository saleRepository;
    private final ClinicJobRepository clinicJobRepository;
    private final CustomerRepository customerRepository;

    public PaymentService(PaymentRepository paymentRepository, SaleRepository saleRepository,
                          ClinicJobRepository clinicJobRepository, CustomerRepository customerRepository) {
        this.paymentRepository = paymentRepository;
        this.saleRepository = saleRepository;
        this.clinicJobRepository = clinicJobRepository;
        this.customerRepository = customerRepository;
    }

    @Transactional
    public Payment paySale(Long saleId, PaymentRequest request) {
        Sale sale = saleRepository.findById(saleId)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Sale not found"));
        if (sale.getStatus() != SaleStatus.ACTIVE) {
            throw badRequest("Sale " + saleId + " is cancelled and cannot receive payments");
        }
        BigDecimal balance = sale.getTotal().subtract(paymentRepository.totalPaidOnSale(saleId));
        checkNotOverpaid(request.amount(), balance);

        Payment payment = newPayment(request);
        payment.setSaleId(saleId);                       // a sale payment: clinicJobId stays null
        return paymentRepository.save(payment);
    }

    /**
     * Records a completed clinic service AND its full payment in ONE transaction.
     * If the payment cannot be saved (for example the database refuses it), an exception is thrown and Spring
     * undoes the whole transaction, so the clinic job is not saved either.
     * There is no way to pay a clinic job later or in parts: the payment is always the full amount, and the
     * database (UNIQUE clinic_job_id in table payment) allows only one payment per clinic job.
     */
    @Transactional
    public ClinicJob recordClinicJob(ClinicJobRequest request) {
        if (!customerRepository.existsById(request.customerId())) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Customer not found");
        }

        ClinicJob job = new ClinicJob();
        job.setCustomerId(request.customerId());
        job.setVehicleReg(request.vehicleReg().trim());
        job.setJobDate(request.jobDate() == null ? LocalDate.now() : request.jobDate());
        job.setServiceDescription(request.serviceDescription());
        job.setQuantity(request.quantity());
        job.setUnitFee(request.unitFee());
        ClinicJob savedJob = clinicJobRepository.save(job);

        Payment payment = new Payment();
        payment.setClinicJobId(savedJob.getId());        // a clinic payment: saleId stays null
        payment.setAmount(savedJob.getTotal());          // the full amount = quantity x unitFee
        payment.setMethod(request.paymentMethod());
        payment.setReference(request.paymentReference());
        payment.setPaidAt(LocalDateTime.now());
        paymentRepository.save(payment);

        return savedJob;
    }

    public List<Payment> forSale(Long saleId) {
        return paymentRepository.findBySaleIdOrderByPaidAt(saleId);
    }

    public List<Payment> forJob(Long jobId) {
        return paymentRepository.findByClinicJobIdOrderByPaidAt(jobId);
    }

    private Payment newPayment(PaymentRequest request) {
        Payment payment = new Payment();
        payment.setAmount(request.amount());
        payment.setMethod(request.method());
        payment.setReference(request.reference());
        payment.setPaidAt(LocalDateTime.now());
        return payment;
    }

    /** Rule: the payments of a sale must never add up to more than the invoice total. */
    private void checkNotOverpaid(BigDecimal amount, BigDecimal balance) {
        if (amount.compareTo(balance) > 0) {
            throw badRequest("The payment " + amount + " is more than the balance " + balance);
        }
    }

    private ResponseStatusException badRequest(String message) {
        return new ResponseStatusException(HttpStatus.BAD_REQUEST, message);
    }
}
