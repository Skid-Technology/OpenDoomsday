package com.doomsdayclient.util.thread;

import com.doomsdayclient.util.concurrent.LockGuard;

public class ClientWorkerThread extends LockGuard {
  public ManagedThread managedThread;
  private volatile boolean enabled;

  public ClientWorkerThread() {
    this.setString(this.getClass().getName());
  }

  public ClientWorkerThread(byte byteValue) {
    this.managedThread = new ManagedThread(this, this.getClass().getName(), 262144L);
  }

  public void setString(String string) {
    this.managedThread = new ManagedThread(this, string);
  }

  public void tick() {
    this.managedThread.start();
  }

  public final boolean isActive() {
    return this.managedThread.isAlive();
  }

  public void update() {
    this.enabled = true;
    this.managedThread.interrupt();
  }

  public final boolean isValid() {
    if (!this.enabled && this.managedThread.isInterrupted()) {
      this.enabled = true;
    }

    return this.enabled;
  }

  public final void onUpdate() {
    try {
      this.managedThread.join(32000L);
    } catch (Exception exception) {
      throw new RuntimeException(exception);
    }
  }

  public final void dispatch() {
    try {
      this.managedThread.join();
    } catch (Exception exception) {
      throw new RuntimeException(exception);
    }
  }

  public final void execute2() {
    this.managedThread.setDaemon(true);
  }

  public final boolean isReady() {
    return (ManagedThread.currentThread() == this.managedThread);
  }
}
