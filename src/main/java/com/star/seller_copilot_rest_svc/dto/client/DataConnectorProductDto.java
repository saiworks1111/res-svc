package com.star.seller_copilot_rest_svc.dto.client;

public record DataConnectorProductDto(
    String pinCode,

    String salesLob,

    Double maxPolicyTenure,

    Integer maxAge,

    String familyComposition,

    String product,

    Double sumInsured,

    Double premium,

    String top5Addons,

    String profession,

    String reportedDate,

    String loadDate
) {
}
