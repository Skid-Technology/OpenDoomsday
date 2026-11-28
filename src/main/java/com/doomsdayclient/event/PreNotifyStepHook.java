package com.doomsdayclient.event;

import java.util.function.Function;

public class PreNotifyStepHook implements Function {
  public static PreNotifyStepHook preNotifyStepHook = new PreNotifyStepHook();

  public static void applyObject(Object value) {
    preNotifyStepHook.setObject(value);
  }

  public void setObject(Object object) {}

  @Override
  public Object apply(Object value) {
    this.setObject(value);
    return null;
  }
}
