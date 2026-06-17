package com.hotel.habitacion.events;

import java.time.Instant;
import java.util.Map;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class DomainEventPublisher {
    private static final Logger log = LoggerFactory.getLogger(DomainEventPublisher.class);
    private final RabbitTemplate rabbitTemplate;
    private final String exchange;

    public DomainEventPublisher(RabbitTemplate rabbitTemplate,
                                @Value("${app.events.exchange:hotel-platform.events}") String exchange) {
        this.rabbitTemplate = rabbitTemplate;
        this.exchange = exchange;
    }

    public void publish(String routingKey, Map<String, Object> payload) {
        try {
            rabbitTemplate.convertAndSend(exchange, routingKey, Map.of(
                    "routingKey", routingKey,
                    "occurredAt", Instant.now().toString(),
                    "payload", payload
            ));
        } catch (Exception ex) {
            log.warn("No se pudo publicar el evento routingKey={}. La operación principal continúa.", routingKey, ex);
        }
    }
}
