
package com.mvt.apigateway;

import java.nio.charset.StandardCharsets;
import javax.crypto.spec.SecretKeySpec;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.gateway.route.RouteLocator;
import org.springframework.cloud.gateway.route.builder.RouteLocatorBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.security.config.web.server.ServerHttpSecurity;
import org.springframework.security.oauth2.jwt.NimbusReactiveJwtDecoder;
import org.springframework.security.oauth2.jwt.ReactiveJwtDecoder;
import org.springframework.security.web.server.SecurityWebFilterChain;

@SpringBootApplication
public class ApigatewayApplication {

    public static void main(String[] args) {
        SpringApplication.run(ApigatewayApplication.class, args);
    }

    @Bean
    RouteLocator healthConnectRoutes(RouteLocatorBuilder routes) {
        return routes.routes()
            .route("auth", r -> r.path("/api/auth/**")
                .uri("lb://AUTH-SERVICE"))
            .route("patient", r -> r.path("/api/patients/**")
                .uri("lb://PATIENT-SERVICE"))
            .route("practitioner", r -> r.path("/api/practitioners/**")
                .uri("lb://PRACTITIONER-SERVICE"))
            .route("appointment", r -> r.path("/api/appointments/**")
                .uri("lb://APPOINTMENT-SERVICE"))
            .route("prescription", r -> r.path("/api/prescriptions/**")
                .uri("lb://PRESCRIPTION-SERVICE"))
            .build();
    }

    @Bean
    ReactiveJwtDecoder jwtDecoder(
            @Value("${security.jwt.secret}") String secret) {
        return NimbusReactiveJwtDecoder.withSecretKey(
            new SecretKeySpec(
                secret.getBytes(StandardCharsets.UTF_8),
                "HmacSHA384"))
            .macAlgorithm(
                org.springframework.security.oauth2.jose.jws.MacAlgorithm.HS384)
            .build();
    }

    @Bean
    SecurityWebFilterChain security(ServerHttpSecurity http) {
        return http.csrf(ServerHttpSecurity.CsrfSpec::disable)
            .authorizeExchange(exchanges -> exchanges
                .pathMatchers(
                    "/api/auth/register",
                    "/api/auth/login",
                    "/actuator/**"
                ).permitAll()
                .anyExchange().authenticated())
            .oauth2ResourceServer(oauth -> oauth.jwt(jwt -> {}))
            .build();
    }
}
