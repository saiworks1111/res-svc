package com.star.seller_copilot_rest_svc.exception;

import lombok.Data;

@Data
public class DataConnectorException extends RuntimeException {

  private ErrorCode errorCode;
  public DataConnectorException(ErrorCode errorCode, String message) {
    super(errorCode.getDisplayMessage());
    this.errorCode = errorCode;
  }
}
