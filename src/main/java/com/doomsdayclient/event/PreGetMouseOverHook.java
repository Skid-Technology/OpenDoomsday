package com.doomsdayclient.event;

public class PreGetMouseOverHook implements Runnable {
  public static PreGetMouseOverHook preGetMouseOverHook = new PreGetMouseOverHook();

  public static void initialize() {
    preGetMouseOverHook.execute();
  }

  public void execute() {}

  @Override
  public void run() {
    this.execute();
  }
}
