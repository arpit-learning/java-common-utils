package dev.arpit.learning.commonUtils.controllersAdvices;

import dev.arpit.learning.commonUtils.constants.LogConstantFields;
import dev.arpit.learning.commonUtils.constants.ResponseMessage;
import dev.arpit.learning.commonUtils.exceptions.BaseException;
import dev.arpit.learning.commonUtils.utils.response.ResponseBuilderUtils;
import dev.arpit.learning.logger.core.ILogger;
import dev.arpit.learning.logger.core.LoggerFactory;
import java.sql.SQLException;
import java.util.List;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeoutException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.ui.ModelMap;
import org.springframework.validation.FieldError;
import org.springframework.web.HttpRequestMethodNotSupportedException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.MissingRequestHeaderException;
import org.springframework.web.bind.MissingServletRequestParameterException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.method.annotation.MethodArgumentTypeMismatchException;
import org.springframework.web.multipart.MultipartException;

@ControllerAdvice
public class BaseGlobalControllersAdvice {
  private static final ILogger logger = LoggerFactory.getLogger(BaseGlobalControllersAdvice.class);

  @ExceptionHandler({BaseException.class})
  @ResponseBody
  public ResponseEntity<?> handleBaseException(BaseException ex) {
    logger.error(
        ResponseMessage.EXCEPTION_FOUND,
        ex,
        LogConstantFields.ERR_SHORT_CODE,
        ex.getBaseError().getResponseCode());
    return ResponseBuilderUtils.getResponseEntity(
        null, ex.getBaseError().getResponseCode(), ex, ex, ex.getBaseError().getHttpStatus());
  }

  @ExceptionHandler({
    Exception.class,
    InterruptedException.class,
    ExecutionException.class,
    TimeoutException.class
  })
  @ResponseBody
  public ResponseEntity<?> handleBadRequest(Exception ex) {
    logger.error(ResponseMessage.EXCEPTION, ex);
    logger.error(
        ResponseMessage.EXCEPTION,
        LogConstantFields.ERR_SHORT_CODE,
        ResponseMessage.EXCEPTION.getShortCode());
    return ResponseBuilderUtils.getResponseEntity(
        null,
        ResponseMessage.INTERNAL_SERVER_EXCEPTION.getShortCode(),
        ResponseMessage.INTERNAL_SERVER_EXCEPTION,
        ResponseMessage.INTERNAL_SERVER_EXCEPTION,
        HttpStatus.INTERNAL_SERVER_ERROR);
  }

  @ExceptionHandler({MethodArgumentNotValidException.class})
  @ResponseBody
  public ResponseEntity<?> handleMethodArgumentNotValidException(
      MethodArgumentNotValidException ex) {
    List<FieldError> errors = ex.getBindingResult().getFieldErrors();
    ModelMap map = new ModelMap();
    ModelMap errorMap = new ModelMap();
    map.addAttribute("hasErrors", true);
    for (FieldError fieldError : errors) {
      errorMap.addAttribute(fieldError.getField(), fieldError.getDefaultMessage());
    }
    map.addAttribute("errors", errorMap);
    logger.error(
        ResponseMessage.METHOD_ARG_NOT_VALID_EXC,
        LogConstantFields.ERR_SHORT_CODE,
        ResponseMessage.METHOD_ARG_NOT_VALID_EXC.getShortCode());
    return ResponseBuilderUtils.getResponseEntity(
        map,
        ResponseMessage.METHOD_ARG_NOT_VALID_EXC.getShortCode(),
        ResponseMessage.METHOD_ARG_NOT_VALID_EXC,
        ResponseMessage.METHOD_ARG_NOT_VALID_EXC,
        HttpStatus.BAD_REQUEST);
  }

  @ExceptionHandler({MissingServletRequestParameterException.class})
  @ResponseBody
  public ResponseEntity<?> handleMissingParameter(MissingServletRequestParameterException ex) {
    logger.error(
        ResponseMessage.PARAMETER_MISSING_IN_REQUEST,
        ex,
        LogConstantFields.ERR_SHORT_CODE,
        ResponseMessage.PARAMETER_MISSING_IN_REQUEST.getShortCode());
    return ResponseBuilderUtils.getResponseEntity(
        null,
        ResponseMessage.PARAMETER_MISSING_IN_REQUEST.getShortCode(),
        ResponseMessage.PARAMETER_MISSING_IN_REQUEST,
        ResponseMessage.PARAMETER_MISSING_IN_REQUEST,
        HttpStatus.BAD_REQUEST);
  }

  @ExceptionHandler(SQLException.class)
  public ResponseEntity<?> handleSQLException(SQLException ex) {
    logger.error(
        ResponseMessage.SQL_EXCEPTION,
        ex,
        LogConstantFields.ERR_SHORT_CODE,
        ResponseMessage.SQL_EXCEPTION.getShortCode());
    return ResponseBuilderUtils.getResponseEntity(
        null,
        ResponseMessage.SQL_EXCEPTION.getShortCode(),
        ResponseMessage.SQL_EXCEPTION,
        ResponseMessage.SQL_EXCEPTION,
        HttpStatus.INTERNAL_SERVER_ERROR);
  }

  @ExceptionHandler({MethodArgumentTypeMismatchException.class})
  public ResponseEntity<?> handleMethodArgumentTypeMismatchExc(
      MethodArgumentTypeMismatchException ex) {

    logger.error(ResponseMessage.METHOD_ARG_TYPE_MISMATCH_EXP, ex);
    logger.error(
        ResponseMessage.METHOD_ARG_TYPE_MISMATCH_EXP,
        LogConstantFields.ERR_SHORT_CODE,
        ResponseMessage.METHOD_ARG_TYPE_MISMATCH_EXP.getShortCode());
    return ResponseBuilderUtils.getResponseEntity(
        null,
        ResponseMessage.METHOD_ARG_TYPE_MISMATCH_EXP.getShortCode(),
        ResponseMessage.METHOD_ARG_TYPE_MISMATCH_EXP,
        ResponseMessage.METHOD_ARG_TYPE_MISMATCH_EXP,
        HttpStatus.BAD_REQUEST);
  }

  @ExceptionHandler(MissingRequestHeaderException.class)
  public ResponseEntity<?> handleMissingHeaderExc(MissingRequestHeaderException ex) {
    logger.error(
        ResponseMessage.HEADER_MISSING_IN_REQUEST,
        ex,
        LogConstantFields.ERR_SHORT_CODE,
        ResponseMessage.HEADER_MISSING_IN_REQUEST.getShortCode());
    return ResponseBuilderUtils.getResponseEntity(
        null,
        ResponseMessage.HEADER_MISSING_IN_REQUEST.getShortCode(),
        ResponseMessage.HEADER_MISSING_IN_REQUEST,
        ResponseMessage.HEADER_MISSING_IN_REQUEST,
        HttpStatus.BAD_REQUEST);
  }

  @ExceptionHandler({HttpRequestMethodNotSupportedException.class})
  public ResponseEntity<?> handleHttpMethodNotSupportedExc(
      HttpRequestMethodNotSupportedException ex) {

    logger.error(
        ResponseMessage.HTTP_METHOD_NOT_SUPPORTED_EXC,
        ex,
        LogConstantFields.ERR_SHORT_CODE,
        ResponseMessage.HTTP_METHOD_NOT_SUPPORTED_EXC.getShortCode());
    return ResponseBuilderUtils.getResponseEntity(
        null,
        ResponseMessage.HTTP_METHOD_NOT_SUPPORTED_EXC.getShortCode(),
        ResponseMessage.HTTP_METHOD_NOT_SUPPORTED_EXC,
        ResponseMessage.HTTP_METHOD_NOT_SUPPORTED_EXC,
        HttpStatus.METHOD_NOT_ALLOWED);
  }

  @ExceptionHandler({HttpMessageNotReadableException.class})
  public ResponseEntity<?> handleHttpMessageNotReadableExc(HttpMessageNotReadableException ex) {
    logger.error(ResponseMessage.HTTP_MESSAGE_NOT_READABLE_EXC, ex);
    logger.error(
        ResponseMessage.HTTP_MESSAGE_NOT_READABLE_EXC,
        ex,
        LogConstantFields.ERR_SHORT_CODE,
        ResponseMessage.HTTP_MESSAGE_NOT_READABLE_EXC.getShortCode());
    return ResponseBuilderUtils.getResponseEntity(
        null,
        ResponseMessage.HTTP_MESSAGE_NOT_READABLE_EXC.getShortCode(),
        ResponseMessage.HTTP_MESSAGE_NOT_READABLE_EXC,
        ResponseMessage.HTTP_MESSAGE_NOT_READABLE_EXC,
        HttpStatus.BAD_REQUEST);
  }

  @ExceptionHandler({MultipartException.class})
  public ResponseEntity<?> handleMultipartExc(MultipartException ex) {
    logger.error(
        ResponseMessage.MULTIPART_EXCEPTION,
        ex,
        LogConstantFields.ERR_SHORT_CODE,
        ResponseMessage.MULTIPART_EXCEPTION.getShortCode());
    return ResponseBuilderUtils.getResponseEntity(
        null,
        ResponseMessage.MULTIPART_EXCEPTION.getShortCode(),
        ResponseMessage.MULTIPART_EXCEPTION,
        ResponseMessage.MULTIPART_EXCEPTION,
        HttpStatus.BAD_REQUEST);
  }
}
