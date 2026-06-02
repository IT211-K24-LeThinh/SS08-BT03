package com.re.ss08.controller;

import com.re.ss08.dto.PaymentRequest;
import com.re.ss08.dto.RefundRequest;
import com.re.ss08.entity.Transaction;
import com.re.ss08.service.PaymentService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/payments")
public class PaymentController {
    private final PaymentService paymentService;

    public PaymentController(PaymentService paymentService) {
        this.paymentService = paymentService;
    }

    @PostMapping("/domestic")
    public Transaction processDomestic(@Valid @RequestBody PaymentRequest request) {
        return paymentService.processDomesticPayment(request);
    }

    @PostMapping("/international")
    public Transaction processInternational(@Valid @RequestBody PaymentRequest request) {
        return paymentService.processInternationalPayment(request);
    }

    @PostMapping("/refund")
    public Transaction processRefund(@Valid @RequestBody RefundRequest request) {
        return paymentService.processRefund(request);
    }
}
