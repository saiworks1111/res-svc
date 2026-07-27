package com.star.seller_copilot_rest_svc.dto.client;

import java.util.Map;

public record ApiAnswerRequestDto(
    String question,
    Map<String, Object> ctx,
    Map<String, Object> pageData,
    Map<String, Object> itemData
) {}