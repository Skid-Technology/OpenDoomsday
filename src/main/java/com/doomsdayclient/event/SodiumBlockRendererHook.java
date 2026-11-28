package com.doomsdayclient.event;

import java.util.function.BiFunction;

public class SodiumBlockRendererHook implements BiFunction {
  public static SodiumBlockRendererHook sodiumBlockRendererHook = new SodiumBlockRendererHook();

  public static boolean supportsObject(Object value, Object value2) {
    return sodiumBlockRendererHook.matchesObject(value, value2);
  }

  public boolean matchesObject(Object value, Object value2) {
    return false;
  }

  @Override
  public Object apply(Object value, Object value2) {
    return this.matchesObject(value, value2) ? this : null;
  }
}
