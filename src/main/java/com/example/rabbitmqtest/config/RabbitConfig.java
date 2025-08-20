package com.example.rabbitmqtest.config;

import org.springframework.amqp.core.*;
import org.springframework.amqp.rabbit.connection.ConnectionFactory;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.amqp.support.converter.Jackson2JsonMessageConverter;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class RabbitConfig {

  @Value("${app.rabbit.exchange}")
  String exchangeName;
  @Value("${app.rabbit.queue}")
  String queueName;
  @Value("${app.rabbit.routingKey}")
  String routingKey;

  @Bean
  public DirectExchange demoExchange() {
    return new DirectExchange(exchangeName, true, false);
  }

  @Bean
  public Queue demoQueue() {
    return QueueBuilder.durable(queueName).build();
  }

  @Bean
  public Binding demoBinding(Queue demoQueue, DirectExchange demoExchange) {
    return BindingBuilder.bind(demoQueue).to(demoExchange).with(routingKey);
  }

  @Bean
  public Jackson2JsonMessageConverter jacksonConverter() {
    return new Jackson2JsonMessageConverter();
  }

  @Bean
  public RabbitTemplate rabbitTemplate(ConnectionFactory cf, Jackson2JsonMessageConverter conv) {
    RabbitTemplate tpl = new RabbitTemplate(cf);
    tpl.setMessageConverter(conv);
    return tpl;
  }
}