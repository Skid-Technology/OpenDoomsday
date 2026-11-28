package com.doomsdayclient.platform.cleanup;

import com.doomsdayclient.text.ProtectedString;

public final class SelfDestructCoordinator {
  private long address;
  private long handle;
  private long timestamp;
  private long startTime;
  private long lastTime;
  public long duration;
  public long pointer;
  private long windowHandle;
  public ProtectedString protectedString;
  public ProtectedString protectedString2;

  public SelfDestructCoordinator(long[] longs, char[] characters, char[] characters2) {
    this.address = longs[0];
    this.handle = longs[1];
    this.timestamp = longs[2];
    this.startTime = longs[3];
    this.lastTime = longs[4];
    this.duration = longs[5];
    this.pointer = longs[6];
    this.windowHandle = longs[7];
    this.protectedString = new ProtectedString(characters).build();
    this.protectedString2 = new ProtectedString(characters2).build();
  }
}
