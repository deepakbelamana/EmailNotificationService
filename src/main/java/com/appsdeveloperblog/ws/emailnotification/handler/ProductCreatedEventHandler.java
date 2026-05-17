package com.appsdeveloperblog.ws.emailnotification.handler;

import com.dpkproject.kafka.utilities.event.ProductCreatedEvent;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.annotation.KafkaHandler;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

@Component
@Slf4j
@KafkaListener(topics = "product-created-event")
public class ProductCreatedEventHandler {
    @KafkaHandler
    public void handleProductCreatedEvent(ProductCreatedEvent productCreatedEvent) {
        log.info("Received Product Created Event: {}", productCreatedEvent.toString());

    }
}
