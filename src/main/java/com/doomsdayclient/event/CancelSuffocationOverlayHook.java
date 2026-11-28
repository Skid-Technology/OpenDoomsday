package com.doomsdayclient.event;

import java.util.function.Function;

public class CancelSuffocationOverlayHook implements Function {
  public static CancelSuffocationOverlayHook cancelSuffocationOverlayHo =
      new CancelSuffocationOverlayHook();

  public static boolean isValid() {
    return cancelSuffocationOverlayHo.isActive();
  }

  public boolean isActive() {
    return false;
  }

  @Override
  public Object apply(Object value) {
    return isValid() ? this : null;
  }
}
