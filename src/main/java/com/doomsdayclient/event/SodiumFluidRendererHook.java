package com.doomsdayclient.event;

import java.util.function.BiFunction;

public class SodiumFluidRendererHook implements BiFunction {
  public static SodiumFluidRendererHook sodiumFluidRendererHook = new SodiumFluidRendererHook();

  public static boolean supportsObject(Object value, Object value2) {
    return sodiumFluidRendererHook.matchesObject(value, value2);
  }

  public boolean matchesObject(Object value, Object value2) {
    return false;
  }

  @Override
  public Object apply(Object value, Object value2) {
    return this.matchesObject(value, value2) ? this : null;
  }
}
