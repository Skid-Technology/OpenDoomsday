package com.doomsdayclient.event;

import java.util.function.Function;

public class RenderScoreboardHook implements Function {
  public static RenderScoreboardHook renderScoreboardHook = new RenderScoreboardHook();

  public static boolean isValid() {
    return renderScoreboardHook.isActive();
  }

  public boolean isActive() {
    return false;
  }

  @Override
  public Object apply(Object value) {
    return this.isActive() ? this : null;
  }
}
