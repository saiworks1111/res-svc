package com.star.seller_copilot_rest_svc.sphelper;

import com.star.seller_copilot_rest_svc.dto.client.DataConProductSearchRequestDto;
import com.star.seller_copilot_rest_svc.dto.client.DataConProductSearchResultDto;
import com.star.seller_copilot_rest_svc.dto.client.DataConSearchedProductDto;
import com.star.seller_copilot_rest_svc.dto.client.DataConnectorResponseDto;
import com.star.seller_copilot_rest_svc.service.data_connector.DataConnectorClientService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class CodeNameMapService {

  private static final int PAGE_LIMIT = 100;
  private static final String BPRD_PREFIX = "BPRD-";
  private static final Map<String, String> SUB_PRODUCT_CODE_NAME_MAP = Map.ofEntries(
      Map.entry("CLASSIC", "Classic"),
      Map.entry("ESSENTIAL", "Essential"),
      Map.entry("PREFERRED", "Preferred"),
      Map.entry("SECURE", "Secure"),
      Map.entry("GLOBAL", "Global"),
      Map.entry("ESSENTIAL_VALUENETWORK", "Essential Value Network"),
      Map.entry("SUPER_STAR_MAX", "Max"),
      Map.entry("SUPER_STAR_VALUE", "Value"),
      Map.entry("PREFERRED_PORT", "Preferred Port"),
      Map.entry("SUPER_STAR_VALUE_PLUS", "Value Plus"),
      Map.entry("FREEDOM", "Freedom")
  );

  private final DataConnectorClientService dataConnectorClientService;

  public Map<String, String> productCodeNameMap() {
    DataConnectorResponseDto<List<DataConProductSearchResultDto>> response =
        dataConnectorClientService.searchProducts(new DataConProductSearchRequestDto(PAGE_LIMIT, 0));
    List<DataConProductSearchResultDto> results = response == null || response.data() == null
        ? List.of()
        : response.data();

    return results.stream()
        .map(DataConProductSearchResultDto::product)
        .filter(this::hasBprdProductName)
        .collect(Collectors.toMap(
            DataConSearchedProductDto::productCode,
            DataConSearchedProductDto::productName,
            (first, ignored) -> first
        ));
  }

  public Map<String, String> subProductCodeNameMap() {
    return SUB_PRODUCT_CODE_NAME_MAP;
  }

  private boolean hasBprdProductName(DataConSearchedProductDto product) {
    return product != null
        && StringUtils.hasText(product.productCode())
        && product.productCode().startsWith(BPRD_PREFIX)
        && StringUtils.hasText(product.productName());
  }
}
