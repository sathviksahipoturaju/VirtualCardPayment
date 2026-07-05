package com.example.VirtualCardPayment.repository;

import com.example.VirtualCardPayment.entity.PaymentCard;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface PaymentCardRepository extends JpaRepository<PaymentCard, Long> {

    boolean existsByCardNumber(String cardNumber);

    List<PaymentCard> findAllByUserId(Long userId);

    Optional<PaymentCard> findByIdAndUserId(Long id, Long userId);
}
