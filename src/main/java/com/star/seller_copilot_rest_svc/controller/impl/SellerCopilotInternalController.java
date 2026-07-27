package com.star.seller_copilot_rest_svc.controller.impl;


import com.star.seller_copilot_rest_svc.dto.client.ApiAnswerRequestDto;
import com.star.seller_copilot_rest_svc.dto.client.ApiAnswerResponseDto;
import com.star.seller_copilot_rest_svc.dto.client.DataConnectorResponseDto;
import com.star.seller_copilot_rest_svc.sphelper.answerbuilder.ApiAnswerContext;
import com.star.seller_copilot_rest_svc.sphelper.answerbuilder.ApiAnswerService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;



@Slf4j
@RestController
@RequestMapping("/api/v1/rest")
@RequiredArgsConstructor
public class SellerCopilotInternalController {

  public static final String DATA_FETCHED_SUCCESSFULLY = "Data fetched successfully";
  private final ApiAnswerService apiAnswerService;

  @PostMapping("/resolve-answer")
  public DataConnectorResponseDto<ApiAnswerResponseDto> resolveAnswer(@RequestBody ApiAnswerRequestDto request) {
    log.info("Processing answer resolution request for question: {}", request.question());

    ApiAnswerContext context = new ApiAnswerContext(request.ctx(), request.pageData(), request.itemData());
    String textResult = apiAnswerService.answer(request.question(), context);
    ApiAnswerResponseDto answerPayload = new ApiAnswerResponseDto(textResult);

    return new DataConnectorResponseDto<>(DATA_FETCHED_SUCCESSFULLY, answerPayload);
  }

}