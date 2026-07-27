package dev.arpit.learning.commonUtils.exceptions;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.mock;

import dev.arpit.learning.commonUtils.constants.ErrorPriority;
import dev.arpit.learning.commonUtils.constants.IResponseCode;
import org.junit.jupiter.api.Test;
import org.springframework.http.HttpStatus;

class BaseErrorTest {

  @Test
  void test_noArgsConstructor_and_setters() {
    BaseError error = new BaseError();
    IResponseCode mockCode = mock(IResponseCode.class);

    error.setResponseCode(mockCode);
    error.setTitle("Test Title");
    error.setHttpStatus(HttpStatus.BAD_REQUEST);
    error.setIsTraceEnabled(true);
    error.setAlertToDev(true);
    error.setAlertToEmail(false);
    error.setPriority(
        ErrorPriority
            .HIGH); // Assuming ErrorPriority is an enum, mocking it or passing null if we don't
    // have the enum.
    error.setData("Some Data");

    assertEquals(mockCode, error.getResponseCode());
    assertEquals("Test Title", error.getTitle());
    assertEquals(HttpStatus.BAD_REQUEST, error.getHttpStatus());
    assertTrue(error.getIsTraceEnabled());
    assertTrue(error.getAlertToDev());
    assertFalse(error.getAlertToEmail());
    assertNotNull(error.getPriority());
    assertEquals("Some Data", error.getData());
    assertNotNull(error.toString());
  }

  @Test
  void test_allArgsConstructor() {
    IResponseCode mockCode = mock(IResponseCode.class);
    BaseError error =
        new BaseError(mockCode, "Title", HttpStatus.OK, false, true, true, null, "Data");

    assertEquals(mockCode, error.getResponseCode());
    assertEquals("Title", error.getTitle());
    assertEquals(HttpStatus.OK, error.getHttpStatus());
    assertFalse(error.getIsTraceEnabled());
    assertTrue(error.getAlertToDev());
    assertTrue(error.getAlertToEmail());
    assertNull(error.getPriority());
    assertEquals("Data", error.getData());
    assertNotNull(error.toString());
  }

  @Test
  void test_customConstructor1() {
    IResponseCode mockCode = mock(IResponseCode.class);
    BaseError error = new BaseError(mockCode, "Title", HttpStatus.OK);

    assertEquals(mockCode, error.getResponseCode());
    assertEquals("Title", error.getTitle());
    assertEquals(HttpStatus.OK, error.getHttpStatus());
    assertNull(error.getData());
  }

  @Test
  void test_customConstructor2() {
    IResponseCode mockCode = mock(IResponseCode.class);
    BaseError error = new BaseError(mockCode, "Title", HttpStatus.OK, "Data");

    assertEquals(mockCode, error.getResponseCode());
    assertEquals("Title", error.getTitle());
    assertEquals(HttpStatus.OK, error.getHttpStatus());
    assertEquals("Data", error.getData());
  }
}
