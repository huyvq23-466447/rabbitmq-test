package com.example.rabbitmqtest.service;

import com.example.rabbitmqtest.model.NotifyMessage;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;

@Component
@Slf4j
@RequiredArgsConstructor
public class ConsumerListener {

  // listens the queue configured in application.yml
  @RabbitListener(queues = "${app.rabbit.queue}")
  public void receive(NotifyMessage msg) {
    log.info(">> received: {}", msg);
  }
}