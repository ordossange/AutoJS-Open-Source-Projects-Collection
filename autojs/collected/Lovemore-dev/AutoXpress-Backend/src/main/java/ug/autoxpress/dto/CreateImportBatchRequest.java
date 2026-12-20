package ug.autoxpress.dto;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import ug.autoxpress.model.OriginCountry;

import java.time.LocalDate;
import java.util.List;

public record CreateImportBatchRequest(
        @NotBlank String batchReference,
        @NotBlank String supplierName,
        @NotNull OriginCountry originCountry,
        @NotNull LocalDate receivedDate,
        @NotEmpty @Valid List<ImportBatchItemRequest> items
) {
}
