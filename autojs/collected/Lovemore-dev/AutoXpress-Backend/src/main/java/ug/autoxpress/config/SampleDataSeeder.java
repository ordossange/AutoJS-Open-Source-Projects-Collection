package ug.autoxpress.config;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import ug.autoxpress.model.*;
import ug.autoxpress.repository.ClinicJobRepository;
import ug.autoxpress.repository.CustomerRepository;
import ug.autoxpress.repository.ProductRepository;

import java.math.BigDecimal;
import java.util.List;

@Configuration
public class SampleDataSeeder {

    private static final Logger log = LoggerFactory.getLogger(SampleDataSeeder.class);

    @Bean
    CommandLineRunner seedAutoXpressData(ProductRepository products,
                                         CustomerRepository customers,
                                         ClinicJobRepository clinicJobs) {
        return args -> {
            if (products.count() > 0) {
                return;
            }

            products.saveAll(List.of(
                    new Product("TYR-0001", ProductType.TIRE, "Bridgestone Turanza 195/65R15",
                            "Bridgestone", "195/65R15", Condition.NEW, OriginCountry.JAPAN,
                            new BigDecimal("280000"), new BigDecimal("350000"), 24),
                    new Product("TYR-0002", ProductType.TIRE, "Michelin Energy 205/55R16",
                            "Michelin", "205/55R16", Condition.NEW, OriginCountry.GERMANY,
                            new BigDecimal("360000"), new BigDecimal("450000"), 12),
                    new Product("TYR-0003", ProductType.TIRE, "Toyo Proxes 175/70R13",
                            "Toyo", "175/70R13", Condition.USED, OriginCountry.JAPAN,
                            new BigDecimal("60000"), new BigDecimal("85000"), 3),
                    new Product("PRT-0101", ProductType.SPARE_PART, "Front Brake Pads Set",
                            "Brembo", "Toyota Hilux / Prado", Condition.NEW, OriginCountry.ITALY,
                            new BigDecimal("140000"), new BigDecimal("185000"), 15),
                    new Product("PRT-0102", ProductType.SPARE_PART, "Oil Filter Element",
                            "Bosch", "Subaru Forester / Legacy", Condition.NEW, OriginCountry.KENYA,
                            new BigDecimal("25000"), new BigDecimal("40000"), 30),
                    new Product("PRT-0103", ProductType.SPARE_PART, "Shock Absorber Pair",
                            "KYB", "Toyota Premio / Allion", Condition.NEW, OriginCountry.CHINA,
                            new BigDecimal("210000"), new BigDecimal("280000"), 4)
            ));

            Customer okello = customers.save(new Customer(
                    CustomerType.INDIVIDUAL, "Okello James", "0700112233", "okello@example.ug"));
            Customer cityWorks = customers.save(new Customer(
                    CustomerType.ORGANIZATION, "Kampala City Works Ltd", "0772445566", "procurement@cityworks.ug"));

            clinicJobs.save(new ClinicJob(
                    okello, "UBG 412K", ClinicServiceType.PUNCTURE_REPAIR, 2, "Front left and rear right nails removed"));
            clinicJobs.save(new ClinicJob(
                    cityWorks, "UAM 901T", ClinicServiceType.WHEEL_ALIGNMENT, 4, "Fleet Hilux alignment"));

            log.info("Seeded initial AutoXpress Kisenyi sample products, customers, and clinic jobs.");
        };
    }
}
