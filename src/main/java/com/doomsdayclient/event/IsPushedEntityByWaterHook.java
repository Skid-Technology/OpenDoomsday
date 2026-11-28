package com.doomsdayclient.event;

import java.util.function.Function;

@Deprecated
public class IsPushedEntityByWaterHook implements Function {
  public static IsPushedEntityByWaterHook isPushedEntityByWaterHook =
      new IsPushedEntityByWaterHook();

  public static Object findObject(Object value) {
    return isPushedEntityByWaterHook.getObject(value);
  }

  public Object getObject(Object value) {
    return null;
  }

  @Override
  public Object apply(Object value) {
    return this.getObject(value);
  }
}
