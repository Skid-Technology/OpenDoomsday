package com.doomsdayclient.event;

import java.util.function.Function;

public class RenderPumpkinHook implements Function {
  public static RenderPumpkinHook renderPumpkinHook = new RenderPumpkinHook();

  public static boolean isValid() {
    return renderPumpkinHook.isActive();
  }

  public boolean isActive() {
    return false;
  }

  @Override
  public Object apply(Object value) {
    return this.isActive() ? this : null;
  }
}
