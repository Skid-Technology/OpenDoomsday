package com.doomsdayclient.event;

import java.util.function.BiFunction;

public class OnRenderBlockModelHook implements BiFunction {
  public static OnRenderBlockModelHook onRenderBlockModelHook = new OnRenderBlockModelHook();

  public static Object computeObject(Object value, Object value2) {
    return onRenderBlockModelHook.createObject(value, value2);
  }

  public Object createObject(Object value, Object value2) {
    return this;
  }

  @Override
  public Object apply(Object value, Object value2) {
    return this.createObject(value, value2);
  }
}
