package ug.autoxpress.api.service;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;
import ug.autoxpress.api.controller.ProductController;
import ug.autoxpress.api.model.ClinicJob;
import ug.autoxpress.api.model.Customer;
import ug.autoxpress.api.model.ImportBatch;
import ug.autoxpress.api.model.Payment;
import ug.autoxpress.api.model.PaymentType;
import ug.autoxpress.api.model.Product;
import ug.autoxpress.api.model.ProductType;
import ug.autoxpress.api.model.Sale;
import ug.autoxpress.api.model.SaleLine;
import ug.autoxpress.api.model.SaleStatus;
import ug.autoxpress.api.model.Supplier;
import ug.autoxpress.api.repository.ClinicJobRepository;
import ug.autoxpress.api.repository.CustomerRepository;
import ug.autoxpress.api.repository.ImportBatchRepository;
import ug.autoxpress.api.repository.PaymentRepository;
import ug.autoxpress.api.repository.ProductRepository;
import ug.autoxpress.api.repository.SaleRepository;
import ug.autoxpress.api.repository.SupplierRepository;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

/** Small unit tests of the main business rules. No database and no Spring: the repositories are mocks. */
@ExtendWith(MockitoExtension.class)
class BusinessRulesTest {

    @Mock SaleRepository sales;
    @Mock ProductRepository products;
    @Mock CustomerRepository customers;
    @Mock PaymentRepository payments;
    @Mock ClinicJobRepository jobs;
    @Mock ImportBatchRepository batches;
    @Mock SupplierRepository suppliers;

    SaleService saleService;
    PaymentService paymentService;
    ImportService importService;
    ProductController productController;

    @BeforeEach
    void setUp() {
        saleService = new SaleService(sales, products, customers, payments);
        paymentService = new PaymentService(payments, sales, jobs, customers);
        importService = new ImportService(batches, suppliers, products);
        productController = new ProductController(products, batches, sales);
    }

    // ---------- helpers ----------

    private Product product(long id, String sku, String price, int stock, ProductType type) {
        Product p = new Product();
        p.setId(id);
        p.setSku(sku);
        p.setProductType(type);
        p.setResalePrice(new BigDecimal(price));
        p.setQuantityInStock(stock);
        return p;
    }

    private Product tire(long id, String price, int stock) {
        return product(id, "TYR-" + id, price, stock, ProductType.TIRE);
    }

    private Customer customer(long id, String creditLimit, String discountRate) {
        Customer c = new Customer();
        c.setId(id);
        c.setName("Test customer");
        c.setCreditLimit(new BigDecimal(creditLimit));
        c.setDiscountRate(new BigDecimal(discountRate));
        return c;
    }

    private SaleRequest cashSale(long productId, int quantity) {
        return new SaleRequest(1L, PaymentType.CASH, null, null, null, null,
                List.of(new SaleRequest.Item(productId, quantity)));
    }

    private SaleRequest deferredSale(long productId, int quantity, String deposit) {
        return new SaleRequest(1L, PaymentType.DEFERRED, LocalDate.now().plusDays(30),
                deposit == null ? null : new BigDecimal(deposit), null, null,
                List.of(new SaleRequest.Item(productId, quantity)));
    }

    private void assertMoney(String expected, BigDecimal actual) {
        assertEquals(0, new BigDecimal(expected).compareTo(actual), "expected " + expected + " but was " + actual);
    }

    /** A clinic job request: 4 tires x 20000 = 80000, to be paid by cash. */
    private ClinicJobRequest clinicRequest() {
        return new ClinicJobRequest(1L, "UBA 123X", null, "Wheel balancing", 4, new BigDecimal("20000"), "CASH", null);
    }

    /** Pretend to be the database: give the saved clinic job an id. */
    private void jobSaveGivesId(long id) {
        when(jobs.save(any(ClinicJob.class))).thenAnswer(call -> {
            ClinicJob job = call.getArgument(0);
            job.setId(id);
            return job;
        });
    }

    // ---------- 1. subtotal, discount, VAT, total ----------

    @Test
    void invoiceAmountsAreCalculatedFromDiscountAndVat() {
        // 3 x 100000 = 300000; discount 10 % = 30000; taxable 270000; VAT 18 % = 48600; total 318600
        when(customers.findById(1L)).thenReturn(Optional.of(customer(1, "0", "10")));
        when(products.findById(1L)).thenReturn(Optional.of(tire(1, "100000", 10)));
        when(sales.save(any(Sale.class))).thenAnswer(call -> call.getArgument(0));

        Sale sale = saleService.create(cashSale(1, 3));

        assertMoney("300000", sale.getSubtotal());
        assertMoney("30000", sale.getDiscount());
        assertMoney("48600", sale.getVat());
        assertMoney("318600", sale.getTotal());
    }

    @Test
    void invoiceAmountsAreRoundedHalfUpToWholeShillings() {
        // 12345 x 10.5 / 100 = 1296.225 -> 1296; taxable 11049; VAT = 1988.82 -> 1989; total 13038
        when(customers.findById(1L)).thenReturn(Optional.of(customer(1, "0", "10.5")));
        when(products.findById(1L)).thenReturn(Optional.of(tire(1, "12345", 10)));
        when(sales.save(any(Sale.class))).thenAnswer(call -> call.getArgument(0));

        Sale sale = saleService.create(cashSale(1, 1));

        assertMoney("12345", sale.getSubtotal());
        assertMoney("1296", sale.getDiscount());
        assertMoney("1989", sale.getVat());
        assertMoney("13038", sale.getTotal());
    }

    // ---------- 2. cash sale paid in full ----------

    @Test
    void cashSaleIsPaidInFullWithTheFinalTotal() {
        Product tire = tire(1, "100000", 10);
        when(customers.findById(1L)).thenReturn(Optional.of(customer(1, "0", "10")));
        when(products.findById(1L)).thenReturn(Optional.of(tire));
        when(sales.save(any(Sale.class))).thenAnswer(call -> call.getArgument(0));

        Sale sale = saleService.create(cashSale(1, 3));

        ArgumentCaptor<Payment> saved = ArgumentCaptor.forClass(Payment.class);
        verify(payments).save(saved.capture());
        assertMoney("318600", saved.getValue().getAmount());       // the whole invoice total, VAT included
        assertEquals(7, tire.getQuantityInStock());                // stock went down
        assertMoney("100000", sale.getLines().get(0).getUnitPrice());   // price of the day is kept
    }

    // ---------- 3. deferred sale with a deposit ----------

    @Test
    void deferredSaleCanStartWithADeposit() {
        // 2 x 100000 = 200000; no discount; VAT 36000; total 236000
        when(customers.findById(1L)).thenReturn(Optional.of(customer(1, "1000000", "0")));
        when(products.findById(1L)).thenReturn(Optional.of(tire(1, "100000", 10)));
        when(sales.activeDeferredTotal(1L)).thenReturn(BigDecimal.ZERO);
        when(payments.paidOnActiveDeferredSales(1L)).thenReturn(BigDecimal.ZERO);
        when(sales.save(any(Sale.class))).thenAnswer(call -> call.getArgument(0));

        Sale sale = saleService.create(deferredSale(1, 2, "100000"));

        assertMoney("236000", sale.getTotal());
        assertEquals(PaymentType.DEFERRED, sale.getPaymentType());
        ArgumentCaptor<Payment> saved = ArgumentCaptor.forClass(Payment.class);
        verify(payments).save(saved.capture());
        assertMoney("100000", saved.getValue().getAmount());       // only the deposit, not the whole total
    }

    // ---------- 4. credit limit ----------

    @Test
    void creditLimitIsCheckedAgainstTheFinalTotalWithVat() {
        // The subtotal 100000 is below the limit 110000, but the total with VAT (118000) is above it.
        when(customers.findById(1L)).thenReturn(Optional.of(customer(1, "110000", "0")));
        when(products.findById(1L)).thenReturn(Optional.of(tire(1, "100000", 10)));
        when(sales.activeDeferredTotal(1L)).thenReturn(BigDecimal.ZERO);
        when(payments.paidOnActiveDeferredSales(1L)).thenReturn(BigDecimal.ZERO);

        assertThrows(ResponseStatusException.class, () -> saleService.create(deferredSale(1, 1, null)));
        verify(sales, never()).save(any());
    }

    @Test
    void depositReducesTheNewDebtThatIsCheckedAgainstTheCreditLimit() {
        // Total 118000, deposit 20000: the new debt is 98000, which is within the limit 110000.
        when(customers.findById(1L)).thenReturn(Optional.of(customer(1, "110000", "0")));
        when(products.findById(1L)).thenReturn(Optional.of(tire(1, "100000", 10)));
        when(sales.activeDeferredTotal(1L)).thenReturn(BigDecimal.ZERO);
        when(payments.paidOnActiveDeferredSales(1L)).thenReturn(BigDecimal.ZERO);
        when(sales.save(any(Sale.class))).thenAnswer(call -> call.getArgument(0));

        Sale sale = saleService.create(deferredSale(1, 1, "20000"));

        assertMoney("118000", sale.getTotal());
    }

    // ---------- 5. insufficient stock ----------

    @Test
    void saleIsRefusedWhenStockWouldBecomeNegative() {
        Product tire = tire(1, "350000", 2);
        when(customers.findById(1L)).thenReturn(Optional.of(customer(1, "0", "0")));
        when(products.findById(1L)).thenReturn(Optional.of(tire));

        assertThrows(ResponseStatusException.class, () -> saleService.create(cashSale(1, 3)));
        assertEquals(2, tire.getQuantityInStock());
        verify(sales, never()).save(any());
    }

    // ---------- 6. import batch type ----------

    @Test
    void importBatchWithAWrongProductTypeIsRejectedCompletely() {
        Product goodTire = tire(1, "350000", 5);
        Product sparePart = product(2, "SPR-2", "45000", 5, ProductType.SPARE_PART);
        when(suppliers.findById(1L)).thenReturn(Optional.of(new Supplier()));
        when(products.findById(1L)).thenReturn(Optional.of(goodTire));
        when(products.findById(2L)).thenReturn(Optional.of(sparePart));

        ImportRequest request = new ImportRequest("MIXED-1", ProductType.TIRE, 1L, null, null, null, List.of(
                new ImportRequest.Line(1L, 10, new BigDecimal("260000"), new BigDecimal("350000")),
                new ImportRequest.Line(2L, 10, new BigDecimal("30000"), new BigDecimal("45000"))));

        assertThrows(ResponseStatusException.class, () -> importService.create(request));
        verify(batches, never()).save(any());
        assertEquals(5, goodTire.getQuantityInStock());            // even the valid tire line changed nothing
        assertEquals(5, sparePart.getQuantityInStock());
    }

    @Test
    void importBatchOfTheRightTypeAddsStockAndSetsThePrice() {
        Product goodTire = tire(1, "300000", 5);
        when(suppliers.findById(1L)).thenReturn(Optional.of(new Supplier()));
        when(products.findById(1L)).thenReturn(Optional.of(goodTire));
        when(batches.save(any(ImportBatch.class))).thenAnswer(call -> call.getArgument(0));

        ImportRequest request = new ImportRequest("OK-1", ProductType.TIRE, 1L, null, null, null, List.of(
                new ImportRequest.Line(1L, 10, new BigDecimal("260000"), new BigDecimal("350000"))));
        ImportBatch batch = importService.create(request);

        assertEquals(ProductType.TIRE, batch.getBatchType());
        assertEquals(15, goodTire.getQuantityInStock());
        assertMoney("350000", goodTire.getResalePrice());
    }

    // ---------- 7. clinic job and its full payment are saved together ----------

    @Test
    void clinicJobAndItsFullPaymentAreSavedTogether() {
        when(customers.existsById(1L)).thenReturn(true);
        jobSaveGivesId(9L);

        ClinicJob job = paymentService.recordClinicJob(clinicRequest());

        assertMoney("80000", job.getTotal());                       // 4 x 20000
        ArgumentCaptor<Payment> saved = ArgumentCaptor.forClass(Payment.class);
        verify(payments).save(saved.capture());
        assertMoney("80000", saved.getValue().getAmount());         // the payment is the FULL amount
        assertEquals(Long.valueOf(9L), saved.getValue().getClinicJobId());
        assertNull(saved.getValue().getSaleId());                   // a payment belongs to a job OR a sale
        assertEquals("CASH", saved.getValue().getMethod());
    }

    @Test
    void clinicJobIsNotSavedWhenThePaymentFails() throws Exception {
        when(customers.existsById(1L)).thenReturn(true);
        jobSaveGivesId(9L);
        when(payments.save(any(Payment.class))).thenThrow(new RuntimeException("payment could not be saved"));

        // The exception is not swallowed ...
        assertThrows(RuntimeException.class, () -> paymentService.recordClinicJob(clinicRequest()));
        // ... and the method is @Transactional, so Spring rolls back the clinic job that was already inserted.
        // (A unit test with mocks cannot see the database rollback itself; this checks the two things it depends on.)
        assertTrue(PaymentService.class.getMethod("recordClinicJob", ClinicJobRequest.class)
                .isAnnotationPresent(Transactional.class));
    }

    // ---------- 8. a clinic job cannot receive a second payment ----------

    @Test
    void serviceSavesExactlyOnePaymentPerClinicJob() {
        when(customers.existsById(1L)).thenReturn(true);
        jobSaveGivesId(9L);

        paymentService.recordClinicJob(clinicRequest());

        verify(payments, times(1)).save(any(Payment.class));        // one payment, never more
    }

    @Test
    void aSecondPaymentForTheSameClinicJobIsRefusedByTheDatabase() {
        // There is no endpoint that pays an existing clinic job. If a second payment were ever attempted,
        // UNIQUE (clinic_job_id) in the payment table refuses it. Here the "database" refuses it:
        when(customers.existsById(1L)).thenReturn(true);
        jobSaveGivesId(9L);
        when(payments.save(any(Payment.class))).thenThrow(new DataIntegrityViolationException("Duplicate entry '9'"));

        assertThrows(DataIntegrityViolationException.class, () -> paymentService.recordClinicJob(clinicRequest()));
    }

    @Test
    void clinicJobForAnUnknownCustomerIsRejectedAndNothingIsSaved() {
        when(customers.existsById(1L)).thenReturn(false);

        assertThrows(ResponseStatusException.class, () -> paymentService.recordClinicJob(clinicRequest()));
        verify(jobs, never()).save(any());
        verify(payments, never()).save(any());
    }

    // ---------- 9. payment above the sale balance ----------

    @Test
    void paymentsCannotExceedTheInvoiceTotal() {
        Sale sale = new Sale();
        sale.setTotal(new BigDecimal("100000"));
        when(sales.findById(7L)).thenReturn(Optional.of(sale));
        when(payments.totalPaidOnSale(7L)).thenReturn(new BigDecimal("80000"));   // balance = 20000

        PaymentRequest tooMuch = new PaymentRequest(new BigDecimal("30000"), "CASH", null);

        assertThrows(ResponseStatusException.class, () -> paymentService.paySale(7L, tooMuch));
        verify(payments, never()).save(any());
    }

    // ---------- 10. cancelling ----------

    @Test
    void cancellingASaleReturnsTheStock() {
        Product tire = tire(1, "350000", 5);
        SaleLine line = new SaleLine();
        line.setProduct(tire);
        line.setQuantity(2);
        Sale sale = new Sale();
        sale.addLine(line);
        when(sales.findById(7L)).thenReturn(Optional.of(sale));
        when(payments.totalPaidOnSale(7L)).thenReturn(BigDecimal.ZERO);

        saleService.cancel(7L);

        assertEquals(SaleStatus.CANCELLED, sale.getStatus());
        assertEquals(7, tire.getQuantityInStock());
    }

    // ---------- 11. product type cannot change after use ----------

    private Product tireWithDetails() {
        Product p = tire(1, "350000", 5);
        p.setBrand("Bridgestone");
        p.setSize("195/65R15");
        p.setTireCondition("NEW");
        return p;
    }

    /** The same product, edited to become a spare part. */
    private Product changedToSparePart() {
        Product changes = new Product();
        changes.setSku("TYR-1");
        changes.setName("Now a part");
        changes.setProductType(ProductType.SPARE_PART);
        changes.setResalePrice(new BigDecimal("350000"));
        changes.setPartNumber("P-1");
        changes.setCompatibleMake("Toyota");
        changes.setOriginCountry("Japan");
        return changes;
    }

    @Test
    void productTypeCannotChangeAfterItWasImported() {
        Product existing = tireWithDetails();
        when(products.findById(1L)).thenReturn(Optional.of(existing));
        when(batches.productIsUsed(1L)).thenReturn(true);

        assertThrows(ResponseStatusException.class, () -> productController.update(1L, changedToSparePart()));
        assertEquals(ProductType.TIRE, existing.getProductType());
        verify(products, never()).save(any());
    }

    @Test
    void productTypeCannotChangeAfterItWasSold() {
        Product existing = tireWithDetails();
        when(products.findById(1L)).thenReturn(Optional.of(existing));
        when(batches.productIsUsed(1L)).thenReturn(false);
        when(sales.productIsUsed(1L)).thenReturn(true);

        assertThrows(ResponseStatusException.class, () -> productController.update(1L, changedToSparePart()));
        assertEquals(ProductType.TIRE, existing.getProductType());
        verify(products, never()).save(any());
    }

    @Test
    void productTypeCanChangeWhileTheProductIsUnused() {
        Product existing = tireWithDetails();
        when(products.findById(1L)).thenReturn(Optional.of(existing));
        when(batches.productIsUsed(1L)).thenReturn(false);
        when(sales.productIsUsed(1L)).thenReturn(false);
        when(products.save(any(Product.class))).thenAnswer(call -> call.getArgument(0));

        Product updated = productController.update(1L, changedToSparePart());

        assertEquals(ProductType.SPARE_PART, updated.getProductType());
    }

    @Test
    void aUsedProductCanStillBeEditedWhenItsTypeStaysTheSame() {
        Product existing = tireWithDetails();
        Product changes = tireWithDetails();
        changes.setResalePrice(new BigDecimal("360000"));              // only the price changes
        when(products.findById(1L)).thenReturn(Optional.of(existing));
        when(products.save(any(Product.class))).thenAnswer(call -> call.getArgument(0));

        Product updated = productController.update(1L, changes);       // the "is it used?" queries are not even needed

        assertMoney("360000", updated.getResalePrice());
    }
}
