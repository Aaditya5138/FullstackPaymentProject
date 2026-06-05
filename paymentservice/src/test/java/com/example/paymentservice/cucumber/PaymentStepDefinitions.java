package com.example.paymentservice.cucumber;

import com.example.paymentservice.entity.Payment;
import com.example.paymentservice.entity.PaymentStatus;
import com.example.paymentservice.service.PaymentService;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.springframework.beans.factory.annotation.Autowired;

import static org.junit.jupiter.api.Assertions.*;

public class PaymentStepDefinitions {

    @Autowired
    private PaymentService paymentService;

    private Payment payment;
    private Payment result;
    private Exception thrownException;

    @Given("the user provides valid payment details")
    public void theUserProvidesValidPaymentDetails() {
        payment = new Payment();
        payment.setPayerName("Aaditya");
        payment.setPayeeName("Amazon");
        payment.setAmount(500.0);
        payment.setCurrency("INR");
    }

    @Given("the user provides payment details with amount -100")
    public void theUserProvidesInvalidAmount() {
        payment = new Payment();
        payment.setPayerName("Aaditya");
        payment.setPayeeName("Amazon");
        payment.setAmount(-100.0);
        payment.setCurrency("INR");
    }

    @When("the payment is submitted")
    public void thePaymentIsSubmitted() {
        try {
            result = paymentService.createPayment(payment);
        } catch (Exception e) {
            thrownException = e;
            result = null;
        }
    }

    @Then("the payment should be created with status {string}")
    public void thePaymentShouldBeCreatedWithStatus(String status) {
        assertNotNull(result);
        assertEquals(PaymentStatus.valueOf(status), result.getStatus());
    }

    @Then("the payment creation should fail with bad request")
    public void thePaymentCreationShouldFail() {
        // Validation fires at save() level via @Positive constraint
        // So an exception is thrown and result is null — that is correct behaviour
        assertNotNull(thrownException);
        assertNull(result);
    }
}