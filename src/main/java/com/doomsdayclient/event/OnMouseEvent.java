package com.doomsdayclient.event;

import java.util.function.Function;

public class OnMouseEvent implements Function {
  public static OnMouseEvent onMouseEvent = new OnMouseEvent();

  public static boolean isValid() {
    return onMouseEvent.isActive();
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
