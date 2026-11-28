package com.doomsdayclient.event;

public class PreUpdateLightHook implements Runnable {
  public static PreUpdateLightHook preUpdateLightHook = new PreUpdateLightHook();

  public static void initialize() {
    preUpdateLightHook.execute();
  }

  public void execute() {}

  @Override
  public void run() {
    this.execute();
  }
}
