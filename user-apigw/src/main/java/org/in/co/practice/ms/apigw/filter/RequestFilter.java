package org.in.co.practice.ms.apigw.filter;

import org.in.co.practice.ms.apigw.utils.JwtUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cloud.gateway.filter.GatewayFilter;
import org.springframework.cloud.gateway.filter.GatewayFilterChain;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.server.reactive.ServerHttpRequest;
import org.springframework.stereotype.Component;
import org.springframework.web.server.ServerWebExchange;

import io.jsonwebtoken.Claims;
import reactor.core.publisher.Mono;
@Component
public class RequestFilter implements GatewayFilter {
		@Autowired
		private JwtUtils jwtUtils;
	@Override
	public Mono<Void> filter(ServerWebExchange exchange, GatewayFilterChain chain) {
			ServerHttpRequest request=exchange.getRequest();
			String path=request.getURI().getPath();
			if(path.contains("/login")||path.contains("/users")) {
				return chain.filter(exchange);
			}
			
			HttpHeaders header=request.getHeaders();
			String authHeader=header.getFirst("Authorization");
			if(authHeader==null||!authHeader.startsWith("Bearer")) {
				exchange.getResponse().setStatusCode(HttpStatus.UNAUTHORIZED);
				return exchange.getResponse().setComplete();
			}
			
			String token=authHeader.substring(7);
			
			try {
				Claims claims=jwtUtils.validateToken(token);
				System.out.println("Jwt valid user: "+claims.getSubject());
				return chain.filter(exchange);
			}catch(Exception e) {
				exchange.getResponse().setStatusCode(HttpStatus.UNAUTHORIZED);
				return exchange.getResponse().setComplete();
			}
	}

}
