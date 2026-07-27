package dev.arpit.learning.commonUtils.utils.exception;

import static org.junit.jupiter.api.Assertions.*;

import java.util.Arrays;
import org.junit.jupiter.api.Test;

class ExceptionUtilsTest {

  @Test
  void test_getStackTrace() {
    Exception e = new Exception("Test Exception");
    String stackTraceStr = ExceptionUtils.getStackTrace(e);

    assertNotNull(stackTraceStr);
    String expected = Arrays.toString(e.getStackTrace());
    assertEquals(expected, stackTraceStr);
  }

  @Test
  void test_getStackTrace_null() {
    assertThrows(
        NullPointerException.class,
        () -> {
          ExceptionUtils.getStackTrace(null);
        });
  }

  @Test
  void test_objectCreation() {
    ExceptionUtils utils = new ExceptionUtils();
    assertNotNull(utils);
  }
}
