package com.example.restclienttester.exception;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import com.example.restclienttester.dto.ErrorResponse;

@DisplayName("GlobalExceptionHandler Tests")
class GlobalExceptionHandlerTest {

  private final GlobalExceptionHandler exceptionHandler = new GlobalExceptionHandler();

  @Test
  @DisplayName("Should handle ObjectNotFoundException and return 404")
  void testHandleObjectNotFoundException() {
    Integer objectId = 123;
    ObjectNotFoundException exception = new ObjectNotFoundException(objectId);

    ResponseEntity<ErrorResponse> response =
        exceptionHandler.handleObjectNotFoundException(exception);

    assertNotNull(response);
    assertEquals(HttpStatus.NOT_FOUND, response.getStatusCode());
    assertNotNull(response.getBody());
    assertEquals(404, response.getBody().getStatusCode());
    assertEquals("Object not found by id=" + objectId, response.getBody().getErrorMessage());
  }

  @Test
  @DisplayName("Should return 404 status code in error response")
  void testStatusCodeInErrorResponse() {
    ObjectNotFoundException exception = new ObjectNotFoundException(999);

    ResponseEntity<ErrorResponse> response =
        exceptionHandler.handleObjectNotFoundException(exception);

    assertEquals(404, response.getBody().getStatusCode());
  }

  @Test
  @DisplayName("Should include ID in error message")
  void testErrorMessageIncludesId() {
    Integer objectId = 234234;
    ObjectNotFoundException exception = new ObjectNotFoundException(objectId);

    ResponseEntity<ErrorResponse> response =
        exceptionHandler.handleObjectNotFoundException(exception);

    assertEquals("Object not found by id=" + objectId, response.getBody().getErrorMessage());
  }
}
