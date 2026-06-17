package com.hotel.habitacion.events;

import org.springframework.amqp.core.TopicExchange;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class EventConfig {
    @Bean
    TopicExchange hotelPlatformExchange(@Value("${app.events.exchange:hotel-platform.events}") String exchange) {
        return new TopicExchange(exchange, true, false);
    }
}
