package com.example.restclienttester.service;

import java.util.List;

import org.springframework.core.ParameterizedTypeReference;
import org.springframework.stereotype.Service;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.RestClient;

import com.example.restclienttester.model.ApiObject;

@Service
public class RestfulApiService {

  private final RestClient restClient;

  public RestfulApiService(RestClient.Builder restClientBuilder) {
    this.restClient = restClientBuilder.baseUrl("https://api.restful-api.dev").build();
  }

  public List<ApiObject> getObjects() {
    return restClient
        .get()
        .uri("/objects")
        .retrieve()
        .body(new ParameterizedTypeReference<List<ApiObject>>() {});
  }

  public ApiObject getObjectById(Integer id) {
    try {
      return restClient.get().uri("/objects/{id}", id).retrieve().body(ApiObject.class);
    } catch (HttpClientErrorException.NotFound e) {
      return null;
    }
  }
}
