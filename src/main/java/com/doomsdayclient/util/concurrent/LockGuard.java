package com.doomsdayclient.util.concurrent;

public class LockGuard implements Runnable {
  @Override
  public final void run() {
    this.execute();
  }

  public void execute() {}
}
