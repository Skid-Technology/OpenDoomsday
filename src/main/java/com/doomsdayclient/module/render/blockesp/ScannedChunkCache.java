package com.doomsdayclient.module.render.blockesp;

public abstract class ScannedChunkCache {
  public final int index;
  public final int count;

  public ScannedChunkCache(int index2, int count2) {
    this.index = index2;
    this.count = count2;
  }

  public abstract void execute();

  public abstract int getInt();

  public abstract boolean matchesInt(
      int intValue, int intValue2, int intValue3, Object value, boolean flag);

  public abstract boolean isActive();
}
