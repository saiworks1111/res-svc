package com.star.seller_copilot_rest_svc.exception;

import com.star.seller_copilot_rest_svc.dto.ApiErrorDto;
import com.star.seller_copilot_rest_svc.dto.ApiMeta;
import com.star.seller_copilot_rest_svc.dto.ApiResponse;
import com.star.seller_copilot_rest_svc.dto.client.DataConnectorResponseDto;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

import java.util.List;

@Slf4j
@RequiredArgsConstructor
@ControllerAdvice
public class GlobalExceptionHandler {

  @ExceptionHandler(DataConnectorException.class)
  public ResponseEntity<DataConnectorResponseDto<Void>> handleDataConnectorException(DataConnectorException ex) {


    ApiErrorDto errorDetail = new ApiErrorDto("pincode", ex.getMessage());


    DataConnectorResponseDto<Void> errorResponse = new DataConnectorResponseDto<Void>(
        ex.getErrorCode(),
        List.of(errorDetail)
    );

    return ResponseEntity.status(ex.getErrorCode().getHttpStatus()).body(errorResponse);
  }




}
