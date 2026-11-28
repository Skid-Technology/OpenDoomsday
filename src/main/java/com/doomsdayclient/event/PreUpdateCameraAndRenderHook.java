package com.doomsdayclient.event;

import java.util.function.Function;

public class PreUpdateCameraAndRenderHook implements Function {
  public static PreUpdateCameraAndRenderHook preUpdateCameraAndRenderHo =
      new PreUpdateCameraAndRenderHook();

  public static void applyBoolean(boolean flag) {
    preUpdateCameraAndRenderHo.setBoolean(flag);
  }

  public void setBoolean(boolean booleanValue) {}

  @Override
  public Object apply(Object value) {
    this.setBoolean(false);
    return null;
  }
}
