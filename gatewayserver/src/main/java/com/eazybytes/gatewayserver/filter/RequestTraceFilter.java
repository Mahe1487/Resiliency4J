package com.eazybytes.gatewayserver.filter;


import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cloud.gateway.filter.GatewayFilterChain;
import org.springframework.cloud.gateway.filter.GlobalFilter;
import org.springframework.core.annotation.Order;
import org.springframework.http.HttpHeaders;
import org.springframework.stereotype.Component;
import org.springframework.util.StringUtils;
import org.springframework.web.server.ServerWebExchange;

import reactor.core.publisher.Mono;

@Order(1)
@Component
public class RequestTraceFilter implements GlobalFilter{

	private static final Logger logger = LoggerFactory.getLogger(RequestTraceFilter.class);
	
	@Autowired
	FilterUtility filterUtility;
	
	@Override
	public Mono<Void> filter(ServerWebExchange exchange, GatewayFilterChain chain) {
		HttpHeaders requestHeaders = exchange.getRequest().getHeaders();
		if(isCorrelationIdPresent(requestHeaders)) {
			logger.debug("eazyBank-correlation-id found in request TraceFilter : {}",filterUtility.getCorrelationId(requestHeaders));
		}else {
			String corelationId = generateCorrelationId();
			exchange = filterUtility.setCorrelationId(exchange,corelationId);
			logger.debug("eazyBank-correlation-id generated in Request TraceFilter: {}", corelationId);
		}
		return chain.filter(exchange);
	}

	private boolean isCorrelationIdPresent(HttpHeaders requestHeaders) {
		if(StringUtils.hasText(filterUtility.getCorrelationId(requestHeaders))) {
			return true;
		}
		return false;
	}
	
	private String generateCorrelationId() {
		return java.util.UUID.randomUUID().toString();
	}

}
