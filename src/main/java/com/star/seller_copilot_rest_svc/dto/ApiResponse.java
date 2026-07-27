package com.star.seller_copilot_rest_svc.dto;

import com.star.seller_copilot_rest_svc.exception.ErrorCode;
import org.slf4j.MDC;

import java.time.LocalDateTime;
import java.util.List;

public record ApiResponse <T>(

    ApiMeta meta,
    T data,
    List<ApiErrorDto> error
) {
  public ApiResponse(ApiMeta meta, T data) {
  this(meta, data, List.of());
  }


}