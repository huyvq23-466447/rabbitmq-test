package com.example.rabbitmqtest.model;

import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class NotifyMessage {
  private String id;
  private String content;
}