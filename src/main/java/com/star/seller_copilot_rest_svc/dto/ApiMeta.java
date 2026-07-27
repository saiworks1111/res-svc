package com.star.seller_copilot_rest_svc.dto;


import org.slf4j.MDC;




public record ApiMeta(

    String code,
    String message,
    String displayMessage,
    String traceId
) {

  public ApiMeta(String code, String message, String displayMessage) {
    this(code, message, displayMessage, MDC.get("traceId"));
  }
}