package com.demo.bank.notification.application;

import com.demo.bank.events.*;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

@Component
public class NotificationListener {

  @KafkaListener(topics = {
      EventTopics.PAYMENTS_EVENTS,
      EventTopics.LEDGER_EVENTS
  })
  public void onEvent(Object event) {
    // In real life: inspect event type, send SMS/email/push
    System.out.println("[NOTIFICATION] Sending notification for event: " + event);
  }
}
