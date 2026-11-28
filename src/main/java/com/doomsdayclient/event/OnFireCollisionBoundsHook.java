package com.doomsdayclient.event;

import java.util.function.BiFunction;

public class OnFireCollisionBoundsHook implements BiFunction {
  public static OnFireCollisionBoundsHook onFireCollisionBoundsHook =
      new OnFireCollisionBoundsHook();

  public static Object computeObject(Object value, Object value2) {
    return onFireCollisionBoundsHook.createObject(value, value2);
  }

  public Object createObject(Object value, Object value2) {
    return null;
  }

  @Override
  public Object apply(Object value, Object value2) {
    return this.createObject(value, value2);
  }
}
