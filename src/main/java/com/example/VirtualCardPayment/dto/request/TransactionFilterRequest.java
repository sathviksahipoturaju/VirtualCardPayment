package com.example.VirtualCardPayment.dto.request;

import com.example.VirtualCardPayment.enums.TransactionStatus;
import lombok.Data;

import java.time.LocalDate;

@Data
public class TransactionFilterRequest {

    private Long virtualCardId;

    private String merchantName;

    private TransactionStatus status;

    private LocalDate startDate;

    private LocalDate endDate;

    private Integer page = 0;

    private Integer size = 10;
}
