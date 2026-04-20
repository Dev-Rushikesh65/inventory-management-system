package com.inventory.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

@Data
public class QuotationRequest {

    @NotBlank(message = "Customer name is required")
    private String customerName;

    private String customerEmail;

    private String customerPhone;

    private List<QuotationItemRequest> items;

    @NotNull(message = "Tax rate is required")
    private BigDecimal taxRate = BigDecimal.ZERO;

    private String notes;

    private LocalDate validUntil;
}
