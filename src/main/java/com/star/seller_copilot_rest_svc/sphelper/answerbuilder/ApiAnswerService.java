package com.star.seller_copilot_rest_svc.sphelper.answerbuilder;

import com.star.seller_copilot_rest_svc.exception.ErrorCode;
import com.star.seller_copilot_rest_svc.exception.SellerCopilotRestSvcException;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.function.Function;
import java.util.stream.Collectors;

@Service
public class ApiAnswerService {

  private final Map<String, ApiAnswerFunction> functions;

  public ApiAnswerService(List<ApiAnswerFunction> functions) {
    this.functions = functions == null
        ? Map.of()
        : functions.stream()
        .filter(Objects::nonNull)
        .filter(function -> StringUtils.hasText(function.question()))
        .collect(Collectors.toUnmodifiableMap(
            ApiAnswerFunction::question,
            Function.identity(),
            (first, ignored) -> first
        ));
  }

  public String answer(String question, ApiAnswerContext context) {
    if (!StringUtils.hasText(question)) {
      return "";
    }
    ApiAnswerFunction function = functions.get(question);
    if (function == null) {
      throw new SellerCopilotRestSvcException(
          ErrorCode.INVALID_REQUEST,
          "apiAnswer implementation not found for question: " + question
      );
    }
    return function.answer(context);
  }
}

