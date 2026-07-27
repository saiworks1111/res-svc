package com.star.seller_copilot_rest_svc.dto.client;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ClaimHospitalQueryDto {
  private String state;
  private String city;
  private String pincode;
  private String ageBracket;

  @Min(1)
  @Max(100)
  private Integer limit = 100;
  @Min(0)
  private Integer offset = 0;
}
