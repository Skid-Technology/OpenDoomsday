package com.doomsdayclient.event;

import java.util.function.BiFunction;

public class VisGraphGetVisibleFacingHook implements BiFunction {
  public static VisGraphGetVisibleFacingHook visGraphGetVisibleFacingHo =
      new VisGraphGetVisibleFacingHook();

  public static Object computeObject(Object value, Object value2) {
    return visGraphGetVisibleFacingHo.createObject(value, value2);
  }

  public Object createObject(Object value, Object value2) {
    return null;
  }

  @Override
  public Object apply(Object value, Object value2) {
    return this.createObject(value, value2);
  }
}
