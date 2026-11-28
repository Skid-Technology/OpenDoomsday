package com.doomsdayclient.event;

import java.util.function.Function;

public class CanBeSteeredHook implements Function {
  public static CanBeSteeredHook canBeSteeredHook = new CanBeSteeredHook();

  public static boolean supportsObject(Object value) {
    return canBeSteeredHook.matchesObject(value);
  }

  public boolean matchesObject(Object value) {
    return false;
  }

  @Override
  public Object apply(Object value) {
    return supportsObject(value) ? this : null;
  }
}
