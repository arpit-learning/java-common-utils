package dev.arpit.learning.commonUtils.controllersAdvices;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

import dev.arpit.learning.commonUtils.exceptions.BaseError;
import dev.arpit.learning.commonUtils.exceptions.BaseException;
import java.sql.SQLException;
import java.util.Collections;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.validation.BindingResult;
import org.springframework.validation.FieldError;
import org.springframework.web.HttpRequestMethodNotSupportedException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.MissingRequestHeaderException;
import org.springframework.web.bind.MissingServletRequestParameterException;
import org.springframework.web.method.annotation.MethodArgumentTypeMismatchException;
import org.springframework.web.multipart.MultipartException;

class BaseGlobalControllersAdviceTest {

  private BaseGlobalControllersAdvice advice;

  @BeforeEach
  void setUp() {
    advice = new BaseGlobalControllersAdvice();
  }

  @Test
  void test_handleBaseException() {
    BaseError error = new BaseError();
    error.setHttpStatus(HttpStatus.BAD_REQUEST);
    BaseException ex = new BaseException("Test Message", error);

    ResponseEntity<?> response = advice.handleBaseException(ex);

    assertEquals(HttpStatus.BAD_REQUEST, response.getStatusCode());
  }

  @Test
  void test_handleBadRequest() {
    Exception ex = new Exception("General Exception");

    ResponseEntity<?> response = advice.handleBadRequest(ex);

    assertEquals(HttpStatus.INTERNAL_SERVER_ERROR, response.getStatusCode());
  }

  @Test
  void test_handleMethodArgumentNotValidException() {
    MethodArgumentNotValidException ex = mock(MethodArgumentNotValidException.class);
    BindingResult bindingResult = mock(BindingResult.class);
    FieldError fieldError = new FieldError("objectName", "fieldName", "defaultMessage");

    when(ex.getBindingResult()).thenReturn(bindingResult);
    when(bindingResult.getFieldErrors()).thenReturn(Collections.singletonList(fieldError));

    ResponseEntity<?> response = advice.handleMethodArgumentNotValidException(ex);

    assertEquals(HttpStatus.BAD_REQUEST, response.getStatusCode());
    // Since ResponseBuilderUtils.getResponseEntity packs the map into ResponseDTO, we just check
    // status code
  }

  @Test
  void test_handleMissingParameter() {
    MissingServletRequestParameterException ex =
        mock(MissingServletRequestParameterException.class);
    ResponseEntity<?> response = advice.handleMissingParameter(ex);
    assertEquals(HttpStatus.BAD_REQUEST, response.getStatusCode());
  }

  @Test
  void test_handleSQLException() {
    SQLException ex = new SQLException("SQL Error");

    ResponseEntity<?> response = advice.handleSQLException(ex);

    assertEquals(HttpStatus.INTERNAL_SERVER_ERROR, response.getStatusCode());
  }

  @Test
  void test_handleMethodArgumentTypeMismatchExc() {
    MethodArgumentTypeMismatchException ex = mock(MethodArgumentTypeMismatchException.class);
    ResponseEntity<?> response = advice.handleMethodArgumentTypeMismatchExc(ex);
    assertEquals(HttpStatus.BAD_REQUEST, response.getStatusCode());
  }

  @Test
  void test_handleMissingHeaderExc() {
    MissingRequestHeaderException ex = mock(MissingRequestHeaderException.class);
    ResponseEntity<?> response = advice.handleMissingHeaderExc(ex);
    assertEquals(HttpStatus.BAD_REQUEST, response.getStatusCode());
  }

  @Test
  void test_handleHttpMethodNotSupportedExc() {
    HttpRequestMethodNotSupportedException ex = mock(HttpRequestMethodNotSupportedException.class);
    ResponseEntity<?> response = advice.handleHttpMethodNotSupportedExc(ex);
    assertEquals(HttpStatus.METHOD_NOT_ALLOWED, response.getStatusCode());
  }

  @Test
  void test_handleHttpMessageNotReadableExc() {
    HttpMessageNotReadableException ex = mock(HttpMessageNotReadableException.class);
    ResponseEntity<?> response = advice.handleHttpMessageNotReadableExc(ex);
    assertEquals(HttpStatus.BAD_REQUEST, response.getStatusCode());
  }

  @Test
  void test_handleMultipartExc() {
    MultipartException ex = mock(MultipartException.class);
    ResponseEntity<?> response = advice.handleMultipartExc(ex);
    assertEquals(HttpStatus.BAD_REQUEST, response.getStatusCode());
  }
}
