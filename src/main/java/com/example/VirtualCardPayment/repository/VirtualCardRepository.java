package com.example.VirtualCardPayment.repository;

import com.example.VirtualCardPayment.entity.VirtualCard;
import com.example.VirtualCardPayment.enums.VirtualCardStatus;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface VirtualCardRepository extends JpaRepository<VirtualCard, Long> {

    boolean existsByVirtualCardNumber(String virtualCardNumber);

    List<VirtualCard> findAllByUserId(Long userId);

    Optional<VirtualCard> findByIdAndUserId(Long id, Long userId);

    List<VirtualCard> findAllByUserIdAndStatus(Long userId, VirtualCardStatus status);

    Optional<VirtualCard> findByVirtualCardNumber(String virtualCardNumber);
}
