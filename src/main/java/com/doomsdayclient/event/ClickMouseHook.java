package com.doomsdayclient.event;

import java.util.function.Function;

@Deprecated
public class ClickMouseHook implements Function {
  public static ClickMouseHook clickMouseHook = new ClickMouseHook();

  public static boolean supportsObject(Object value) {
    return clickMouseHook.matchesObject(value);
  }

  public boolean matchesObject(Object value) {
    return false;
  }

  @Override
  public Object apply(Object value) {
    return supportsObject(value) ? this : null;
  }
}
