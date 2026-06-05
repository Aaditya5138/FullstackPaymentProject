package com.example.paymentservice.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.*;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Payment {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Payer name is required")
    private String payerName;

    @NotBlank(message = "Payee name is required")
    private String payeeName;

    @Positive(message = "Amount must be greater than 0")
    private double amount;

    @NotBlank(message = "Currency is required")
    private String currency;

    @Enumerated(EnumType.STRING)
    private PaymentStatus status;
}