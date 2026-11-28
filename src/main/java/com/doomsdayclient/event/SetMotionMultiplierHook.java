package com.doomsdayclient.event;

import java.util.function.BiFunction;

public class SetMotionMultiplierHook implements BiFunction {
  public static SetMotionMultiplierHook setMotionMultiplierHook = new SetMotionMultiplierHook();

  public static boolean supportsObject(Object value, Object value2) {
    return setMotionMultiplierHook.matchesObject(value, value2);
  }

  public boolean matchesObject(Object value, Object value2) {
    return false;
  }

  @Override
  public Object apply(Object value, Object value2) {
    return this.matchesObject(value, value2) ? this : null;
  }
}
