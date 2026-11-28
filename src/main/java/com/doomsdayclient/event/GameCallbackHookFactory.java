package com.doomsdayclient.event;

@Deprecated
public class GameCallbackHookFactory {
  public static GameCallbackHookFactory gameCallbackHookFactory = new GameCallbackHookFactory();

  public static boolean[] computeBooleanArray(
      Object value, Object value2, double doubleValue, double doubleValue2, double doubleValue3) {
    return gameCallbackHookFactory.createBooleanArray(
        value, value2, doubleValue, doubleValue2, doubleValue3);
  }

  public boolean[] createBooleanArray(
      Object value, Object value2, double doubleValue, double doubleValue2, double doubleValue3) {
    return null;
  }
}
