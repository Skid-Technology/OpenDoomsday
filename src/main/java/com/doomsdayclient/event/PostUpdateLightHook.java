package com.doomsdayclient.event;

public class PostUpdateLightHook implements Runnable {
  public static PostUpdateLightHook postUpdateLightHook = new PostUpdateLightHook();

  public static void initialize() {
    postUpdateLightHook.execute();
  }

  public void execute() {}

  @Override
  public void run() {
    this.execute();
  }
}
