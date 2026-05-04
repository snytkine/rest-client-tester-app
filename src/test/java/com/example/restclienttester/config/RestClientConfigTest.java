package com.example.restclienttester.config;

import static org.junit.jupiter.api.Assertions.assertNotNull;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.web.client.RestClient;

@SpringBootTest
@DisplayName("RestClientConfig Tests")
class RestClientConfigTest {

  @Autowired private RestClient.Builder restClientBuilder;

  @Test
  @DisplayName("Should create RestClient.Builder bean")
  void testRestClientBuilderBeanCreation() {
    assertNotNull(restClientBuilder);
  }

  @Test
  @DisplayName("Should build RestClient from Builder")
  void testBuildRestClient() {
    RestClient restClient = restClientBuilder.build();
    assertNotNull(restClient);
  }
}
