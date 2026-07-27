package dev.arpit.learning.commonUtils.dtos;

import com.fasterxml.jackson.annotation.JsonProperty;
import dev.arpit.learning.commonUtils.constants.IDisplayMessage;
import dev.arpit.learning.commonUtils.constants.IMessage;
import dev.arpit.learning.commonUtils.constants.IResponseCode;
import dev.arpit.learning.commonUtils.constants.JsonPropertyConstants;
import lombok.Data;

@Data
public class ResponseMetaDTO {
  @JsonProperty(JsonPropertyConstants.META_CODE)
  private IResponseCode code;

  @JsonProperty(JsonPropertyConstants.META_MESSAGE)
  private IMessage message;

  @JsonProperty(JsonPropertyConstants.META_DISPLAY_MESSAGE)
  private IDisplayMessage displayMessage;

  @JsonProperty(JsonPropertyConstants.META_REQUEST_ID)
  private String requestId;

  @JsonProperty(JsonPropertyConstants.META_RESPONSE_ID)
  private String responseId;
}
