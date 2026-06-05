package com.example.paymentservice.service;

import com.example.paymentservice.entity.Payment;
import com.example.paymentservice.entity.PaymentStatus;
import com.example.paymentservice.exception.ResourceNotFoundException;
import com.example.paymentservice.messaging.KafkaProducerService;
import com.example.paymentservice.repository.PaymentRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class PaymentServiceImpl implements PaymentService {

    private final PaymentRepository repository;
    private final KafkaProducerService kafkaProducerService;

    @Override
    public Payment createPayment(Payment payment) {

        payment.setStatus(PaymentStatus.INITIATED);

        Payment saved = repository.save(payment);

        kafkaProducerService.sendMessage(
                "Payment created successfully for payment ID: " + saved.getId()
        );

        return saved;
    }

    @Override
    public List<Payment> getAllPayments() {
        return repository.findAll();
    }

    @Override
    public Payment getPaymentById(Long id) {

        return repository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Payment not found"));
    }

    @Override
    public Payment updateStatus(Long id, PaymentStatus status) {

        Payment payment = getPaymentById(id);

        payment.setStatus(status);

        return repository.save(payment);
    }


    @Override
    public List<Payment> searchByStatus(PaymentStatus status) {

        return repository.findByStatus(status);
    }

    @Override
    public List<Payment> searchByPayerName(String payerName) {
        return repository.findByPayerNameContainingIgnoreCase(payerName);
    }
}