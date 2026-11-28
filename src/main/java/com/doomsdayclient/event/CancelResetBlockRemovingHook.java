package com.doomsdayclient.event;

import java.util.function.Function;

public class CancelResetBlockRemovingHook implements Function {
  public static CancelResetBlockRemovingHook cancelResetBlockRemovingHo =
      new CancelResetBlockRemovingHook();

  public static boolean isValid() {
    return cancelResetBlockRemovingHo.isActive();
  }

  public boolean isActive() {
    return false;
  }

  @Override
  public Object apply(Object value) {
    return isValid() ? this : null;
  }
}
