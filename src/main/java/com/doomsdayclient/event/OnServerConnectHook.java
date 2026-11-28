package com.doomsdayclient.event;

import java.util.function.BiFunction;

public class OnServerConnectHook implements BiFunction {
  public static OnServerConnectHook onServerConnectHook = new OnServerConnectHook();

  public static void updateString(String text, int intValue) {
    onServerConnectHook.applyString(text, intValue);
  }

  public void applyString(String text, int intValue) {}

  @Override
  public Object apply(Object text, Object intValue) {
    this.applyString((String) text, (Integer) intValue);
    return null;
  }
}
