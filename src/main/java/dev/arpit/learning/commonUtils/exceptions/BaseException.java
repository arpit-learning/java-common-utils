package dev.arpit.learning.commonUtils.exceptions;

import dev.arpit.learning.commonUtils.constants.IDisplayMessage;
import dev.arpit.learning.commonUtils.constants.IMessage;
import dev.arpit.learning.commonUtils.constants.ResponseMessage;
import dev.arpit.learning.commonUtils.utils.exception.ExceptionUtils;
import dev.arpit.learning.logger.core.ILogger;
import dev.arpit.learning.logger.core.LoggerFactory;
import dev.arpit.learning.logger.models.ILoggerEnabledException;
import dev.arpit.learning.logger.models.LoggerConstant;
import java.io.Serial;
import java.util.HashMap;
import java.util.Map;
import java.util.StringJoiner;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.jspecify.annotations.Nullable;

@Setter
@Getter
@NoArgsConstructor
public class BaseException extends ILoggerEnabledException implements IMessage, IDisplayMessage {
  private static final ILogger logger = LoggerFactory.getLogger(BaseException.class);
  @Serial private static final long serialVersionUID = -689678089064093684L;
  private BaseError baseError;

  public BaseException(String message, @Nullable BaseError baseError) {
    super(message);
    if (baseError != null) {
      this.baseError =
          new BaseError(
              baseError.getResponseCode(),
              baseError.getTitle(),
              baseError.getHttpStatus(),
              baseError.getIsTraceEnabled(),
              baseError.getAlertToDev(),
              baseError.getAlertToEmail(),
              baseError.getPriority(),
              baseError.getData());
    }
    logger.error(
        ResponseMessage.EXCEPTION_FOUND,
        message,
        ResponseMessage.WITH_ERROR_CODE,
        this.baseError != null ? this.baseError.getResponseCode() : null);
  }

  @Override
  public Map<String, Object> getFormattedMap() {
    Map<String, Object> response = new HashMap<>();

    if (baseError != null) {
      if (baseError.getIsTraceEnabled()) {
        response.put(
            LoggerConstant.ATTRIBUTE_EXCEPTION.getValue(), ExceptionUtils.getStackTrace(this));
      } else {
        String beString = baseError.getHttpStatus().getReasonPhrase();
        StringJoiner stringJoiner = new StringJoiner("\n");
        stringJoiner.add(beString);
        stringJoiner.add(this.getMessage());
        response.put(LoggerConstant.ATTRIBUTE_EXCEPTION.getValue(), stringJoiner.toString());
      }

      response.put(LoggerConstant.ATTRIBUTE_SHORT_CODE.getValue(), baseError.getResponseCode());
      response.put(LoggerConstant.ATTRIBUTE_MESSAGE.getValue(), baseError.getTitle());
      if (baseError.getPriority() != null) {
        response.put(LoggerConstant.ATTRIBUTE_PRIORITY.getValue(), baseError.getPriority());
      }
      if (baseError.getAlertToDev() != null) {
        response.put(LoggerConstant.ATTRIBUTE_ALERT_TO_DEV.getValue(), baseError.getAlertToDev());
      }
    } else {
      response.put(
          LoggerConstant.ATTRIBUTE_EXCEPTION.getValue(), ExceptionUtils.getStackTrace(this));
    }

    return response;
  }

  @Override
  public String value() {
    return this.getMessage();
  }
}
