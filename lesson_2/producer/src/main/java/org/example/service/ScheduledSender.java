package org.example.service;

import java.util.List;
import java.util.Random;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.example.dto.KafkaMessageDto;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@Slf4j
public class ScheduledSender {

  private final KafkaProducer kafkaProducer;

  private final List<String> fruits = List.of("apple", "banana", "orange", "pineapple");

  @Scheduled(fixedRate = 10000)
  public void sendMessage() {
    log.info("Отправка сообщения по таймеру.");
    var random = new Random();
    var randomFruit = fruits.get(random.nextInt(fruits.size()));
    kafkaProducer.sendMessage(new KafkaMessageDto(randomFruit));
  }
}
