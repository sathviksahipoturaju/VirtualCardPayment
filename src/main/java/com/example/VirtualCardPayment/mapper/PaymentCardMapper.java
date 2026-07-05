package com.example.VirtualCardPayment.mapper;

import com.example.VirtualCardPayment.dto.request.CreatePaymentCardRequest;
import com.example.VirtualCardPayment.dto.response.PaymentCardResponse;
import com.example.VirtualCardPayment.entity.PaymentCard;

public class PaymentCardMapper {

    public static PaymentCard toEntity(CreatePaymentCardRequest request) {
        if (request == null) return null;

        PaymentCard card = new PaymentCard();
        card.setCardNumber(request.getCardNumber());
        card.setCardHolderName(request.getCardHolderName());
        card.setExpiryDate(request.getExpiryDate());
        card.setCvv(request.getCvv());
        card.setAvailableBalance(request.getAvailableBalance());

        return card;
    }

    public static PaymentCardResponse toResponse(PaymentCard card) {
        if (card == null) return null;

        PaymentCardResponse response = new PaymentCardResponse();
        response.setId(card.getId());
        response.setMaskedCardNumber(mask(card.getCardNumber()));
        response.setCardHolderName(card.getCardHolderName());
        response.setExpiryDate(card.getExpiryDate());
        response.setAvailableBalance(card.getAvailableBalance());
        response.setCreatedAt(card.getCreatedAt());

        return response;
    }

    private static String mask(String cardNumber) {
        if (cardNumber == null || cardNumber.length() < 4) return "INVALID";
        return "**** **** **** " + cardNumber.substring(cardNumber.length() - 4);
    }
}
