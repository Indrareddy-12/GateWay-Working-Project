package com.example.ApiGateway.config;

import com.example.ApiGateway.util.JwtUtil;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwt;
import lombok.RequiredArgsConstructor;
import org.springframework.cloud.gateway.filter.GatewayFilterChain;
import org.springframework.cloud.gateway.filter.GlobalFilter;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.server.reactive.ServerHttpRequest;
import org.springframework.stereotype.Component;
import org.springframework.web.server.ServerWebExchange;
import reactor.core.publisher.Mono;
@Component
@RequiredArgsConstructor
public class JwtAuthenticationFilter implements GlobalFilter {

    private final JwtUtil jwtUtil;

    @Override
    public Mono<Void> filter(ServerWebExchange exchange, GatewayFilterChain chain) {

        String authHeader = exchange.getRequest().getHeaders().getFirst(HttpHeaders.AUTHORIZATION);
        String path = exchange.getRequest().getURI().getPath();

        //if Request is for  authentication or authorization forward directly to auth service
        if(path.contains("/auth/") || path.contains("/eureka")){
            return chain.filter(exchange);
        }

        if(authHeader==null || !authHeader.startsWith("Bearer ")){
            exchange.getResponse().setStatusCode(HttpStatus.UNAUTHORIZED);
            return exchange.getResponse().setComplete();
        }

        String token=authHeader.substring(7);
        Claims claims = jwtUtil.extractAllClaims(token);

        if(!jwtUtil.isTokenValid(token)){
            exchange.getResponse().setStatusCode(HttpStatus.UNAUTHORIZED);
            return exchange.getResponse().setComplete();
        }
        String name = claims.getSubject();

        //Modifying the Request using mutate
        ServerHttpRequest mutatedRequest = exchange.getRequest()
                .mutate()
                .header("x-Authenticated-User", name)
                .build();

        return chain.filter(exchange.mutate().request(mutatedRequest).build());
    }
}