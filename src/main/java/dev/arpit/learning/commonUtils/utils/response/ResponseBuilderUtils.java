package dev.arpit.learning.commonUtils.utils.response;

import dev.arpit.learning.commonUtils.constants.IDisplayMessage;
import dev.arpit.learning.commonUtils.constants.IMessage;
import dev.arpit.learning.commonUtils.constants.IResponseCode;
import dev.arpit.learning.commonUtils.dtos.ResponseDTO;
import dev.arpit.learning.commonUtils.dtos.ResponseMetaDTO;
import lombok.NonNull;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

@Service
public class ResponseBuilderUtils {
  private static <T> @NonNull ResponseDTO<T> createResponse(
      T data, IResponseCode code, IMessage message, IDisplayMessage displayMessage) {
    ResponseDTO<T> responseDTO = new ResponseDTO<>();
    responseDTO.setData(data);
    ResponseMetaDTO responseMetaDTO = new ResponseMetaDTO();
    responseMetaDTO.setCode(code);
    responseMetaDTO.setMessage(message);
    responseMetaDTO.setDisplayMessage(displayMessage);
    responseDTO.setMeta(responseMetaDTO);
    return responseDTO;
  }

  public static <T> ResponseEntity<ResponseDTO<T>> getResponseEntity(
      T data,
      IResponseCode responseCode,
      IMessage message,
      IDisplayMessage displayMessage,
      HttpStatus statusCode) {
    ResponseDTO<T> responseDTO = createResponse(data, responseCode, message, displayMessage);
    return new ResponseEntity<>(responseDTO, statusCode);
  }
}
