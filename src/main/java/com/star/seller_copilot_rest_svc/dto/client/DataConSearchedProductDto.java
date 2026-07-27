package com.star.seller_copilot_rest_svc.dto.client;

public record DataConSearchedProductDto(
    String documentId,
    String productId,
    String productCode,
    String productName,
    String variant,
    String shortName,
    String uin,
    String lob,
    String market,
    String status,
    String insurer,
    String currency,
    String category,
    String version
) {
}
