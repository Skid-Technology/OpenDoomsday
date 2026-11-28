package com.doomsdayclient.event;

import java.util.function.BiFunction;

public class OnWebCollisionBoundsHook implements BiFunction {
  public static OnWebCollisionBoundsHook onWebCollisionBoundsHook = new OnWebCollisionBoundsHook();

  public static Object computeObject(Object value, Object value2) {
    return onWebCollisionBoundsHook.createObject(value, value2);
  }

  public Object createObject(Object value, Object value2) {
    return null;
  }

  @Override
  public Object apply(Object value, Object value2) {
    return this.createObject(value, value2);
  }
}
