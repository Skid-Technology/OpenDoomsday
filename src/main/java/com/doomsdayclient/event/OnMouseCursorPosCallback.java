package com.doomsdayclient.event;

import java.util.function.Function;

public class OnMouseCursorPosCallback implements Function {
  public static OnMouseCursorPosCallback onMouseCursorPosCallback = new OnMouseCursorPosCallback();

  public static boolean supportsDouble(double doubleValue, double doubleValue2) {
    return onMouseCursorPosCallback.matchesDouble(doubleValue, doubleValue2);
  }

  public boolean matchesDouble(double doubleValue, double doubleValue2) {
    return false;
  }

  @Override
  public Object apply(Object doubles) {
    double[] doubles2;
    supportsDouble((doubles2 = (double[]) doubles)[0], doubles2[1]);
    return null;
  }
}
