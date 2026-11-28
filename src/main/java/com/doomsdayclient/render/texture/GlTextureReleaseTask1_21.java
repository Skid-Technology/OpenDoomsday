package com.doomsdayclient.render.texture;

import net.minecraft.obf.MC_CLASS5C;
import org.lwjgl.system.MemoryUtil;

public final class GlTextureReleaseTask1_21 implements Runnable {
  public final GlTextureTarget1_21 glTextureTarget1_21;

  public GlTextureReleaseTask1_21(GlTextureTarget1_21 glTextureTarget1_212) {
    this.glTextureTarget1_21 = glTextureTarget1_212;
  }

  @Override
  public final void run() {
    GlTextureTarget1_21 glTextureTarget1_212 = this.glTextureTarget1_21;
    long longValue = 0L;

    try {
      if (!glTextureTarget1_212.mc4C.MC_METHOD_E()) {
        {
          MC_CLASS5C mappedView =
              glTextureTarget1_212
                  .mc4C
                  .MC_METHOD1F(0L, glTextureTarget1_212.address)
                  .MC_METHOD2F(true, false);

          try {
            longValue = MemoryUtil.nmemAlloc(glTextureTarget1_212.address);
            MemoryUtil.memCopy(
                MemoryUtil.memAddress(mappedView.MC_METHODmB()),
                longValue,
                glTextureTarget1_212.address);
          } finally {
            if (mappedView != null) {
              mappedView.MC_METHODpB();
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
      GlDynamicTexture1_21.applyGlDynamicTexture1_(
          glTextureTarget1_212.glDynamicTexture1_21,
          glTextureTarget1_212.mc4C,
          glTextureTarget1_212.index);
    }

    int delay = glTextureTarget1_212.delay;
    int offset = glTextureTarget1_212.offset;
    int capacity = glTextureTarget1_212.capacity;
    int length = glTextureTarget1_212.length;
    int size = glTextureTarget1_212.size;
    int count = glTextureTarget1_212.count;
    glTextureTarget1_212.textureUploadCallback.applyLong(
        longValue, count, size, length, capacity, offset, delay);
  }
}
