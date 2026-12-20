package ug.autoxpress.service;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import ug.autoxpress.dto.DashboardSummaryResponse;
import ug.autoxpress.model.ClinicJob;
import ug.autoxpress.model.JobStatus;
import ug.autoxpress.model.Product;
import ug.autoxpress.model.Sale;
import ug.autoxpress.repository.ClinicJobRepository;
import ug.autoxpress.repository.ProductRepository;
import ug.autoxpress.repository.SaleRepository;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

@Service
public class DashboardService {

    private final ProductRepository productRepository;
    private final SaleRepository saleRepository;
    private final ClinicJobRepository clinicJobRepository;

    public DashboardService(ProductRepository productRepository,
                            SaleRepository saleRepository,
                            ClinicJobRepository clinicJobRepository) {
        this.productRepository = productRepository;
        this.saleRepository = saleRepository;
        this.clinicJobRepository = clinicJobRepository;
    }

    @Transactional(readOnly = true)
    public DashboardSummaryResponse getSummary() {
        List<Product> products = productRepository.findAll();
        List<Sale> sales = saleRepository.findAll();
        List<ClinicJob> jobs = clinicJobRepository.findAll();
        LocalDate today = LocalDate.now();

        long lowStockCount = products.stream()
                .filter(p -> p.getQuantityInStock() < 5)
                .count();

        BigDecimal inventoryValue = products.stream()
                .map(Product::stockValueAtResale)
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        BigDecimal salesRevenue = sales.stream()
                .map(Sale::getTotalAmount)
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        BigDecimal deferredReceivables = sales.stream()
                .map(Sale::balance)
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        long overdueCount = sales.stream()
                .filter(s -> s.isOverdue(today))
                .count();

        BigDecimal clinicRevenue = jobs.stream()
                .filter(j -> j.getStatus() == JobStatus.PAID)
                .map(ClinicJob::getFeeAmount)
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        return new DashboardSummaryResponse(
                products.size(),
                lowStockCount,
                inventoryValue,
                sales.size(),
                salesRevenue,
                deferredReceivables,
                overdueCount,
                jobs.size(),
                clinicRevenue
        );
    }
}
