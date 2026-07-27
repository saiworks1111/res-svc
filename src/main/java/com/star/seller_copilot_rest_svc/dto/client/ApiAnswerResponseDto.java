package com.star.seller_copilot_rest_svc.dto.client;

import lombok.Builder;


@Builder
public record ApiAnswerResponseDto(
    String answer
) {
}
