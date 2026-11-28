package com.doomsdayclient.render.texture;

import net.minecraft.obf.MC_CLASSWC;
import net.minecraft.obf.MC_CLASSaC;

public final class GlTextureAllocator26_1 {
  public final int index;
  public boolean enabled;
  public MC_CLASSWC mcWC;
  public MC_CLASSaC mcaC;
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

  public GlTextureAllocator26_1(int index2) {
    this.index = index2;
  }
}
