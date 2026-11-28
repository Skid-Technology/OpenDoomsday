package com.doomsdayclient.event;

import java.util.function.Function;

public class RenderWaterOverlayHook implements Function {
  public static RenderWaterOverlayHook renderWaterOverlayHook = new RenderWaterOverlayHook();

  public static boolean isValid() {
    return renderWaterOverlayHook.isActive();
  }

  public boolean isActive() {
    return false;
  }

  @Override
  public Object apply(Object value) {
    return isValid() ? this : null;
  }
}
