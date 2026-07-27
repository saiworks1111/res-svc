package com.star.seller_copilot_rest_svc.dto.client;

import com.star.seller_copilot_rest_svc.dto.ApiErrorDto;
import com.star.seller_copilot_rest_svc.dto.ApiMeta;
import com.star.seller_copilot_rest_svc.exception.ErrorCode;
import org.slf4j.MDC;

import java.util.List;

public record DataConnectorResponseDto <T>(
    String traceId,
    ApiMeta meta,
    T data,
    List<ApiErrorDto> errors
) {

  public DataConnectorResponseDto(String displayMessage, T data) {
    this(MDC.get("traceId"), new ApiMeta("200", "SUCCESS", displayMessage), data, List.of());
  }


  public DataConnectorResponseDto(ErrorCode errorCode, List<ApiErrorDto> errors) {
    this(
        MDC.get("traceId"),
        new ApiMeta(errorCode.getErrorCode(), errorCode.name(), errorCode.getDisplayMessage()),
        null, // No data on failure
        errors // Pass the dynamic errors list straight to the record field
    );
  }
}