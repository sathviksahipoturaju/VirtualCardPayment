package com.example.VirtualCardPayment.service.impl;

import com.example.VirtualCardPayment.dto.request.CreateVirtualCardRequest;
import com.example.VirtualCardPayment.dto.request.UpdateVirtualCardExpiryRequest;
import com.example.VirtualCardPayment.dto.request.UpdateVirtualCardLimitRequest;
import com.example.VirtualCardPayment.dto.request.UpdateVirtualCardStatusRequest;
import com.example.VirtualCardPayment.dto.response.VirtualCardResponse;
import com.example.VirtualCardPayment.entity.PaymentCard;
import com.example.VirtualCardPayment.entity.Users;
import com.example.VirtualCardPayment.entity.VirtualCard;
import com.example.VirtualCardPayment.enums.VirtualCardStatus;
import com.example.VirtualCardPayment.mapper.VirtualCardMapper;
import com.example.VirtualCardPayment.repository.PaymentCardRepository;
import com.example.VirtualCardPayment.repository.VirtualCardRepository;
import com.example.VirtualCardPayment.repository.UserRepository;
import com.example.VirtualCardPayment.service.VirtualCardService;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@Service
@AllArgsConstructor
public class VirtualCardServiceImpl implements VirtualCardService {

    private final VirtualCardRepository virtualCardRepository;
    private final PaymentCardRepository paymentCardRepository;
    private final UserRepository userRepository;

    @Override
    public VirtualCardResponse createVirtualCard(Long userId, CreateVirtualCardRequest request) {

        Users user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));

        PaymentCard paymentCard = paymentCardRepository.findByIdAndUserId(
                request.getPaymentCardId(), userId
        ).orElseThrow(() -> new RuntimeException("Payment card not found"));

        VirtualCard card = VirtualCardMapper.toEntity(request);

        card.setUser(user);
        card.setPaymentCard(paymentCard);
        card.setVirtualCardNumber(generateCardNumber());
        card.setStatus(VirtualCardStatus.ACTIVE);
        card.setCreatedAt(LocalDateTime.now());
        card.setUpdatedAt(LocalDateTime.now());

        VirtualCard saved = virtualCardRepository.save(card);

        return VirtualCardMapper.toResponse(saved);
    }

    @Override
    public List<VirtualCardResponse> getUserVirtualCards(Long userId) {

        List<VirtualCard> cards = virtualCardRepository.findAllByUserId(userId);

        return cards.stream()
                .map(VirtualCardMapper::toResponse)
                .toList();
    }

    @Override
    public VirtualCardResponse getVirtualCardById(Long userId, Long virtualCardId) {

        VirtualCard card = virtualCardRepository.findByIdAndUserId(virtualCardId, userId)
                .orElseThrow(() -> new RuntimeException("Virtual card not found"));

        return VirtualCardMapper.toResponse(card);
    }

    @Override
    public VirtualCardResponse updateSpendingLimit(Long userId, Long virtualCardId, UpdateVirtualCardLimitRequest request) {

        VirtualCard card = virtualCardRepository.findByIdAndUserId(virtualCardId, userId)
                .orElseThrow(() -> new RuntimeException("Virtual card not found"));

        card.setSpendingLimit(request.getSpendingLimit());
        card.setUpdatedAt(LocalDateTime.now());

        return VirtualCardMapper.toResponse(virtualCardRepository.save(card));
    }

    @Override
    public VirtualCardResponse updateExpiryDate(Long userId, Long virtualCardId, UpdateVirtualCardExpiryRequest request) {

        VirtualCard card = virtualCardRepository.findByIdAndUserId(virtualCardId, userId)
                .orElseThrow(() -> new RuntimeException("Virtual card not found"));

        card.setExpiryDate(request.getExpiryDate());
        card.setUpdatedAt(LocalDateTime.now());

        return VirtualCardMapper.toResponse(virtualCardRepository.save(card));
    }

    @Override
    public VirtualCardResponse updateStatus(Long userId, Long virtualCardId, UpdateVirtualCardStatusRequest request) {

        VirtualCard card = virtualCardRepository.findByIdAndUserId(virtualCardId, userId)
                .orElseThrow(() -> new RuntimeException("Virtual card not found"));

        card.setStatus(request.getStatus());
        card.setUpdatedAt(LocalDateTime.now());

        return VirtualCardMapper.toResponse(virtualCardRepository.save(card));
    }

    private String generateCardNumber() {
        return UUID.randomUUID().toString().replaceAll("-", "").substring(0, 16);
    }
}
