package com.example.VirtualCardPayment.service.impl;

import com.example.VirtualCardPayment.dto.request.CreatePaymentCardRequest;
import com.example.VirtualCardPayment.dto.response.PaymentCardResponse;
import com.example.VirtualCardPayment.entity.PaymentCard;
import com.example.VirtualCardPayment.entity.Users;
import com.example.VirtualCardPayment.mapper.PaymentCardMapper;
import com.example.VirtualCardPayment.repository.PaymentCardRepository;
import com.example.VirtualCardPayment.repository.UserRepository;
import com.example.VirtualCardPayment.service.PaymentCardService;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
@AllArgsConstructor
public class PaymentCardServiceImpl implements PaymentCardService {

    private final PaymentCardRepository paymentCardRepository;
    private final UserRepository userRepository;

    @Override
    public PaymentCardResponse createPaymentCard(Long userId, CreatePaymentCardRequest request) {

        Users user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));

        PaymentCard card = PaymentCardMapper.toEntity(request);

        card.setUser(user);
        card.setCreatedAt(LocalDateTime.now());
        card.setUpdatedAt(LocalDateTime.now());

        PaymentCard saved = paymentCardRepository.save(card);

        return PaymentCardMapper.toResponse(saved);
    }

    @Override
    public List<PaymentCardResponse> getUserPaymentCards(Long userId) {

        List<PaymentCard> cards = paymentCardRepository.findAllByUserId(userId);

        return cards.stream()
                .map(PaymentCardMapper::toResponse)
                .toList();
    }

    @Override
    public PaymentCardResponse getPaymentCardById(Long userId, Long cardId) {

        PaymentCard card = paymentCardRepository.findByIdAndUserId(cardId, userId)
                .orElseThrow(() -> new RuntimeException("Payment card not found"));

        return PaymentCardMapper.toResponse(card);
    }
}
