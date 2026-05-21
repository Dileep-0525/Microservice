package com.vd.filter;

import java.util.List;

import org.springframework.cloud.gateway.filter.GatewayFilter;
import org.springframework.cloud.gateway.filter.GatewayFilterChain;
import org.springframework.core.Ordered;
import org.springframework.core.io.buffer.DataBuffer;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.client.WebClient;
import org.springframework.web.server.ServerWebExchange;

import com.vd.dto.UserValidationResponse;
import com.vd.util.JwtUtil;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.ExpiredJwtException;
import io.jsonwebtoken.JwtException;
import lombok.RequiredArgsConstructor;
import reactor.core.publisher.Mono;

@Component
@RequiredArgsConstructor
public class JwtAuthenticationFilter implements GatewayFilter, Ordered {

	private final JwtUtil jwtUtil;

    private final WebClient.Builder webClientBuilder;

	
	private static final List<String> OPEN_API_ENDPOINTS = List.of("/auth/login", "/auth/register", "/auth/refresh","/auth/logout" , "/auth/change-password");

//	@Override
//	public Mono<Void> filter(ServerWebExchange exchange, GatewayFilterChain chain) {
//		String path = exchange.getRequest().getURI().getPath();
//		// Skip auth endpoints
//		if (OPEN_API_ENDPOINTS.contains(path)) {
//			return chain.filter(exchange);
//		}
//		String authHeader = exchange.getRequest().getHeaders().getFirst(HttpHeaders.AUTHORIZATION);
//		if (authHeader == null || !authHeader.startsWith("Bearer ")) {
//			exchange.getResponse().setStatusCode(HttpStatus.UNAUTHORIZED);
//			return exchange.getResponse().setComplete();
//		}
//		String token = authHeader.substring(7);
//		try {
//			jwtUtil.validateToken(token);
//		} catch (Exception ex) {
//			exchange.getResponse().setStatusCode(HttpStatus.UNAUTHORIZED);
//			return exchange.getResponse().setComplete();
//		}
//		return chain.filter(exchange);
//	}
	
	
//    @Override
//    public Mono<Void> filter(
//            ServerWebExchange exchange,
//            GatewayFilterChain chain
//    ) {
//
//        String username =
//                exchange.getRequest()
//                        .getHeaders()
//                        .getFirst("username");
//
//        return webClientBuilder.build()
//                .get()
//                .uri("http://AUTHSERVICE/internal/users/{username}",
//                        username)
//                .retrieve()
//                .bodyToMono(UserValidationResponse.class)
//                .flatMap(response -> {
//
//                    if (response == null || !response.isValid()) {
//
//                        exchange.getResponse()
//                                .setStatusCode(HttpStatus.UNAUTHORIZED);
//
//                        return exchange.getResponse().setComplete();
//                    }
//
//                    return chain.filter(exchange);
//                });
//    }

	
	
	/*
	 * @Override public Mono<Void> filter(ServerWebExchange exchange,
	 * GatewayFilterChain chain) { String path =
	 * exchange.getRequest().getURI().getPath(); if
	 * (OPEN_API_ENDPOINTS.contains(path)) { return chain.filter(exchange); }
	 * 
	 * String authHeader =
	 * exchange.getRequest().getHeaders().getFirst(HttpHeaders.AUTHORIZATION); if
	 * (authHeader == null || !authHeader.startsWith("Bearer ")) {
	 * exchange.getResponse().setStatusCode(HttpStatus.UNAUTHORIZED);
	 * 
	 * return exchange.getResponse().setComplete(); }
	 * 
	 * String token = authHeader.substring(7);
	 * 
	 * // if (!jwtUtil.validateToken(token)) { //
	 * exchange.getResponse().setStatusCode(HttpStatus.UNAUTHORIZED); // return
	 * exchange.getResponse().setComplete(); // }
	 * 
	 * try { jwtUtil.validateToken(token); } catch (ExpiredJwtException ex) { return
	 * handleError(exchange, "Token Expired"); } catch (JwtException ex) { return
	 * handleError(exchange, "Invalid Token"); } Claims claims =
	 * jwtUtil.extractClaims(token);
	 * 
	 * String username = claims.getSubject();
	 * 
	 * Integer roleId = claims.get( "roleId", Integer.class );
	 * 
	 * String role = claims.get( "role", String.class );
	 * 
	 * Integer tokenVersion = claims.get( "tokenVersion", Integer.class );
	 * 
	 * 
	 * // UserValidationResponse user = // authServiceClient //
	 * .validateUser(username);
	 * 
	 * // if (!tokenVersion.equals( // user.getTokenVersion())) { // //
	 * exchange.getResponse() // .setStatusCode( // HttpStatus.UNAUTHORIZED // ); //
	 * // return exchange // .getResponse() // .setComplete(); // }
	 * 
	 * return validateUser(username)
	 * 
	 * .flatMap(user -> {
	 * 
	 * if (user == null || !tokenVersion.equals( user.getTokenVersion())) {
	 * 
	 * exchange.getResponse() .setStatusCode( HttpStatus.UNAUTHORIZED );
	 * 
	 * return exchange .getResponse() .setComplete(); }
	 * 
	 * 
	 * ServerWebExchange mutatedExchange = exchange.mutate()
	 * 
	 * .request( exchange .getRequest() .mutate() .header( "X-Authenticated-User",
	 * username ) .header( "X-Role-Id", String.valueOf(roleId) ) .header( "X-Role",
	 * role ) .build() )
	 * 
	 * .build();
	 * 
	 * return chain.filter(mutatedExchange);
	 * 
	 * // return chain.filter(exchange); }
	 */
	
	@Override
	public Mono<Void> filter(ServerWebExchange exchange, GatewayFilterChain chain) {
		String path = exchange.getRequest().getURI().getPath();
		if (OPEN_API_ENDPOINTS.contains(path)) {
			return chain.filter(exchange);
		}
		String authHeader = exchange.getRequest().getHeaders().getFirst(HttpHeaders.AUTHORIZATION);
		if (authHeader == null || !authHeader.startsWith("Bearer ")) {
			exchange.getResponse().setStatusCode(HttpStatus.UNAUTHORIZED);
			return exchange.getResponse().setComplete();
		}
		String token = authHeader.substring(7);
		try {
			jwtUtil.validateToken(token);
		} catch (ExpiredJwtException ex) {
			return handleError(exchange, "Token Expired");
		} catch (JwtException ex) {
			return handleError(exchange, "Invalid Token");
		}

		Claims claims = jwtUtil.extractClaims(token);
		String username = claims.getSubject();
		Integer roleId = claims.get("roleId", Integer.class);
		String role = claims.get("role", String.class);
		Integer tokenVersion = claims.get("tokenVersion", Integer.class);
		return validateUser(username)
				.flatMap(user -> {
					if (user == null || !tokenVersion.equals(user.getTokenVersion())) {
						exchange.getResponse().setStatusCode(HttpStatus.UNAUTHORIZED);
						return exchange.getResponse().setComplete();
					}
					ServerWebExchange mutatedExchange = exchange.mutate()
							.request(exchange.getRequest().mutate()
									.header("X-Authenticated-User", username)
									.header("X-Role-Id", String.valueOf(roleId))
									.header("X-Role", role)
									.build())
							.build();
					return chain.filter(mutatedExchange);
				})
				.onErrorResume(ex -> {
					exchange.getResponse().setStatusCode(HttpStatus.UNAUTHORIZED);
					return exchange.getResponse().setComplete();
				});
	}
	
	
	@Override
	public int getOrder() {
		return -1;
	}
	
	private Mono<UserValidationResponse> validateUser(String username) {

		return webClientBuilder.build()

				.get()

				.uri("http://AUTHSERVICE/internal/users/{username}", username)

				.retrieve()

				.bodyToMono(UserValidationResponse.class);
	}
	
	
	private Mono<Void> handleError(ServerWebExchange exchange, String message) {

		exchange.getResponse().setStatusCode(HttpStatus.UNAUTHORIZED);

		exchange.getResponse().getHeaders().add("Content-Type", "application/json");

		String body = """
				{
				  "status": 401,
				  "error": "%s"
				}
				""".formatted(message);

		DataBuffer buffer = exchange.getResponse().bufferFactory().wrap(body.getBytes());

		return exchange.getResponse().writeWith(Mono.just(buffer));
	}
}