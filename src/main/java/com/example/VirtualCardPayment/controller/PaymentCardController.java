package com.example.VirtualCardPayment.controller;

import com.example.VirtualCardPayment.dto.request.CreatePaymentCardRequest;
import com.example.VirtualCardPayment.dto.response.PaymentCardResponse;
import com.example.VirtualCardPayment.service.PaymentCardService;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/payment-cards")
@AllArgsConstructor
public class PaymentCardController {

    private final PaymentCardService paymentCardService;

    @PostMapping("/create")
    public PaymentCardResponse createPaymentCard(@Valid @RequestBody CreatePaymentCardRequest createPaymentCardRequest,
                                                 HttpServletRequest request) {

        Long userId = (Long) request.getAttribute("userId");
        return paymentCardService.createPaymentCard(userId, createPaymentCardRequest);
    }

    @GetMapping("/")
    public List<PaymentCardResponse> getAllPaymentCards(HttpServletRequest request) {

        Long userId = (Long) request.getAttribute("userId");
        return paymentCardService.getUserPaymentCards(userId);
    }

    @GetMapping("/{cardId}")
    public PaymentCardResponse getPaymentCardById(@PathVariable Long cardId,
                                                  HttpServletRequest request) {

        Long userId = (Long) request.getAttribute("userId");
        return paymentCardService.getPaymentCardById(userId, cardId);
    }
}
