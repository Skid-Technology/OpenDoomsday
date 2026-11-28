package com.doomsdayclient.util.collections;

import com.doomsdayclient.mc.block.BlockStatePropertyPair;

public final class PropertyEntryIterator {
  private Object[] objects = new Object[32];
  private int index;
  private int count;

  public final void setBlockStateProperty(BlockStatePropertyPair blockStateProperty) {
    if (this.index >= this.objects.length) {
      this.index = 0;
    }

    this.objects[this.index++] = blockStateProperty;
    if (this.count < this.objects.length) {
      this.count++;
    }
  }
}
