package com.doomsdayclient.event;

public class GameCallbackHook {
  public static GameCallbackHook gameCallbackHook = new GameCallbackHook();

  public static Object[] computeObjectArray(
      Object value, Object value2, Object value3, Object value4, Object value5) {
    return gameCallbackHook.createObjectArray(value, value2, value3, value4, value5);
  }

  public Object[] createObjectArray(
      Object value, Object value2, Object value3, Object value4, Object value5) {
    return null;
  }

  @Override
  public int hashCode() {
    return 0;
  }
}
