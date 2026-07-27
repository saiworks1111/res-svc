package com.star.seller_copilot_rest_svc.dto.client;

public record ClaimHospitalDto(
    String state,
    String city,
    String ageBracket,
    Integer networkHospitalCount,
    String top5Hospital,
    Integer claimCount,
    Long maxClaimAmount,
    Long claimAmount,
    Integer claimsApprovalWithin3Hours,
    String reportedDate,
    String loadDate,
    Integer prathamHospitalCount
) {
}
