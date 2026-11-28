package com.doomsdayclient.event;

import java.util.function.Function;

public class RenderFireHook implements Function {
  public static RenderFireHook renderFireHook = new RenderFireHook();

  public static boolean isValid() {
    return renderFireHook.isActive();
  }

  public boolean isActive() {
    return false;
  }

  @Override
  public Object apply(Object value) {
    return this.isActive() ? this : null;
  }
}
