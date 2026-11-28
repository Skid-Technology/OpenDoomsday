package com.doomsdayclient.event;

import java.util.function.Function;

public class OnSoulSandEntityCollisionHook implements Function {
  public static OnSoulSandEntityCollisionHook onSoulSandEntityCollisionH =
      new OnSoulSandEntityCollisionHook();

  public static boolean supportsObject(Object value) {
    return onSoulSandEntityCollisionH.matchesObject(value);
  }

  public boolean matchesObject(Object value) {
    return false;
  }

  @Override
  public Object apply(Object value) {
    return supportsObject(value) ? this : null;
  }
}
