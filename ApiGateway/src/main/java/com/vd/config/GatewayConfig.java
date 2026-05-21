package com.vd.config;

import org.springframework.cloud.gateway.route.RouteLocator;
import org.springframework.cloud.gateway.route.builder.RouteLocatorBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import com.vd.filter.JwtAuthenticationFilter;

import lombok.RequiredArgsConstructor;

@Configuration
@RequiredArgsConstructor
public class GatewayConfig {

	private final JwtAuthenticationFilter jwtAuthenticationFilter;

    @Bean
    public RouteLocator customRouteLocator(
            RouteLocatorBuilder builder) {

        return builder.routes()

                .route("AuthService", r -> r
                        .path("/auth/**")
                        .filters(f ->
                        	f.filter(
                        			jwtAuthenticationFilter
                        		)
                        )
                        .uri("lb://AUTHSERVICE"))

                .route("UserService", r -> r
                        .path("/users/**")
                        .filters(f ->
                                f.filter(
                                        jwtAuthenticationFilter
                                )
                        )
                        .uri("lb://USERSERVICE"))
                
                .route("TaskService", r -> r
                        .path("/tasks/**")
                        .filters(f -> f.filter(jwtAuthenticationFilter))
                        .uri("lb://TASKSERVICE"))	
                
                .build();
    }
}