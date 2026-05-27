package com.example.api_gateway_reactive.config;

import org.springframework.cloud.gateway.filter.GatewayFilter;
import org.springframework.cloud.gateway.filter.factory.AbstractGatewayFilterFactory;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.client.WebClient;

@Component
public class AuthenticationFilter
        extends AbstractGatewayFilterFactory<AuthenticationFilter.Config> {

    public AuthenticationFilter() {

        super(Config.class);
    }

    @Override
    public GatewayFilter apply(Config config) {

        return (exchange, chain) -> {

            String path = exchange.getRequest()
                    .getURI()
                    .getPath();

            //Public apis
            if (path.contains("/auth/login") ||
                    path.contains("/auth/register")) {

                return chain.filter(exchange);
            }

            // Check auth header
            if (!exchange.getRequest()
                    .getHeaders()
                    .containsKey(HttpHeaders.AUTHORIZATION)) {

                exchange.getResponse()
                        .setStatusCode(HttpStatus.UNAUTHORIZED);

                return exchange.getResponse().setComplete();
            }

            //Get header
            String authHeader = exchange.getRequest()
                    .getHeaders()
                    .getFirst(HttpHeaders.AUTHORIZATION);

            // Check token formate
            if (authHeader == null ||
                    !authHeader.startsWith("Bearer ")) {

                exchange.getResponse()
                        .setStatusCode(HttpStatus.UNAUTHORIZED);

                return exchange.getResponse().setComplete();
            }

            // Extract token
            String token = authHeader.substring(7);

            System.out.println("TOKEN : " + token);

            // Validate token
            return WebClient.create()
                    .get()
                    .uri("http://localhost:8005/validate?token=" + token)
                    .retrieve()
                    .bodyToMono(String.class)

                    .flatMap(response -> {

                        System.out.println("TOKEN VALID");

                        return chain.filter(exchange);
                    })

                    .onErrorResume(error -> {

                        System.out.println("TOKEN INVALID");

                        exchange.getResponse()
                                .setStatusCode(HttpStatus.UNAUTHORIZED);

                        return exchange.getResponse().setComplete();
                    });
        };
    }

    public static class Config {

    }
}