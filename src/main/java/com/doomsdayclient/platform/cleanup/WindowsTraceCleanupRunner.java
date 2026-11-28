package com.doomsdayclient.platform.cleanup;

public final class WindowsTraceCleanupRunner {
  public long address;
  private long handle;
  private long timestamp;
  public long startTime;
  private int index;
  private int count;
  private int size;

  public WindowsTraceCleanupRunner(long[] longs) {
    this.address = longs[0];
    this.handle = longs[1];
    this.timestamp = longs[2];
    this.startTime = longs[3];
    this.index = (int) longs[4];
    this.count = (int) longs[5];
    this.size = (int) longs[6];
  }

  public final boolean isActive() {
    return (this.index == 65536);
  }

  public final boolean isValid() {
    return (this.index == 8192);
  }
}
