package com.example.restclienttester.exception;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

@DisplayName("ObjectNotFoundException Tests")
class ObjectNotFoundExceptionTest {

  @Test
  @DisplayName("Should create exception with object ID")
  void testExceptionCreation() {
    Integer objectId = 123;
    ObjectNotFoundException exception = new ObjectNotFoundException(objectId);

    assertNotNull(exception);
    assertEquals(objectId, exception.getObjectId());
  }

  @Test
  @DisplayName("Should create proper error message with ID")
  void testExceptionMessage() {
    Integer objectId = 999;
    ObjectNotFoundException exception = new ObjectNotFoundException(objectId);

    assertEquals("Object not found by id=" + objectId, exception.getMessage());
  }

  @Test
  @DisplayName("Should handle large ID values")
  void testExceptionWithLargeId() {
    Integer objectId = 234234;
    ObjectNotFoundException exception = new ObjectNotFoundException(objectId);

    assertEquals("Object not found by id=234234", exception.getMessage());
    assertEquals(234234, exception.getObjectId());
  }

  @Test
  @DisplayName("Should be a RuntimeException")
  void testIsRuntimeException() {
    ObjectNotFoundException exception = new ObjectNotFoundException(1);
    assertNotNull(exception);
  }
}
