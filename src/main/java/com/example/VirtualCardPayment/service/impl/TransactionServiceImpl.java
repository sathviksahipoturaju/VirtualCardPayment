package com.example.VirtualCardPayment.service.impl;

import com.example.VirtualCardPayment.dto.request.CreateTransactionRequest;
import com.example.VirtualCardPayment.dto.request.TransactionFilterRequest;
import com.example.VirtualCardPayment.dto.response.TransactionResponse;
import com.example.VirtualCardPayment.entity.Transactions;
import com.example.VirtualCardPayment.entity.VirtualCard;
import com.example.VirtualCardPayment.enums.TransactionStatus;
import com.example.VirtualCardPayment.enums.VirtualCardStatus;
import com.example.VirtualCardPayment.mapper.TransactionMapper;
import com.example.VirtualCardPayment.repository.TransactionsRepository;
import com.example.VirtualCardPayment.repository.VirtualCardRepository;
import com.example.VirtualCardPayment.service.TransactionService;
import com.example.VirtualCardPayment.specification.TransactionSpecification;
import lombok.AllArgsConstructor;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@Service
@AllArgsConstructor
public class TransactionServiceImpl implements TransactionService {

    private final TransactionsRepository transactionRepository;
    private final VirtualCardRepository virtualCardRepository;

    @Override
    public TransactionResponse createTransaction(Long userId, CreateTransactionRequest request) {

        VirtualCard card = virtualCardRepository.findByIdAndUserId(
                request.getVirtualCardId(), userId
        ).orElseThrow(() -> new RuntimeException("Virtual card not found"));

        if (card.getStatus() != VirtualCardStatus.ACTIVE) {
            return failTransaction(request, card, "Card is not ACTIVE");
        }

        if (card.getExpiryDate().isBefore(LocalDate.now())) {
            card.setStatus(VirtualCardStatus.EXPIRED);
            virtualCardRepository.save(card);
            return failTransaction(request, card, "Card expired");
        }

        BigDecimal newTotal = card.getSpentAmount().add(request.getAmount());

        if (newTotal.compareTo(card.getSpendingLimit()) > 0) {
            return failTransaction(request, card, "Spending limit exceeded");
        }

        card.setSpentAmount(newTotal);
        card.setUpdatedAt(LocalDateTime.now());
        virtualCardRepository.save(card);

        Transactions tx = TransactionMapper.toEntity(request);
        tx.setUser(card.getUser());
        tx.setVirtualCard(card);
        tx.setStatus(TransactionStatus.SUCCESS);

        Transactions saved = transactionRepository.save(tx);

        return TransactionMapper.toResponse(saved);
    }

    @Override
    public List<TransactionResponse> getUserTransactions(Long userId, TransactionFilterRequest request) {

        Pageable pageable = PageRequest.of(
                request.getPage(),
                request.getSize()
        );

        Specification<Transactions> spec =
                Specification.where(TransactionSpecification.userId(userId))
                        .and(TransactionSpecification.virtualCardId(request.getVirtualCardId()))
                        .and(TransactionSpecification.merchantName(request.getMerchantName()))
                        .and(TransactionSpecification.status(request.getStatus()))
                        .and(TransactionSpecification.startDate(request.getStartDate()))
                        .and(TransactionSpecification.endDate(request.getEndDate()));

        return transactionRepository.findAll(spec, pageable)
                .getContent()
                .stream()
                .map(TransactionMapper::toResponse)
                .toList();
    }

    @Override
    public TransactionResponse getTransactionById(Long userId, Long transactionId) {

        return transactionRepository.findByIdAndUserId(transactionId, userId)
                .map(TransactionMapper::toResponse)
                .orElseThrow(() -> new RuntimeException("Transaction not found"));
    }

    private TransactionResponse failTransaction(CreateTransactionRequest request,
                                                VirtualCard card,
                                                String reason) {

        Transactions tx = TransactionMapper.toEntity(request);
        tx.setUser(card.getUser());
        tx.setVirtualCard(card);
        tx.setStatus(TransactionStatus.FAILED);
        tx.setFailureReason(reason);

        Transactions saved = transactionRepository.save(tx);

        return TransactionMapper.toResponse(saved);
    }
}
