package dev.arpit.learning.commonUtils.utils.response;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

import dev.arpit.learning.commonUtils.constants.IDisplayMessage;
import dev.arpit.learning.commonUtils.constants.IMessage;
import dev.arpit.learning.commonUtils.constants.IResponseCode;
import dev.arpit.learning.commonUtils.dtos.ResponseDTO;
import dev.arpit.learning.commonUtils.dtos.ResponseMetaDTO;
import org.junit.jupiter.api.Test;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

class ResponseBuilderUtilsTest {

  @Test
  void test_getResponseEntity_success() {
    // Arrange
    String data = "TestData";
    IResponseCode mockCode = mock(IResponseCode.class);
    IMessage mockMessage = mock(IMessage.class);
    IDisplayMessage mockDisplayMessage = mock(IDisplayMessage.class);
    HttpStatus status = HttpStatus.OK;

    // Act
    ResponseEntity<ResponseDTO<String>> response =
        ResponseBuilderUtils.getResponseEntity(
            data, mockCode, mockMessage, mockDisplayMessage, status);

    // Assert
    assertNotNull(response);
    assertEquals(status, response.getStatusCode());

    ResponseDTO<String> body = response.getBody();
    assertNotNull(body);
    assertEquals(data, body.getData());

    ResponseMetaDTO meta = body.getMeta();
    assertNotNull(meta);
    assertEquals(mockCode, meta.getCode());
    assertEquals(mockMessage, meta.getMessage());
    assertEquals(mockDisplayMessage, meta.getDisplayMessage());
  }

  @Test
  void test_getResponseEntity_withNullValues() {
    // Act
    ResponseEntity<ResponseDTO<Object>> response =
        ResponseBuilderUtils.getResponseEntity(null, null, null, null, HttpStatus.BAD_REQUEST);

    // Assert
    assertNotNull(response);
    assertEquals(HttpStatus.BAD_REQUEST, response.getStatusCode());

    ResponseDTO<Object> body = response.getBody();
    assertNotNull(body);
    assertNull(body.getData());

    ResponseMetaDTO meta = body.getMeta();
    assertNotNull(meta);
    assertNull(meta.getCode());
    assertNull(meta.getMessage());
    assertNull(meta.getDisplayMessage());
  }

  @Test
  void test_objectCreation() {
    // Cover the default constructor for the class
    ResponseBuilderUtils utils = new ResponseBuilderUtils();
    assertNotNull(utils);
  }
}
