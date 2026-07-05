package com.example.VirtualCardPayment.service;

import com.example.VirtualCardPayment.dto.request.CreatePaymentCardRequest;
import com.example.VirtualCardPayment.dto.response.PaymentCardResponse;

import java.util.List;

public interface PaymentCardService {

    PaymentCardResponse createPaymentCard(Long userId, CreatePaymentCardRequest request);

    List<PaymentCardResponse> getUserPaymentCards(Long userId);

    PaymentCardResponse getPaymentCardById(Long userId, Long cardId);
}
