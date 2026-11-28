package com.doomsdayclient.event;

import java.util.function.BiFunction;

@Deprecated
public class IsPotionActiveHook implements BiFunction {
  public static IsPotionActiveHook isPotionActiveHook = new IsPotionActiveHook();

  public static boolean supportsObject(Object value, Object value2) {
    return isPotionActiveHook.matchesObject(value, value2);
  }

  public boolean matchesObject(Object value, Object value2) {
    return false;
  }

  @Override
  public Object apply(Object value, Object value2) {
    return supportsObject(value, value2) ? this : null;
  }
}
