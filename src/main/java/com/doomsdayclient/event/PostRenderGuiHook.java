package com.doomsdayclient.event;

import java.util.function.Consumer;

public class PostRenderGuiHook implements Consumer {
  public static PostRenderGuiHook postRenderGuiHook = new PostRenderGuiHook();

  public static void applyObject(Object value) {
    postRenderGuiHook.setObject(value);
  }

  public void setObject(Object object) {}

  @Override
  public void accept(Object value) {
    this.setObject(value);
  }
}
