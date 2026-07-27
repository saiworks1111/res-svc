package com.star.seller_copilot_rest_svc.config.properties;

import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Configuration;

@Configuration
@ConfigurationProperties("rest")
@Data
public class RestClientProperties {

  private String clientId;
  private DefaultRestClientConfig defaultRestClient;
  private RestClientConfig sellerCopilotClient;
  private RestClientConfig dataConnectorClient;
  private SSOGatewayClient sSOGatewayClient;

  @Data
  public static class RestClientConfig {
    private String baseUrl;
    private String xApiKey;
    private Integer maxTotal;
    private Integer defaultMaxPerRoute;
  }

  @Data
  public static class DefaultRestClientConfig {
    private Integer maxTotal;
    private Integer defaultMaxPerRoute;
    private boolean isCertificateVerificationDisabled;
  }

  @Data
  public static class SSOGatewayClient {
    private String baseUrl;
    private String shClientContext;
    private String authorizationToken;
  }
}
