package com.star.seller_copilot_rest_svc.dto.client;

import java.util.List;


public record SellerAuditResponse(
    Boolean success,
    Boolean found,
    String sessionId,
    String requestId,
    String traceId,
    String correlationId,
    Integer eventCount,
    List<AuditEventDto> events
) {
  public List<AuditEventDto> auditEvents() {
    return events == null ? List.of() : events;
  }
}
