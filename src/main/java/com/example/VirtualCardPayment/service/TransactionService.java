package com.example.VirtualCardPayment.service;

import com.example.VirtualCardPayment.dto.request.CreateTransactionRequest;
import com.example.VirtualCardPayment.dto.request.TransactionFilterRequest;
import com.example.VirtualCardPayment.dto.response.TransactionResponse;

import java.util.List;

public interface TransactionService {

    TransactionResponse createTransaction(Long userId, CreateTransactionRequest request);

    List<TransactionResponse> getUserTransactions(Long userId, TransactionFilterRequest request);

    TransactionResponse getTransactionById(Long userId, Long transactionId);
}
