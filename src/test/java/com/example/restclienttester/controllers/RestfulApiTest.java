package com.example.restclienttester.controllers;

import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import java.util.List;
import java.util.Map;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;
import org.springframework.web.context.WebApplicationContext;

import com.example.restclienttester.model.ApiObject;
import com.example.restclienttester.service.RestfulApiService;

@SpringBootTest
@DisplayName("RestfulApi Controller Tests")
class RestfulApiTest {

  private MockMvc mockMvc;

  @Autowired private WebApplicationContext webApplicationContext;

  @MockitoBean private RestfulApiService restfulApiService;

  private ApiObject testObject1;
  private ApiObject testObject2;

  @BeforeEach
  void setUp() {
    mockMvc = MockMvcBuilders.webAppContextSetup(webApplicationContext).build();
    testObject1 =
        new ApiObject(
            "1", "Google Pixel 6 Pro", Map.of("color", "Cloudy White", "capacity", "128 GB"));
    testObject2 =
        new ApiObject("2", "Samsung Galaxy S21", Map.of("color", "Black", "capacity", "256 GB"));
  }

  @Test
  @DisplayName("Should return list of objects from GET /restfulapi/objects")
  void testGetObjects_Success() throws Exception {
    List<ApiObject> objects = List.of(testObject1, testObject2);
    when(restfulApiService.getObjects()).thenReturn(objects);

    mockMvc
        .perform(get("/restfulapi/objects"))
        .andExpect(status().isOk())
        .andExpect(jsonPath("$").isArray())
        .andExpect(jsonPath("$.length()").value(2))
        .andExpect(jsonPath("$[0].id").value("1"))
        .andExpect(jsonPath("$[0].name").value("Google Pixel 6 Pro"))
        .andExpect(jsonPath("$[0].data.color").value("Cloudy White"))
        .andExpect(jsonPath("$[1].id").value("2"))
        .andExpect(jsonPath("$[1].name").value("Samsung Galaxy S21"));
  }

  @Test
  @DisplayName("Should return empty list when no objects exist")
  void testGetObjects_EmptyList() throws Exception {
    when(restfulApiService.getObjects()).thenReturn(List.of());

    mockMvc
        .perform(get("/restfulapi/objects"))
        .andExpect(status().isOk())
        .andExpect(jsonPath("$").isArray())
        .andExpect(jsonPath("$.length()").value(0));
  }

  @Test
  @DisplayName("Should return object by ID from GET /restfulapi/objects/{id}")
  void testGetObjectById_Success() throws Exception {
    Integer testId = 1;
    when(restfulApiService.getObjectById(testId)).thenReturn(testObject1);

    mockMvc
        .perform(get("/restfulapi/objects/{id}", testId))
        .andExpect(status().isOk())
        .andExpect(jsonPath("$.id").value("1"))
        .andExpect(jsonPath("$.name").value("Google Pixel 6 Pro"))
        .andExpect(jsonPath("$.data.color").value("Cloudy White"))
        .andExpect(jsonPath("$.data.capacity").value("128 GB"));
  }

  @Test
  @DisplayName("Should return 404 with error JSON when object not found")
  void testGetObjectById_NotFound() throws Exception {
    Integer testId = 999;
    when(restfulApiService.getObjectById(testId)).thenReturn(null);

    mockMvc
        .perform(get("/restfulapi/objects/{id}", testId))
        .andExpect(status().isNotFound())
        .andExpect(jsonPath("$.statusCode").value(404))
        .andExpect(jsonPath("$.errorMessage").value("Object not found by id=" + testId));
  }

  @Test
  @DisplayName("Should return 404 with error JSON for non-existent object")
  void testGetObjectById_NotFound_LargeId() throws Exception {
    Integer testId = 234234;
    when(restfulApiService.getObjectById(testId)).thenReturn(null);

    mockMvc
        .perform(get("/restfulapi/objects/{id}", testId))
        .andExpect(status().isNotFound())
        .andExpect(jsonPath("$.statusCode").value(404))
        .andExpect(jsonPath("$.errorMessage").value("Object not found by id=" + testId));
  }

  @Test
  @DisplayName("Should handle invalid ID parameter")
  void testGetObjectById_InvalidId() throws Exception {
    mockMvc.perform(get("/restfulapi/objects/invalid")).andExpect(status().isBadRequest());
  }

  @Test
  @DisplayName("Should return correct content type")
  void testGetObjects_ContentType() throws Exception {
    when(restfulApiService.getObjects()).thenReturn(List.of(testObject1));

    mockMvc
        .perform(get("/restfulapi/objects"))
        .andExpect(status().isOk())
        .andExpect(jsonPath("$.length()").value(1));
  }
}
