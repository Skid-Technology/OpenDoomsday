package com.doomsdayclient.mc.block;

import com.doomsdayclient.DoomsDay;

public final class BlockStatePropertyPair {
  private Object object;
  private long address;

  public BlockStatePropertyPair(Object object2) {
    this.object = object2;
    this.address = DoomsDay.getLong();
  }
}
