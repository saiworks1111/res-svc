package com.star.seller_copilot_rest_svc.exception;


import lombok.Getter;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;

import static org.springframework.http.HttpStatus.BAD_REQUEST;
import static org.springframework.http.HttpStatus.NOT_FOUND;

@Getter
@RequiredArgsConstructor
public enum ErrorCode {

  DATA_CONNECTOR_SERVER_ERROR(ErrorCategory.TECHNICAL, "801", "Seller Copilot server error", HttpStatus.INTERNAL_SERVER_ERROR),
  DATA_CONNECTOR_SERVICE_UNAVAILABLE(ErrorCategory.TECHNICAL, "802", "Seller Copilot service unavailable", HttpStatus.SERVICE_UNAVAILABLE),
  COPILOT_SERVICE_CONNECTION_FAILED(ErrorCategory.TECHNICAL, "803","Oops! Connection to Bancs Service is down. Message %s", HttpStatus.SERVICE_UNAVAILABLE),
  COPILOT_INVALID_REQUEST(ErrorCategory.BUSINESS, "804", "Error from copilot service %s", HttpStatus.BAD_REQUEST),
  COPILOT_SERVICE_UNAVAILABLE(ErrorCategory.TECHNICAL, "805", "copilot service unreachable", HttpStatus.SERVICE_UNAVAILABLE),
  COPILOT_SERVER_ERROR(ErrorCategory.TECHNICAL, "806", "copilot server unexpected error", HttpStatus.INTERNAL_SERVER_ERROR),
  COPILOT_API_EXCEPTION(ErrorCategory.TECHNICAL, "807","Oops! Request to seller copilot service failed to handle request. Message %s", HttpStatus.BAD_REQUEST),
  INVALID_REQUEST(ErrorCategory.BUSINESS, "8001", "Invalid request", BAD_REQUEST),

  ;

  private final ErrorCategory errorCategory;
  private final String errorCode;
  private final String displayMessage;
  private final HttpStatus httpStatus;

  public enum ErrorCategory{
    TECHNICAL,
    BUSINESS

  }

};
