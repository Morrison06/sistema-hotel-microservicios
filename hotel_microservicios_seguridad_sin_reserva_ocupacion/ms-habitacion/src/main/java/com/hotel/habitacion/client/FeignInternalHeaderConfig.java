package com.hotel.habitacion.client;

import feign.RequestInterceptor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class FeignInternalHeaderConfig {
    @Bean
    RequestInterceptor internalGatewayHeaderInterceptor(
            @Value("${app.gateway.internal-header-name:X-Internal-Gateway}") String headerName,
            @Value("${app.gateway.internal-header-value:ms-lib-api-gateway}") String headerValue) {
        return template -> template.header(headerName, headerValue);
    }
}
