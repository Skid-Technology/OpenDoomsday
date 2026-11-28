package com.doomsdayclient.event;

import java.util.function.Function;

public class PrePlayerTickHook implements Function {
  public static PrePlayerTickHook prePlayerTickHook = new PrePlayerTickHook();

  public static boolean supportsObject(Object value) {
    return prePlayerTickHook.matchesObject(value);
  }

  public boolean matchesObject(Object value) {
    return false;
  }

  @Override
  public Object apply(Object value) {
    return supportsObject(value) ? this : null;
  }
}
