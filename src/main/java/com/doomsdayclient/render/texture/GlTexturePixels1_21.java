package com.doomsdayclient.render.texture;

import net.minecraft.obf.MC_CLASSVC;
import org.lwjgl.system.MemoryUtil;

public final class GlTexturePixels1_21 {
  public final GlTextureAllocator1_21 glTextureAllocator1_21;
  public final MC_CLASSVC mcVC;
  public final int index;
  public final int count;
  public final int size;
  public final int length;
  public long address;

  public GlTexturePixels1_21(
      GlTextureAllocator1_21 glTextureAllocator1_212,
      int index2,
      int count2,
      int size2,
      int length2,
      long address2) {
    this.glTextureAllocator1_21 = glTextureAllocator1_212;
    this.mcVC = glTextureAllocator1_212.mcVC;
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
