package com.doomsdayclient.event;

public class GameCallbackHookDelegate {
  public static GameCallbackHookDelegate gameCallbackHookDelegate = new GameCallbackHookDelegate();

  public static Object computeObject(
      Object value, double doubleValue, double doubleValue2, double doubleValue3) {
    return gameCallbackHookDelegate.createObject(value, doubleValue, doubleValue2, doubleValue3);
  }

  public Object createObject(
      Object value, double doubleValue, double doubleValue2, double doubleValue3) {
    return null;
  }
}
