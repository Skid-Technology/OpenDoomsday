package com.doomsdayclient.event;

import java.util.function.Function;

public class OnRenderFluidHook implements Function {
  public static OnRenderFluidHook onRenderFluidHook = new OnRenderFluidHook();

  public static boolean supportsObject(
      Object value, Object value2, Object value3, Object value4, Object value5) {
    return onRenderFluidHook.matchesObject(value, value2, value3, value4, value5);
  }

  public boolean matchesObject(
      Object value, Object value2, Object value3, Object value4, Object value5) {
    return false;
  }

  @Override
  public Object apply(Object arguments) {
    Object[] arguments2 = (Object[]) arguments;
    Object value = arguments2[0];
    Object value2 = arguments2[1];
    Object value3 = arguments2[2];
    Object value4 = arguments2[3];
    Object value5 = arguments2[4];
    return this.matchesObject(value, value2, value3, value4, value5) ? this : null;
  }
}
