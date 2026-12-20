package com.autoxpress.autoxpress;

import com.autoxpress.autoxpress.controller.DashboardController;
import com.autoxpress.autoxpress.entity.*;
import com.autoxpress.autoxpress.repository.*;
import com.autoxpress.autoxpress.service.PaymentService;
import jakarta.servlet.ServletException;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.context.WebApplicationContext;
import org.springframework.web.servlet.mvc.support.RedirectAttributesModelMap;

import java.math.BigDecimal;
import java.time.LocalDate;

import static org.hamcrest.Matchers.*;
import static org.junit.jupiter.api.Assertions.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@Transactional
class AutoxpressApplicationTests {

    @Autowired private ProductRepository productRepo;
    @Autowired private BatchRepository batchRepo;
    @Autowired private CustomerRepository customerRepo;
    @Autowired private SaleRepository saleRepo;
    @Autowired private ClinicServiceRepository clinicRepo;
    @Autowired private DashboardController dashboardController;
    @Autowired private PaymentService paymentService;
    @Autowired private WebApplicationContext webApplicationContext;

    private MockMvc mockMvc;

    @BeforeEach
    void setUpMockMvc() {
        this.mockMvc = MockMvcBuilders.webAppContextSetup(webApplicationContext).build();
    }

    @Test
    void contextLoads() {
        assertNotNull(dashboardController);
    }

    @Test
    void testAddProductAndBatch() {
        Product product = productRepo.save(new Product(null, "Test Michelin Tire", "TIRE", "NEW"));
        assertNotNull(product.getId());

        Batch batch = batchRepo.save(new Batch(
                null, "TEST-BATCH-001", "France", LocalDate.now(),
                new BigDecimal("200000.00"), new BigDecimal("300000.00"), 15, product
        ));
        assertNotNull(batch.getId());
        assertEquals(15, batch.getQtyAvailable());
        assertEquals("France", batch.getOriginCountry());
    }

    @Test
    void testCashSaleDeductsStockAndSetsPaid() {
        Product product = productRepo.save(new Product(null, "Test Tire Cash", "TIRE", "NEW"));
        Batch batch = batchRepo.save(new Batch(
                null, "TEST-CASH-01", "Japan", LocalDate.now(),
                new BigDecimal("250000.00"), new BigDecimal("350000.00"), 10, product
        ));
        Customer customer = customerRepo.save(new Customer(null, "Cash Client", "+256700000001", "INDIVIDUAL"));

        RedirectAttributesModelMap attrs = new RedirectAttributesModelMap();
        dashboardController.addSale(customer.getId(), batch.getId(), 3, "CASH", attrs);

        Batch updatedBatch = batchRepo.findById(batch.getId()).orElseThrow();
        assertEquals(7, updatedBatch.getQtyAvailable());

        Sale savedSale = saleRepo.findAll().stream()
                .filter(s -> s.getCustomer().getId().equals(customer.getId()))
                .findFirst().orElseThrow();
        assertEquals("PAID", savedSale.getStatus());
        assertEquals(0, new BigDecimal("1050000.00").compareTo(savedSale.getTotalAmount()));
    }

    @Test
    void testOversellingIsRejected() {
        Product product = productRepo.save(new Product(null, "Limited Tire", "TIRE", "NEW"));
        Batch batch = batchRepo.save(new Batch(
                null, "TEST-OVER-01", "Germany", LocalDate.now(),
                new BigDecimal("200000.00"), new BigDecimal("280000.00"), 2, product
        ));
        Customer customer = customerRepo.save(new Customer(null, "Over Client", "+256700000002", "INDIVIDUAL"));

        RedirectAttributesModelMap attrs = new RedirectAttributesModelMap();
        dashboardController.addSale(customer.getId(), batch.getId(), 5, "CASH", attrs);

        Batch unchangedBatch = batchRepo.findById(batch.getId()).orElseThrow();
        assertEquals(2, unchangedBatch.getQtyAvailable());
        assertTrue(attrs.getFlashAttributes().containsKey("errorMsg"));
    }

    @Test
    void testDeferredSalePartialAndFullPayments() {
        Product product = productRepo.save(new Product(null, "Fleet Truck Tire", "TIRE", "NEW"));
        Batch batch = batchRepo.save(new Batch(
                null, "TEST-DEF-01", "Kenya", LocalDate.now(),
                new BigDecimal("300000.00"), new BigDecimal("400000.00"), 20, product
        ));
        Customer customer = customerRepo.save(new Customer(null, "Fleet Corp", "+256700000003", "ORGANIZATION"));

        RedirectAttributesModelMap attrs = new RedirectAttributesModelMap();
        dashboardController.addSale(customer.getId(), batch.getId(), 4, "DEFERRED", attrs);

        Sale deferredSale = saleRepo.findAll().stream()
                .filter(s -> s.getCustomer().getId().equals(customer.getId()))
                .findFirst().orElseThrow();
        assertEquals("PENDING", deferredSale.getStatus());
        assertEquals(0, new BigDecimal("1600000.00").compareTo(deferredSale.getOutstandingBalance()));

        // Partial payment
        paymentService.recordPayment(deferredSale.getId(), new BigDecimal("600000.00"));
        Sale partialSale = saleRepo.findById(deferredSale.getId()).orElseThrow();
        assertEquals("PARTIALLY_PAID", partialSale.getStatus());
        assertEquals(0, new BigDecimal("1000000.00").compareTo(partialSale.getOutstandingBalance()));

        // Overpayment rejected
        assertThrows(IllegalArgumentException.class, () ->
                paymentService.recordPayment(deferredSale.getId(), new BigDecimal("1500000.00"))
        );

        // Final remaining payment
        paymentService.recordPayment(deferredSale.getId(), new BigDecimal("1000000.00"));
        Sale settledSale = saleRepo.findById(deferredSale.getId()).orElseThrow();
        assertEquals("PAID", settledSale.getStatus());
        assertEquals(0, BigDecimal.ZERO.compareTo(settledSale.getOutstandingBalance()));
    }

    @Test
    void testClinicServiceCreation() {
        Customer customer = customerRepo.save(new Customer(null, "Clinic Client", "+256700000004", "INDIVIDUAL"));
        RedirectAttributesModelMap attrs = new RedirectAttributesModelMap();
        dashboardController.addClinicService("UBZ 999K", customer.getId(), "Wheel Balancing", new BigDecimal("50000.00"), "UNPAID", attrs);

        boolean exists = clinicRepo.findAll().stream()
                .anyMatch(c -> "UBZ 999K".equals(c.getVehiclePlate()));
        assertTrue(exists);
    }

    @Test
    void testInvalidPaymentTypeIsRejected() {
        Product product = productRepo.save(new Product(null, "Invalid Pay Tire", "TIRE", "NEW"));
        Batch batch = batchRepo.save(new Batch(
                null, "TEST-INV-PAY-01", "UK", LocalDate.now(),
                new BigDecimal("150000.00"), new BigDecimal("220000.00"), 5, product
        ));
        Customer customer = customerRepo.save(new Customer(null, "Invalid Pay Client", "+256700000005", "INDIVIDUAL"));

        RedirectAttributesModelMap attrs = new RedirectAttributesModelMap();
        dashboardController.addSale(customer.getId(), batch.getId(), 1, "CRYPTO", attrs);

        assertTrue(attrs.getFlashAttributes().containsKey("errorMsg"));
        assertEquals(5, batchRepo.findById(batch.getId()).orElseThrow().getQtyAvailable());
    }

    @Test
    void testInvalidClinicPaymentStatusIsRejected() {
        Customer customer = customerRepo.save(new Customer(null, "Invalid Clinic Client", "+256700000006", "INDIVIDUAL"));
        RedirectAttributesModelMap attrs = new RedirectAttributesModelMap();
        dashboardController.addClinicService("UAX 111A", customer.getId(), "Alignment", new BigDecimal("40000.00"), "LATER", attrs);

        assertTrue(attrs.getFlashAttributes().containsKey("errorMsg"));
        boolean exists = clinicRepo.findAll().stream()
                .anyMatch(c -> "UAX 111A".equals(c.getVehiclePlate()));
        assertFalse(exists);
    }

    @Test
    void testInvalidProductCategoryAndCustomerTypeRejected() {
        RedirectAttributesModelMap prodAttrs = new RedirectAttributesModelMap();
        dashboardController.addProduct("Mystery Item", "ELECTRONICS", "NEW", prodAttrs);
        assertTrue(prodAttrs.getFlashAttributes().containsKey("errorMsg"));

        RedirectAttributesModelMap custAttrs = new RedirectAttributesModelMap();
        dashboardController.addCustomer("Unknown Entity", "+256700000007", "GOVERNMENT", custAttrs);
        assertTrue(custAttrs.getFlashAttributes().containsKey("errorMsg"));
    }

    @Test
    void testZeroOrNegativePaymentRejected() {
        Product product = productRepo.save(new Product(null, "Zero Pay Tire", "TIRE", "NEW"));
        Batch batch = batchRepo.save(new Batch(
                null, "TEST-ZERO-01", "UAE", LocalDate.now(),
                new BigDecimal("100000.00"), new BigDecimal("150000.00"), 10, product
        ));
        Customer customer = customerRepo.save(new Customer(null, "Zero Pay Client", "+256700000008", "INDIVIDUAL"));

        RedirectAttributesModelMap attrs = new RedirectAttributesModelMap();
        dashboardController.addSale(customer.getId(), batch.getId(), 2, "DEFERRED", attrs);
        Sale sale = saleRepo.findAll().stream()
                .filter(s -> s.getCustomer().getId().equals(customer.getId()))
                .findFirst().orElseThrow();

        assertThrows(IllegalArgumentException.class, () ->
                paymentService.recordPayment(sale.getId(), BigDecimal.ZERO)
        );
        assertThrows(IllegalArgumentException.class, () ->
                paymentService.recordPayment(sale.getId(), new BigDecimal("-50000.00"))
        );
    }

    @Test
    void testHttpEndpointsAndJsonPayloadWithMockMvc() throws Exception {
        // 1. Test Dashboard HTML endpoint
        mockMvc.perform(get("/"))
                .andExpect(status().isOk())
                .andExpect(view().name("index"))
                .andExpect(model().attributeExists("products", "batches", "sales", "customers", "clinicServices"));

        // 2. Test REST API JSON endpoints and verify actual JSON fields
        mockMvc.perform(get("/api/products"))
                .andExpect(status().isOk())
                .andExpect(content().contentTypeCompatibleWith("application/json"))
                .andExpect(jsonPath("$", isA(java.util.List.class)))
                .andExpect(jsonPath("$[0].name", notNullValue()))
                .andExpect(jsonPath("$[0].category", anyOf(is("TIRE"), is("SPARE_PART"))))
                .andExpect(jsonPath("$[0].itemCondition", anyOf(is("NEW"), is("USED"))));

        mockMvc.perform(get("/api/inventory"))
                .andExpect(status().isOk())
                .andExpect(content().contentTypeCompatibleWith("application/json"))
                .andExpect(jsonPath("$[0].batchCode", notNullValue()))
                .andExpect(jsonPath("$[0].originCountry", notNullValue()));

        mockMvc.perform(get("/api/sales"))
                .andExpect(status().isOk())
                .andExpect(content().contentTypeCompatibleWith("application/json"))
                .andExpect(jsonPath("$", isA(java.util.List.class)));

        mockMvc.perform(get("/api/sales/pending"))
                .andExpect(status().isOk())
                .andExpect(content().contentTypeCompatibleWith("application/json"));

        mockMvc.perform(get("/api/clinic"))
                .andExpect(status().isOk())
                .andExpect(content().contentTypeCompatibleWith("application/json"));

        // 3. Test HTTP POST validation & redirect on DashboardController
        mockMvc.perform(post("/products/add")
                        .param("name", "MockMvc Test Brake Disc")
                        .param("category", "SPARE_PART")
                        .param("itemCondition", "NEW"))
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrl("/"))
                .andExpect(flash().attributeExists("successMsg"));
    }

    @Test
    void testRestApiPaymentEndpointValidAndInvalidCases() throws Exception {
        Product product = productRepo.save(new Product(null, "API Pay Tire", "TIRE", "NEW"));
        Batch batch = batchRepo.save(new Batch(
                null, "TEST-API-PAY-01", "Japan", LocalDate.now(),
                new BigDecimal("200000.00"), new BigDecimal("300000.00"), 10, product
        ));
        Customer customer = customerRepo.save(new Customer(null, "API Pay Client", "+256700000009", "ORGANIZATION"));

        RedirectAttributesModelMap attrs = new RedirectAttributesModelMap();
        dashboardController.addSale(customer.getId(), batch.getId(), 2, "DEFERRED", attrs);
        Sale deferredSale = saleRepo.findAll().stream()
                .filter(s -> s.getCustomer().getId().equals(customer.getId()))
                .findFirst().orElseThrow();

        // 1. Valid partial payment via POST /api/payments/{saleId}
        mockMvc.perform(post("/api/payments/" + deferredSale.getId())
                        .param("amount", "250000.00"))
                .andExpect(status().isOk())
                .andExpect(content().contentTypeCompatibleWith("application/json"))
                .andExpect(jsonPath("$.id", notNullValue()))
                .andExpect(jsonPath("$.amountPaid", is(250000.00)));

        Sale afterPartial = saleRepo.findById(deferredSale.getId()).orElseThrow();
        assertEquals("PARTIALLY_PAID", afterPartial.getStatus());

        // 2. Zero payment rejected
        assertThrows(ServletException.class, () ->
                mockMvc.perform(post("/api/payments/" + deferredSale.getId())
                        .param("amount", "0"))
        );

        // 3. Overpayment exceeding remaining balance (350,000) rejected
        assertThrows(ServletException.class, () ->
                mockMvc.perform(post("/api/payments/" + deferredSale.getId())
                        .param("amount", "500000.00"))
        );

        // 4. Final settlement payment via POST /api/payments/{saleId}
        mockMvc.perform(post("/api/payments/" + deferredSale.getId())
                        .param("amount", "350000.00"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.amountPaid", is(350000.00)));

        Sale settledSale = saleRepo.findById(deferredSale.getId()).orElseThrow();
        assertEquals("PAID", settledSale.getStatus());
        assertEquals(0, BigDecimal.ZERO.compareTo(settledSale.getOutstandingBalance()));
    }
}