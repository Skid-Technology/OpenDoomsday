package com.doomsdayclient.event;

import java.util.function.Function;

@Deprecated
public class LegacyActionHook implements Function {
  public static LegacyActionHook legacyActionHook = new LegacyActionHook();

  public static void setObject(Object object) {}

  public void applyObject(Object value) {}

  @Override
  public Object apply(Object value) {
    return null;
  }
}
