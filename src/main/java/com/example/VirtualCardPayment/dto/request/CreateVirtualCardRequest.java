package com.example.VirtualCardPayment.dto.request;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Future;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDate;

@Data
public class CreateVirtualCardRequest {

    @NotNull(message = "Payment card id is required")
    private Long paymentCardId;

    @NotNull(message = "Spending limit is required")
    @DecimalMin(value = "0.0", inclusive = true, message = "Spending limit cannot be negative")
    private BigDecimal spendingLimit;

    @NotNull(message = "Expiry date is required")
    @Future(message = "Expiry date must be in the future")
    private LocalDate expiryDate;
}
