package com.star.seller_copilot_rest_svc.sphelper.answerbuilder;

import lombok.Data;

import java.util.Map;


public record ApiAnswerContext(
    Map<String, Object> ctx,
    Map<String, Object> pageData,
    Map<String, Object> itemData
) {
  public ApiAnswerContext {
    ctx = ctx == null ? Map.of() : ctx;
    pageData = pageData == null ? Map.of() : pageData;
    itemData = itemData == null ? Map.of() : itemData;
  }
}
