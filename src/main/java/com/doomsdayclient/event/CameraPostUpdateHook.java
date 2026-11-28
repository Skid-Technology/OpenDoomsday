package com.doomsdayclient.event;

import java.util.function.Function;

public class CameraPostUpdateHook implements Function {
  public static CameraPostUpdateHook cameraPostUpdateHook = new CameraPostUpdateHook();

  public static void initialize() {
    cameraPostUpdateHook.execute();
  }

  public void execute() {}

  @Override
  public Object apply(Object value) {
    this.execute();
    return null;
  }
}
