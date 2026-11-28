package com.doomsdayclient.event;

import java.util.function.BiFunction;

public class TimerAdvanceTimeHook implements BiFunction {
  public static TimerAdvanceTimeHook timerAdvanceTimeHook = new TimerAdvanceTimeHook();

  public static void updateObject(Object value, Object value2) {
    timerAdvanceTimeHook.applyObject(value, value2);
  }

  public void applyObject(Object value, Object value2) {}

  @Override
  public Object apply(Object value, Object value2) {
    this.applyObject(value, value2);
    return null;
  }
}
