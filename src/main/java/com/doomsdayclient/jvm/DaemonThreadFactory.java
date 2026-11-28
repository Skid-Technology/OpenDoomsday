package com.doomsdayclient.jvm;

import java.util.concurrent.ThreadFactory;

public final class DaemonThreadFactory implements ThreadFactory {
  private DaemonThreadFactory() {}

  @Override
  public final Thread newThread(Runnable runnable) {
    Thread thread;
    (thread = new Thread(null, runnable, "", 327680L)).setDaemon(true);
    return thread;
  }

  public DaemonThreadFactory(byte byteValue) {
    this();
  }
}
