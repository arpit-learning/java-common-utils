package dev.arpit.learning.commonUtils.utils.exception;

import java.util.Arrays;
import lombok.NonNull;

public class ExceptionUtils {
  public static @NonNull String getStackTrace(@NonNull Throwable e) {
    return Arrays.toString(e.getStackTrace());
  }
}
