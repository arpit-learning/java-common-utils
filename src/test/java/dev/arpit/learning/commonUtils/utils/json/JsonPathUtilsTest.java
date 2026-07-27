package dev.arpit.learning.commonUtils.utils.json;

import static org.junit.jupiter.api.Assertions.*;

import java.util.HashMap;
import java.util.Map;
import org.junit.jupiter.api.Test;

class JsonPathUtilsTest {
  @Test
  void test_read_withNullJsonMap_throwsNPE() {
    // arrange
    Map<String, Object> jsonMap = null;

    // act & assert
    assertThrows(NullPointerException.class, () -> JsonPathUtils.read(jsonMap, "$.name"));
  }

  @Test
  void test_read_withNullJsonPath_throwsNPE() {
    // arrange
    Map<String, Object> jsonMap = new HashMap<>();

    // act & assert
    assertThrows(NullPointerException.class, () -> JsonPathUtils.read(jsonMap, null));
  }

  @Test
  void test_read() {
    // arrange
    Map<String, Object> jsonMap = new HashMap<>();
    jsonMap.put("name", "Arpit");
    jsonMap.put("age", 30);

    // act
    String name = JsonPathUtils.read(jsonMap, "$.name");
    Integer age = JsonPathUtils.read(jsonMap, "$.age");

    // assert
    assertEquals("Arpit", name);
    assertEquals(30, age);
  }

  @Test
  void test_objectCreation() {
    JsonPathUtils utils = new JsonPathUtils();
    assertNotNull(utils);
  }
}
