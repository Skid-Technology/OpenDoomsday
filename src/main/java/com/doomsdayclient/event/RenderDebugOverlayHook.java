package com.doomsdayclient.event;

import java.util.function.Function;

public class RenderDebugOverlayHook implements Function {
  public static RenderDebugOverlayHook renderDebugOverlayHook = new RenderDebugOverlayHook();
  public Double doubleRef;

  public static void applyObject(Object value) {
    renderDebugOverlayHook.setObject(value);
  }

  public void setObject(Object object) {}

  @Override
  public Object apply(Object value) {
    this.setObject(value);
    return this.doubleRef;
  }
}
