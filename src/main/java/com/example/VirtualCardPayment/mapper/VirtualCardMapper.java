package com.example.VirtualCardPayment.mapper;

import com.example.VirtualCardPayment.dto.request.CreateVirtualCardRequest;
import com.example.VirtualCardPayment.dto.response.VirtualCardResponse;
import com.example.VirtualCardPayment.entity.VirtualCard;

import java.math.BigDecimal;

public class VirtualCardMapper {

    public static VirtualCard toEntity(CreateVirtualCardRequest request) {
        if (request == null) return null;

        VirtualCard card = new VirtualCard();
        card.setSpendingLimit(request.getSpendingLimit());
        card.setSpentAmount(BigDecimal.ZERO);
        card.setExpiryDate(request.getExpiryDate());

        return card;
    }

    public static VirtualCardResponse toResponse(VirtualCard card) {
        if (card == null) return null;

        VirtualCardResponse response = new VirtualCardResponse();
        response.setId(card.getId());
        response.setMaskedVirtualCardNumber(mask(card.getVirtualCardNumber()));
        response.setSpendingLimit(card.getSpendingLimit());
        response.setSpentAmount(card.getSpentAmount());
        response.setExpiryDate(card.getExpiryDate());
        response.setStatus(card.getStatus());
        response.setCreatedAt(card.getCreatedAt());

        return response;
    }

    private static String mask(String cardNumber) {
        if (cardNumber == null || cardNumber.length() < 4) return "INVALID";
        return "**** **** **** " + cardNumber.substring(cardNumber.length() - 4);
    }
}
