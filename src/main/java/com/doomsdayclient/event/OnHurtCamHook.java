package com.doomsdayclient.event;

import java.util.function.Function;

public class OnHurtCamHook implements Function {
  public static OnHurtCamHook onHurtCamHook = new OnHurtCamHook();

  public static boolean isValid() {
    return onHurtCamHook.isActive();
  }

  public boolean isActive() {
    return false;
  }

  @Override
  public Object apply(Object value) {
    return this.isActive() ? this : null;
  }
}
