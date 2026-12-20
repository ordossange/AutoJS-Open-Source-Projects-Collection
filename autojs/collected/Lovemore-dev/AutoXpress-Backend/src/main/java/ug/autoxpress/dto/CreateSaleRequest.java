package ug.autoxpress.dto;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import ug.autoxpress.model.PaymentType;

import java.math.BigDecimal;
import java.util.List;

public record CreateSaleRequest(
        @NotNull Long customerId,
        @NotNull PaymentType paymentType,
        BigDecimal depositAmount,
        @NotEmpty @Valid List<SaleLineRequest> items
) {
}
