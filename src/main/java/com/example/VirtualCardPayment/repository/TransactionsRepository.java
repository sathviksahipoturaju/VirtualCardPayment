package com.example.VirtualCardPayment.repository;

import com.example.VirtualCardPayment.entity.Transactions;
import com.example.VirtualCardPayment.enums.TransactionStatus;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

import java.time.LocalDateTime;
import java.util.Optional;

public interface TransactionsRepository extends JpaRepository<Transactions, Long>, JpaSpecificationExecutor<Transactions> {

    Page<Transactions> findAllByUserId(Long userId, Pageable pageable);

    Page<Transactions> findAllByUserIdAndVirtualCardId(
            Long userId,
            Long virtualCardId,
            Pageable pageable
    );

    Page<Transactions> findAllByUserIdAndMerchantNameContainingIgnoreCase(
            Long userId,
            String merchantName,
            Pageable pageable
    );

    Page<Transactions> findAllByUserIdAndStatus(
            Long userId,
            TransactionStatus status,
            Pageable pageable
    );

    Page<Transactions> findAllByUserIdAndTransactionTimeBetween(
            Long userId,
            LocalDateTime startDate,
            LocalDateTime endDate,
            Pageable pageable
    );

    Optional<Transactions> findByIdAndUserId(Long id, Long userId);
}
