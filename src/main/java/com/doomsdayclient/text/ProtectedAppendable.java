package com.doomsdayclient.text;

import com.doomsdayclient.util.memory.UnsafeMemory;

public class ProtectedAppendable extends CharSink {
  @Override
  public final void setInt(int intValue) {
    try {
      synchronized (this) {
        super.wait(intValue);
      }
    } catch (InterruptedException interruptedException) {
      UnsafeMemory.setThrowable(interruptedException);
    }
  }

  @Override
  public final void execute() {
    synchronized (this) {
      super.notifyAll();
    }
  }
}
