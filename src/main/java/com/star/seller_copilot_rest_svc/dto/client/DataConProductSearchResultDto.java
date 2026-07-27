package com.star.seller_copilot_rest_svc.dto.client;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

@JsonIgnoreProperties(ignoreUnknown = true)
public record DataConProductSearchResultDto(
    String resultType,
    String source,
    DataConSearchedProductDto product
) {
}