package com.doomsdayclient.event;

import java.util.function.BiFunction;

public class IsNeighbourSideCoveredHook implements BiFunction {
  public static IsNeighbourSideCoveredHook isNeighbourSideCoveredHook =
      new IsNeighbourSideCoveredHook();

  public static Object computeObject(Object value, Object value2) {
    return isNeighbourSideCoveredHook.createObject(value, value2);
  }

  public Object createObject(Object value, Object value2) {
    return null;
  }

  @Override
  public Object apply(Object value, Object value2) {
    return this.createObject(value, value2);
  }
}
