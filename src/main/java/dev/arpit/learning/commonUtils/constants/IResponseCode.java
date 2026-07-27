package dev.arpit.learning.commonUtils.constants;

import com.fasterxml.jackson.annotation.JsonValue;

public interface IResponseCode {
  @JsonValue
  String value();
}
