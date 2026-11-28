package com.doomsdayclient.event;

import java.util.function.Function;

public class PostMotionUpdateHook implements Function {
  public static PostMotionUpdateHook postMotionUpdateHook = new PostMotionUpdateHook();

  public static void initialize() {
    postMotionUpdateHook.execute();
  }

  public void execute() {}

  @Override
  public Object apply(Object value) {
    this.execute();
    return null;
  }
}
