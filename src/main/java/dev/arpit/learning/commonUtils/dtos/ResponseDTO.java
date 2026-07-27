package dev.arpit.learning.commonUtils.dtos;

import com.fasterxml.jackson.annotation.JsonProperty;
import dev.arpit.learning.commonUtils.constants.JsonPropertyConstants;
import lombok.Data;

@Data
public class ResponseDTO<T> {
  @JsonProperty(JsonPropertyConstants.DATA_RESPONSE)
  private T data;

  @JsonProperty(JsonPropertyConstants.META_RESPONSE)
  private ResponseMetaDTO meta;
}
