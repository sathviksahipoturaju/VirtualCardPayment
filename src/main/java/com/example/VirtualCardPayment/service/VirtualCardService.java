package com.example.VirtualCardPayment.service;

import com.example.VirtualCardPayment.dto.request.CreateVirtualCardRequest;
import com.example.VirtualCardPayment.dto.request.UpdateVirtualCardExpiryRequest;
import com.example.VirtualCardPayment.dto.request.UpdateVirtualCardLimitRequest;
import com.example.VirtualCardPayment.dto.request.UpdateVirtualCardStatusRequest;
import com.example.VirtualCardPayment.dto.response.VirtualCardResponse;

import java.util.List;

public interface VirtualCardService {

    VirtualCardResponse createVirtualCard(Long userId, CreateVirtualCardRequest request);

    List<VirtualCardResponse> getUserVirtualCards(Long userId);

    VirtualCardResponse getVirtualCardById(Long userId, Long virtualCardId);

    VirtualCardResponse updateSpendingLimit(Long userId, Long virtualCardId, UpdateVirtualCardLimitRequest request);

    VirtualCardResponse updateExpiryDate(Long userId, Long virtualCardId, UpdateVirtualCardExpiryRequest request);

    VirtualCardResponse updateStatus(Long userId, Long virtualCardId, UpdateVirtualCardStatusRequest request);
}
