package com.doomsdayclient.gui.atlas;

public abstract class AtlasPixelBuffer {
  private int index;
  private int count;
  public int size;
  public int length;
  public int capacity;
  public int offset;
  public long address;
  private int delay;
  private boolean enabled;

  public AtlasPixelBuffer(int index2, int count2) {
    this.index = index2;
    this.count = count2;
  }

  public final synchronized boolean matchesInt(int intValue, int intValue2) {
    return (this.delay == 0 && this.index >= intValue && this.count >= intValue2);
  }

  public abstract Object getIntBuffer();

  public final synchronized void update() {
    this.delay = 2;
  }

  public final synchronized int getDelay() {
    return this.delay;
  }

  public final void setEnabled(boolean enabled2) {
    this.enabled = enabled2;
  }

  public final boolean isEnabled() {
    return this.enabled;
  }

  public final synchronized boolean isActive() {
    return (this.delay == 1);
  }

  public final synchronized void refresh() {
    this.delay = 1;
  }

  public final synchronized void clearState() {
    this.delay = 0;
  }
}
