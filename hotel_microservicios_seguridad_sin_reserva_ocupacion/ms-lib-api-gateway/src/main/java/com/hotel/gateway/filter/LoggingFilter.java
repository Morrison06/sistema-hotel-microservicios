package com.hotel.gateway.filter;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.cloud.gateway.filter.GlobalFilter;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.Ordered;

@Configuration
public class LoggingFilter {
    private static final Logger log = LoggerFactory.getLogger(LoggingFilter.class);

    @Bean
    GlobalFilter requestResponseLogger() {
        return (exchange, chain) -> {
            long start = System.currentTimeMillis();
            String method = exchange.getRequest().getMethod().name();
            String path = exchange.getRequest().getURI().getRawPath();
            String ip = exchange.getRequest().getRemoteAddress() == null ? "unknown" : exchange.getRequest().getRemoteAddress().getAddress().getHostAddress();
            log.info("Gateway request method={} path={} ip={}", method, path, ip);
            return chain.filter(exchange).doFinally(signalType -> {
                int status = exchange.getResponse().getStatusCode() == null ? 0 : exchange.getResponse().getStatusCode().value();
                long elapsed = System.currentTimeMillis() - start;
                log.info("Gateway response method={} path={} status={} elapsedMs={}", method, path, status, elapsed);
            });
        };
    }

    @Bean
    Ordered gatewayLoggingOrder() {
        return () -> Ordered.HIGHEST_PRECEDENCE;
    }
}
