package com.doomsdayclient.event;

import java.util.function.BiFunction;

@Deprecated
public class OnSetBlockStateHook implements BiFunction {
  public static OnSetBlockStateHook onSetBlockStateHook = new OnSetBlockStateHook();

  public static Object computeObject(Object value, int intValue) {
    return onSetBlockStateHook.createObject(value, intValue);
  }

  public Object createObject(Object value, int intValue) {
    return null;
  }

  @Override
  public Object apply(Object value, Object intValue) {
    return this.createObject(value, (Integer) intValue);
  }
}
