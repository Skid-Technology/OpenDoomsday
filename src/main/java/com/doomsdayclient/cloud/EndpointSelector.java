package com.doomsdayclient.cloud;

import com.doomsdayclient.DoomsDay;
import com.doomsdayclient.util.collections.IntArrayList;
import com.doomsdayclient.util.collections.ShortArrayList;

public final class EndpointSelector {
  public volatile int index;
  public volatile int count;
  public volatile int size;
  public volatile long address;
  public volatile long handle;
  private IntArrayList intArrayList = new IntArrayList(2);
  private ShortArrayList shortArrayList = new ShortArrayList((byte) 0);
  private ShortArrayList shortArrayList2 = new ShortArrayList((byte) 0);
  private ShortArrayList shortArrayList3 = new ShortArrayList((byte) 0);
  private long timestamp;
  private long startTime;

  public final void setInt(int intValue) {
    this.intArrayList.setInt(intValue);
    this.shortArrayList.setLong(DoomsDay.getLong());
  }

  public final void update() {
    this.timestamp = this.address;
    this.startTime = this.handle;
  }

  public final void execute() {
    this.shortArrayList2.setLong(this.address - this.timestamp);
    this.shortArrayList3.setLong(this.handle - this.startTime);
  }

  public final boolean isActive() {
    if (this.shortArrayList2.getSize() == 0) {
      return false;
    } else {
      for (int index2 = 0; index2 < this.shortArrayList2.getSize(); index2++) {
        if (this.shortArrayList2.getLong(index2) > 48000L) {
          return false;
        }
      }

      return true;
    }
  }

  public final boolean isValid() {
    if (this.shortArrayList2.getSize() == 0) {
      return false;
    } else {
      for (int index2 = 0; index2 < this.shortArrayList2.getSize(); index2++) {
        if (this.shortArrayList2.getLong(index2) > 512L) {
          return true;
        }
      }

      return false;
    }
  }
}
