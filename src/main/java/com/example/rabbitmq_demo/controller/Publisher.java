package com.example.rabbitmq_demo.controller;


import com.example.rabbitmq_demo.producer.RabbitmqProducer;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;


@RestController
@RequestMapping("/api/v1")
@RequiredArgsConstructor
public class Publisher {

    @Autowired
    private  RabbitmqProducer producer;
    @GetMapping("/publisher")
    public ResponseEntity<String>sendMessage(@RequestParam("message") String message)
    {
        producer.sendMessage(message);
        return ResponseEntity.ok("RabbitMq sent Message successfully");
    }
}
