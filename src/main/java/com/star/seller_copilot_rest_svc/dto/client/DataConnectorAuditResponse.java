package com.star.seller_copilot_rest_svc.dto.client;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import java.util.List;

public record DataConnectorAuditResponse(DataConnectorAuditPage data
) {
  public List<AuditEventDto> auditEvents() {
    return data == null ? List.of() : data.auditEvents();
  }

  @JsonIgnoreProperties(ignoreUnknown = true)
  public record DataConnectorAuditPage(
      List<AuditEventDto> content
  ) {
    public List<AuditEventDto> auditEvents() {
      return content == null ? List.of() : content;
    }
  }
}
