package com.doomsdayclient.event;

import java.util.function.Function;

public class IsHorseSaddledHook implements Function {
  public static IsHorseSaddledHook isHorseSaddledHook = new IsHorseSaddledHook();

  public static boolean supportsObject(Object value) {
    return isHorseSaddledHook.matchesObject(value);
  }

  public boolean matchesObject(Object value) {
    return false;
  }

  @Override
  public Object apply(Object value) {
    return supportsObject(value) ? this : null;
  }
}
