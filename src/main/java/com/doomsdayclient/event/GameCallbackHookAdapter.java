package com.doomsdayclient.event;

public class GameCallbackHookAdapter {
  public static GameCallbackHookAdapter gameCallbackHookAdapter = new GameCallbackHookAdapter();

  public static Object[] computeObjectArray(
      Object value, Object value2, Object value3, Object value4, Object value5) {
    return gameCallbackHookAdapter.createObjectArray(value, value2, value3, value4, value5);
  }

  public Object[] createObjectArray(
      Object value, Object value2, Object value3, Object value4, Object value5) {
    return null;
  }
}
