package com.doomsdayclient.event;

import java.util.function.Function;

public class CancelPortalCloseGuiHook implements Function {
  public static CancelPortalCloseGuiHook cancelPortalCloseGuiHook = new CancelPortalCloseGuiHook();

  public static boolean isValid() {
    return cancelPortalCloseGuiHook.isActive();
  }

  public boolean isActive() {
    return false;
  }

  @Override
  public Object apply(Object value) {
    return this.isActive();
  }
}
