package com.example.paymentservice.dto;

import com.example.paymentservice.entity.PaymentStatus;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class StatusUpdateRequest {

    private PaymentStatus status;
}