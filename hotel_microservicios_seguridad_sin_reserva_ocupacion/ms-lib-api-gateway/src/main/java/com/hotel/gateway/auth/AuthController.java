package com.hotel.gateway.auth;

import java.time.Instant;
import java.time.temporal.ChronoUnit;
import java.util.List;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.security.oauth2.jose.jws.MacAlgorithm;
import org.springframework.security.oauth2.jwt.JwsHeader;
import org.springframework.security.oauth2.jwt.JwtClaimsSet;
import org.springframework.security.oauth2.jwt.JwtEncoder;
import org.springframework.security.oauth2.jwt.JwtEncoderParameters;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/auth")
public class AuthController {

    private final JwtEncoder jwtEncoder;
    private final String issuer;
    private final long expirationMinutes;

    public AuthController(JwtEncoder jwtEncoder,
                          @Value("${app.security.jwt.issuer}") String issuer,
                          @Value("${app.security.jwt.expiration-minutes}") long expirationMinutes) {
        this.jwtEncoder = jwtEncoder;
        this.issuer = issuer;
        this.expirationMinutes = expirationMinutes;
    }

    @PostMapping("/login")
    public AuthResponse login(@RequestBody AuthRequest request) {
        DemoUser user = authenticate(request.username(), request.password());
        Instant now = Instant.now();
        Instant expiresAt = now.plus(expirationMinutes, ChronoUnit.MINUTES);

        JwtClaimsSet claims = JwtClaimsSet.builder()
                .issuer(issuer)
                .issuedAt(now)
                .expiresAt(expiresAt)
                .subject(user.username())
                .claim("roles", user.roles())
                .build();

        String token = jwtEncoder.encode(JwtEncoderParameters.from(
                JwsHeader.with(MacAlgorithm.HS256).build(), claims)).getTokenValue();

        return new AuthResponse("Bearer", token, expiresAt.toString(), user.roles());
    }

    private DemoUser authenticate(String username, String password) {
        if ("admin".equals(username) && "admin123".equals(password)) {
            return new DemoUser("admin", List.of("ADMIN", "USER"));
        }
        if ("recepcion".equals(username) && "recepcion123".equals(password)) {
            return new DemoUser("recepcion", List.of("USER"));
        }
        throw new UnauthorizedException("Credenciales inválidas");
    }

    public record AuthRequest(String username, String password) {}
    public record AuthResponse(String tokenType, String accessToken, String expiresAt, List<String> roles) {}
    private record DemoUser(String username, List<String> roles) {}

    @ResponseStatus(HttpStatus.UNAUTHORIZED)
    private static class UnauthorizedException extends RuntimeException {
        UnauthorizedException(String message) { super(message); }
    }
}
