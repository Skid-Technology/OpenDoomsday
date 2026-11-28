package com.doomsdayclient.event;

import java.util.function.Function;

public class PreMotionUpdateHook implements Function {
  public static PreMotionUpdateHook preMotionUpdateHook = new PreMotionUpdateHook();

  public static void initialize() {
    preMotionUpdateHook.execute();
  }

  public void execute() {}

  @Override
  public Object apply(Object value) {
    this.execute();
    return null;
  }
}
