package org.example.service;

import lombok.RequiredArgsConstructor;
import org.example.dto.KafkaMessageDto;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class KafkaProducer {

  @Value("${producer.topic}")
  private String topic;

  private final KafkaTemplate<String, Object> kafkaTemplate;

  public void sendMessage(KafkaMessageDto message) {
    kafkaTemplate.send(topic, message);
  }
}
