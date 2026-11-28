package com.doomsdayclient.util.thread;

public class BridgeWorkerTask extends ClientWorkerThread {
  private int index;

  public BridgeWorkerTask() {
    this.index = 262144;
  }

  public BridgeWorkerTask(int index2) {
    this.index = index2;
  }

  @Override
  public final void setString(String string) {
    super.managedThread = new ManagedThread(this, "", this.index);
  }
}
