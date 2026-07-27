package com.star.seller_copilot_rest_svc.dto.client;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;
import java.util.Map;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class DataConnectorResponseMetaDto {
  String displayMessage;
  String errorCode;
  String index;
}
