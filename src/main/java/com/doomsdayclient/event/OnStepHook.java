package com.doomsdayclient.event;

import java.util.function.Function;

public class OnStepHook implements Function {
  public static OnStepHook onStepHook = new OnStepHook();

  public static void applyObject(Object value) {
    onStepHook.setObject(value);
  }

  public void setObject(Object object) {}

  @Override
  public Object apply(Object value) {
    this.setObject(value);
    return null;
  }
}
