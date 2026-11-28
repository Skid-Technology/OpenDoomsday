package com.doomsdayclient.event;

import java.util.function.Function;

public class CameraMatrixCaptureHook implements Function {
  public static CameraMatrixCaptureHook cameraMatrixCaptureHook = new CameraMatrixCaptureHook();

  public static void initialize() {
    cameraMatrixCaptureHook.execute();
  }

  public void execute() {}

  @Override
  public Object apply(Object value) {
    this.execute();
    return null;
  }
}
