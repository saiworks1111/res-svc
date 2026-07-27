package com.star.seller_copilot_rest_svc.sphelper;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.star.seller_copilot_rest_svc.dto.client.ClaimHospitalDto;
import com.star.seller_copilot_rest_svc.dto.client.ClaimHospitalQueryDto;
import com.star.seller_copilot_rest_svc.dto.client.DataConnectorResponseDto;
import com.star.seller_copilot_rest_svc.service.data_connector.DataConnectorClientService;
import com.star.seller_copilot_rest_svc.sphelper.answerbuilder.ApiAnswerContext;
import com.star.seller_copilot_rest_svc.sphelper.answerbuilder.ApiAnswerFunction;
import com.star.seller_copilot_rest_svc.sphelper.dto.QuoteRequestDto;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;
import org.springframework.util.CollectionUtils;

import java.util.List;
import java.util.Objects;

@RequiredArgsConstructor
@Component
public class NearbyCashlessHospital implements ApiAnswerFunction {

  public static final String QUESTION = "SHOW_NEARBY_CASHLESS_NETWORK_HOSPITALS";
  private static final String ERROR_MSG = "Data is unavailable for pincode %s";
  private final DataConnectorClientService dataConnectorClientService;
  private final ObjectMapper objectMapper;

  @Override
  public String question() {
    return QUESTION;
  }

  @Override
  public String answer(ApiAnswerContext context) {
    ClaimHospitalQueryDto request = new ClaimHospitalQueryDto();

    QuoteRequestDto quoteRequest =
        objectMapper.convertValue(context.ctx().get("quoteRequestDto"), QuoteRequestDto.class);


    String pinCode = quoteRequest.pinCode();

    String ageBracket = quoteRequest.insureds().getFirst().ageBand();
    request.setPincode(pinCode);
    request.setAgeBracket(ageBracket);
    DataConnectorResponseDto<List<ClaimHospitalDto>> response =
        dataConnectorClientService.getClaimsHospital(request.getPincode(), null);

    if (Objects.isNull(response) ||
        CollectionUtils.isEmpty(response.data()) ||
        Objects.isNull(response.data().getFirst())) {
      return ERROR_MSG.formatted(pinCode);
    }

    int networkHospitalCount =
        response.data().get(0).networkHospitalCount();

    int prathamHospitalCount =
        response.data().get(0).prathamHospitalCount() != null
            ? response.data().get(0).prathamHospitalCount()
            : 10;

    return "There are " + prathamHospitalCount + " Pratham hospitals and "
        + networkHospitalCount + " network hospitals near you.";

  }
}

