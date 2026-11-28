package com.doomsdayclient.event;

import java.util.function.Function;

public class PostRenderGameOverlayHook implements Function {
  public static PostRenderGameOverlayHook postRenderGameOverlayHook =
      new PostRenderGameOverlayHook();

  public static void initialize() {
    postRenderGameOverlayHook.execute();
  }

  public void execute() {}

  @Override
  public Object apply(Object value) {
    this.execute();
    return null;
  }
}
