package com.doomsdayclient.event;

public class PostGetMouseOverHook implements Runnable {
  public static PostGetMouseOverHook postGetMouseOverHook = new PostGetMouseOverHook();

  public static void initialize() {
    postGetMouseOverHook.execute();
  }

  public void execute() {}

  @Override
  public void run() {
    this.execute();
  }
}
