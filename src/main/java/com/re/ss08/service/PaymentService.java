package com.re.ss08.service;

import com.re.ss08.annotation.RequireManagerApproval;
import com.re.ss08.annotation.RequireOtp;
import com.re.ss08.dto.PaymentRequest;
import com.re.ss08.dto.RefundRequest;
import com.re.ss08.entity.Transaction;
import org.springframework.stereotype.Service;

@Service
public class PaymentService {

    public Transaction processDomesticPayment(PaymentRequest request) {
        return buildTransaction(request.getAmount(), request.getCurrency(), "DOMESTIC", generateCode());
    }

    @RequireOtp
    public Transaction processInternationalPayment(PaymentRequest request) {
        return buildTransaction(request.getAmount(), request.getCurrency(), "INTERNATIONAL", generateCode());
    }

    @RequireManagerApproval
    public Transaction processRefund(RefundRequest request) {
        Transaction transaction = new Transaction();
        transaction.setTransactionCode(request.getTransactionCode());
        transaction.setAmount(request.getAmount());
        transaction.setCurrency(null);
        transaction.setType("REFUND");
        return transaction;
    }

    private Transaction buildTransaction(Double amount, String currency, String type, String code) {
        Transaction transaction = new Transaction();
        transaction.setTransactionCode(code);
        transaction.setAmount(amount);
        transaction.setCurrency(currency);
        transaction.setType(type);
        return transaction;
    }

    private String generateCode() {
        return "TXN" + System.currentTimeMillis();
    }
}
