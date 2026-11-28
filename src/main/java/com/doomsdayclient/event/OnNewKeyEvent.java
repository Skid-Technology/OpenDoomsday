package com.doomsdayclient.event;

import java.util.function.Function;

public class OnNewKeyEvent implements Function {
  public static OnNewKeyEvent onNewKeyEvent = new OnNewKeyEvent();

  public static boolean supportsLong(
      long longValue, int intValue, int intValue2, int intValue3, int intValue4) {
    return onNewKeyEvent.matchesLong(longValue, intValue, intValue2, intValue3, intValue4);
  }

  public boolean matchesLong(
      long longValue, int intValue, int intValue2, int intValue3, int intValue4) {
    return false;
  }

  @Override
  public Object apply(Object integers) {
    int[] integers2 = (int[]) integers;
    int intValue = integers2[0];
    int intValue2 = integers2[1];
    int intValue3 = integers2[2];
    int intValue4 = integers2[3];
    return this.matchesLong(0L, intValue, intValue2, intValue3, intValue4) ? this : null;
  }
}
