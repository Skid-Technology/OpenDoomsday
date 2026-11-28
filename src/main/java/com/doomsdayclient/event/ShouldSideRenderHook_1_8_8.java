package com.doomsdayclient.event;

import java.util.function.Function;

public class ShouldSideRenderHook_1_8_8 implements Function {
  public static ShouldSideRenderHook_1_8_8 shouldSideRenderHook_1_8_8 =
      new ShouldSideRenderHook_1_8_8();

  public static Object computeObject(Object value, Object value2, Object value3, Object value4) {
    return shouldSideRenderHook_1_8_8.createObject(value, value, value3, value4);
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
