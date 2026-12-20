package com.autoxpress.autoxpress.controller;

import com.autoxpress.autoxpress.entity.*;
import com.autoxpress.autoxpress.repository.*;
import com.autoxpress.autoxpress.service.PaymentService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.Set;

@Controller
@RequiredArgsConstructor
public class DashboardController {

    private static final Set<String> VALID_CATEGORIES = Set.of("TIRE", "SPARE_PART");
    private static final Set<String> VALID_CONDITIONS = Set.of("NEW", "USED");
    private static final Set<String> VALID_CUSTOMER_TYPES = Set.of("INDIVIDUAL", "ORGANIZATION");
    private static final Set<String> VALID_PAYMENT_TYPES = Set.of("CASH", "DEFERRED");
    private static final Set<String> VALID_CLINIC_STATUSES = Set.of("PAID", "UNPAID");

    private final BatchRepository batchRepo;
    private final ProductRepository productRepo;
    private final SaleRepository saleRepo;
    private final PaymentRepository paymentRepo;
    private final ClinicServiceRepository clinicRepo;
    private final CustomerRepository customerRepo;
    private final PaymentService paymentService;

    @GetMapping("/")
    public String showDashboard(Model model) {
        model.addAttribute("batches", batchRepo.findAll());
        model.addAttribute("products", productRepo.findAll());
        model.addAttribute("sales", saleRepo.findAll());
        model.addAttribute("payments", paymentRepo.findAll());
        model.addAttribute("clinicServices", clinicRepo.findAll());
        model.addAttribute("customers", customerRepo.findAll());
        return "index";
    }

    // 1. Add New Product (Master Catalog)
    @PostMapping("/products/add")
    public String addProduct(@RequestParam String name,
                             @RequestParam String category,
                             @RequestParam String itemCondition,
                             RedirectAttributes redirectAttributes) {
        if (name == null || name.trim().isEmpty()) {
            redirectAttributes.addFlashAttribute("errorMsg", "Product name cannot be empty.");
            return "redirect:/";
        }
        String normalizedCategory = category != null ? category.trim().toUpperCase() : "";
        if (!VALID_CATEGORIES.contains(normalizedCategory)) {
            redirectAttributes.addFlashAttribute("errorMsg", "Invalid product category. Must be TIRE or SPARE_PART.");
            return "redirect:/";
        }
        String normalizedCondition = itemCondition != null ? itemCondition.trim().toUpperCase() : "";
        if (!VALID_CONDITIONS.contains(normalizedCondition)) {
            redirectAttributes.addFlashAttribute("errorMsg", "Invalid item condition. Must be NEW or USED.");
            return "redirect:/";
        }

        Product product = new Product(null, name.trim(), normalizedCategory, normalizedCondition);
        productRepo.save(product);
        redirectAttributes.addFlashAttribute("successMsg", "Product '" + name.trim() + "' added to catalog!");
        return "redirect:/";
    }

    // 2. Add New Customer
    @PostMapping("/customers/add")
    public String addCustomer(@RequestParam String name,
                              @RequestParam String phone,
                              @RequestParam String customerType,
                              RedirectAttributes redirectAttributes) {
        if (name == null || name.trim().isEmpty()) {
            redirectAttributes.addFlashAttribute("errorMsg", "Customer name cannot be empty.");
            return "redirect:/";
        }
        String normalizedType = customerType != null ? customerType.trim().toUpperCase() : "";
        if (!VALID_CUSTOMER_TYPES.contains(normalizedType)) {
            redirectAttributes.addFlashAttribute("errorMsg", "Invalid customer type. Must be INDIVIDUAL or ORGANIZATION.");
            return "redirect:/";
        }

        Customer customer = new Customer(null, name.trim(), phone != null ? phone.trim() : "", normalizedType);
        customerRepo.save(customer);
        redirectAttributes.addFlashAttribute("successMsg", "Customer '" + name.trim() + "' registered successfully!");
        return "redirect:/";
    }

    // 3. Add New Import Batch (with Origin Country & Import Date)
    @PostMapping("/batches/add")
    public String addBatch(@RequestParam String batchCode,
                           @RequestParam Long productId,
                           @RequestParam String originCountry,
                           @RequestParam(required = false) LocalDate importDate,
                           @RequestParam BigDecimal unitCost,
                           @RequestParam BigDecimal resalePrice,
                           @RequestParam Integer qtyAvailable,
                           RedirectAttributes redirectAttributes) {
        if (batchCode == null || batchCode.trim().isEmpty() || originCountry == null || originCountry.trim().isEmpty()) {
            redirectAttributes.addFlashAttribute("errorMsg", "Batch code and origin country are required.");
            return "redirect:/";
        }
        if (unitCost == null || unitCost.compareTo(BigDecimal.ZERO) <= 0 ||
                resalePrice == null || resalePrice.compareTo(BigDecimal.ZERO) <= 0) {
            redirectAttributes.addFlashAttribute("errorMsg", "Unit cost and resale price must be greater than zero.");
            return "redirect:/";
        }
        if (qtyAvailable == null || qtyAvailable <= 0) {
            redirectAttributes.addFlashAttribute("errorMsg", "Quantity available must be at least 1.");
            return "redirect:/";
        }
        if (batchRepo.existsByBatchCodeIgnoreCase(batchCode.trim())) {
            redirectAttributes.addFlashAttribute("errorMsg", "Batch code '" + batchCode + "' already exists! Use a unique code.");
            return "redirect:/";
        }

        Product product = productRepo.findById(productId).orElseThrow();
        Batch batch = new Batch();
        batch.setBatchCode(batchCode.trim());
        batch.setProduct(product);
        batch.setOriginCountry(originCountry.trim());
        batch.setImportDate(importDate != null ? importDate : LocalDate.now());
        batch.setUnitCost(unitCost);
        batch.setResalePrice(resalePrice);
        batch.setQtyAvailable(qtyAvailable);
        batchRepo.save(batch);

        redirectAttributes.addFlashAttribute("successMsg", "Batch '" + batchCode + "' (" + originCountry + ") recorded in inventory!");
        return "redirect:/";
    }

    // 4. Record Sale Linked to Batch/Product & Deduct Stock Automatically
    @PostMapping("/sales/add")
    @Transactional
    public String addSale(@RequestParam Long customerId,
                          @RequestParam Long batchId,
                          @RequestParam Integer quantity,
                          @RequestParam String paymentType,
                          RedirectAttributes redirectAttributes) {
        if (quantity == null || quantity <= 0) {
            redirectAttributes.addFlashAttribute("errorMsg", "Sale quantity must be at least 1.");
            return "redirect:/";
        }
        String normalizedPaymentType = paymentType != null ? paymentType.trim().toUpperCase() : "";
        if (!VALID_PAYMENT_TYPES.contains(normalizedPaymentType)) {
            redirectAttributes.addFlashAttribute("errorMsg", "Invalid payment type. Must be CASH or DEFERRED.");
            return "redirect:/";
        }

        Batch batch = batchRepo.findById(batchId).orElseThrow();
        if (batch.getQtyAvailable() < quantity) {
            redirectAttributes.addFlashAttribute("errorMsg",
                    "Insufficient stock for batch " + batch.getBatchCode() + "! Available: " + batch.getQtyAvailable());
            return "redirect:/";
        }

        Customer customer = customerRepo.findById(customerId).orElseThrow();
        BigDecimal unitPrice = batch.getResalePrice();
        BigDecimal totalAmount = unitPrice.multiply(BigDecimal.valueOf(quantity));
        String status = "CASH".equals(normalizedPaymentType) ? "PAID" : "PENDING";

        // Deduct stock from batch
        batch.setQtyAvailable(batch.getQtyAvailable() - quantity);
        batchRepo.save(batch);

        // Create Sale and linked SaleItem
        Sale newSale = new Sale();
        newSale.setPaymentType(normalizedPaymentType);
        newSale.setTotalAmount(totalAmount);
        newSale.setStatus(status);
        newSale.setCustomer(customer);

        SaleItem saleItem = new SaleItem();
        saleItem.setBatch(batch);
        saleItem.setQuantity(quantity);
        saleItem.setSoldPrice(unitPrice);
        newSale.addItem(saleItem);

        Sale savedSale = saleRepo.save(newSale);

        // If CASH, automatically record full payment
        if ("PAID".equals(status)) {
            Payment payment = new Payment();
            payment.setAmountPaid(totalAmount);
            payment.setSale(savedSale);
            paymentRepo.save(payment);
        }

        redirectAttributes.addFlashAttribute("successMsg",
                "Sale recorded (" + quantity + " x " + batch.getProduct().getName() + ") and stock updated!");
        return "redirect:/";
    }

    // 5. Record Full or Partial Payment via Unified PaymentService
    @PostMapping("/sales/{id}/pay")
    public String recordSalePayment(@PathVariable Long id,
                                    @RequestParam BigDecimal amountPaid,
                                    RedirectAttributes redirectAttributes) {
        try {
            paymentService.recordPayment(id, amountPaid);
            Sale updatedSale = saleRepo.findById(id).orElseThrow();
            if ("PAID".equals(updatedSale.getStatus())) {
                redirectAttributes.addFlashAttribute("successMsg", "Sale #" + id + " fully settled (PAID)!");
            } else {
                redirectAttributes.addFlashAttribute("successMsg",
                        "Partial payment of " + amountPaid + " UGX recorded. Remaining balance: "
                                + updatedSale.getOutstandingBalance() + " UGX.");
            }
        } catch (IllegalArgumentException e) {
            redirectAttributes.addFlashAttribute("errorMsg", e.getMessage());
        }
        return "redirect:/";
    }

    @PostMapping("/clinic/{id}/pay")
    public String markClinicAsPaid(@PathVariable Long id, RedirectAttributes redirectAttributes) {
        ClinicService service = clinicRepo.findById(id).orElseThrow();
        service.setPaymentStatus("PAID");
        clinicRepo.save(service);
        redirectAttributes.addFlashAttribute("successMsg", "Clinic service #" + id + " marked as PAID!");
        return "redirect:/";
    }

    @PostMapping("/clinic/add")
    public String addClinicService(@RequestParam String vehiclePlate,
                                   @RequestParam Long customerId,
                                   @RequestParam String description,
                                   @RequestParam BigDecimal serviceFee,
                                   @RequestParam String paymentStatus,
                                   RedirectAttributes redirectAttributes) {
        if (serviceFee == null || serviceFee.compareTo(BigDecimal.ZERO) <= 0) {
            redirectAttributes.addFlashAttribute("errorMsg", "Service fee must be greater than zero.");
            return "redirect:/";
        }
        String normalizedStatus = paymentStatus != null ? paymentStatus.trim().toUpperCase() : "";
        if (!VALID_CLINIC_STATUSES.contains(normalizedStatus)) {
            redirectAttributes.addFlashAttribute("errorMsg", "Invalid clinic payment status. Must be PAID or UNPAID.");
            return "redirect:/";
        }

        Customer customer = customerRepo.findById(customerId).orElseThrow();
        ClinicService service = new ClinicService();
        service.setVehiclePlate(vehiclePlate != null ? vehiclePlate.trim() : "");
        service.setDescription(description != null ? description.trim() : "");
        service.setServiceFee(serviceFee);
        service.setPaymentStatus(normalizedStatus);
        service.setCustomer(customer);
        clinicRepo.save(service);
        redirectAttributes.addFlashAttribute("successMsg", "Clinic service recorded for vehicle " + vehiclePlate + "!");
        return "redirect:/";
    }
}