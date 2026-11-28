package com.doomsdayclient.event;

import java.util.function.Function;

public class OnNewMouseButtonEvent implements Function {
  public static OnNewMouseButtonEvent onNewMouseButtonEvent = new OnNewMouseButtonEvent();

  public static boolean supportsLong(long longValue, int intValue, int intValue2, int intValue3) {
    return onNewMouseButtonEvent.matchesLong(longValue, intValue, intValue2, intValue3);
  }

  public boolean matchesLong(long longValue, int intValue, int intValue2, int intValue3) {
    return false;
  }

  @Override
  public Object apply(Object longs) {
    long[] longs2;
    return supportsLong(
            (longs2 = (long[]) longs)[0], (int) longs2[1], (int) longs2[2], (int) longs2[3])
        ? this
        : null;
  }
}
