package com.doomsdayclient.event;

import java.util.function.BiFunction;

public class ShouldRenderFaceHook implements BiFunction {
  public static ShouldRenderFaceHook shouldRenderFaceHook = new ShouldRenderFaceHook();

  public static Object computeObject(Object value, Object value2) {
    return shouldRenderFaceHook.createObject(value, value2);
  }

  public Object createObject(Object value, Object value2) {
    return null;
  }

  @Override
  public Object apply(Object value, Object value2) {
    return this.createObject(value, value2);
  }
}
