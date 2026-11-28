package com.doomsdayclient.event;

import java.util.function.Function;

public class OnNewCharEvent implements Function {
  public static OnNewCharEvent onNewCharEvent = new OnNewCharEvent();

  public static boolean supportsLong(long longValue, int intValue, int intValue2) {
    return onNewCharEvent.matchesLong(longValue, intValue, intValue2);
  }

  public boolean matchesLong(long longValue, int intValue, int intValue2) {
    return false;
  }

  @Override
  public Object apply(Object integers) {
    int[] integers2 = (int[]) integers;
    return this.matchesLong(0L, integers2[0], integers2[1]) ? integers2 : null;
  }
}
