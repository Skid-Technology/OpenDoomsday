package com.doomsdayclient.event;

import java.util.function.Function;

public class RenderBossHealthHook implements Function {
  public static RenderBossHealthHook renderBossHealthHook = new RenderBossHealthHook();

  public static boolean isValid() {
    return renderBossHealthHook.isActive();
  }

  public boolean isActive() {
    return false;
  }

  @Override
  public Object apply(Object value) {
    return isValid() ? this : null;
  }
}
