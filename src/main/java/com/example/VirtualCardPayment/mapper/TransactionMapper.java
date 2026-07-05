package com.example.VirtualCardPayment.mapper;

import com.example.VirtualCardPayment.dto.request.CreateTransactionRequest;
import com.example.VirtualCardPayment.dto.response.TransactionResponse;
import com.example.VirtualCardPayment.entity.Transactions;

import java.time.LocalDateTime;

public class TransactionMapper {

    public static Transactions toEntity(CreateTransactionRequest request) {
        if (request == null) return null;

        Transactions tx = new Transactions();
        tx.setMerchantName(request.getMerchantName());
        tx.setAmount(request.getAmount());
        tx.setDescription(request.getDescription());
        tx.setTransactionTime(LocalDateTime.now());

        return tx;
    }

    public static TransactionResponse toResponse(Transactions tx) {
        if (tx == null) return null;

        TransactionResponse response = new TransactionResponse();
        response.setId(tx.getId());
        response.setVirtualCardId(tx.getVirtualCard() != null ? tx.getVirtualCard().getId() : null);
        response.setMerchantName(tx.getMerchantName());
        response.setAmount(tx.getAmount());
        response.setDescription(tx.getDescription());
        response.setStatus(tx.getStatus());
        response.setFailureReason(tx.getFailureReason());
        response.setTransactionTime(tx.getTransactionTime());

        return response;
    }
}
