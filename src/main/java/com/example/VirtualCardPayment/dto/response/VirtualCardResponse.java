package com.example.VirtualCardPayment.dto.response;

import com.example.VirtualCardPayment.enums.VirtualCardStatus;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class VirtualCardResponse {

    private Long id;

    private String maskedVirtualCardNumber;

    private BigDecimal spendingLimit;

    private BigDecimal spentAmount;

    private LocalDate expiryDate;

    private VirtualCardStatus status;

    private LocalDateTime createdAt;
}
