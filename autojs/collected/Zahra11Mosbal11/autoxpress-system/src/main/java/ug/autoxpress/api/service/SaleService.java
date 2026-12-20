package ug.autoxpress.api.service;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;
import ug.autoxpress.api.model.Customer;
import ug.autoxpress.api.model.Payment;
import ug.autoxpress.api.model.PaymentType;
import ug.autoxpress.api.model.Product;
import ug.autoxpress.api.model.Sale;
import ug.autoxpress.api.model.SaleLine;
import ug.autoxpress.api.model.SaleStatus;
import ug.autoxpress.api.repository.CustomerRepository;
import ug.autoxpress.api.repository.PaymentRepository;
import ug.autoxpress.api.repository.ProductRepository;
import ug.autoxpress.api.repository.SaleRepository;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

/**
 * Recording a sale is ONE transaction: reduce the stock, calculate the amounts, save the sale and its lines,
 * save the payment.
 * If any rule is broken an exception is thrown and Spring undoes everything (rollback).
 */
@Service
public class SaleService {

    private static final BigDecimal VAT_PERCENT = new BigDecimal("18");
    private static final BigDecimal HUNDRED = new BigDecimal("100");

    private final SaleRepository saleRepository;
    private final ProductRepository productRepository;
    private final CustomerRepository customerRepository;
    private final PaymentRepository paymentRepository;

    public SaleService(SaleRepository saleRepository, ProductRepository productRepository,
                       CustomerRepository customerRepository, PaymentRepository paymentRepository) {
        this.saleRepository = saleRepository;
        this.productRepository = productRepository;
        this.customerRepository = customerRepository;
        this.paymentRepository = paymentRepository;
    }

    @Transactional
    public Sale create(SaleRequest request) {
        Customer customer = customerRepository.findById(request.customerId())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Customer not found"));

        LocalDate today = LocalDate.now();
        Sale sale = new Sale();
        sale.setCustomer(customer);
        sale.setSaleDate(today);
        sale.setPaymentType(request.paymentType());
        sale.setStatus(SaleStatus.ACTIVE);

        // Rule: a deferred sale must have a due date
        if (request.paymentType() == PaymentType.DEFERRED) {
            if (request.dueDate() == null || request.dueDate().isBefore(today)) {
                throw badRequest("A deferred sale needs a due date that is today or later");
            }
            sale.setDueDate(request.dueDate());
        }

        // One sale line per product. Stock goes down and the CURRENT price is copied into the line.
        BigDecimal subtotal = BigDecimal.ZERO;
        for (SaleRequest.Item item : request.items()) {
            Product product = productRepository.findById(item.productId())
                    .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND,
                            "Product " + item.productId() + " not found"));

            // Rule: stock can never become negative
            if (product.getQuantityInStock() < item.quantity()) {
                throw badRequest("Not enough stock for " + product.getSku() + ": requested "
                        + item.quantity() + ", available " + product.getQuantityInStock());
            }
            product.setQuantityInStock(product.getQuantityInStock() - item.quantity());

            SaleLine line = new SaleLine();
            line.setProduct(product);
            line.setQuantity(item.quantity());
            line.setUnitPrice(product.getResalePrice());                       // price at the time of sale
            line.setLineTotal(product.getResalePrice().multiply(BigDecimal.valueOf(item.quantity())));
            sale.addLine(line);
            subtotal = subtotal.add(line.getLineTotal());
        }

        // The invoice amounts (whole shillings, rounded HALF_UP) are saved on the sale, so the invoice never changes.
        //   discount = subtotal x discount rate / 100      taxable = subtotal - discount
        //   vat      = 18 % of taxable                     total   = taxable + vat
        BigDecimal discount = subtotal.multiply(customer.getDiscountRate()).divide(HUNDRED, 0, RoundingMode.HALF_UP);
        BigDecimal taxable = subtotal.subtract(discount);
        BigDecimal vat = taxable.multiply(VAT_PERCENT).divide(HUNDRED, 0, RoundingMode.HALF_UP);
        BigDecimal total = taxable.add(vat);
        sale.setSubtotal(subtotal);
        sale.setDiscount(discount);
        sale.setVat(vat);
        sale.setTotal(total);

        // Rule: a cash sale is fully paid now. A deferred sale may start with a deposit.
        BigDecimal paidNow = BigDecimal.ZERO;
        if (request.paymentType() == PaymentType.CASH) {
            paidNow = total;
        } else if (request.amountPaid() != null) {
            paidNow = request.amountPaid();
        }
        // Rule: payments must not exceed the invoice total
        if (paidNow.compareTo(total) > 0) {
            throw badRequest("The payment " + paidNow + " is more than the invoice total " + total);
        }

        // Rule: a deferred sale must respect the customer's credit limit.
        // The new debt is the final invoice total (with discount and VAT) minus what is paid now.
        if (request.paymentType() == PaymentType.DEFERRED) {
            checkCreditLimit(customer, total.subtract(paidNow));
        }

        Sale saved = saleRepository.save(sale);          // also saves the lines (cascade)
        if (paidNow.signum() > 0) {
            Payment payment = new Payment();
            payment.setSaleId(saved.getId());
            payment.setAmount(paidNow);
            payment.setMethod(request.paymentMethod() == null ? "CASH" : request.paymentMethod());
            payment.setReference(request.reference());
            payment.setPaidAt(LocalDateTime.now());
            paymentRepository.save(payment);
        }
        return saved;
    }

    /**
     * Cancelling puts the stock back. A cancelled sale is ignored by the reports and the credit limit.
     * A sale that already has payments cannot be cancelled (this project has no refunds).
     */
    @Transactional
    public Sale cancel(Long saleId) {
        Sale sale = saleRepository.findById(saleId)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Sale not found"));
        if (sale.getStatus() == SaleStatus.CANCELLED) {
            throw badRequest("Sale " + saleId + " is already cancelled");
        }
        BigDecimal paid = paymentRepository.totalPaidOnSale(saleId);
        if (paid.signum() > 0) {
            throw badRequest("Sale " + saleId + " already has payments of " + paid + " and cannot be cancelled");
        }
        for (SaleLine line : sale.getLines()) {
            Product product = line.getProduct();
            product.setQuantityInStock(product.getQuantityInStock() + line.getQuantity());
        }
        sale.setStatus(SaleStatus.CANCELLED);
        return sale;
    }

    public Sale find(Long saleId) {
        return saleRepository.findById(saleId)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Sale not found"));
    }

    public List<Sale> list(Long customerId) {
        if (customerId == null) {
            return saleRepository.findAll();
        }
        return saleRepository.findByCustomerIdOrderByIdDesc(customerId);
    }

    /** What the customer still owes on credit + the new debt must stay within the credit limit. */
    private void checkCreditLimit(Customer customer, BigDecimal newDebt) {
        BigDecimal alreadyOwed = saleRepository.activeDeferredTotal(customer.getId())
                .subtract(paymentRepository.paidOnActiveDeferredSales(customer.getId()));
        if (alreadyOwed.add(newDebt).compareTo(customer.getCreditLimit()) > 0) {
            throw badRequest("Credit limit " + customer.getCreditLimit() + " exceeded for " + customer.getName()
                    + " (already owes " + alreadyOwed + ", new debt " + newDebt + ")");
        }
    }

    private ResponseStatusException badRequest(String message) {
        return new ResponseStatusException(HttpStatus.BAD_REQUEST, message);
    }
}
