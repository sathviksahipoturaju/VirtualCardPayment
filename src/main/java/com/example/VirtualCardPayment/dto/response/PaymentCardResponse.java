package com.example.VirtualCardPayment.dto.response;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class PaymentCardResponse {

    private Long id;

    private String maskedCardNumber;

    private String cardHolderName;

    private LocalDate expiryDate;

    private BigDecimal availableBalance;

    private LocalDateTime createdAt;
}
