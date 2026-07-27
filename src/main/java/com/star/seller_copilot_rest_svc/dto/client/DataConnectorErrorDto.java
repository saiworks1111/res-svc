package com.star.seller_copilot_rest_svc.dto.client;

public record DataConnectorErrorDto(
    String code,
    String category,
    String message,
    //msg
    String details
) {
}
