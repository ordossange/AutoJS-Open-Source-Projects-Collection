package ug.autoxpress.service;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import ug.autoxpress.dto.CreateSaleRequest;
import ug.autoxpress.dto.SaleLineRequest;
import ug.autoxpress.dto.SaleResponse;
import ug.autoxpress.exception.InsufficientStockException;
import ug.autoxpress.exception.ResourceNotFoundException;
import ug.autoxpress.model.Customer;
import ug.autoxpress.model.PaymentType;
import ug.autoxpress.model.Product;
import ug.autoxpress.model.Sale;
import ug.autoxpress.model.SaleItem;
import ug.autoxpress.repository.CustomerRepository;
import ug.autoxpress.repository.ProductRepository;
import ug.autoxpress.repository.SaleRepository;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@Service
public class SaleService {

    private static final Logger log = LoggerFactory.getLogger(SaleService.class);

    private final SaleRepository saleRepository;
    private final CustomerRepository customerRepository;
    private final ProductRepository productRepository;

    public SaleService(SaleRepository saleRepository,
                       CustomerRepository customerRepository,
                       ProductRepository productRepository) {
        this.saleRepository = saleRepository;
        this.customerRepository = customerRepository;
        this.productRepository = productRepository;
    }

    @Transactional
    public SaleResponse createSale(CreateSaleRequest req) {
        Customer customer = customerRepository.findById(req.customerId())
                .orElseThrow(() -> new ResourceNotFoundException("Customer not found: " + req.customerId()));

        Sale sale = new Sale(customer, req.paymentType(), req.depositAmount(), LocalDateTime.now());

        for (SaleLineRequest line : req.items()) {
            Product product = productRepository.findBySkuIgnoreCase(line.sku())
                    .orElseThrow(() -> new ResourceNotFoundException("Product not found for SKU: " + line.sku()));

            if (!product.remove(line.quantity())) {
                throw new InsufficientStockException(
                        product.getSku(),
                        line.quantity(),
                        product.getQuantityInStock()
                );
            }

            SaleItem saleItem = new SaleItem(product, line.quantity(), product.getResalePrice());
            sale.addItem(saleItem);
        }

        Sale saved = saleRepository.save(sale);
        log.info("Sale ID={} created for customer ID={} ({}), total UGX {}, balance UGX {}",
                saved.getId(), customer.getId(), saved.getPaymentType(),
                saved.getTotalAmount(), saved.balance());

        return SaleResponse.from(saved);
    }

    @Transactional
    public SaleResponse settleDeferredPayment(Long saleId, BigDecimal paymentAmount) {
        Sale sale = saleRepository.findById(saleId)
                .orElseThrow(() -> new ResourceNotFoundException("Sale not found: " + saleId));

        if (sale.getPaymentType() != PaymentType.DEFERRED) {
            throw new IllegalStateException("Sale " + saleId + " is not a deferred sale");
        }

        sale.recordDeferredPayment(paymentAmount);
        log.info("Recorded deferred payment of UGX {} on sale ID={}, remaining balance UGX {}",
                paymentAmount, saleId, sale.balance());

        return SaleResponse.from(sale);
    }

    @Transactional(readOnly = true)
    public List<SaleResponse> listSales(PaymentType paymentType) {
        List<Sale> sales = (paymentType != null)
                ? saleRepository.findByPaymentType(paymentType)
                : saleRepository.findAll();

        return sales.stream().map(SaleResponse::from).toList();
    }

    @Transactional(readOnly = true)
    public List<SaleResponse> listOverdueSales() {
        LocalDate today = LocalDate.now();
        return saleRepository.findByPaymentType(PaymentType.DEFERRED).stream()
                .filter(s -> s.isOverdue(today))
                .map(SaleResponse::from)
                .toList();
    }
}
