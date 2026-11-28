package com.doomsdayclient.event;

import java.util.function.BiFunction;

public class GetBlockLightValueHook implements BiFunction {
  public static GetBlockLightValueHook getBlockLightValueHook = new GetBlockLightValueHook();

  public static Object createObject(Object value, Object value2) {
    return getBlockLightValueHook.getObject();
  }

  public Object getObject() {
    return -1;
  }

  @Override
  public Object apply(Object value, Object value2) {
    return this.getObject();
  }
}
