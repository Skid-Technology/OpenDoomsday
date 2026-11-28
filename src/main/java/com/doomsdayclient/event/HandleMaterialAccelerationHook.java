package com.doomsdayclient.event;

import java.util.function.Function;

@Deprecated
public class HandleMaterialAccelerationHook implements Function {
  public static HandleMaterialAccelerationHook handleMaterialAcceleration =
      new HandleMaterialAccelerationHook();

  public static Object findObject(Object value) {
    return handleMaterialAcceleration.getObject(value);
  }

  public Object getObject(Object value) {
    return null;
  }

  @Override
  public Object apply(Object value) {
    return this.getObject(value);
  }
}
