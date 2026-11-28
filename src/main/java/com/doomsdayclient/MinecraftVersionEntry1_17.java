package com.doomsdayclient;

import net.minecraft.obf.MC_CLASSQE;
import net.minecraft.obf.MC_CLASS_A;

public class MinecraftVersionEntry1_17 extends MinecraftVersionEntry {
  private MC_CLASS_A mc_A;

  @Override
  public void setObject(Object object) {
    if (object instanceof MC_CLASSQE) {
      this.mc_A = new MC_CLASS_A((MC_CLASSQE) object);
    }
  }

  @Override
  public Object getMc_A() {
    return this.mc_A;
  }
}
