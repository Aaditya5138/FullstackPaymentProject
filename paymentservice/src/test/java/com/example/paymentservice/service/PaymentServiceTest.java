package com.example.paymentservice.service;

import com.example.paymentservice.entity.Payment;
import com.example.paymentservice.entity.PaymentStatus;
import com.example.paymentservice.messaging.KafkaProducerService;
import com.example.paymentservice.repository.PaymentRepository;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;

import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class PaymentServiceTest {

    @Mock
    private PaymentRepository paymentRepository;
    @Mock
    private KafkaProducerService kafkaProducerService;

    @InjectMocks
    private PaymentServiceImpl paymentService;

    private Payment payment;

    @BeforeEach
    void setUp() {

        payment = new Payment();

        payment.setId(1L);
        payment.setPayerName("Aaditya");
        payment.setPayeeName("Amazon");
        payment.setAmount(500.0);
        payment.setCurrency("INR");
        payment.setStatus(PaymentStatus.INITIATED);
    }

    @Test
    void testCreateValidPayment() {

        when(paymentRepository.save(any(Payment.class)))
                .thenReturn(payment);

        Payment savedPayment = paymentService.createPayment(payment);

        assertNotNull(savedPayment);

        assertEquals("Aaditya",
                savedPayment.getPayerName());

        assertEquals(500.0,
                savedPayment.getAmount());

        assertEquals(PaymentStatus.INITIATED,
                savedPayment.getStatus());

        verify(paymentRepository, times(1))
                .save(payment);
    }



    @Test
    void testGetPaymentById() {

        when(paymentRepository.findById(1L))
                .thenReturn(Optional.of(payment));

        Payment foundPayment =
                paymentService.getPaymentById(1L);

        assertNotNull(foundPayment);

        assertEquals(1L,
                foundPayment.getId());

        assertEquals("Aaditya",
                foundPayment.getPayerName());

        verify(paymentRepository, times(1))
                .findById(1L);
    }

    @Test
    void testGetAllPayments() {

        List<Payment> paymentList =
                List.of(payment);

        when(paymentRepository.findAll())
                .thenReturn(paymentList);

        List<Payment> result =
                paymentService.getAllPayments();

        assertEquals(1, result.size());

        verify(paymentRepository, times(1))
                .findAll();
    }

    @Test
    void testUpdatePaymentStatus() {

        when(paymentRepository.findById(1L))
                .thenReturn(Optional.of(payment));

        when(paymentRepository.save(any(Payment.class)))
                .thenReturn(payment);

        Payment updatedPayment =
                paymentService.updateStatus(
                        1L,
                        PaymentStatus.COMPLETED
                );

        assertEquals(PaymentStatus.COMPLETED,
                updatedPayment.getStatus());

        verify(paymentRepository, times(1))
                .findById(1L);

        verify(paymentRepository, times(1))
                .save(payment);
    }

    @Test
    void testSearchPaymentsByStatus() {

        List<Payment> payments =
                List.of(payment);

        when(paymentRepository.findByStatus(
                PaymentStatus.INITIATED))
                .thenReturn(payments);

        List<Payment> result =
                paymentService.searchByStatus(
                        PaymentStatus.INITIATED
                );

        assertEquals(1, result.size());

        assertEquals(PaymentStatus.INITIATED,
                result.get(0).getStatus());

        verify(paymentRepository, times(1))
                .findByStatus(PaymentStatus.INITIATED);
    }



    @Test
    void testDefaultStatusShouldBeInitiated() {

        payment.setStatus(null);

        when(paymentRepository.save(any(Payment.class)))
                .thenReturn(payment);

        Payment savedPayment =
                paymentService.createPayment(payment);

        assertEquals(PaymentStatus.INITIATED,
                savedPayment.getStatus());
    }

    @Test
    void testPaymentNotFound() {

        when(paymentRepository.findById(99L))
                .thenReturn(Optional.empty());

        RuntimeException exception =
                assertThrows(
                        RuntimeException.class,
                        () -> paymentService.getPaymentById(99L)
                );

        assertEquals("Payment not found",
                exception.getMessage());
    }
}