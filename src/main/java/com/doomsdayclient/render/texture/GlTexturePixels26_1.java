package com.doomsdayclient.render.texture;

import net.minecraft.obf.MC_CLASSWC;
import org.lwjgl.system.MemoryUtil;

public final class GlTexturePixels26_1 {
  public final GlTextureAllocator26_1 glTextureAllocator26_1;
  public final MC_CLASSWC mcWC;
  public final int index;
  public final int count;
  public final int size;
  public final int length;
  public long address;

  public GlTexturePixels26_1(
      GlTextureAllocator26_1 glTextureAllocator26_12,
      int index2,
      int count2,
      int size2,
      int length2,
      long address2) {
    this.glTextureAllocator26_1 = glTextureAllocator26_12;
    this.mcWC = glTextureAllocator26_12.mcWC;
    this.index = index2;
    this.count = count2;
    this.size = size2;
    this.length = length2;
    this.address = address2;
  }

  public final void update() {
    if (this.address != 0L) {
      MemoryUtil.nmemFree(this.address);
      this.address = 0L;
    }
  }
}
