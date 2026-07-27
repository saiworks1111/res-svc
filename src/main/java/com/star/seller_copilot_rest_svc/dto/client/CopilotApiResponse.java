package com.star.seller_copilot_rest_svc.dto.client;

import org.slf4j.MDC;

import java.time.LocalDateTime;

public record CopilotApiResponse <T>(

    CopilotMeta meta,


    T data
) {
  public static <T> CopilotApiResponse<T> success(T data) {
    return new CopilotApiResponse<>(
        new CopilotMeta("200", "SUCCESS", "Request processed successfully", null, null, MDC.get("traceId"),
            LocalDateTime.now()),
        data
    );
  }
}