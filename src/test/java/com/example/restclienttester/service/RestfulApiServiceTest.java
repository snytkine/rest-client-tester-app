package com.example.restclienttester.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.util.Map;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.web.client.RestClient;

import com.example.restclienttester.model.ApiObject;

@DisplayName("RestfulApiService Tests")
class RestfulApiServiceTest {

  private RestClient.Builder restClientBuilder;
  private RestfulApiService service;

  @BeforeEach
  void setUp() {
    restClientBuilder = mock(RestClient.Builder.class);
    RestClient restClient = mock(RestClient.class);

    when(restClientBuilder.baseUrl(anyString())).thenReturn(restClientBuilder);
    when(restClientBuilder.build()).thenReturn(restClient);

    service = new RestfulApiService(restClientBuilder);
  }

  @Test
  @DisplayName("Should configure RestClient with correct base URL")
  void testRestClientConfiguration() {
    verify(restClientBuilder).baseUrl("https://api.restful-api.dev");
    verify(restClientBuilder).build();
  }

  @Test
  @DisplayName("Should instantiate service successfully")
  void testServiceInstantiation() {
    assertNotNull(service);
  }

  @Test
  @DisplayName("Should have getObjects method")
  void testGetObjectsMethodExists() throws Exception {
    assertNotNull(service.getClass().getMethod("getObjects"));
  }

  @Test
  @DisplayName("Should have getObjectById method")
  void testGetObjectByIdMethodExists() throws Exception {
    assertNotNull(service.getClass().getMethod("getObjectById", Integer.class));
  }

  @Test
  @DisplayName("Validate test object structure")
  void testApiObjectStructure() {
    ApiObject obj =
        new ApiObject(
            "1", "Google Pixel 6 Pro", Map.of("color", "Cloudy White", "capacity", "128 GB"));

    assertEquals("1", obj.getId());
    assertEquals("Google Pixel 6 Pro", obj.getName());
    assertNotNull(obj.getData());
    assertEquals("Cloudy White", obj.getData().get("color"));
  }
}
