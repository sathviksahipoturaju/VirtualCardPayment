package com.example.VirtualCardPayment.dto.response;

import com.example.VirtualCardPayment.enums.TransactionStatus;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class TransactionResponse {

    private Long id;

    private Long virtualCardId;

    private String merchantName;

    private BigDecimal amount;

    private String description;

    private TransactionStatus status;

    private String failureReason;

    private LocalDateTime transactionTime;
}
