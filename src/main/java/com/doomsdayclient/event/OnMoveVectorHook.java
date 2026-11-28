package com.doomsdayclient.event;

import java.util.function.BiFunction;

public class OnMoveVectorHook implements BiFunction {
  public static OnMoveVectorHook onMoveVectorHook = new OnMoveVectorHook();

  public static Object computeObject(Object value, Object value2) {
    return onMoveVectorHook.createObject(value, value2);
  }

  public Object createObject(Object value, Object value2) {
    return value2;
  }

  @Override
  public Object apply(Object value, Object value2) {
    return this.createObject(value, value2);
  }
}
