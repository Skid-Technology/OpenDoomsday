package com.doomsdayclient.event;

import java.util.function.Function;

public class PostNotifyStepHook implements Function {
  public static PostNotifyStepHook postNotifyStepHook = new PostNotifyStepHook();

  public static void applyObject(Object value) {
    postNotifyStepHook.setObject(value);
  }

  public void setObject(Object object) {}

  @Override
  public Object apply(Object value) {
    this.setObject(value);
    return null;
  }
}
