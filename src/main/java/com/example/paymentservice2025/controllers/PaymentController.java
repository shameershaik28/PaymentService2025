package com.example.paymentservice2025.controllers;

import com.example.paymentservice2025.dtos.CreatePaymentLinkRequestDto;
import com.example.paymentservice2025.dtos.CreatePaymentLinkResponseDto;
import com.example.paymentservice2025.services.PaymentService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/payments")
public class PaymentController {

    private static final Logger log = LoggerFactory.getLogger(PaymentController.class);

    @Autowired
    private PaymentService paymentService;

    @PostMapping("/paymentLink")
    public ResponseEntity<?> createPaymentLink(@RequestBody CreatePaymentLinkRequestDto requestDto) {
        try {
            String url = paymentService.CreatePaymentLink(requestDto.getOrderId());
            CreatePaymentLinkResponseDto responseDto = new CreatePaymentLinkResponseDto();
            responseDto.setUrl(url);
            return ResponseEntity.ok(responseDto);
        } catch (Exception e) {
            log.error("Error creating payment link for orderId={}", requestDto.getOrderId(), e);

            // Return proper error JSON instead of null
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(new ErrorResponse("payment_link_creation_failed", e.getMessage()));
        }
    }

    // simple record for error responses
    public record ErrorResponse(String error, String message) {}
}
