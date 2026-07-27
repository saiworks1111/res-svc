package com.star.seller_copilot_rest_svc.dto.client;

import java.util.Map;

public record AuditEventDto(
    String source,
    String auditSource,
    String channel,
    String direction,
    String sessionId,
    String requestId,
    String status,
    String socketId,
    String correlationId,
    String traceId,
    String timestamp,
    String method,
    String url,
    String queryString,
    Integer statusCode,
    Map<String, Object> requestBody,
    Map<String, Object> responseBody,
    Map<String, Object> requestHeaders,
    Map<String, Object> responseHeaders,
    String clientIpAddress,
    String userAgent,
    String serverIpAddress,
    String serverHostname,
    String applicationName,
    String outcome,
    String securityEvents,
    String dataSensitivity,
    String clientId,
    String operationsId,
    String supportId,
    String urlDescription,
    Boolean isBancsRequest,
    String createdDate,
    String updatedDate
) {
}
