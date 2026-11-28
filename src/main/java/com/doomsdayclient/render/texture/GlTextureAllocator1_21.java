package com.doomsdayclient.render.texture;

import net.minecraft.obf.MC_CLASSVC;
import net.minecraft.obf.MC_CLASSZC;

public final class GlTextureAllocator1_21 {
  public final int index;
  public boolean enabled;
  public MC_CLASSVC mcVC;
  public MC_CLASSZC mcZC;
  public boolean active;
  public int count;
  public int size;
  public boolean visible = true;
  public boolean initialized;
  public boolean running;
  public int length = -1;
  public boolean loaded;
  public int capacity;
  public int offset;
  public int delay;
  public int ticks;

  public GlTextureAllocator1_21(int index2) {
    this.index = index2;
  }
}
