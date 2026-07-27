package com.star.seller_copilot_rest_svc.sphelper;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.star.seller_copilot_rest_svc.dto.client.DataConnectorProductDto;
import com.star.seller_copilot_rest_svc.dto.client.DataConnectorResponseDto;
import com.star.seller_copilot_rest_svc.service.data_connector.DataConnectorClientService;
import com.star.seller_copilot_rest_svc.sphelper.answerbuilder.ApiAnswerContext;
import com.star.seller_copilot_rest_svc.sphelper.answerbuilder.ApiAnswerFunction;
import com.star.seller_copilot_rest_svc.sphelper.dto.QuoteRequestDto;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;
import org.springframework.util.CollectionUtils;
import org.springframework.util.StringUtils;

import java.util.List;
import java.util.Objects;

@RequiredArgsConstructor
@Component
@Slf4j
public class BestSellingProductBasisPincodeAnswerFunction implements ApiAnswerFunction {

  public static final String QUESTION = "BEST_SELLING_PRODUCT_BASIS_PINCODE";
  private static final String ANSWER = "%s is the most selling product in %s";
  private static final String ERROR_MSG = "Data is unavailable for pincode %s";
  private final ObjectMapper objectMapper;
  private final DataConnectorClientService dataConnectorClientService;


  @Override
  public String question() {
    return QUESTION;
  }

  @Override
  public String answer(ApiAnswerContext context) {
    log.info("ENTERED BEST_SELLING_PRODUCT_BASIS_PINCODE ANSWER");

    String pincode = extractPincode(context);
    if (!StringUtils.hasText(pincode)) {
      return "Pincode not available to fetch product recommendation.";
    }

    log.info("Calling data-connector for pincode={}", pincode);

    DataConnectorResponseDto<List<DataConnectorProductDto>> response =
        dataConnectorClientService.getRecommendedTenureAndSumInsured(pincode);

    if(Objects.isNull(response) ||
        CollectionUtils.isEmpty(response.data()) ||
        Objects.isNull(response.data().getFirst())){
      return ERROR_MSG.formatted(pincode);
    }

    log.info("data-connector response={}", response);


    String product = response.data().getFirst().product();

    if(!StringUtils.hasText(product)){
      return ERROR_MSG.formatted(pincode);
    }
    return ANSWER.formatted(product, pincode);
  }

  private String extractPincode(ApiAnswerContext context) {
    Object quoteRequest = context.ctx().get("quoteRequestDto");
    if (quoteRequest == null) {
      return null;
    }

    QuoteRequestDto requestDto = objectMapper.convertValue(quoteRequest, QuoteRequestDto.class);
    if (requestDto != null && StringUtils.hasText(requestDto.pinCode())) {
      return requestDto.pinCode();
    }
    return null;
  }
}

