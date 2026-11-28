package com.doomsdayclient.render.texture;

import net.minecraft.obf.MC_CLASSNF;
import org.lwjgl.system.MemoryUtil;

public final class GlTextureReleaseTask26_1 implements Runnable {
  public final GlTextureTarget26_1 glTextureTarget26_1;

  public GlTextureReleaseTask26_1(GlTextureTarget26_1 glTextureTarget26_12) {
    this.glTextureTarget26_1 = glTextureTarget26_12;
  }

  @Override
  public final void run() {
    GlTextureTarget26_1 glTextureTarget26_12 = this.glTextureTarget26_1;
    long longValue = 0L;

    try {
      if (!glTextureTarget26_12.mcMF.MC_METHODFT()) {
        {
          MC_CLASSNF mappedView =
              glTextureTarget26_12
                  .mcMF
                  .MC_METHODkQ(0L, glTextureTarget26_12.address)
                  .MC_METHODHU(true, false);

          try {
            longValue = MemoryUtil.nmemAlloc(glTextureTarget26_12.address);
            MemoryUtil.memCopy(
                MemoryUtil.memAddress(mappedView.MC_METHODnI()),
                longValue,
                glTextureTarget26_12.address);
          } finally {
            if (mappedView != null) {
              mappedView.MC_METHODqI();
            }
          }
        }
      }
    } catch (Throwable exception) {
      if (longValue != 0L) {
        MemoryUtil.nmemFree(longValue);
        longValue = 0L;
      }
    } finally {
      GlDynamicTexture26_1.applyGlDynamicTexture26(
          glTextureTarget26_12.glDynamicTexture26_1,
          glTextureTarget26_12.mcMF,
          glTextureTarget26_12.index);
    }

    int delay = glTextureTarget26_12.delay;
    int offset = glTextureTarget26_12.offset;
    int capacity = glTextureTarget26_12.capacity;
    int length = glTextureTarget26_12.length;
    int size = glTextureTarget26_12.size;
    int count = glTextureTarget26_12.count;
    glTextureTarget26_12.textureUploadCallback.applyLong(
        longValue, count, size, length, capacity, offset, delay);
  }
}
