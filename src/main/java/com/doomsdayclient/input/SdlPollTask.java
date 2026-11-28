package com.doomsdayclient.input;

import com.doomsdayclient.util.concurrent.LockGuard;

public final class SdlPollTask extends LockGuard {
  public long address;
  public int index;

  private SdlPollTask() {}

  @Override
  public final void execute() {
    SdlInputPoller.writeLong(this.address, this.index);
  }

  public SdlPollTask(byte byteValue) {
    this();
  }
}
