package com.example.VirtualCardPayment.controller;

import com.example.VirtualCardPayment.dto.request.CreateVirtualCardRequest;
import com.example.VirtualCardPayment.dto.request.UpdateVirtualCardExpiryRequest;
import com.example.VirtualCardPayment.dto.request.UpdateVirtualCardLimitRequest;
import com.example.VirtualCardPayment.dto.request.UpdateVirtualCardStatusRequest;
import com.example.VirtualCardPayment.dto.response.VirtualCardResponse;
import com.example.VirtualCardPayment.service.VirtualCardService;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/virtual-cards")
@AllArgsConstructor
public class VirtualCardController {

    private final VirtualCardService virtualCardService;

    @PostMapping("/create")
    public VirtualCardResponse createVirtualCard(@Valid @RequestBody CreateVirtualCardRequest createVirtualCardRequest,
                                                 HttpServletRequest request) {

        Long userId = (Long) request.getAttribute("userId");
        return virtualCardService.createVirtualCard(userId, createVirtualCardRequest);
    }

    @GetMapping
    public List<VirtualCardResponse> getAllVirtualCards(HttpServletRequest request) {

        Long userId = (Long) request.getAttribute("userId");
        return virtualCardService.getUserVirtualCards(userId);
    }

    @GetMapping("/{virtualCardId}")
    public VirtualCardResponse getVirtualCardById(@PathVariable Long virtualCardId,
                                                  HttpServletRequest request) {

        Long userId = (Long) request.getAttribute("userId");
        return virtualCardService.getVirtualCardById(userId, virtualCardId);
    }

    @PutMapping("/{virtualCardId}/limit")
    public VirtualCardResponse updateLimit(@PathVariable Long virtualCardId,
                                           @Valid @RequestBody UpdateVirtualCardLimitRequest updateVirtualCardLimitRequest,
                                           HttpServletRequest request) {

        Long userId = (Long) request.getAttribute("userId");
        return virtualCardService.updateSpendingLimit(userId, virtualCardId, updateVirtualCardLimitRequest);
    }

    @PutMapping("/{virtualCardId}/expiry")
    public VirtualCardResponse updateExpiry(@PathVariable Long virtualCardId,
                                            @Valid @RequestBody UpdateVirtualCardExpiryRequest updateVirtualCardExpiryRequest,
                                            HttpServletRequest request) {

        Long userId = (Long) request.getAttribute("userId");
        return virtualCardService.updateExpiryDate(userId, virtualCardId, updateVirtualCardExpiryRequest);
    }

    @PutMapping("/{virtualCardId}/status")
    public VirtualCardResponse updateStatus(@PathVariable Long virtualCardId,
                                            @Valid @RequestBody UpdateVirtualCardStatusRequest updateVirtualCardStatusRequest,
                                            HttpServletRequest request) {

        Long userId = (Long) request.getAttribute("userId");
        return virtualCardService.updateStatus(userId, virtualCardId, updateVirtualCardStatusRequest);
    }
}
