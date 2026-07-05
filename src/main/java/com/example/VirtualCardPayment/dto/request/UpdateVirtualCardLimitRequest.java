package com.example.VirtualCardPayment.dto.request;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.math.BigDecimal;

@Data
public class UpdateVirtualCardLimitRequest {

    @NotNull(message = "Spending limit is required")
    @DecimalMin(value = "0.0", inclusive = true, message = "Spending limit cannot be negative")
    private BigDecimal spendingLimit;
}
