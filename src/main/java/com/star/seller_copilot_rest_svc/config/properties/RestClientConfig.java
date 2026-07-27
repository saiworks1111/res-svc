package com.star.seller_copilot_rest_svc.config.properties;


import com.star.seller_copilot_rest_svc.client.DataConnectorClient;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.apache.hc.client5.http.impl.classic.HttpClients;
import org.apache.hc.client5.http.impl.io.PoolingHttpClientConnectionManagerBuilder;
import org.apache.hc.client5.http.ssl.NoopHostnameVerifier;
import org.apache.hc.client5.http.ssl.SSLConnectionSocketFactoryBuilder;
import org.apache.hc.client5.http.ssl.TrustAllStrategy;
import org.apache.hc.core5.ssl.SSLContextBuilder;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.client.BufferingClientHttpRequestFactory;
import org.springframework.http.client.HttpComponentsClientHttpRequestFactory;
import org.springframework.util.StringUtils;
import org.springframework.web.client.RestClient;
import org.springframework.web.client.support.RestClientAdapter;
import org.springframework.web.service.invoker.HttpServiceProxyFactory;

import java.security.KeyManagementException;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;

@Slf4j
@Configuration
@RequiredArgsConstructor
public class RestClientConfig {

  public static final String CLIENT_ID_HEADER_KEY = "client-id";
  public static final String X_API_KEY_HEADER_KEY = "x-api-key";

  private final RestClientProperties restClientProperties;

  private static HttpComponentsClientHttpRequestFactory
  getHttpComponentsClientHttpRequestFactory(RestClientProperties restClientProperties)
      throws NoSuchAlgorithmException, KeyManagementException, KeyStoreException {
    RestClientProperties.DefaultRestClientConfig defaultRestClient = restClientProperties.getDefaultRestClient();
    var poolingHttpClientConnectionManagerBuilder = PoolingHttpClientConnectionManagerBuilder.create()
        .setMaxConnTotal(defaultRestClient.getMaxTotal())
        .setMaxConnPerRoute(defaultRestClient.getDefaultMaxPerRoute());

    log.info("Rest client certificate verification disabled: {}",
        defaultRestClient.isCertificateVerificationDisabled());
    if (defaultRestClient.isCertificateVerificationDisabled()) {
      var sslConnectionSocketFactory = SSLConnectionSocketFactoryBuilder.create()
          .setSslContext(SSLContextBuilder.create().loadTrustMaterial(TrustAllStrategy.INSTANCE).build())
          .setHostnameVerifier(NoopHostnameVerifier.INSTANCE)
          .build();
      poolingHttpClientConnectionManagerBuilder.setSSLSocketFactory(sslConnectionSocketFactory);
    }

    var closeableHttpClient = HttpClients.custom()
        .setConnectionManager(poolingHttpClientConnectionManagerBuilder.build())
        .build();
    return new HttpComponentsClientHttpRequestFactory(closeableHttpClient);
  }

  private static String maskedHeaderValue(String value) {
    if (!StringUtils.hasText(value)) {
      return "***";
    }
    if (value.length() <= 8) {
      return "***";
    }
    return value.substring(0, 4) + "***" + value.substring(value.length() - 4);
  }

  @Bean
  public RestClient restClient(RestClient.Builder builder)
      throws NoSuchAlgorithmException, KeyManagementException, KeyStoreException {
    return builder
        .requestFactory(getHttpComponentsClientHttpRequestFactory(restClientProperties))
        .build();
  }


  @Bean
  public RestClient dataConnectorRestClient(RestClient.Builder builder)
      throws NoSuchAlgorithmException, KeyManagementException, KeyStoreException {
    var apacheRequestFactory = getHttpComponentsClientHttpRequestFactory(restClientProperties);
    RestClientProperties.RestClientConfig dataConnectorClient = restClientProperties.getDataConnectorClient();
    log.info("Data connector client configured. baseUrl={}, {}={}, {}={}",
        dataConnectorClient.getBaseUrl(),
        CLIENT_ID_HEADER_KEY,
        restClientProperties.getClientId(),
        X_API_KEY_HEADER_KEY,
        maskedHeaderValue(dataConnectorClient.getXApiKey()));

    RestClient.Builder restClientBuilder = builder
        .baseUrl(dataConnectorClient.getBaseUrl())
        .requestFactory(new BufferingClientHttpRequestFactory(apacheRequestFactory))
        .defaultHeader(HttpHeaders.CONTENT_TYPE, MediaType.APPLICATION_JSON_VALUE)
        .defaultHeader(HttpHeaders.ACCEPT, MediaType.APPLICATION_JSON_VALUE)
        .defaultHeader(CLIENT_ID_HEADER_KEY, restClientProperties.getClientId());

    if (dataConnectorClient.getXApiKey() != null && !dataConnectorClient.getXApiKey().isBlank()) {
      restClientBuilder.defaultHeader(X_API_KEY_HEADER_KEY, dataConnectorClient.getXApiKey());
    }

    return restClientBuilder.build();
  }



 
  @Bean
  public DataConnectorClient dataConnectorClient(
      @Qualifier("dataConnectorRestClient") RestClient dataConnectorRestClient) {
    return HttpServiceProxyFactory
        .builder()
        .exchangeAdapter(RestClientAdapter.create(dataConnectorRestClient))
        .build()
        .createClient(DataConnectorClient.class);
  }
}

