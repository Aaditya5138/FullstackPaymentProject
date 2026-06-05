package com.example.paymentservice.controller;

import com.example.paymentservice.dto.StatusUpdateRequest;
import com.example.paymentservice.entity.Payment;
import com.example.paymentservice.entity.PaymentStatus;
import com.example.paymentservice.service.PaymentService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/payments")
@RequiredArgsConstructor
@CrossOrigin(origins = "http://localhost:3000")
public class PaymentController {

    private final PaymentService paymentService;

    @PostMapping
    public ResponseEntity<Payment> createPayment(@Valid @RequestBody Payment payment) {

        Payment createdPayment = paymentService.createPayment(payment);

        return new ResponseEntity<>(createdPayment, HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<List<Payment>> getAllPayments() {

        List<Payment> payments = paymentService.getAllPayments();
        return ResponseEntity.ok(payments);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Payment> getPaymentById(@PathVariable Long id) {

        Payment payment = paymentService.getPaymentById(id);

        return ResponseEntity.ok(payment);
    }

    @PutMapping("/{id}/status")
    public ResponseEntity<Payment> updateStatus(@PathVariable Long id, @RequestBody StatusUpdateRequest request) {

        Payment updatedPayment = paymentService.updateStatus(id, request.getStatus());

        return ResponseEntity.ok(updatedPayment);
    }

    @GetMapping("/search/status/{status}")
    public ResponseEntity<List<Payment>> searchByStatus(@PathVariable PaymentStatus status) {

        List<Payment> payments = paymentService.searchByStatus(status);

        return ResponseEntity.ok(payments);
    }

    @GetMapping("/search/payer/{payerName}")
    public ResponseEntity<List<Payment>> searchByPayer(@PathVariable String payerName) {

        List<Payment> payments = paymentService.searchByPayerName(payerName);

        return ResponseEntity.ok(payments);
    }
}