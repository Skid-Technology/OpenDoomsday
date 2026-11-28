package com.doomsdayclient.util.thread;

public final class ManagedThread extends Thread {
  public ManagedThread() {}

  public ManagedThread(ClientWorkerThread clientWorkerThread, String text) {
    super(clientWorkerThread, text);
  }

  public ManagedThread(ClientWorkerThread clientWorkerThread, String text, long longValue) {
    super(null, clientWorkerThread, text, longValue);
  }
}
