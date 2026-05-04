package com.example.restclienttester.exception;

public class ObjectNotFoundException extends RuntimeException {
  private final Integer objectId;

  public ObjectNotFoundException(Integer objectId) {
    super("Object not found by id=" + objectId);
    this.objectId = objectId;
  }

  public Integer getObjectId() {
    return objectId;
  }
}
