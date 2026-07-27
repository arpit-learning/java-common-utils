package dev.arpit.learning.commonUtils.constants;

import com.fasterxml.jackson.annotation.JsonValue;

public interface IDisplayMessage {
  @JsonValue
  String value();
}
