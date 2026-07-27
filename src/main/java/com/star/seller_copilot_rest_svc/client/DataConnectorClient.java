package com.star.seller_copilot_rest_svc.client;

import com.star.seller_copilot_rest_svc.dto.client.ClaimHospitalDto;
import com.star.seller_copilot_rest_svc.dto.client.DataConProductSearchRequestDto;
import com.star.seller_copilot_rest_svc.dto.client.DataConProductSearchResultDto;
import com.star.seller_copilot_rest_svc.dto.client.DataConnectorAuditResponse;
import com.star.seller_copilot_rest_svc.dto.client.DataConnectorProductDto;
import com.star.seller_copilot_rest_svc.dto.client.DataConnectorResponseDto;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.service.annotation.GetExchange;
import org.springframework.web.service.annotation.PostExchange;

import java.util.List;

public interface DataConnectorClient {

  @GetExchange("/api/v1/audit")
  DataConnectorAuditResponse findAudit(
      @RequestParam(name = "page") Integer page,
      @RequestParam(name = "size") Integer size,
      @RequestParam(name = "sessionId", required = false) String sessionId,
      @RequestParam(name = "requestId", required = false) String requestId,
      @RequestParam(name = "traceId", required = false) String traceId,
      @RequestParam(name = "correlationId", required = false) String correlationId,
      @RequestParam(name = "auditSource", required = false) List<String> auditSource
  );

  @GetExchange("/v1/claims/hospitals")
  DataConnectorResponseDto<List<ClaimHospitalDto>> getClaimsHospital(@RequestParam(name = "pincode") String pincode,
                                                                     @RequestParam(name = "ageBracket", required = false) String ageBracket);

  @GetExchange("/v1/products/addons")
  DataConnectorResponseDto<List<DataConnectorProductDto>> getRecommendedTenureAndSumInsured(@RequestParam(name = "pincode") String pincode);

  @PostExchange("/v1/products/search")
  DataConnectorResponseDto<List<DataConProductSearchResultDto>> searchProducts(
      @RequestBody DataConProductSearchRequestDto request
  );
}
