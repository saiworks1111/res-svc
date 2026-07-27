package com.star.seller_copilot_rest_svc.service.data_connector;

import com.star.seller_copilot_rest_svc.client.DataConnectorClient;
import com.star.seller_copilot_rest_svc.dto.ApiErrorDto;
import com.star.seller_copilot_rest_svc.dto.client.ClaimHospitalDto;
import com.star.seller_copilot_rest_svc.dto.client.DataConProductSearchRequestDto;
import com.star.seller_copilot_rest_svc.dto.client.DataConProductSearchResultDto;
import com.star.seller_copilot_rest_svc.dto.client.DataConnectorAuditResponse;
import com.star.seller_copilot_rest_svc.dto.client.DataConnectorProductDto;
import com.star.seller_copilot_rest_svc.dto.client.DataConnectorResponseDto;
import com.star.seller_copilot_rest_svc.exception.DataConnectorException;
import com.star.seller_copilot_rest_svc.exception.ErrorCode;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.client.HttpStatusCodeException;

import java.util.List;
import java.util.Objects;
import java.util.function.Supplier;

@Slf4j
@RequiredArgsConstructor
@Service
public class DataConnectorClientService implements DataConnectorClient {


  private final DataConnectorClient dataConnectorClient;

  @Override
  public DataConnectorAuditResponse findAudit(
     Integer page,
     Integer size,
     String sessionId,
     String requestId,
     String traceId,
     String correlationId,
     List<String> auditSource
  ){
      Supplier<DataConnectorAuditResponse> supplier =
          () -> dataConnectorClient.findAudit(page, size, sessionId, requestId, traceId, correlationId, auditSource);
      return getDataConnectorResponse(supplier);
  }

  @Override
  public DataConnectorResponseDto<List<ClaimHospitalDto>> getClaimsHospital(
      String pincode, String ageBracket
  ){
    Supplier<DataConnectorResponseDto<List<ClaimHospitalDto>>> supplier =
        () -> dataConnectorClient.getClaimsHospital(pincode, ageBracket);
    return getDataConnectorResponse(supplier);
  }

  @Override
  public DataConnectorResponseDto<List<DataConnectorProductDto>> getRecommendedTenureAndSumInsured(
      String pincode){
    Supplier<DataConnectorResponseDto<List<DataConnectorProductDto>>> supplier =
        () -> dataConnectorClient.getRecommendedTenureAndSumInsured(pincode);
    return getDataConnectorResponse(supplier);

  }

  @Override
  public DataConnectorResponseDto<List<DataConProductSearchResultDto>> searchProducts(
      DataConProductSearchRequestDto request
  ){
    Supplier<DataConnectorResponseDto<List<DataConProductSearchResultDto>>> supplier =
        () -> dataConnectorClient.searchProducts(request);
    return getDataConnectorResponse(supplier);

  }

  private <T> T getDataConnectorResponse(Supplier<T> response) {
    try {
     return response.get();
    }catch(HttpStatusCodeException ex){
      String displayMessage = "Error from Data Connector Service";
      ParameterizedTypeReference<DataConnectorResponseDto<String>> parameterizedTypeReference =
        new ParameterizedTypeReference<DataConnectorResponseDto<String>>() {};

      DataConnectorResponseDto<String> responseDto = ex.getResponseBodyAs(parameterizedTypeReference);
//      boolean isMetaFound = Objects.nonNull(responseDto) &&
//                            Objects.nonNull(responseDto.meta());

      if(Objects.nonNull(responseDto) && Objects.nonNull(responseDto.errors())){

      ApiErrorDto apiErrorDto = responseDto.errors().getFirst();
      displayMessage = apiErrorDto.reason();
      }else if (responseDto != null && responseDto.meta() != null) {
        displayMessage = responseDto.meta().displayMessage();
      }


      log.error("Error from Data Connector Status Code {} {}", ex.getStatusCode(), displayMessage, ex);
      if(ex.getStatusCode() == HttpStatus.SERVICE_UNAVAILABLE){
        log.error("Data Connector server unavailable", ex);
        throw new DataConnectorException(ErrorCode.DATA_CONNECTOR_SERVER_ERROR, displayMessage);
      }else{
        log.error("Data Connector Server Error", ex);
        throw new DataConnectorException(ErrorCode.DATA_CONNECTOR_SERVER_ERROR, displayMessage);
      }
    }catch (Exception ex){
      log.error("Unexpected Error occurred while calling Dataconnector", ex);
      throw new DataConnectorException(ErrorCode.DATA_CONNECTOR_SERVER_ERROR, ex.getMessage());

    }
  }
}
