package dev.arpit.learning.commonUtils.exceptions;

import dev.arpit.learning.commonUtils.constants.ErrorPriority;
import dev.arpit.learning.commonUtils.constants.IResponseCode;
import lombok.*;
import org.springframework.http.HttpStatus;

@Getter
@Setter
@ToString
@NoArgsConstructor
@AllArgsConstructor
public class BaseError {
  private IResponseCode responseCode;
  private String title;
  private HttpStatus httpStatus;
  private Boolean isTraceEnabled;
  private Boolean alertToDev;
  private Boolean alertToEmail;
  private ErrorPriority priority;
  private Object data;

  public BaseError(IResponseCode responseCode, String title, HttpStatus httpStatus) {
    this.setResponseCode(responseCode);
    this.setTitle(title);
    this.setHttpStatus(httpStatus);
  }

  public BaseError(IResponseCode responseCode, String title, HttpStatus httpStatus, Object data) {
    this.setResponseCode(responseCode);
    this.setTitle(title);
    this.setHttpStatus(httpStatus);
    this.setData(data);
  }
}
