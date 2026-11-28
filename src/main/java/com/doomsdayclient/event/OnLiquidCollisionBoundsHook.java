package com.doomsdayclient.event;

import java.util.function.Function;

public class OnLiquidCollisionBoundsHook implements Function {
  public static OnLiquidCollisionBoundsHook onLiquidCollisionBoundsHoo =
      new OnLiquidCollisionBoundsHook();

  public static Object computeObject(Object value, Object value2, Object value3, Object value4) {
    return onLiquidCollisionBoundsHoo.createObject(value, value2, value3, value4);
  }

  public Object createObject(Object value, Object value2, Object value3, Object value4) {
    return null;
  }

  @Override
  public Object apply(Object arguments) {
    Object[] arguments2 = (Object[]) arguments;
    return this.createObject(arguments2[0], arguments2[1], arguments2[2], arguments2[3]);
  }
}
