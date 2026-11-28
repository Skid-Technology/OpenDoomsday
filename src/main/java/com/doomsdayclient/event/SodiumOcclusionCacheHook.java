package com.doomsdayclient.event;

import java.util.function.Function;

public class SodiumOcclusionCacheHook implements Function {
  public static SodiumOcclusionCacheHook sodiumOcclusionCacheHook = new SodiumOcclusionCacheHook();

  public static boolean supportsBoolean(
      boolean flag, Object value, Object value2, Object value3, Object value4) {
    return sodiumOcclusionCacheHook.matchesBoolean(flag, value, value2, value3, value4);
  }

  public boolean matchesBoolean(
      boolean flag, Object value, Object value2, Object value3, Object value4) {
    return flag;
  }

  @Override
  public Object apply(Object arguments) {
    Object[] arguments2 = (Object[]) arguments;
    boolean flag = (Boolean) arguments2[0];
    Object value = arguments2[1];
    Object value2 = arguments2[2];
    Object value3 = arguments2[3];
    Object value4 = arguments2[4];
    return this.matchesBoolean(flag, value, value2, value3, value4);
  }
}
