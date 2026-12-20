package com.autoxpress.autoxpress.config;

import com.autoxpress.autoxpress.entity.*;
import com.autoxpress.autoxpress.repository.*;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.time.LocalDate;

@Component
@RequiredArgsConstructor
public class DataInitializer implements CommandLineRunner {

    private final ProductRepository productRepo;
    private final BatchRepository batchRepo;
    private final CustomerRepository customerRepo;
    private final SaleRepository saleRepo;
    private final PaymentRepository paymentRepo;
    private final ClinicServiceRepository clinicRepo;

    @Override
    public void run(String... args) {
        if (productRepo.count() > 0) {
            System.out.println("✅ [AutoXpress DB] Database already populated and connected!");
            return;
        }

        // 1. Add Products (Master Catalog)
        Product p1 = productRepo.save(new Product(null, "Pirelli Cinturato P7 205/55 R16", "TIRE", "NEW"));
        Product p2 = productRepo.save(new Product(null, "Continental ContiSport 225/45 R17", "TIRE", "USED"));
        Product p3 = productRepo.save(new Product(null, "Bridgestone Dueler H/T 265/65 R17", "TIRE", "NEW"));
        Product p4 = productRepo.save(new Product(null, "Sameer Yana Heavy Duty Truck Tire", "TIRE", "NEW"));
        Product p5 = productRepo.save(new Product(null, "Toyota Hilux Front Brake Pads", "SPARE_PART", "NEW"));

        // 2. Add Import Batches (Origin Country linked per shipment)
        Batch b1 = batchRepo.save(new Batch(null, "IMP-2026-IT01", "Italy", LocalDate.now().minusDays(20), new BigDecimal("280000.00"), new BigDecimal("360000.00"), 40, p1));
        Batch b2 = batchRepo.save(new Batch(null, "IMP-2026-DE02", "Germany", LocalDate.now().minusDays(15), new BigDecimal("150000.00"), new BigDecimal("220000.00"), 25, p2));
        Batch b3 = batchRepo.save(new Batch(null, "IMP-2026-JP03", "Japan", LocalDate.now().minusDays(10), new BigDecimal("450000.00"), new BigDecimal("580000.00"), 30, p3));
        Batch b4 = batchRepo.save(new Batch(null, "IMP-2026-KE04", "Kenya", LocalDate.now().minusDays(5), new BigDecimal("320000.00"), new BigDecimal("410000.00"), 18, p4));
        Batch b5 = batchRepo.save(new Batch(null, "IMP-2026-CN05", "China", LocalDate.now().minusDays(2), new BigDecimal("65000.00"), new BigDecimal("110000.00"), 50, p5));

        // 3. Add Customers (Individuals & Organizations)
        Customer c1 = customerRepo.save(new Customer(null, "Kampala Logistics Ltd", "+256772112233", "ORGANIZATION"));
        Customer c2 = customerRepo.save(new Customer(null, "Uganda Safari Tours", "+256701445566", "ORGANIZATION"));
        Customer c3 = customerRepo.save(new Customer(null, "David Mukasa", "+256752998877", "INDIVIDUAL"));

        // 4. Add Sales & Deduct Sold Quantities from Batches accurately
        Sale s1 = new Sale();
        s1.setCustomer(c3);
        s1.setPaymentType("CASH");
        s1.setStatus("PAID");
        s1.setTotalAmount(new BigDecimal("720000.00"));
        SaleItem item1 = new SaleItem(null, 2, new BigDecimal("360000.00"), s1, b1);
        s1.addItem(item1);
        Sale savedS1 = saleRepo.save(s1);
        paymentRepo.save(new Payment(null, new BigDecimal("720000.00"), null, savedS1));

        // Deduct 2 units from b1 (40 -> 38)
        b1.setQtyAvailable(b1.getQtyAvailable() - 2);
        batchRepo.save(b1);

        Sale s2 = new Sale();
        s2.setCustomer(c1);
        s2.setPaymentType("DEFERRED");
        s2.setStatus("PARTIALLY_PAID");
        s2.setTotalAmount(new BigDecimal("2320000.00"));
        SaleItem item2 = new SaleItem(null, 4, new BigDecimal("580000.00"), s2, b3);
        s2.addItem(item2);
        Sale savedS2 = saleRepo.save(s2);
        paymentRepo.save(new Payment(null, new BigDecimal("1000000.00"), null, savedS2));

        // Deduct 4 units from b3 (30 -> 26)
        b3.setQtyAvailable(b3.getQtyAvailable() - 4);
        batchRepo.save(b3);

        // 5. Add Tire Clinic Services
        clinicRepo.save(new ClinicService(null, "UBF 412K", "Tubeless Puncture Repair & Wheel Balancing", new BigDecimal("35000.00"), null, "PAID", c3));
        clinicRepo.save(new ClinicService(null, "UAK 889M", "Fleet Tire Rotation & Alignment (4 Trucks)", new BigDecimal("240000.00"), null, "UNPAID", c2));

        System.out.println("✅ [AutoXpress DB] Sample data inserted and stock reconciled across all 7 tables!");
    }
}