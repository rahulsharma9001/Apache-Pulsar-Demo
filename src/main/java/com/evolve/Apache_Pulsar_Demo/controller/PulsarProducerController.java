package com.evolve.Apache_Pulsar_Demo.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.pulsar.core.PulsarTemplate;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/pulsar")
public class PulsarProducerController {

    @Autowired
    private PulsarTemplate<String> pulsarTemplate;

    @PostMapping("/send/{msg}")
    public String sendMessage(@PathVariable String msg) {
        pulsarTemplate.send("demo-topic", msg);
        return "Message sent: " + msg;
    }
}
