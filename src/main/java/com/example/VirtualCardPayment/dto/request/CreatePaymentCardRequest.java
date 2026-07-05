package com.example.VirtualCardPayment.dto.request;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Future;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDate;

@Data
public class CreatePaymentCardRequest {

    @NotBlank(message = "Card number is required")
    @Size(max = 20, message = "Card number cannot exceed 20 characters")
    private String cardNumber;

    @NotBlank(message = "Card holder name is required")
    @Size(max = 100, message = "Card holder name cannot exceed 100 characters")
    private String cardHolderName;

    @NotNull(message = "Expiry date is required")
    @Future(message = "Expiry date must be in the future")
    private LocalDate expiryDate;

    @NotBlank(message = "CVV is required")
    @Size(min = 3, max = 10, message = "CVV must be between 3 and 10 characters")
    private String cvv;

    @NotNull(message = "Available balance is required")
    @DecimalMin(value = "0.0", inclusive = true, message = "Available balance cannot be negative")
    private BigDecimal availableBalance;
}
