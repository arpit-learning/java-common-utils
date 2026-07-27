package dev.arpit.learning.commonUtils.exceptions;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.mock;

import dev.arpit.learning.commonUtils.constants.ErrorPriority;
import dev.arpit.learning.commonUtils.constants.IResponseCode;
import dev.arpit.learning.logger.models.LoggerConstant;
import java.util.Map;
import org.junit.jupiter.api.Test;
import org.springframework.http.HttpStatus;

class BaseExceptionTest {

  @Test
  void test_noArgsConstructor_and_setters() {
    BaseException exception = new BaseException();
    BaseError mockError = mock(BaseError.class);

    exception.setBaseError(mockError);
    assertEquals(mockError, exception.getBaseError());

    // getFormattedMap with baseError == null
    exception.setBaseError(null);
    Map<String, Object> map = exception.getFormattedMap();
    assertEquals(1, map.size());
  }

  @Test
  void test_constructor_and_value() {
    BaseError error = new BaseError();
    error.setTitle("Test Title");
    BaseException exception = new BaseException("Test Message", error);

    assertEquals("Test Message", exception.getMessage());
    assertNotNull(exception.getBaseError());
    assertEquals("Test Title", exception.getBaseError().getTitle());
    assertEquals("Test Message", exception.value());
  }

  @Test
  void test_getFormattedMap_traceEnabled_and_properties() {
    BaseError error = new BaseError();
    error.setIsTraceEnabled(true);
    error.setPriority(ErrorPriority.HIGH); // Assuming it exists
    error.setAlertToDev(true);

    IResponseCode mockCode = mock(IResponseCode.class);
    error.setResponseCode(mockCode);

    BaseException exception = new BaseException("Message", error);
    Map<String, Object> map = exception.getFormattedMap();

    assertNotNull(map.get(LoggerConstant.ATTRIBUTE_EXCEPTION.getValue()));
    assertEquals(mockCode, map.get(LoggerConstant.ATTRIBUTE_SHORT_CODE.getValue()));
    assertEquals(ErrorPriority.HIGH, map.get(LoggerConstant.ATTRIBUTE_PRIORITY.getValue()));
    assertEquals(true, map.get(LoggerConstant.ATTRIBUTE_ALERT_TO_DEV.getValue()));
  }

  @Test
  void test_getFormattedMap_traceDisabled_noProperties() {
    BaseError error = new BaseError();
    error.setIsTraceEnabled(false);
    error.setHttpStatus(HttpStatus.BAD_REQUEST);
    error.setPriority(null);
    error.setAlertToDev(null);

    IResponseCode mockCode = mock(IResponseCode.class);
    error.setResponseCode(mockCode);

    BaseException exception = new BaseException("Message", error);
    Map<String, Object> map = exception.getFormattedMap();

    String exceptionStr = (String) map.get(LoggerConstant.ATTRIBUTE_EXCEPTION.getValue());
    assertTrue(exceptionStr.contains(HttpStatus.BAD_REQUEST.getReasonPhrase()));
    assertTrue(exceptionStr.contains("Message"));

    assertEquals(mockCode, map.get(LoggerConstant.ATTRIBUTE_SHORT_CODE.getValue()));
    assertNull(map.get(LoggerConstant.ATTRIBUTE_PRIORITY.getValue()));
    assertNull(map.get(LoggerConstant.ATTRIBUTE_ALERT_TO_DEV.getValue()));
  }
}
