package com.doomsdayclient.event;

import java.util.function.BiFunction;

public class OnCactusCollisionBoundsHook implements BiFunction {
  public static OnCactusCollisionBoundsHook onCactusCollisionBoundsHoo =
      new OnCactusCollisionBoundsHook();

  public static Object computeObject(Object value, Object value2) {
    return onCactusCollisionBoundsHoo.createObject(value, value2);
  }

  public Object createObject(Object value, Object value2) {
    return null;
  }

  @Override
  public Object apply(Object value, Object value2) {
    return this.createObject(value, value2);
  }
}
