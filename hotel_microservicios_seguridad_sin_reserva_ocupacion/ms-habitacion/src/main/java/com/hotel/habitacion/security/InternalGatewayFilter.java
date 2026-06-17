package com.hotel.habitacion.security;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

@Component
public class InternalGatewayFilter extends OncePerRequestFilter {
    private final String headerName;
    private final String headerValue;

    public InternalGatewayFilter(@Value("${app.gateway.internal-header-name:X-Internal-Gateway}") String headerName,
                                 @Value("${app.gateway.internal-header-value:ms-lib-api-gateway}") String headerValue) {
        this.headerName = headerName;
        this.headerValue = headerValue;
    }

    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain)
            throws ServletException, IOException {
        String uri = request.getRequestURI();
        if (uri.startsWith("/actuator") || uri.startsWith("/swagger-ui") || uri.startsWith("/v3/api-docs")) {
            filterChain.doFilter(request, response);
            return;
        }
        String received = request.getHeader(headerName);
        if (!headerValue.equals(received)) {
            response.setStatus(HttpServletResponse.SC_FORBIDDEN);
            response.setContentType("application/json");
            response.getWriter().write("{\"error\":\"Acceso directo bloqueado. Use el API Gateway.\"}");
            return;
        }
        filterChain.doFilter(request, response);
    }
}
