package com.example.restclienttester.model;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;

import java.util.HashMap;
import java.util.Map;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

@DisplayName("ApiObject Model Tests")
class ApiObjectTest {

  @Test
  @DisplayName("Should create ApiObject with default constructor")
  void testDefaultConstructor() {
    ApiObject obj = new ApiObject();
    assertNull(obj.getId());
    assertNull(obj.getName());
    assertNull(obj.getData());
  }

  @Test
  @DisplayName("Should create ApiObject with parameterized constructor")
  void testParameterizedConstructor() {
    Map<String, Object> data = Map.of("color", "Cloudy White", "capacity", "128 GB");
    ApiObject obj = new ApiObject("1", "Google Pixel 6 Pro", data);

    assertEquals("1", obj.getId());
    assertEquals("Google Pixel 6 Pro", obj.getName());
    assertNotNull(obj.getData());
    assertEquals(2, obj.getData().size());
    assertEquals("Cloudy White", obj.getData().get("color"));
  }

  @Test
  @DisplayName("Should set and get ID")
  void testSetAndGetId() {
    ApiObject obj = new ApiObject();
    obj.setId("123");
    assertEquals("123", obj.getId());
  }

  @Test
  @DisplayName("Should set and get name")
  void testSetAndGetName() {
    ApiObject obj = new ApiObject();
    obj.setName("Test Device");
    assertEquals("Test Device", obj.getName());
  }

  @Test
  @DisplayName("Should set and get data")
  void testSetAndGetData() {
    ApiObject obj = new ApiObject();
    Map<String, Object> data = new HashMap<>();
    data.put("color", "Black");
    data.put("storage", "256GB");

    obj.setData(data);

    assertNotNull(obj.getData());
    assertEquals("Black", obj.getData().get("color"));
    assertEquals("256GB", obj.getData().get("storage"));
  }

  @Test
  @DisplayName("Should handle empty data map")
  void testEmptyDataMap() {
    ApiObject obj = new ApiObject("1", "Device", new HashMap<>());
    assertNotNull(obj.getData());
    assertEquals(0, obj.getData().size());
  }

  @Test
  @DisplayName("Should handle complex nested data structure")
  void testComplexDataStructure() {
    Map<String, Object> nestedData = new HashMap<>();
    nestedData.put("simple", "value");
    nestedData.put("numeric", 42);
    nestedData.put("boolean", true);

    ApiObject obj = new ApiObject("1", "Complex Device", nestedData);

    assertEquals("value", obj.getData().get("simple"));
    assertEquals(42, obj.getData().get("numeric"));
    assertEquals(true, obj.getData().get("boolean"));
  }

  @Test
  @DisplayName("Should allow null ID")
  void testNullId() {
    ApiObject obj = new ApiObject(null, "Name", Map.of());
    assertNull(obj.getId());
  }

  @Test
  @DisplayName("Should allow null name")
  void testNullName() {
    ApiObject obj = new ApiObject("1", null, Map.of());
    assertNull(obj.getName());
  }

  @Test
  @DisplayName("Should allow null data")
  void testNullData() {
    ApiObject obj = new ApiObject("1", "Name", null);
    assertNull(obj.getData());
  }
}
