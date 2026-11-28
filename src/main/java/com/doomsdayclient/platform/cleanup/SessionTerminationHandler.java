package com.doomsdayclient.platform.cleanup;

public final class SessionTerminationHandler {
  private volatile int index;
  private volatile int count;
  private volatile int size;
  private volatile int length;
  private static int capacity = 1103515245;
  private static int offset = 12345;
  private static int delay = Integer.MAX_VALUE;

  public SessionTerminationHandler(int index2) {
    this.index = index2;

    for (int index3 = 0; index3 < 3; index3++) {
      this.getInt();
    }
  }

  public final int getInt() {
    this.length = this.size;
    this.size = this.count;
    this.count = this.index;
    this.index = getInt(this.index);
    return this.index;
  }

  private static int getInt(int intValue) {
    return (capacity * intValue + offset) % delay;
  }
}
