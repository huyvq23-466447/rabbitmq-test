package com.example.rabbitmqtest.service;

import com.example.rabbitmqtest.model.NotifyMessage;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

@Service
@Slf4j
@RequiredArgsConstructor
public class ProducerService {

  private final RabbitTemplate rabbitTemplate;

  @Value("${app.rabbit.exchange}")
  private String exchange;
  @Value("${app.rabbit.routingKey}")
  private String routingKey;

  public void send(NotifyMessage msg) {
    rabbitTemplate.convertAndSend(exchange, routingKey, msg);
  }
}