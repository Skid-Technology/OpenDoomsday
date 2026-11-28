package com.doomsdayclient.event;

import java.util.function.Function;

@Deprecated
public class OnJumpHook implements Function {
  public static OnJumpHook onJumpHook = new OnJumpHook();

  public static void applyObject(Object value) {
    onJumpHook.setObject(value);
  }

  public void setObject(Object object) {}

  @Override
  public Object apply(Object value) {
    this.setObject(value);
    return null;
  }
}
