package com.doomsdayclient.jvm.classfile;

import com.doomsdayclient.jvm.HotSpotVmStructs;

public final class FrameLocalMap extends FrameAttributeParser {
  private int count;
  private int size;

  public FrameLocalMap(HotSpotVmStructs hotSpotVmStructs2, long longValue) {
    super(hotSpotVmStructs2, longValue, (byte) 0);
  }

  public final boolean isActive() {
    int intValue;
    if ((intValue = this.getByte() & 255) == 0) {
      return false;
    } else {
      if (intValue == 255) {
        this.count = this.count + this.getInt();
        this.size = this.size + this.getInt();
      } else {
        this.count += intValue >> 3;
        this.size += intValue & 7;
      }

      return true;
    }
  }

  public final int getCount() {
    return this.count;
  }

  public final int getSize() {
    return this.size;
  }
}
