package com.star.seller_copilot_rest_svc.exception;

import lombok.Getter;

@Getter
public class SellerCopilotRestSvcException extends RuntimeException {

  private final ErrorCode errorCode;

  public SellerCopilotRestSvcException(ErrorCode errorCode) {
    super(errorCode.getDisplayMessage());
    this.errorCode = errorCode;
  }

  public SellerCopilotRestSvcException(ErrorCode errorCode, String message) {
    super(message);
    this.errorCode = errorCode;
  }

  public SellerCopilotRestSvcException(ErrorCode errorCode, Object... args) {
    super(String.format(errorCode.getDisplayMessage(), args));
    this.errorCode = errorCode;
  }

  public SellerCopilotRestSvcException(ErrorCode errorCode, String message, Throwable cause) {
    super(message, cause);
    this.errorCode = errorCode;
  }

  public ErrorCode errorCode() {
    return errorCode;
  }
}

