package com.doomsdayclient.event;

import java.util.function.Function;

public class CancelRotateArmHook implements Function {
  public static CancelRotateArmHook cancelRotateArmHook = new CancelRotateArmHook();

  public static boolean isValid() {
    return cancelRotateArmHook.isActive();
  }

  public boolean isActive() {
    return false;
  }

  @Override
  public Object apply(Object value) {
    return this.isActive() ? this : null;
  }
}
