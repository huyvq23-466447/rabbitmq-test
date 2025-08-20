package com.example.rabbitmqtest.controller;

import com.example.rabbitmqtest.model.NotifyMessage;
import com.example.rabbitmqtest.service.ProducerService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/messages")
@RequiredArgsConstructor
public class SendController {

  private final ProducerService producer;

  @PostMapping
  public ResponseEntity<String> send(@RequestBody NotifyMessage msg) {
    producer.send(msg);
    return ResponseEntity.ok("queued: " + msg.getId());
  }
}