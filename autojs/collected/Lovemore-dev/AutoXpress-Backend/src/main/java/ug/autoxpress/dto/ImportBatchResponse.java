package ug.autoxpress.dto;

import ug.autoxpress.model.ImportBatch;
import ug.autoxpress.model.OriginCountry;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

public record ImportBatchResponse(
        Long id,
        String batchReference,
        String supplierName,
        OriginCountry originCountry,
        LocalDate receivedDate,
        BigDecimal totalCost,
        List<LineSummary> items
) {
    public record LineSummary(String sku, String productName, int quantityReceived, BigDecimal unitCost, BigDecimal lineCost) {
    }

    public static ImportBatchResponse from(ImportBatch batch) {
        List<LineSummary> lines = batch.getItems().stream()
                .map(i -> new LineSummary(
                        i.getProduct().getSku(),
                        i.getProduct().getName(),
                        i.getQuantityReceived(),
                        i.getUnitCost(),
                        i.lineCost()
                ))
                .toList();

        return new ImportBatchResponse(
                batch.getId(),
                batch.getBatchReference(),
                batch.getSupplierName(),
                batch.getOriginCountry(),
                batch.getReceivedDate(),
                batch.getTotalCost(),
                lines
        );
    }
}
