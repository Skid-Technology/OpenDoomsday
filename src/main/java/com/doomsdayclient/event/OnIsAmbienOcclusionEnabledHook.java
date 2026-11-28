package com.doomsdayclient.event;

import java.util.function.Function;

public class OnIsAmbienOcclusionEnabledHook implements Function {
  public static OnIsAmbienOcclusionEnabledHook onIsAmbienOcclusionEnabled =
      new OnIsAmbienOcclusionEnabledHook();

  public static boolean[] readBooleanArray() {
    return onIsAmbienOcclusionEnabled.getBooleanArray();
  }

  public boolean[] getBooleanArray() {
    return null;
  }

  @Override
  public Object apply(Object value) {
    return readBooleanArray();
  }
}
