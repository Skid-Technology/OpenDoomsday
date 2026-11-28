package com.doomsdayclient.event;

import java.util.function.Function;

public class OnApplyEntityCollisionHook implements Function {
  public static OnApplyEntityCollisionHook onApplyEntityCollisionHook =
      new OnApplyEntityCollisionHook();

  public static boolean supportsObject(Object value) {
    return onApplyEntityCollisionHook.matchesObject(value);
  }

  public boolean matchesObject(Object value) {
    return false;
  }

  @Override
  public Object apply(Object value) {
    return supportsObject(value) ? this : null;
  }
}
