package com.doomsdayclient.event;

import java.util.function.Function;

public class OnKeyEvent implements Function {
  public static OnKeyEvent onKeyEvent = new OnKeyEvent();

  public static boolean isValid() {
    return onKeyEvent.isActive();
  }

  public boolean isActive() {
    return false;
  }

  @Override
  public Object apply(Object value) {
    this.isActive();
    return null;
  }
}
