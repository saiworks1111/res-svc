package com.star.seller_copilot_rest_svc.dto.client;

import java.time.LocalDateTime;
import java.util.List;

public record CopilotMeta(
    String code,

    String message,

    String displayMessage,

    String category,

    List<Object> details,

    String traceId,

    LocalDateTime timestamp
) {
}
