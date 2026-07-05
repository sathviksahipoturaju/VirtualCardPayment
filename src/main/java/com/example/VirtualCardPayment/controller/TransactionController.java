package com.example.VirtualCardPayment.controller;

import com.example.VirtualCardPayment.dto.request.CreateTransactionRequest;
import com.example.VirtualCardPayment.dto.request.TransactionFilterRequest;
import com.example.VirtualCardPayment.dto.response.TransactionResponse;
import com.example.VirtualCardPayment.service.TransactionService;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/transactions")
@AllArgsConstructor
public class TransactionController {

    private final TransactionService transactionService;

    @PostMapping("/create")
    public TransactionResponse createTransaction(@Valid @RequestBody CreateTransactionRequest createTransactionRequest,
                                                 HttpServletRequest request) {

        Long userId = (Long) request.getAttribute("userId");
        return transactionService.createTransaction(userId, createTransactionRequest);
    }

    @PostMapping("/filter")
    public List<TransactionResponse> getTransactions(@RequestBody TransactionFilterRequest transactionFilterRequest,
                                                     HttpServletRequest request) {

        Long userId = (Long) request.getAttribute("userId");
        return transactionService.getUserTransactions(userId, transactionFilterRequest);
    }

    @GetMapping("/{transactionId}")
    public TransactionResponse getTransactionById(@PathVariable Long transactionId,
                                                  HttpServletRequest request) {

        Long userId = (Long) request.getAttribute("userId");
        return transactionService.getTransactionById(userId, transactionId);
    }
}
