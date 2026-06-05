package com.example.paymentservice.cucumber;

import io.cucumber.spring.CucumberContextConfiguration;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.kafka.test.context.EmbeddedKafka;
import org.springframework.test.annotation.DirtiesContext;

@CucumberContextConfiguration
@SpringBootTest
@DirtiesContext
@EmbeddedKafka(partitions = 1, topics = {"payment-topic"})
public class CucumberSpringConfiguration {
}