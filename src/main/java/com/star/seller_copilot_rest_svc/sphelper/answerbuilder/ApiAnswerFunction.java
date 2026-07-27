package com.star.seller_copilot_rest_svc.sphelper.answerbuilder;

public interface ApiAnswerFunction {
  String question();

  String answer(ApiAnswerContext context);
}
