package com.star.seller_copilot_rest_svc.sphelper.dto;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Builder;

import java.util.List;

public record QuoteRequestDto(@NotNull(message = "policyPeriod is required")
                              Integer policyPeriod,
                              @NotNull(message = "sumInsured is required")
                              Long sumInsured,
                              String profession,
                              @NotBlank(message = "productCode is required")
                              String productCode,
                              String productName,
                              String subProductCode,
                              String subProductName,
                              @NotBlank(message = "purchaseType is required")
                              String purchaseType,
                              @NotBlank(message = "pinCode is required")
                              String pinCode,
                              @NotBlank(message = "planType is required")
                              String planType,
                              String plan,
                              Integer hcDays,
                              Long deductible,
                              Long definedLimit,
                              @NotBlank(message = "policyType is required")
                              String policyType,
                              Integer adultCount,
                              Integer childCount,
                              Integer parentCount,
                              String familyComposition,
                              Integer firstInsuredAge,
                              Integer smallestInsuredAge,
                              Integer highestInsuredAge,
                              String paymentMethod,
                              Long annualIncome,
                              @NotBlank(message = "policyCategory is required")
                              String policyCategory,
                              String emiType,
                              Long previousSumInsured,
                              @Valid
                              List<Insured> insureds,
                              List<Rider> riders,
                              Boolean isPedDeclared,
                              Boolean isRblEnabled
) {
  public record Insured(
      String id,
      @NotBlank(message = "insured type is required")
      String type,
      @NotNull(message = "insured age is required")
      Integer age,
      String ageBand,
      Long previousSumInsured,
      List<Rider> riders,

      String level
  ) {
  }

  @Builder
  public record Rider(
      String id,
      String riderId,
      String riderName,
      List<SubLimit> subLimits
  ) {
    public record SubLimit(
        String id,
        String sublimitId,
        String name,
        String value
    ) {
    }
  }
}