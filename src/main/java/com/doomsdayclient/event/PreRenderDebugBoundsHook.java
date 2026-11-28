package com.doomsdayclient.event;

import java.util.function.Consumer;

@Deprecated
public class PreRenderDebugBoundsHook implements Consumer {
  public static PreRenderDebugBoundsHook preRenderDebugBoundsHook = new PreRenderDebugBoundsHook();

  public static void updateObject(Object value, Object value2, Object value3) {
    preRenderDebugBoundsHook.applyObject(value, value2, value3);
  }

  public void applyObject(Object value, Object value2, Object value3) {}

  @Override
  public void accept(Object arguments) {
    Object[] arguments2 = (Object[]) arguments;
    this.applyObject(arguments2[0], arguments2[1], arguments2[2]);
  }
}
