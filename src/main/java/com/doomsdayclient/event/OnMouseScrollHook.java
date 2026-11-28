package com.doomsdayclient.event;

import java.util.function.Function;

public class OnMouseScrollHook implements Function {
  public static OnMouseScrollHook onMouseScrollHook = new OnMouseScrollHook();

  public static boolean supportsLong(long longValue, double doubleValue, double doubleValue2) {
    return onMouseScrollHook.matchesLong(longValue, doubleValue, doubleValue2);
  }

  public boolean matchesLong(long longValue, double doubleValue, double doubleValue2) {
    return false;
  }

  @Override
  public Object apply(Object doubles) {
    double[] doubles2;
    long longValue = Double.doubleToLongBits((doubles2 = (double[]) doubles)[0]);
    double doubleValue = doubles2[1];
    double doubleValue2 = doubles2[2];
    return supportsLong(longValue, doubleValue, doubleValue2) ? doubles2 : null;
  }
}
