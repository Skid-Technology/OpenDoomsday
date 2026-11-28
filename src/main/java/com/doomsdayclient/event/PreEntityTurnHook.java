package com.doomsdayclient.event;

import java.util.function.BiFunction;

@Deprecated
public class PreEntityTurnHook implements BiFunction {
  public static PreEntityTurnHook preEntityTurnHook = new PreEntityTurnHook();

  public static boolean supportsObject(Object value, double doubleValue, double doubleValue2) {
    return preEntityTurnHook.matchesObject(value, doubleValue, doubleValue2);
  }

  public boolean matchesObject(Object value, double doubleValue, double doubleValue2) {
    return false;
  }

  @Override
  public Object apply(Object value, Object doubles) {
    double[] doubles2 = (double[]) doubles;
    return this.matchesObject(value, doubles2[0], doubles2[1]) ? this : null;
  }
}
