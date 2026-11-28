package com.doomsdayclient.event;

import java.util.function.Function;

public class OnReturnRightClickMouseHook implements Function {
  public static OnReturnRightClickMouseHook onReturnRightClickMouseHoo =
      new OnReturnRightClickMouseHook();

  public static void applyObject(Object value) {
    onReturnRightClickMouseHoo.setObject(value);
  }

  public void setObject(Object object) {}

  @Override
  public Object apply(Object value) {
    this.setObject(value);
    return null;
  }
}
