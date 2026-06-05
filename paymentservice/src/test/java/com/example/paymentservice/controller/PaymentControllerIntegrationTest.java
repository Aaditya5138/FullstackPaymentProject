package com.example.paymentservice.controller;

import com.example.paymentservice.entity.Payment;
import com.example.paymentservice.entity.PaymentStatus;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.kafka.test.context.EmbeddedKafka;
import org.springframework.test.annotation.DirtiesContext;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.MvcResult;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureMockMvc
@DirtiesContext
@EmbeddedKafka(partitions = 1, topics = {"payment-topic"})
public class PaymentControllerIntegrationTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @Test
    void testCreatePayment() throws Exception {

        Payment payment = new Payment();
        payment.setPayerName("Aaditya");
        payment.setPayeeName("Rahul");
        payment.setAmount(1000.0);
        payment.setCurrency("INR");

        mockMvc.perform(post("/payments")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(payment)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.payerName").value("Aaditya"))
                .andExpect(jsonPath("$.status").value("INITIATED"));
    }

    @Test
    void testGetAllPayments() throws Exception {

        mockMvc.perform(get("/payments"))
                .andExpect(status().isOk());
    }

    @Test
    void testUpdatePaymentStatus() throws Exception {

        // Step 1: Create a payment first
        Payment payment = new Payment();
        payment.setPayerName("Aaditya");
        payment.setPayeeName("Rahul");
        payment.setAmount(1000.0);
        payment.setCurrency("INR");

        MvcResult result = mockMvc.perform(post("/payments")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(payment)))
                .andExpect(status().isCreated())
                .andReturn();

        // Step 2: Extract the ID from the response
        Payment created = objectMapper.readValue(
                result.getResponse().getContentAsString(),
                Payment.class
        );
        Long id = created.getId();

        // Step 3: Now update its status using the real ID
        String requestBody = """
                {
                    "status": "COMPLETED"
                }
                """;

        mockMvc.perform(put("/payments/" + id + "/status")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(requestBody))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.status").value("COMPLETED"));
    }
}