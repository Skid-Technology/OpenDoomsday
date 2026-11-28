package com.doomsdayclient.event;

import java.util.function.Function;

public class PlayerGetYawHook implements Function {
  public static PlayerGetYawHook playerGetYawHook = new PlayerGetYawHook();

  public static float findFloat(Object value) {
    return playerGetYawHook.getFloat(value);
  }

  public float getFloat(Object value) {
    return Float.NaN;
  }

  @Override
  public Object apply(Object value) {
    float floatValue;
    return Float.isNaN(floatValue = this.getFloat(value)) ? null : floatValue;
  }
}
