package com.doomsdayclient.jvm;

public final class SelfDestructCleanupTask {
  public long address;
  private long handle;
  private long timestamp;
  public long startTime;
  public int index;
  public int count;
  private int size;

  public SelfDestructCleanupTask(long[] longs) {
    this.address = longs[0];
    this.handle = longs[1];
    this.timestamp = longs[2];
    this.startTime = longs[3];
    this.index = (int) longs[4];
    this.count = (int) longs[5];
    this.size = (int) longs[6];
  }
}
