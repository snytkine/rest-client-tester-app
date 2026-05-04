package com.example.restclienttester.dto;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

@DisplayName("ErrorResponse DTO Tests")
class ErrorResponseTest {

  @Test
  @DisplayName("Should create ErrorResponse with constructor")
  void testConstructor() {
    int statusCode = 404;
    String errorMessage = "Object not found";

    ErrorResponse response = new ErrorResponse(statusCode, errorMessage);

    assertNotNull(response);
    assertEquals(statusCode, response.getStatusCode());
    assertEquals(errorMessage, response.getErrorMessage());
  }

  @Test
  @DisplayName("Should set and get statusCode")
  void testSetGetStatusCode() {
    ErrorResponse response = new ErrorResponse(400, "Bad Request");
    response.setStatusCode(404);

    assertEquals(404, response.getStatusCode());
  }

  @Test
  @DisplayName("Should set and get errorMessage")
  void testSetGetErrorMessage() {
    ErrorResponse response = new ErrorResponse(404, "Not Found");
    response.setErrorMessage("Object not found by id=123");

    assertEquals("Object not found by id=123", response.getErrorMessage());
  }

  @Test
  @DisplayName("Should handle error response with id in message")
  void testErrorResponseWithIdMessage() {
    int testId = 999;
    String errorMsg = "Object not found by id=" + testId;
    ErrorResponse response = new ErrorResponse(404, errorMsg);

    assertEquals(404, response.getStatusCode());
    assertEquals(errorMsg, response.getErrorMessage());
  }
}
