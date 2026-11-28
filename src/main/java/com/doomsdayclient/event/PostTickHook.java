package com.doomsdayclient.event;

import java.util.function.Function;

public class PostTickHook implements Function {
  public static PostTickHook postTickHook = new PostTickHook();

  public static void initialize() {
    if (postTickHook != null) {
      postTickHook.execute();
    }
  }

  public void execute() {}

  @Override
  public Object apply(Object value) {
    this.execute();
    return null;
  }
}
