package com.doomsdayclient.event;

import java.util.function.Function;

public class PlayerGetPitchHook implements Function {
  public static PlayerGetPitchHook playerGetPitchHook = new PlayerGetPitchHook();

  public static float findFloat(Object value) {
    return playerGetPitchHook.getFloat(value);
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
