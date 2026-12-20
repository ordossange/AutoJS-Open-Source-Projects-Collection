package ug.autoxpress.dto;

import java.math.BigDecimal;

public record DashboardSummaryResponse(
        long totalProducts,
        long lowStockProductsCount,
        BigDecimal totalInventoryResaleValue,
        long totalSalesCount,
        BigDecimal totalSalesRevenue,
        BigDecimal totalDeferredReceivables,
        long overdueSalesCount,
        long totalClinicJobsCount,
        BigDecimal totalClinicRevenue
) {
}
