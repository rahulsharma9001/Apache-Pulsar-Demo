package com.evolve.Apache_Pulsar_Demo.consumer;

import org.springframework.pulsar.annotation.PulsarListener;
import org.springframework.stereotype.Component;

@Component
public class PulsarConsumer {

    @PulsarListener(subscriptionName = "demo-subscription", topics = "demo-topic")
    public void consume(String message) {
        System.out.println("Received message: " + message);
    }
}