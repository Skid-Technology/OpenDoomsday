package com.doomsdayclient.event;

import java.util.function.BiFunction;

@Deprecated
public class HandleFluidAccelerationHook implements BiFunction {
  public static HandleFluidAccelerationHook handleFluidAccelerationHoo =
      new HandleFluidAccelerationHook();

  public static boolean[] computeBooleanArray(Object value, Object value2) {
    return handleFluidAccelerationHoo.createBooleanArray(value, value2);
  }

  public boolean[] createBooleanArray(Object value, Object value2) {
    return null;
  }

  @Override
  public Object apply(Object value, Object value2) {
    return this.createBooleanArray(value, value2);
  }
}
