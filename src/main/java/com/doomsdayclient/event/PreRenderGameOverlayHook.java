package com.doomsdayclient.event;

import java.util.function.Function;

public class PreRenderGameOverlayHook implements Function {
  public static PreRenderGameOverlayHook preRenderGameOverlayHook = new PreRenderGameOverlayHook();

  public static void initialize() {
    preRenderGameOverlayHook.execute();
  }

  public void execute() {}

  @Override
  public Object apply(Object value) {
    this.execute();
    return null;
  }
}
