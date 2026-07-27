package com.star.seller_copilot_rest_svc.dto;

import com.star.seller_copilot_rest_svc.exception.ErrorCode;
import org.slf4j.MDC;
import org.springframework.data.mongodb.core.query.Meta;

import java.util.List;

public record DataConnectorResponse<T>(
    String traceId,
    ApiMeta meta,
    T data,
    List<ApiErrorDto> errors
) {

  public DataConnectorResponse(String displayMessage, T data) {
    this(MDC.get("traceId"), new ApiMeta("200", "SUCCESS", displayMessage), data, List.of());
  }


  public DataConnectorResponse(ErrorCode errorCode, List<ApiErrorDto> errors) {
    this(
        MDC.get("traceId"),
        new ApiMeta(errorCode.getErrorCode(), errorCode.name(), errorCode.getDisplayMessage()),
        null,
        errors
    );
  }
}
