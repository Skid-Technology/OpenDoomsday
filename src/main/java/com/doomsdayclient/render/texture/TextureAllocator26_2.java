package com.doomsdayclient.render.texture;

import com.doomsdayclient.mc.block.BlockPosAccessHandler26_2;
import org.lwjgl.system.MemoryUtil;

public final class TextureAllocator26_2 implements TextureAllocatorCallback {
  public final BlockPosAccessHandler26_2 blockPosAccessHandler26_2;

  public TextureAllocator26_2(BlockPosAccessHandler26_2 blockPosAccessHandler26_22) {
    this.blockPosAccessHandler26_2 = blockPosAccessHandler26_22;
  }

  @Override
  public final void applyLong(long longValue, int count, int count2) {
    if (longValue != 0L) {
      try {
        int[] intValues = new int[count * count2];

        for (int index = 0; index < count2; index++) {
          int difference = count2 - 1 - index;
          long sum = longValue + ((long) difference * count << 2);

          for (int index2 = 0; index2 < count; index2++) {
            intValues[index * count + index2] = MemoryUtil.memGetInt(sum + ((long) index2 << 2));
          }
        }

        this.blockPosAccessHandler26_2.registry1_21_6.applyIntArray(intValues, count, count2);
      } finally {
        MemoryUtil.nmemFree(longValue);
      }
    }
  }
}
