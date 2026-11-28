package com.doomsdayclient.event;

import java.util.function.Function;

public class OnLoadWorldHook implements Function {
  public static OnLoadWorldHook onLoadWorldHook = new OnLoadWorldHook();

  public static void applyObject(Object value) {
    onLoadWorldHook.setObject(value);
  }

  public void setObject(Object object) {}

  @Override
  public Object apply(Object value) {
    applyObject(value);
    return null;
  }
}
