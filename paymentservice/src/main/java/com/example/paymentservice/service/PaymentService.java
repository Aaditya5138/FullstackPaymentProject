package com.example.paymentservice.service;

import com.example.paymentservice.entity.Payment;
import com.example.paymentservice.entity.PaymentStatus;

import java.util.List;

public interface PaymentService {

    Payment createPayment(Payment payment);

    List<Payment> getAllPayments();

    Payment getPaymentById(Long id);

    Payment updateStatus(Long id, PaymentStatus status);

    List<Payment> searchByStatus(PaymentStatus status);

    List<Payment> searchByPayerName(String payerName);
}