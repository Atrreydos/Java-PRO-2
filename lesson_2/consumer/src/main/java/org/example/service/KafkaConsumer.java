package org.example.service;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.example.dto.KafkaMessageDto;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@Slf4j
public class KafkaConsumer {

  @KafkaListener(
      topics = "${consumer.topic}",
      properties = {"spring.json.value.default.type=org.example.dto.KafkaMessageDto"})
  public void listen(KafkaMessageDto message) {
    log.info("Получено сообщение {}", message);
  }
}
